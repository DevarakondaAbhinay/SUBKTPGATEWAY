/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.google.gson.Gson;
import com.subk.core.Response;
import com.subk.core.FetchAgentResponse;
import com.subk.dao.ANMDataCollectionDao;
import com.subk.encryption.Base64CoderForAES;
import com.subk.form.ANMCollectionForm;
import com.subk.form.ANMDataField;
import com.subk.form.ANMDistricts;
import com.subk.form.ANMMappedFields;
import com.subk.form.ANMStates;
import com.subk.form.FINOEncryptedRequest;
import com.subk.form.ANMFetchAgentData;
import com.subk.jaxb.JAXBUtil;
import com.subk.json.ANMCustomerFeedBackAPIRequest;
import com.subk.json.ANMCustomerFeedBackRequest;
import com.subk.json.FetchAgentDetails;
import com.subk.json.QtnAnswers;
import com.subk.util.DateTimeUtil;
import com.subk.util.ParseInputStream;
import com.subk.validator.ANMValidator;
import com.subk.validator.FieldStaffValidator;
import com.subk.xml.ANMCollectionReader;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.log.Log;
import com.uniphore.util.HttpRequestHandler;
import com.uniphore.util.ResourceBundleObject;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

/**
 *
 * @author suresh
 */
public class ANMCollectionAction extends DispatchAction {

    /* forward name="success" path="" */
    private static final String RESPONSE = "response";
    Log log = new Log();
    Logger logger = null;

    public ActionForward getInput(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger = log.getLogger(ANMCollectionAction.class);
        logger.info("##############--ANM input --##############");
        String status = "";
        String reason = "";
        String fsID = "";
        String fsPin = "";
        PrintWriter out = null;
        String result = "";
        ANMDataCollectionDao fdc = null;

        FieldStaffValidator fsValidator = null;
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                ParseInputStream pis = new ParseInputStream();
                HashMap hm = pis.parseByDom(is);

                fsID = (String) hm.get("FS_ID");
                fsPin = (String) hm.get("FS_PIN");
                fsID = Base64Coder.decodeString(fsID);
                fsPin = Base64Coder.decodeString(fsPin);
                logger.info("FieldStaff ID:" + fsID);
                System.out.println("FieldStaff Pin:" + fsPin);
            } catch (Exception e) {
                logger.error("Exception:" + e.getMessage());
                status = "S5";
                reason = "Pass all parameters";
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }

            if (fsID == null || fsPin == null) {
                status = "S5";
                reason = "Pass all input parameters";
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }

            fsValidator = new FieldStaffValidator();
            if (!fsValidator.validateFieldStaffProfile(fsID, fsPin)) {
                status = fsValidator.getStatus();
                reason = fsValidator.getReason();
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }

            fdc = new ANMDataCollectionDao();
            ANMMappedFields fields[] = fdc.getMappedDataFields(fsID);
            if (fields == null) {
                status = "S5";
                reason = "Collecting Data fields not found";
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }
            ANMStates states[] = fdc.getANMStates();
            ANMDistricts districts[] = fdc.getANMDistricts();
            System.out.println("states=" + states.toString());
            result = formDataFields(fields, states, districts);
            out.println(result);
            return mapping.findForward("");

        } catch (Exception e) {
            status = "S5";
            reason = "Unable to process. Please try again";
            logger.error(reason);
            logger.error(e.getMessage());
            result = formResponse(status, reason);
            out.println(result);
            return mapping.findForward("");
        } finally {
            if (fsValidator != null) {
                fsValidator.closeDBConnections();
            }
            if (fdc != null) {
                fdc.closeDBConnections();
            }
            logger.info("Final Response:" + result);
            logger.info("--------------End -------------");

        }
    }

    public ActionForward submitCollection(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger = log.getLogger(ANMCollectionAction.class);
        logger.info("##############--ANM Collection --##############");
        String status = "";
        String reason = "";
        String fsID = "";
        String fsPin = "";
        PrintWriter out = null;
        String result = "";
        ANMDataCollectionDao fdc = null;
        Integer categoryId = null;

        FieldStaffValidator fsValidator = null;
        ANMCollectionForm fidaCollection = null;
        ArrayList<ANMDataField> dataFields = null;

        String latitude = null;
        String longitude = null;
        String battery = null;

        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
//                java.util.Scanner s = new java.util.Scanner(is);
//        s.useDelimiter("\\A");
//
//    String streamString = s.hasNext() ? s.next() : "";
//                System.out.println("length="+streamString.length());
//    logger.info("INPUT S="+streamString);
                // fidaCollection = ANMCollectionReader.readInput(is);
                JAXBUtil sdfs = new JAXBUtil();
                fidaCollection = (ANMCollectionForm) sdfs.convertInputStreamToObject(is, ANMCollectionForm.class);
                fidaCollection = fidaCollection.decodeModel();
                fsID = fidaCollection.getFsId();
                logger.info("Field staff Id:" + fsID);
                fsPin = fidaCollection.getFsPin();
                categoryId = Integer.parseInt(fidaCollection.getCategoryId());
                logger.info("Category id:" + categoryId);

                dataFields = fidaCollection.getDataFields();
                if (dataFields.isEmpty()) {
                    logger.info("Data empty");
                    status = "S5";
                    reason = "Field Data is empty";
                    result = formResponse(status, reason);
                    out.print(result);
                    return mapping.findForward("");
                }
                for (int i = 0; i < dataFields.size(); i++) {
                    ANMDataField dataField = dataFields.get(i);
                    logger.info("Field Id:" + dataField.getFieldId());
                    logger.info("Field Value:" + dataField.getFieldValue());
                    logger.info("Field PopUpType:" + dataField.getFieldPopUpType());
                    logger.info("Field PopUpValue:" + dataField.getFieldPopUpValue());

                }
                logger.info("DataFields:" + fidaCollection.getDataFields());

                latitude = fidaCollection.getLatitude();
                longitude = fidaCollection.getLongitude();
                battery = fidaCollection.getBattery();
                logger.info("Latitude:" + latitude);
                logger.info("Longitude:" + longitude);
                logger.info("Battery level:" + battery);

            } catch (Exception e) {
                logger.error("Exception:" + e.getMessage());
                status = "S5";
                reason = "Pass all parameters";
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }

            if (fsID == null || fsPin == null || categoryId == null) {
                status = "S5";
                reason = "Pass all input parameters";
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }

            fsValidator = new FieldStaffValidator();
            if (!fsValidator.validateFieldStaffProfile(fsID, fsPin)) {
                status = fsValidator.getStatus();
                reason = fsValidator.getReason();
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }

            fdc = new ANMDataCollectionDao();

            ANMMappedFields mappedFields[] = fdc.getMappedDataFields(fsID);

            if (mappedFields == null) {
                status = "S5";
                reason = "Collecting Data fields are not mapped";
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");

            }

            ANMValidator fiValidator = new ANMValidator();

            for (int i = 0; i < dataFields.size(); i++) {
                ANMDataField dataField = dataFields.get(i);
                logger.info("Field Id:" + dataField.getFieldId());
                if (!fiValidator.isValidDataField(Integer.parseInt(dataField.getFieldId()), mappedFields)) {
                    status = "S5";
                    reason = "Invalid Field Id";
                    result = formResponse(status, reason);
                    out.print(result);
                    return mapping.findForward("");

                }

                logger.info("Field Value:" + dataField.getFieldValue());

            }

            boolean statusFlag = fdc.saveDataCollections(fidaCollection);
            if (!statusFlag) {
                status = "S5";
                reason = fdc.getReason();
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }

//            try {
//                String xml = "<ROOT>";
//                xml += "<EMP_ID>" + Base64Coder.encodeString(fsID) + "</EMP_ID>";
//                xml += "<PASSWORD>" + Base64Coder.encodeString(fsPin) + "</PASSWORD>";
//                xml += "<LATITUDE>" + Base64Coder.encodeString(latitude) + "</LATITUDE>";
//                xml += "<LONGITUDE>" + Base64Coder.encodeString(longitude) + "</LONGITUDE>";
//                xml += "<BATTERY>" + Base64Coder.encodeString(battery) + "</BATTERY>";
//                xml += "</ROOT>";
//
//                String url = "/CROTracker/tracker";
//
//                String trackerIp = ResourceBundleObject.getInstance().getString("CROTracker_IP");
//                url = "http://" + trackerIp + url;
//
//                logger.info("Tracker request:");
//                logger.info("URL:" + url);
//                logger.info("xml:" + xml);
//                HttpRequestHandler http = new HttpRequestHandler();
//                HashMap map = http.HttpRequestHandle(url, xml);
//                logger.info("CROTracker resp:" + map);
//            } catch (Exception e) {
//                e.printStackTrace();
//                logger.error("Ex:" + e.getMessage());
//            }
            status = "00";
            reason = "Success";
            result = formResponse(status, reason);
            out.println(result);
            return mapping.findForward("");

        } catch (Exception e) {
            status = "S5";
            reason = "Unable to process. Please try again";
            logger.error(reason);
            logger.error(e.getMessage());
            result = formResponse(status, reason);
            out.println(result);
            return mapping.findForward("");
        } finally {
            if (fsValidator != null) {
                fsValidator.closeDBConnections();
            }
            if (fdc != null) {
                fdc.closeDBConnections();
            }
            logger.info("Final Response:" + result);
            logger.info("--------------End -------------");

        }
    }

    public ActionForward submitCustomerFeedBack(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger = log.getLogger(ANMCollectionAction.class);
        logger.info("##############--ANM Collection --##############");
        ANMCustomerFeedBackRequest anmRequest = new ANMCustomerFeedBackRequest();
        InputStream is = null;
        PrintWriter out = null;
        is = request.getInputStream();
        BufferedReader br = null;
        StringBuilder sb = new StringBuilder();
        String line;
        String Q1 = "", Q2 = "", Q3 = "", Q4 = "", Q5 = "", Q6 = "", Q7 = "", Q8 = "F";
        Response savedResponse = new Response();
        try {
            out = response.getWriter();
            br = new BufferedReader(new InputStreamReader(is));
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }
            System.out.println("Line : " + line);
        } catch (IOException e) {
           logger.error("Exception: "+e);
        }
        System.out.println("sb : " + sb);

        String requestJson = sb.toString();
        System.out.println("response : " + requestJson);
        if (requestJson != null) {
            byte[] data = null;
            Gson gson = new Gson();
            anmRequest = gson.fromJson(requestJson, ANMCustomerFeedBackRequest.class);
            for (QtnAnswers qtnsAns : anmRequest.getQtnAnswersList()) {
                if (qtnsAns.getQuestionId().equalsIgnoreCase("1")) {
                    Q1 = qtnsAns.getAnswer();
                    logger.info("Answer for Question 1::" + Q1);
                }
                if (qtnsAns.getQuestionId().equalsIgnoreCase("2")) {
                    Q2 = qtnsAns.getAnswer();
                    logger.info("Answer for Question 2::" + Q2);
                }
                if (qtnsAns.getQuestionId().equalsIgnoreCase("3")) {
                    Q3 = qtnsAns.getAnswer();
                    logger.info("Answer for Question 3::" + Q3);
                }
                if (qtnsAns.getQuestionId().equalsIgnoreCase("4")) {
                    Q4 = qtnsAns.getAnswer();
                    logger.info("Answer for Question 4::" + Q4);
                }
                if (qtnsAns.getQuestionId().equalsIgnoreCase("5")) {
                    Q5 = qtnsAns.getAnswer();
                    logger.info("Answer for Question 5::" + Q5);
                }
                if (qtnsAns.getQuestionId().equalsIgnoreCase("6")) {
                    Q6 = qtnsAns.getAnswer();
                    logger.info("Answer for Question 6::" + Q6);
                }
                if (qtnsAns.getQuestionId().equalsIgnoreCase("7")) {
                    Q7 = qtnsAns.getAnswer();
                    logger.info("Answer for Question 7::" + Q7);
                }
                if (qtnsAns.getQuestionId().equalsIgnoreCase("8")) {
                    Q8 = qtnsAns.getAnswer();
                    logger.info("Answer for Question 8::" + Q8);
                }
            }
        }
        ANMDataCollectionDao anmDao = new ANMDataCollectionDao();
        boolean status = anmDao.saveANMCustomerFeedBack(Long.parseLong(anmRequest.getBcoId()), Integer.parseInt(anmRequest.getStaffId()), anmRequest.getName(), anmRequest.getLocation(),
                Long.parseLong(anmRequest.getPhoneNumber()), anmRequest.getWhatsAppAvailable(), Long.parseLong(anmRequest.getWhatsAppNumber()), DateTimeUtil.getDateTime(), Q1, Q2, Q3, Q4, Q5, Q6, Q7, Q8);
        if (status) {
            savedResponse.setStatus("00");
            savedResponse.setReason("Customer FeedBack Captured Successfully");
            String finalResp = new Gson().toJson(savedResponse);
            out.print(finalResp);
            return mapping.findForward("");
        } else {
            savedResponse.setStatus("S5");
            savedResponse.setReason("Error Occurred  While Saving the Customer FeedBack.Please Try again!");
            String finalResp = new Gson().toJson(savedResponse);
            out.print(finalResp);
            return mapping.findForward("");
        }

    }

    public ActionForward submitANMCustomerFeedback(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger = log.getLogger(ANMCollectionAction.class);
        logger.info("##############--submitANMCustomerFeedback --##############");
        ANMCustomerFeedBackAPIRequest anmRequest = new ANMCustomerFeedBackAPIRequest();
        InputStream is = null;
        PrintWriter out = null;
        is = request.getInputStream();
        BufferedReader br = null;
        StringBuilder sb = new StringBuilder();
        String line;
        String Q1 = "", Q2 = "", Q3 = "", Q4 = "", Q5 = "", Q6 = "", Q7 = "", Q8 = "", Q9 = "", Q10 = "", Q11 = "", Q12 = "", Q13 = "", Q14 = "", Q15 = "";
        Response savedResponse = new Response();
        try {
            out = response.getWriter();
            br = new BufferedReader(new InputStreamReader(is));
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }
            System.out.println("Line : " + line);
        } catch (IOException e) {
            logger.error("Exception: "+e);
        }
        System.out.println("sb : " + sb);

        String requestJson = sb.toString();
        System.out.println("response : " + requestJson);
        if (requestJson != null) {
            byte[] data = null;
            Gson gson = new Gson();
            anmRequest = gson.fromJson(requestJson, ANMCustomerFeedBackAPIRequest.class);
            for (QtnAnswers qtnsAns : anmRequest.getQtnAnswersList()) {
                if (qtnsAns.getQuestionId().equalsIgnoreCase("1")) {
                    Q1 = qtnsAns.getAnswer();
                    logger.info("Question 1::" + qtnsAns.getQuestion());
                    logger.info("Answer for Question 1::" + Q1);
                }
                if (qtnsAns.getQuestionId().equalsIgnoreCase("2")) {
                    Q2 = qtnsAns.getAnswer();
                    logger.info("Question 2::" + qtnsAns.getQuestion());
                    logger.info("Answer for Question 2::" + Q2);
                    if (Q2.length() != 10) {
                        savedResponse.setStatus("S5");
                        savedResponse.setReason("Invalid mobileNo for Q2.MobileNo length should be 10");
                        String finalResp = new Gson().toJson(savedResponse);
                        out.print(finalResp);
                        return mapping.findForward("");
                    }
                }
                if (qtnsAns.getQuestionId().equalsIgnoreCase("3")) {
                    Q3 = qtnsAns.getAnswer();
                    logger.info("Question 3::" + qtnsAns.getQuestion());
                    logger.info("Answer for Question 3::" + Q3);
                }
                if (qtnsAns.getQuestionId().equalsIgnoreCase("4")) {
                    Q4 = qtnsAns.getAnswer();
                    logger.info("Question 4::" + qtnsAns.getQuestion());
                    logger.info("Answer for Question 4::" + Q4);
                    if (Q4.length() != 6) {
                        savedResponse.setStatus("S5");
                        savedResponse.setReason("Invalid Pincode for Q4.Pincode Length should be 6");
                        String finalResp = new Gson().toJson(savedResponse);
                        out.print(finalResp);
                        return mapping.findForward("");
                    }
                }
                if (qtnsAns.getQuestionId().equalsIgnoreCase("5")) {
                    Q5 = qtnsAns.getAnswer();
                    logger.info("Question 5::" + qtnsAns.getQuestion());
                    logger.info("Answer for Question 5::" + Q5);
                }
                if (qtnsAns.getQuestionId().equalsIgnoreCase("6")) {
                    Q6 = qtnsAns.getAnswer();
                    logger.info("Question 6::" + qtnsAns.getQuestion());
                    logger.info("Answer for Question 6::" + Q6);
                }
                if (qtnsAns.getQuestionId().equalsIgnoreCase("7")) {
                    Q7 = qtnsAns.getAnswer();
                    logger.info("Question 7::" + qtnsAns.getQuestion());
                    logger.info("Answer for Question 7::" + Q7);
                }
                if (qtnsAns.getQuestionId().equalsIgnoreCase("8")) {
                    Q8 = qtnsAns.getAnswer();
                    logger.info("Question 8::" + qtnsAns.getQuestion());
                    logger.info("Answer for Question 8::" + Q8);
                }
                if (qtnsAns.getQuestionId().equalsIgnoreCase("9")) {
                    Q9 = qtnsAns.getAnswer();
                    logger.info("Question 9::" + qtnsAns.getQuestion());
                    logger.info("Answer for Question 9::" + Q9);
                }
                if (qtnsAns.getQuestionId().equalsIgnoreCase("10")) {
                    Q10 = qtnsAns.getAnswer();
                    logger.info("Question 10::" + qtnsAns.getQuestion());
                    logger.info("Answer for Question 10::" + Q10);
                }
                if (qtnsAns.getQuestionId().equalsIgnoreCase("11")) {
                    Q11 = qtnsAns.getAnswer();
                    logger.info("Question 11::" + qtnsAns.getQuestion());
                    logger.info("Answer for Question 11::" + Q11);
                }
                if (qtnsAns.getQuestionId().equalsIgnoreCase("12")) {
                    Q12 = qtnsAns.getAnswer();
                    logger.info("Question 12::" + qtnsAns.getQuestion());
                    logger.info("Answer for Question 12::" + Q12);
                }
                if (qtnsAns.getQuestionId().equalsIgnoreCase("13")) {
                    Q13 = qtnsAns.getAnswer();
                    logger.info("Question 13::" + qtnsAns.getQuestion());
                    logger.info("Answer for Question 13::" + Q13);
                }
                if (qtnsAns.getQuestionId().equalsIgnoreCase("14")) {
                    Q14 = qtnsAns.getAnswer();
                    logger.info("Question 14::" + qtnsAns.getQuestion());
                    logger.info("Answer for Question 14::" + Q14);
                }
                if (qtnsAns.getQuestionId().equalsIgnoreCase("15")) {
                    Q15 = qtnsAns.getAnswer();
                    logger.info("Question 1::" + qtnsAns.getQuestion());
                    logger.info("Answer for Question 15::" + Q15);
                }
            }
        }
        ANMDataCollectionDao anmDao = new ANMDataCollectionDao();
        boolean status = anmDao.saveANMQuestionsCustomerFeedBack(anmRequest.getStaffId(), Q1, Q2, Q3, Q4, Q5, Q6, Q7, Q8, Q9, Q10, Q11, Q12, Q13, Q14, Q15, DateTimeUtil.getDateTime());
        if (status) {
            savedResponse.setStatus("00");
            savedResponse.setReason("Customer FeedBack Captured Successfully");
            String finalResp = new Gson().toJson(savedResponse);
            out.print(finalResp);
            return mapping.findForward("");
        } else {
            savedResponse.setStatus("S5");
            savedResponse.setReason("Error Occurred  While Saving the Customer FeedBack.Please Try again!");
            String finalResp = new Gson().toJson(savedResponse);
            out.print(finalResp);
            return mapping.findForward("");
        }

    }

    private String formResponse(String status, String reason) {
        String resp = "";
        resp += "<TP_GATEWAY>";
        resp += "<STATUS>" + status + "</STATUS>";
        resp += "<REASON>" + reason + "</REASON>";
        resp += "</TP_GATEWAY>";
        return resp;
    }

    private String formDataFields(ANMMappedFields fields[], ANMStates states[], ANMDistricts districts[]) {

        String result = "";
        result = "<TP_GATEWAY>";
        for (int i = 0; i < fields.length; i++) {
            ANMMappedFields field = fields[i];
            if (i == 0) {
                result += "<CATEGORYID>" + field.getCategoryId() + "</CATEGORYID>";
            }
            result += "<DATAFIELD>";
            result += "<FIELDID>" + field.getFieldId() + "</FIELDID>";
            result += "<FIELDNAME>" + field.getFieldName() + "</FIELDNAME>";
            result += "<FIELDTYPE>" + field.getFieldType() + "</FIELDTYPE>";
            if ("State".equalsIgnoreCase(field.getFieldName())) {
                String statesStr = "";
                for (int j = 0; j < states.length; j++) {
                    ANMStates state = states[j];
                    statesStr += String.valueOf(state.getId()) + ":" + state.getName() + "|";
                }
                statesStr = statesStr.substring(0, statesStr.length() - 1);
                result += "<DEFAULTVALUE>" + statesStr + "</DEFAULTVALUE>";
            }
            if ("District".equalsIgnoreCase(field.getFieldName())) {
                String districtStr = "";
                for (int j = 0; j < districts.length; j++) {
                    ANMDistricts district = districts[j];
                    districtStr += String.valueOf(district.getStateId()) + ":" + district.getName() + "|";
                }
                districtStr = districtStr.substring(0, districtStr.length() - 1);
                result += "<DEFAULTVALUE>" + districtStr + "</DEFAULTVALUE>";
            }
            if (field.getDefaultValue() != null) {
                result += "<DEFAULTVALUE>" + field.getDefaultValue() + "</DEFAULTVALUE>";
                result += "<DEFAULTVALUEPOPUP>" + field.getDefaultValuePopup() + "</DEFAULTVALUEPOPUP>";
                result += "<DEFAULTVALUEPOPUPTYPE>" + field.getDefaultValuePopupType() + "</DEFAULTVALUEPOPUPTYPE>";
            }
            result += "<FIELDDEPENDENCY>" + field.getFieldDependency() + "</FIELDDEPENDENCY>";
            if (field.getInputType() != null) {
                result += "<INPUTTYPE>" + field.getInputType() + "</INPUTTYPE>";
            }
            if (field.getIsMandatory() != null) {
                result += "<ISMANDATORY>" + field.getIsMandatory() + "</ISMANDATORY>";
            }
            result += "</DATAFIELD>";
        }

        result += "<STATUS>00</STATUS>";
        result += "<REASON>SUCCESS</REASON>";
        result += "</TP_GATEWAY>";

        return result;
    }
    //fetch agent details

    public ActionForward fetchAgentDetails(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger = log.getLogger(ANMCollectionAction.class);
        logger.info("##############--fetchAgentDetails--##############");
        InputStream is = null;
        PrintWriter out = null;
        is = request.getInputStream();
        BufferedReader br = null;
        StringBuilder sb = new StringBuilder();
        String line;
        String agentId = null;
        ANMDataCollectionDao anmDao = null;
        FetchAgentResponse fetchResponse = new FetchAgentResponse();
        FetchAgentDetails anmRequest = new FetchAgentDetails();
        try {
            out = response.getWriter();
            br = new BufferedReader(new InputStreamReader(is));
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }
            System.out.println("Line : " + line);
        } catch (IOException e) {
            logger.error("Exception: "+e);
        }
        String requestJson = sb.toString();
        System.out.println("response : " + requestJson);
        if (requestJson != null) {
            byte[] data = null;
            Gson gson = new Gson();
            anmRequest = gson.fromJson(requestJson, FetchAgentDetails.class);
            agentId = anmRequest.getAgentId();

        }

        anmDao = new ANMDataCollectionDao();
        ANMFetchAgentData aNMFetchAgentData = anmDao.fetchAgentDetails(Long.parseLong(agentId));

        System.out.println("aNMFetchAgentData::::::::::::::" + aNMFetchAgentData);
        if (aNMFetchAgentData != null) {
            fetchResponse.setStatus("00");
            fetchResponse.setReason("Success");
            fetchResponse.setAgentName(aNMFetchAgentData.getAgentName());
            fetchResponse.setPhoneNumber(aNMFetchAgentData.getPhoneNumber().trim());
            fetchResponse.setPincode(aNMFetchAgentData.getPincode());
            fetchResponse.setAgentId(aNMFetchAgentData.getAgentId());
            String finalResp = new Gson().toJson(fetchResponse);
            System.out.println("finalResp::::::::::" + finalResp);
            out.print(finalResp);
            return mapping.findForward("");
        } else {
            fetchResponse.setStatus("S5");
            fetchResponse.setReason("Error occurred  while Fetching agent details.Please try again!");
            String finalResp = new Gson().toJson(fetchResponse);
            out.print(finalResp);
            return mapping.findForward("");
        }

    }
}
