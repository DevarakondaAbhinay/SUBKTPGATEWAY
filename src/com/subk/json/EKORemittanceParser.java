/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.json;

import com.subk.form.EKORemittanceBankForm;
import com.subk.form.EKORemittanceForm;
import com.subk.form.EKORemittanceRecipientForm;
import com.subk.util.EKORemittanceConstants;
import com.subk.util.MyException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import org.apache.log4j.Logger;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

/**
 *
 * @author Ramakrishna
 */
public class EKORemittanceParser {

    private final String jsonString;
    private Logger logger = Logger.getLogger(EKORemittanceParser.class);

    public EKORemittanceParser(String jsonString) {
        this.jsonString = jsonString;
    }

    public EKORemittanceForm getParsedData() {
        logger.info("Req1:" + jsonString);

//       String  str=jsonString.replaceAll("\\[", "");
        String str = jsonString;
//        logger.info("Req2:" + jsonString);
//         str=str.replaceAll("\\]", "");
//        logger.info("Req3:" + str);



//        HashMap eKycMap = new HashMap();
        EKORemittanceForm ekoForm = new EKORemittanceForm();
        try {

            JSONParser jsonParser = new JSONParser();
            JSONObject jsonObject = (JSONObject) jsonParser.parse(str);

            ekoForm.setReason((String) jsonObject.get(EKORemittanceConstants.MESSAGE));
            ekoForm.setResponse_type_id((Long) jsonObject.get(EKORemittanceConstants.RESPONSE_TYPE_ID));
            
            Long respStatusId=(Long) jsonObject.get(EKORemittanceConstants.RESPONSE_STATUS_ID);
            ekoForm.setResponse_status_id(respStatusId.toString());
            if(respStatusId==0)
            ekoForm.setResponse_status_id("00");
            Long status = (Long) jsonObject.get(EKORemittanceConstants.STATUS);
            ekoForm.setStatus(status.toString());
            if (status == 0) {
                ekoForm.setStatus("00");
            }


            Object o = null;
            if ((o = jsonObject.get("data")) != null) {
                JSONObject dataObj = (JSONObject) o;

                ekoForm.setCustomerMobileNo((String) dataObj.get(EKORemittanceConstants.MOBILE));
                ekoForm.setName((String) dataObj.get(EKORemittanceConstants.NAME));
                ekoForm.setState((String) dataObj.get(EKORemittanceConstants.STATE));
                ekoForm.setCustomer_id_type((String) dataObj.get(EKORemittanceConstants.CUSTOMER_ID_TYPE));
                ekoForm.setCustomer_id((String) dataObj.get(EKORemittanceConstants.CUSTOMER_ID));
                ekoForm.setState_desc((String) dataObj.get(EKORemittanceConstants.STATE_DESC));
                ekoForm.setOtp((String) dataObj.get(EKORemittanceConstants.OTP));

                ekoForm.setAvailable_channels((Long) dataObj.get(EKORemittanceConstants.AVAILABLE_CHANNELS));
                ekoForm.setName((String) dataObj.get(EKORemittanceConstants.NAME));
                ekoForm.setService((Long) dataObj.get(EKORemittanceConstants.SERVICE));
                ekoForm.setIfscStatus((Long) dataObj.get(EKORemittanceConstants.IFSC_STATUS));
                ekoForm.setIsVerificationAvailable(dataObj.get(EKORemittanceConstants.ISVERFICATIONAVAILABLE));
                ekoForm.setBank_code((String) dataObj.get(EKORemittanceConstants.CODE));



                ekoForm.setTxDesc((String) dataObj.get(EKORemittanceConstants.TX_DESC));
                ekoForm.setTxStatus((String) dataObj.get(EKORemittanceConstants.TX_STATUS));
                try{
                Long recipientId=(Long) dataObj.get(EKORemittanceConstants.RECIPIENT_ID);
                if(recipientId!=null)
                ekoForm.setRecipientId(recipientId.toString());
                }catch(Exception e){
                    logger.error("Ex while seting recipeint id:"+e.getMessage());
                }
                ekoForm.setServiceTax((String) dataObj.get(EKORemittanceConstants.SERVICE_TAX));
                ekoForm.setCurrency((String) dataObj.get(EKORemittanceConstants.CURRENCY));
                ekoForm.setAmount((String) dataObj.get(EKORemittanceConstants.AMOUNT));
                ekoForm.setFee((String) dataObj.get(EKORemittanceConstants.FEE));
                ekoForm.setBankRefNum((String) dataObj.get(EKORemittanceConstants.BANK_REF_NUM));
                ekoForm.setTimeStamp((String) dataObj.get(EKORemittanceConstants.TIMESTAMP));

                ekoForm.setTxStatusDesc((String) dataObj.get(EKORemittanceConstants.TXSTATUS_DESC));
                ekoForm.setBranch((String) dataObj.get(EKORemittanceConstants.BRANCH));
                ekoForm.setEkoTransId((String) dataObj.get(EKORemittanceConstants.TID));
                ekoForm.setChannel((String) dataObj.get(EKORemittanceConstants.CHANNEL));
                
                ekoForm.setRecipient_name((String) dataObj.get(EKORemittanceConstants.RECIPIENT_NAME));
                  ekoForm.setIfsc((String) dataObj.get(EKORemittanceConstants.IFSC));
                  
                  ekoForm.setIs_name_editable((String) dataObj.get(EKORemittanceConstants.IS_NAME_EDITABLE));
                  
                  ekoForm.setRefundTransId((String) dataObj.get(EKORemittanceConstants.REFUND_TID));

                if ((o = dataObj.get("recipient_list")) != null) {
                    JSONArray recipientsArray = (JSONArray) o;
                    JSONObject recipientObj = null;
                    ArrayList<EKORemittanceRecipientForm> recipientsList = new ArrayList<EKORemittanceRecipientForm>();
                    if (recipientsArray != null) {
                        for (int i = 0; i < recipientsArray.size(); i++) {
                            EKORemittanceRecipientForm recipientForm = new EKORemittanceRecipientForm();
                            recipientObj = (JSONObject) recipientsArray.get(i);
                            recipientForm.setRecipientIdType((String) recipientObj.get(EKORemittanceConstants.RECIPIENT_ID_TYPE));
                            recipientForm.setAllowedChannel((Long) recipientObj.get(EKORemittanceConstants.ALLOWED_CHANNEL));
                            recipientForm.setRecipientId((Long) recipientObj.get(EKORemittanceConstants.RECIPIENT_ID));
                            recipientForm.setIfscStatus((Long) recipientObj.get(EKORemittanceConstants.IFSC_STATUS));
                            recipientForm.setAccount((String) recipientObj.get(EKORemittanceConstants.ACCOUNT));
                            recipientForm.setRecipientMobile((String) recipientObj.get(EKORemittanceConstants.RECIPIENT_MOBILE));
                            recipientForm.setBank((String) recipientObj.get(EKORemittanceConstants.BANK));
                            recipientForm.setRecipientName((String) recipientObj.get(EKORemittanceConstants.RECIPIENT_NAME));
                            recipientForm.setChannel((Long) recipientObj.get(EKORemittanceConstants.CHANNEL));
                            recipientForm.setIfsc((String) recipientObj.get(EKORemittanceConstants.IFSC));
                            recipientsList.add(recipientForm);
                        }

                        ekoForm.setRecipients(recipientsList);
                    }
                }
                if ((o = dataObj.get("bank_list")) != null) {
                    JSONArray banksArray = (JSONArray) o;
                    JSONObject bankObj = null;
                    ArrayList<EKORemittanceBankForm> banksList = new ArrayList<EKORemittanceBankForm>();
                    if (banksArray != null) {
                        for (int i = 0; i < banksArray.size(); i++) {
                            EKORemittanceBankForm bankForm = new EKORemittanceBankForm();
                            bankObj = (JSONObject) banksArray.get(i);
                            bankForm.setAllowedChannel((Long) bankObj.get(EKORemittanceConstants.ALLOWED_CHANNEL));
                            bankForm.setName((String) bankObj.get(EKORemittanceConstants.NAME));
                            bankForm.setService((Long) bankObj.get(EKORemittanceConstants.SERVICE));
                            bankForm.setIfscStatus((Long) bankObj.get(EKORemittanceConstants.IFSC_STATUS));
                            bankForm.setIsVerificationAvailable((Long) bankObj.get(EKORemittanceConstants.ISVERFICATIONAVAILABLE2));
                            bankForm.setCode((String) bankObj.get(EKORemittanceConstants.CODE));
                            banksList.add(bankForm);
                        }
                        ekoForm.setBanks(banksList);
                    }
                }
            }
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            logger.error(MyException.getExceptionLog(e));
            return null;
        }
        logger.info("parsing fiished");
        return ekoForm;
    }

    public static void main(String ar[]) throws Exception {
        BufferedReader br = null;
        String sCurrentLine, s = "";
        br = new BufferedReader(new FileReader("D:\\IT\\EKO\\log\\dummyresponse.txt"));
        while ((sCurrentLine = br.readLine()) != null) {
            s += sCurrentLine;
        }
        System.out.println(s);
        EKORemittanceParser e = new EKORemittanceParser(s);
        EKORemittanceForm eform = e.getParsedData();
        System.out.println(eform.getReason());
        System.out.println(eform.getResponse_type_id());

    }
}
