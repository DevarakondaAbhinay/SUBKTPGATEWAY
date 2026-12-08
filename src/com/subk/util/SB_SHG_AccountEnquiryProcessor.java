/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.dao.TransactionDao;
import com.subk.form.SHG_TransactionForm;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.util.HttpRequestHandler;
import com.uniphore.util.ResourceBundleObject;
import java.util.HashMap;
import java.util.ResourceBundle;
import org.apache.log4j.Logger;

/**
 *
 * @author Suresh
 */
public class SB_SHG_AccountEnquiryProcessor  extends SHG_TransactionProcessor {
    String accInfo;
    public SB_SHG_AccountEnquiryProcessor(SHG_TransactionForm shgForm) {
        super(shgForm);
        logger.info("SB_SHG_AccountEnquiryProcessor.");
    }
    
    @Override
    public boolean setVariables() {
        if (!super.setVariables()) {
            return false;
        }
//        procCode = AEPSConstants.SB_PROCODE.get(serviceType);
        cusAcNo=shgForm.getAccount_No();
        bcoMobile = shgForm.getBcoMobile();
        mti = SHGConstants.SB_MTI;
        logger.info("MTI:" + mti);
        procCode ="AE0000";
        logger.info("procCode:" + procCode);
        if (procCode == null) {
            logger.info("Bank Constans are not defined");
            status = "S5";
            reason = "Bank Constans are not defined";
            return false;
        }

        return true;
    }

    @Override
    public boolean setDBVariables() {
        if (!super.setDBVariables()) {
            return false;
        }
      if("YES".equalsIgnoreCase(RdChecking))
          serverUrl = "http://" + serverUrl + SHGConstants.SB_SHG_DEMO_URL;
      else  
          serverUrl = "http://" + serverUrl + SHGConstants.SB_SHG_DEMO_URL;
      logger.info("URL:" + serverUrl);
        return true;

    }
    
    @Override
    public boolean createServerRequest() {
        try {
            serverRequest = "<SHGRequest>";
            
            if (mti != null) {
                serverRequest += "<" + SHGConstants.MTI + ">" + Base64Coder.encodeString(mti) + "</" + SHGConstants.MTI + ">";
            }
            if (procCode != null) {
                serverRequest += "<" + SHGConstants.PROCCODE + ">" + Base64Coder.encodeString(procCode) + "</" + SHGConstants.PROCCODE + ">";
            }
            if (cusAcNo != null) {
                serverRequest += "<" + SHGConstants.CUSTACCNO + ">" + Base64Coder.encodeString(cusAcNo) + "</" + SHGConstants.CUSTACCNO + ">";
            }
            if (transactionDatetime != null) {
                serverRequest += "<" + SHGConstants.TRANSDATETIME + ">" + Base64Coder.encodeString(transactionDatetime) + "</" + SHGConstants.TRANSDATETIME + ">";
            }
            if (stan != 0) {
                serverRequest += "<" + SHGConstants.STAN + ">" + Base64Coder.encodeString(String.valueOf(stan)) + "</" + SHGConstants.STAN + ">";
            }
            if (rrn != null) {
                serverRequest += "<" + SHGConstants.RRN + ">" + Base64Coder.encodeString(rrn) + "</" + SHGConstants.RRN + ">";
            }
            if (terminalId != null) {
                serverRequest += "<" + SHGConstants.TERMINALID + ">" + Base64Coder.encodeString(terminalId) + "</" + SHGConstants.TERMINALID + ">";
            }
            if (terminalLoc != null) {
                serverRequest += "<" + SHGConstants.TERMINALLOC + ">" + Base64Coder.encodeString(terminalLoc) + "</" + SHGConstants.TERMINALLOC + ">";
            }
            if (stateId != null) {
                serverRequest += "<" + SHGConstants.STATEID + ">" + Base64Coder.encodeString(stateId) + "</" + SHGConstants.STATEID + ">";
            }
            if (bcName != null) {
                serverRequest += "<" + SHGConstants.BCONAME + ">" + Base64Coder.encodeString(bcName) + "</" + SHGConstants.BCONAME + ">";
            }
            if (groupAccNo!= null) {
                serverRequest += "<" + SHGConstants.GROUPACCOUNTNO + ">" + Base64Coder.encodeString(groupAccNo) + "</" + SHGConstants.GROUPACCOUNTNO + ">";
            }
            if (srcIINNo != null) {
                serverRequest += "<" + SHGConstants.CUSTIIN + ">" + Base64Coder.encodeString(srcIINNo) + "</" + SHGConstants.CUSTIIN + ">";
            }
            if (bcoPinCode != null) {
                serverRequest += "<" + SHGConstants.BCOPINCODE + ">" + Base64Coder.encodeString(bcoPinCode) + "</" + SHGConstants.BCOPINCODE + ">";
            }
            if (posMode != null) {
                serverRequest += "<" + SHGConstants.POSMODE + ">" + Base64Coder.encodeString(posMode) + "</" + SHGConstants.POSMODE + ">";
            }

            serverRequest += "</SHGRequest>";


            return true;

        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;
        }
    }
    
    @Override
    public boolean readSeverResponse() {
        if (!super.readSeverResponse()) {
            return false;
        }
        accInfo = serverResponse.get(SHGConstants.ACCINFO) == null ? null : serverResponse.get(SHGConstants.ACCINFO).toString();
        logger.info("accInfo:" + accInfo);
        remarks = serverResponse.get(SHGConstants.EXTDATA) == null ? null : serverResponse.get(SHGConstants.EXTDATA).toString();
        logger.info("remarks:" + remarks);
        return true;
    }
    
    @Override
    public boolean saveTransDetails() {
        return true;
    }
    @Override
    public boolean updateBcofloat() {
        return true;
    }
    @Override
    public boolean updateCustomerTxnLimits() {
        return true;
    }
    @Override
    public boolean updateTransStatus() {
        return true;
    }
    
    @Override
    public boolean setFinalResponse() {
        if (!super.setFinalResponse()) {
            return false;
        }
        shgForm.setAccountInfo(accInfo);
//        shgForm.setStatus("00");
//        shgForm.setReason("Success");
//        shgForm.setAccountInfo("001200996001474101|LAKSHMAMMA S  W O SIVAIAH|LAKSHMAMMA S  W O SIVAIAH|LAKSHMAMMA S  W O SIVAIAH|25818598|457571906819|GANGAMMA      W O KONAPPA|GANGAMMA      W O KONAPPA|GANGAMMA      W O KONAPPA|25818599|");

        return true;
    }
}
