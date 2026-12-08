/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.form.LoanOriginationForm;
import com.subk.xml.UBILoanOriginationXMLGenerate;
import com.uniphore.util.HttpRequestHandler;
import com.uniphore.util.ResourceBundleObject;
import java.util.HashMap;
import java.util.ResourceBundle;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna
 */
public class UBIOriginationDataPushProcessor {

    private Logger logger = Logger.getLogger(UBIOriginationDataPushProcessor.class);
    private String reason;
    private String status;

    public boolean pushApplicationDetails(LoanOriginationForm applicationDetails) {

        String serverRequest = null;
        try {
            logger.info("Pushing Details to Bank Manager");
            logger.info("MobileNo 2:" + applicationDetails.getCus_MobileNo());
            logger.info("Gender 2:" + applicationDetails.getGender());
            logger.info("Customer Address:" + applicationDetails.getCus_Address());

            applicationDetails.setuHVerificationStatus(UBILoanConstants.APPROVED);
            applicationDetails.setuHUpdatedDatetime(DateTimeUtil.getDateTime());
            applicationDetails.setBankVerificationStatus(UBILoanConstants.PENDING);
            //applicationDetails.setBankUpdatedDatetime(DateTimeUtil.getDateTime());
            UBILoanOriginationXMLGenerate xml = new UBILoanOriginationXMLGenerate("LoanOrigination");
            serverRequest = xml.request(applicationDetails);
            serverRequest = serverRequest.replace("&", " &amp;");

            ResourceBundle rb = ResourceBundleObject.getInstance();
            String serverUrl = rb.getString("SubK_DEMO_IP");
            if (serverUrl == null) {
                status="S5";
                reason = "FIGUrl is not defined";
                return false;
            }
            //code to set Complete server url

            serverUrl = "http://" + serverUrl + UBILoanConstants.UBI_PUSH_APP_DETAILS_DEMO_URL;
            logger.info("URL:" + serverUrl);
            logger.info(("Server request:" + serverRequest));

            HttpRequestHandler httpRequest = new HttpRequestHandler();
            HashMap respeMap = httpRequest.HttpRequestHandle(serverUrl, serverRequest);


            status = (String) respeMap.get("STATUS");
            logger.info("Status:" + status);
            reason = (String) respeMap.get("REASON");
            logger.info("Reason:" + reason);
            if (status != null && status.equalsIgnoreCase("00")) {
                return true;
            } else {
                return false;
            }

        } catch (Exception e) {
            logger.error("Ex:" + MyException.getExceptionLog(e));
            status="S5";
            return false;
        }

    }

    public String getStatus() {
        return status;
    }

    public String getReason() {
        return reason;
    }
}
