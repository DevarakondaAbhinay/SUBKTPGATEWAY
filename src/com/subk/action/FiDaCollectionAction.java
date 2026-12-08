/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.FieldDataCollectionDao;
import com.subk.form.FiDaCollectionForm;
import com.subk.form.FiDaDataField;
import com.subk.form.FiDaMappedFields;
import com.subk.util.ParseInputStream;
import com.subk.validator.FiDaValidator;
import com.subk.validator.FieldStaffValidator;
import com.subk.xml.FiDaCollectionReader;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.log.Log;
import com.uniphore.util.HttpRequestHandler;
import com.uniphore.util.ResourceBundleObject;
import java.io.InputStream;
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
 * @author Ramakrishna
 */
public class FiDaCollectionAction extends DispatchAction {

    /* forward name="success" path="" */
    private static final String RESPONSE = "response";
    Log log = new Log();
    Logger logger = null;

    public ActionForward getInput(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger = log.getLogger(FiDaCollectionAction.class);
        logger.info("##############--FiDa input --##############");
        String status = "";
        String reason = "";
        String fsID = "";
        String fsPin = "";
        PrintWriter out = null;
        String result = "";
        FieldDataCollectionDao fdc = null;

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

            fdc = new FieldDataCollectionDao();
            FiDaMappedFields fields[] = fdc.getMappedDataFields(fsID);
            if (fields == null) {
                status = "S5";
                reason = "Collecting Data fields not found";
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }
            result = formDataFields(fields);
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
        logger = log.getLogger(FiDaCollectionAction.class);
        logger.info("##############--FiDa Collection --##############");
        String status = "";
        String reason = "";
        String fsID = "";
        String fsPin = "";
        PrintWriter out = null;
        String result = "";
        FieldDataCollectionDao fdc = null;
        Integer categoryId = null;

        FieldStaffValidator fsValidator = null;
        FiDaCollectionForm fidaCollection = null;
        ArrayList<FiDaDataField> dataFields = null;

        String latitude = null;
        String longitude = null;
        String battery = null;


        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                fidaCollection = FiDaCollectionReader.readInput(is);
                fsID = fidaCollection.getFsId();
                logger.info("Field staff Id:" + fsID);
                fsPin = fidaCollection.getFsPin();
                categoryId = fidaCollection.getCategoryId();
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
                    FiDaDataField dataField = dataFields.get(i);
                    logger.info("Field Id:" + dataField.getFieldId());
                    logger.info("Field Value:" + dataField.getFieldValue());

                }
                logger.info("DataFields:" + fidaCollection.getDataFields());

               latitude=fidaCollection.getLatitude();
               longitude=fidaCollection.getLongitude();
               battery=fidaCollection.getBattery();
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

            fdc = new FieldDataCollectionDao();

            FiDaMappedFields mappedFields[] = fdc.getMappedDataFields(fsID);

            if (mappedFields == null) {
                status = "S5";
                reason = "Collecting Data fields are not mapped";
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");

            }


            FiDaValidator fiValidator = new FiDaValidator();


            for (int i = 0; i < dataFields.size(); i++) {
                FiDaDataField dataField = dataFields.get(i);
                logger.info("Field Id:" + dataField.getFieldId());
                if (!fiValidator.isValidDataField(dataField.getFieldId(), mappedFields)) {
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

            try {
                String xml = "<ROOT>";
                xml += "<EMP_ID>" + Base64Coder.encodeString(fsID) + "</EMP_ID>";
                xml += "<PASSWORD>" + Base64Coder.encodeString(fsPin) + "</PASSWORD>";
                xml += "<LATITUDE>" + Base64Coder.encodeString(latitude) + "</LATITUDE>";
                xml += "<LONGITUDE>" + Base64Coder.encodeString(longitude) + "</LONGITUDE>";
                xml += "<BATTERY>" + Base64Coder.encodeString(battery) + "</BATTERY>";
                xml += "</ROOT>";

                String url = "/CROTracker/tracker";

                String trackerIp = ResourceBundleObject.getInstance().getString("CROTracker_IP");
                url = "http://" + trackerIp + url;

                logger.info("Tracker request:");
                logger.info("URL:" + url);
                logger.info("xml:" + xml);
                HttpRequestHandler http = new HttpRequestHandler();
                HashMap map = http.HttpRequestHandle(url, xml);
                logger.info("CROTracker resp:" + map);
            } catch (Exception e) {
                e.printStackTrace();
                logger.error("Ex:" + e.getMessage());
            }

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

    private String formResponse(String status, String reason) {
        String resp = "";
        resp += "<TP_GATEWAY>";
        resp += "<STATUS>" + status + "</STATUS>";
        resp += "<REASON>" + reason + "</REASON>";
        resp += "</TP_GATEWAY>";
        return resp;
    }

    private String formDataFields(FiDaMappedFields fields[]) {

        String result = "";
        result = "<TP_GATEWAY>";
        for (int i = 0; i < fields.length; i++) {
            FiDaMappedFields field = fields[i];
            if (i == 0) {
                result += "<CATEGORYID>" + field.getCategoryId() + "</CATEGORYID>";
            }
            result += "<DATAFIELD>";
            result += "<FIELDID>" + field.getFieldId() + "</FIELDID>";
            result += "<FIELDNAME>" + field.getFieldName() + "</FIELDNAME>";
            result += "<FIELDTYPE>" + field.getFieldType() + "</FIELDTYPE>";
            if (field.getDefaultValue() != null) {
                result += "<DEFAULTVALUE>" + field.getDefaultValue() + "</DEFAULTVALUE>";
            }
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
}