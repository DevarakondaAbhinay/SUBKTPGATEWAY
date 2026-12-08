/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.form.FI_TransactionForm;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.util.ResourceBundleObject;
import java.util.ResourceBundle;

/**
 *
 * @author Ramakrishna-IT
 */
public class FI_TransactionProcessor extends TransactionProcessor {

    String terminalId;
    String terminalLoc;
    FI_TransactionForm fiForm;
    String encSKey;
    String expDate;
    String cusAcNo;
    String dstAcNo;
    String agentID;
    String stateId;
    String bcName;
    String authCode;
    String bcoPinCode;

    public FI_TransactionProcessor(FI_TransactionForm fiForm) {
        super(fiForm);

    }

    @Override
    public boolean setVariables() {
        if (!super.setVariables()) {
            return false;
        }


        fiForm = (FI_TransactionForm) transForm;
        return true;

    }

    @Override
    public boolean setDBVariables() {
        if (!super.setDBVariables()) {
            return false;
        }

        try {
            ResourceBundle rb = ResourceBundleObject.getInstance();
            serverUrl = rb.getString("SubK_DEMO_IP");
            if (serverUrl == null) {
                status = "S5";
                reason = "SubK_Demo IP is not configured";
                return false;
            }
        } catch (Exception e) {
            reason = "unable to get SubK_Demo IP ";
            return false;
        }
        return true;
    }

    @Override
    public boolean createServerRequest() {

        try {
            serverRequest = "<FIRequest>";

            if (mti != null) {
                serverRequest += "<" + FIGConstants.MTI + ">" + Base64Coder.encodeString(mti) + "</" + FIGConstants.MTI + ">";
            }

            if (transAmt != null) {
                serverRequest += "<" + FIGConstants.TRANSAMT + ">" + Base64Coder.encodeString(transAmt) + "</" + FIGConstants.TRANSAMT + ">";
            }
            if (transactionDatetime != null) {
                serverRequest += "<" + FIGConstants.TRANSDATETIME + ">" + Base64Coder.encodeString(transactionDatetime) + "</" + FIGConstants.TRANSDATETIME + ">";
            }

            if (custMobile != null) {
                serverRequest += "<" + FIGConstants.CUSTMOBILE + ">" + Base64Coder.encodeString(custMobile) + "</" + FIGConstants.CUSTMOBILE + ">";
            }

            if (serviceType != null) {
                serverRequest += "<TransType>" + Base64Coder.encodeString(serviceType) + "</TransType>";
            }



            if (transID != 0) {
                serverRequest += "<TransID>" + Base64Coder.encodeString(transID + "") + "</TransID>";
            }



            serverRequest += "</FIRequest>";


            return true;
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;
        }
    }
}
