/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.core.RB_BC_LoginProcessor;
import com.subk.dao.BCOTerminalDetailsDao;
import com.subk.dao.RBL_BC_CSR_MappingDao;
import com.subk.dao.StanDao;
import com.subk.dao.TransactionDao;
import com.subk.form.AEPS_TransactionForm;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.util.ResourceBundleObject;
import java.text.SimpleDateFormat;
import java.util.ResourceBundle;

/**
 *
 * @author Ramakrishna-IT
 */
public class RB_AEPS_TransactionProcessor extends AEPS_TransactionProcessor implements IReversalProcessor {

    private String deviceId;
    private String csrId;
    private String csrPassword;
    private String freshnessFactor;
//    private String imei;

    public RB_AEPS_TransactionProcessor(AEPS_TransactionForm aepsForm) {
        super(aepsForm);
        logger.info("RBL_AEPS_TransactionProcessor.");
    }

    @Override
    public void initTransactionFlow() {
        super.initTransactionFlow();
        logger.info("RB_AEPS_TransactionProcessor... initTransactionFlow");
//        if (respCode != null && respCode.equalsIgnoreCase("00")) {
//            respCode = "UNI9999";
//        }
        if (respCode != null && (respCode.equalsIgnoreCase("1156"))) {
            logger.info("FreshessFactor mismatch");
            RB_BC_LoginProcessor loginProcessor = new RB_BC_LoginProcessor();
            loginProcessor.doLogin(bcoId);
        }


        if (serviceType.equalsIgnoreCase(Constants.AEPS_CASHDEPOSIT) || serviceType.equalsIgnoreCase(Constants.AEPS_CASHWITHDRAWAL)) {
            if (respCode != null && respCode.equalsIgnoreCase("UNI9999")) {
                if (!setReversalVariables() || !generateReversalRRN() || !saveReversalRequest()
                        || !createReversalRequest() || !sendReversalRequest() || !readReversalResponse() || !saveReversalResponse()) {
                    return;
                }
            }
        }



    }

    @Override
    public boolean setVariables() {
        if (!super.setVariables()) {
            return false;
        }
        if("YES".equalsIgnoreCase(FloatChecking)){
            if (serviceType.equalsIgnoreCase(Constants.AEPS_CASHDEPOSIT)) {
                floatFlag = Constants.DEC_FLOAT_FLAG;
            } else if (serviceType.equalsIgnoreCase(Constants.AEPS_CASHWITHDRAWAL)) {
                floatFlag = Constants.INC_FLOAT_FLAG;
            }else if (serviceType.equalsIgnoreCase(Constants.AEPS_RD_CASHDEPOSIT)) {
                floatFlag = Constants.DEC_FLOAT_FLAG;
            } else if (serviceType.equalsIgnoreCase(Constants.AEPS_RD_CASHWITHDRAWAL)) {
                floatFlag = Constants.INC_FLOAT_FLAG;
            }
        }else{
            floatFlag=null;//No Float Update for FloatSkipper BCO's
        }
       
        
        mti = AEPSConstants.RB_MTI;
        logger.info("MTI:" + mti);
        logger.info("procCode before:" + AEPSConstants.RB_PROCODE);
        procCode = AEPSConstants.RB_PROCODE.get(serviceType);
        logger.info("procCode:" + procCode);
        if (mti == null || procCode == null) {
            logger.info("Bank Constans are not defined");
            status = "S5";
            reason = "Bank Constans are not defined";
            return false;
        }
        return true;
    }

    @Override
    public boolean setDBVariables() {

        TransactionDao tDao = null;
        RBL_BC_CSR_MappingDao mappingDao = null;
        BCOTerminalDetailsDao terminalDao=null;
        try {
            tDao = new TransactionDao();

            bcoId = (tDao.getBcoId(bcoMobile));
            logger.info("BcoId:" + bcoId);
            serviceProvider = tDao.getBCOBank(bcoMobile);
            logger.info("Service provider:" + serviceProvider);
            if("SKO".equalsIgnoreCase(serviceProvider))
                bankId="002";
            else
                bankId = tDao.getBankId(serviceProvider);
            logger.info("Bank id:" + bankId);

            ResourceBundle rb = ResourceBundleObject.getInstance();
            serverUrl = rb.getString("SubK_DEMO_IP");
            if (serverUrl == null) {
                status = "S5";
                reason = "FIGUrl is not defined";
                return false;
            }
            if("YES".equalsIgnoreCase(RdChecking))
                serverUrl = serverUrl + AEPSConstants.RB_RD_AEPS_DEMO_URL;//(Changed "https://" + serverUrl to serverUrl)
            else
                serverUrl = serverUrl+ AEPSConstants.RB_AEPS_DEMO_URL;//(Changed "https://" + serverUrl to serverUrl)
            logger.info("URL:" + serverUrl);

            mappingDao = new RBL_BC_CSR_MappingDao();
            if (!mappingDao.getMappingData(bcoId)) {
                status = "S5";
                reason = "BC Vs CSR mapping data is not available in server";
                return false;
            }

            terminalId = mappingDao.getImei();
            deviceId = mappingDao.getDeviceId();
            csrId = mappingDao.getCsrId();
            csrPassword = mappingDao.getCsrPassword();
            freshnessFactor = mappingDao.getFreshnessFactor();
//            imei = mappingDao.getImei();

            terminalDao= new BCOTerminalDetailsDao();
            if (!terminalDao.loadTerminalDetails(bcoId)) {
                status = "S5";
                reason = "Bco terminal Details are not found";
                return false;
            }
            bcoPinCode = terminalDao.getPincode();
            logger.info("bcoPinCode:" + bcoPinCode);
            
            logger.info("terminalId:" + terminalId);
            logger.info("deviceId:" + deviceId);
            logger.info("csrId:" + csrId);
            logger.info("freshnessFactor:" + freshnessFactor);
//            logger.info("IMEI:"+ imei);

            RB_BC_LoginProcessor loginProcessor = new RB_BC_LoginProcessor();

            if (freshnessFactor == null) {
                boolean flag = loginProcessor.doLogin(bcoId);
                if (!flag) {
                    status = "S5";
                    reason = loginProcessor.getReason();
                    return false;
                } else {
                    freshnessFactor = loginProcessor.getFreshnessFactor();
                }
            }

            return true;

        } catch (Exception e) {
            logger.error("Ex:" + MyException.getExceptionLog(e));
            reason = "Unable to get DB varibles";
            return false;
        } finally {
            if (tDao != null) {
                tDao.closeDBConnections();
            }
            if (mappingDao != null) {
                mappingDao.closeDBConnections();
            }
            if (terminalDao != null) {
                terminalDao.closeDBConnections();
            }
        }
    }

    @Override
    public boolean createServerRequest() {
        try {
            serverRequest = "<AEPSRequest>";
            if (mti != null) {
                serverRequest += "<" + AEPSConstants.MTI + ">" + Base64Coder.encodeString(mti) + "</" + AEPSConstants.MTI + ">";
            }
            if (procCode != null) {
                serverRequest += "<" + AEPSConstants.PROCCODE + ">" + Base64Coder.encodeString(procCode) + "</" + AEPSConstants.PROCCODE + ">";
            }
            if (transAmt != null) {
                serverRequest += "<" + AEPSConstants.TRANSAMT + ">" + Base64Coder.encodeString(transAmt) + "</" + AEPSConstants.TRANSAMT + ">";
            }
            if (transactionDatetime != null) {
                serverRequest += "<" + AEPSConstants.TRANSDATETIME + ">" + Base64Coder.encodeString(transactionDatetime) + "</" + AEPSConstants.TRANSDATETIME + ">";
            }
            if (stan != 0) {
                serverRequest += "<" + AEPSConstants.STAN + ">" + Base64Coder.encodeString(String.valueOf(stan)) + "</" + AEPSConstants.STAN + ">";
            }

            if (rrn != null) {
                serverRequest += "<" + AEPSConstants.RRN + ">" + Base64Coder.encodeString(String.valueOf(rrn)) + "</" + AEPSConstants.RRN + ">";
            }
            if (terminalId != null) {
                serverRequest += "<" + AEPSConstants.TERMINALID + ">" + Base64Coder.encodeString(terminalId) + "</" + AEPSConstants.TERMINALID + ">";
            }

            if (encSKey != null) {
                serverRequest += "<" + AEPSConstants.SESSIONKEY + ">" + encSKey + "</" + AEPSConstants.SESSIONKEY + ">";
            }
            if (expDate != null) {
                serverRequest += "<" + AEPSConstants.EXPDATE + ">" + Base64Coder.encodeString(expDate) + "</" + AEPSConstants.EXPDATE + ">";
            }
            if (hmac != null) {
                serverRequest += "<" + AEPSConstants.HMAC + ">" + hmac + "</" + AEPSConstants.HMAC + ">";
            }

            if (fingerPrint != null) {
                serverRequest += "<" + AEPSConstants.BIODATA + ">" + fingerPrint + "</" + AEPSConstants.BIODATA + ">";
            }

            if (srcAadhaarNo != null) {
                serverRequest += "<" + AEPSConstants.CUSTAADHAAR + ">" + Base64Coder.encodeString(srcAadhaarNo) + "</" + AEPSConstants.CUSTAADHAAR + ">";
            }
            if (dstAadhaarNo != null) {
                serverRequest += "<" + AEPSConstants.BENAADHAAR + ">" + Base64Coder.encodeString(dstAadhaarNo) + "</" + AEPSConstants.BENAADHAAR + ">";
            }


            if (srcIINNo != null) {
                serverRequest += "<" + AEPSConstants.CUSTIIN + ">" + Base64Coder.encodeString(srcIINNo) + "</" + AEPSConstants.CUSTIIN + ">";
            }
            if (dstIINNo != null) {
                serverRequest += "<" + AEPSConstants.BENIIN + ">" + Base64Coder.encodeString(dstIINNo) + "</" + AEPSConstants.BENIIN + ">";
            }


            if (posMode != null) {
                serverRequest += "<" + AEPSConstants.POSMODE + ">" + Base64Coder.encodeString(posMode) + "</" + AEPSConstants.POSMODE + ">";
            }



            if (csrId != null) {
                serverRequest += "<" + AEPSConstants.CSRID + ">" + Base64Coder.encodeString(csrId) + "</" + AEPSConstants.CSRID + ">";
            }

            if (csrPassword != null) {
                serverRequest += "<" + AEPSConstants.CSRPASSWORD + ">" + Base64Coder.encodeString(csrPassword) + "</" + AEPSConstants.CSRPASSWORD + ">";
            }

            if (freshnessFactor != null) {
                serverRequest += "<" + AEPSConstants.FRESHNESSFACTOR + ">" + Base64Coder.encodeString(freshnessFactor) + "</" + AEPSConstants.FRESHNESSFACTOR + ">";
            }

            if (deviceId != null) {
                serverRequest += "<" + AEPSConstants.DEVICEID + ">" + Base64Coder.encodeString(deviceId) + "</" + AEPSConstants.DEVICEID + ">";
            }
            
            if (bcoPinCode != null) {
                serverRequest += "<" + AEPSConstants.BCOPINCODE + ">" + Base64Coder.encodeString(bcoPinCode) + "</" + AEPSConstants.BCOPINCODE + ">";
            }
            
            if("YES".equalsIgnoreCase(RdChecking)){
                serverRequest += "<" + AEPSConstants.RD_DPID + ">" + Base64Coder.encodeString(aepsForm.getDpId()) + "</" + AEPSConstants.RD_DPID + ">";
                serverRequest += "<" + AEPSConstants.RD_RDSID + ">" + Base64Coder.encodeString(aepsForm.getRdServiceId()) + "</" + AEPSConstants.RD_RDSID + ">";
                serverRequest += "<" + AEPSConstants.RD_RDSVER + ">" + Base64Coder.encodeString(aepsForm.getRdServiceVersion()) + "</" + AEPSConstants.RD_RDSVER + ">";
                serverRequest += "<" + AEPSConstants.RD_DC + ">" + Base64Coder.encodeString(aepsForm.getDc()) + "</" + AEPSConstants.RD_DC + ">";
                serverRequest += "<" + AEPSConstants.RD_MI + ">" + Base64Coder.encodeString(aepsForm.getMi()) + "</" + AEPSConstants.RD_MI + ">";
                serverRequest += "<" + AEPSConstants.RD_MC + ">" + aepsForm.getMc() + "</" + AEPSConstants.RD_MC + ">";
            }
            
            serverRequest += "</AEPSRequest>";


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

        remarks = serverResponse.get(AEPSConstants.EXTDATA) == null ? null : serverResponse.get(AEPSConstants.EXTDATA).toString();
        logger.info("remarks:" + remarks);
        
        freshnessFactor = serverResponse.get(AEPSConstants.FRESHNESSFACTOR) == null ? null : serverResponse.get(AEPSConstants.FRESHNESSFACTOR).toString();
        logger.info("FreshnessFactor:" + freshnessFactor);
        
        
        return true;

    }

    @Override
    public boolean saveResponseDetails() {
        TransactionDao transDao = new TransactionDao();
        RBL_BC_CSR_MappingDao mappindDao=new RBL_BC_CSR_MappingDao();
        
        try {
             boolean flag = mappindDao.updateFreshnessFactor(bcoId, freshnessFactor);
            logger.info("Freshness factor update status:"+flag);
            
            return transDao.insertIsoResponseDetails(transID, null, null, String.valueOf(stan), respProcCode,
                    field60, respCode, respTransAmt, balance, respMti, respAiic, field90, field54, serviceProvider, emailStatus, miniStmt, 0, 0, bcoId, respDatetime, 0);
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;

        } finally {
            transDao.closeDBConnections();
            mappindDao.closeDBConnections();
        }
    }

    @Override
    public boolean generateReversalRRN() {
        StanDao sDao = new StanDao();
        try {
            stanR = stan;
            stan = sDao.getStan(bankId);
            logger.info("Stan Reversal:" + stan);

            rrnR = new RRN_Formation().formRRN2(String.valueOf(stan));
            logger.info("RRN Reversal:" + rrnR);


            return true;
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;
        } finally {
            sDao.closeDBConnections();
        }

    }

    @Override
    public boolean createReversalRequest() {


        try {
            serverRequest = "<AEPSRequest>";
            if (mti != null) {
                serverRequest += "<" + AEPSConstants.MTI + ">" + Base64Coder.encodeString(mti) + "</" + AEPSConstants.MTI + ">";
            }
            if (procCode != null) {
                serverRequest += "<" + AEPSConstants.PROCCODE + ">" + Base64Coder.encodeString(procCode) + "</" + AEPSConstants.PROCCODE + ">";
            }
            if (transAmt != null) {
                serverRequest += "<" + AEPSConstants.TRANSAMT + ">" + Base64Coder.encodeString(transAmt) + "</" + AEPSConstants.TRANSAMT + ">";
            }


            if (terminalId != null) {
                serverRequest += "<" + AEPSConstants.TERMINALID + ">" + Base64Coder.encodeString(terminalId) + "</" + AEPSConstants.TERMINALID + ">";
            }

            if (srcAadhaarNo != null) {
                serverRequest += "<" + AEPSConstants.CUSTAADHAAR + ">" + Base64Coder.encodeString(srcAadhaarNo) + "</" + AEPSConstants.CUSTAADHAAR + ">";
            }
            if (dstAadhaarNo != null) {
                serverRequest += "<" + AEPSConstants.BENAADHAAR + ">" + Base64Coder.encodeString(dstAadhaarNo) + "</" + AEPSConstants.BENAADHAAR + ">";
            }


            if (srcIINNo != null) {
                serverRequest += "<" + AEPSConstants.CUSTIIN + ">" + Base64Coder.encodeString(srcIINNo) + "</" + AEPSConstants.CUSTIIN + ">";
            }
            if (dstIINNo != null) {
                serverRequest += "<" + AEPSConstants.BENIIN + ">" + Base64Coder.encodeString(dstIINNo) + "</" + AEPSConstants.BENIIN + ">";
            }

            if (csrId != null) {
                serverRequest += "<" + AEPSConstants.CSRID + ">" + Base64Coder.encodeString(csrId) + "</" + AEPSConstants.CSRID + ">";
            }

            if (csrPassword != null) {
                serverRequest += "<" + AEPSConstants.CSRPASSWORD + ">" + Base64Coder.encodeString(csrPassword) + "</" + AEPSConstants.CSRPASSWORD + ">";
            }

            if (freshnessFactor != null) {
                serverRequest += "<" + AEPSConstants.FRESHNESSFACTOR + ">" + Base64Coder.encodeString(freshnessFactor) + "</" + AEPSConstants.FRESHNESSFACTOR + ">";
            }

            if (deviceId != null) {
                serverRequest += "<" + AEPSConstants.DEVICEID + ">" + Base64Coder.encodeString(deviceId) + "</" + AEPSConstants.DEVICEID + ">";
            }

            if (mtiR != null) {
                serverRequest += "<" + AEPSConstants.MTI + ">" + Base64Coder.encodeString(mtiR) + "</" + AEPSConstants.MTI + ">";
            }

            if (stanR != 0) {
                serverRequest += "<" + AEPSConstants.STAN + ">" + Base64Coder.encodeString(String.valueOf(stanR)) + "</" + AEPSConstants.STAN + ">";
            }
            if (rrnR != null) {
                serverRequest += "<" + AEPSConstants.RRN + ">" + Base64Coder.encodeString(rrnR) + "</" + AEPSConstants.RRN + ">";
            }

            if (transactionDatetimeR != null) {
                serverRequest += "<" + AEPSConstants.TRANSDATETIME + ">" + Base64Coder.encodeString(transactionDatetimeR) + "</" + AEPSConstants.TRANSDATETIME + ">";
            }

            if (transactionDatetime != null) {
                serverRequest += "<" + AEPSConstants.TRANSDATETIME_O + ">" + Base64Coder.encodeString(transactionDatetime) + "</" + AEPSConstants.TRANSDATETIME_O + ">";
            }


            serverRequest += "</AEPSRequest>";

            return true;

        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;
        }
    }

    @Override
    public boolean setReversalVariables() {
        java.util.Date today = new java.util.Date();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmssSSS");
        SimpleDateFormat formatter1 = new SimpleDateFormat("yyyyMMddHHmmss");
        ucidR = formatter.format(new java.sql.Timestamp(today.getTime()));
        logger.info(ucidR);
        transactionDatetimeR = formatter1.format(new java.sql.Timestamp(today.getTime()));
        logger.info("Reversal TransDatetime:" + transactionDatetimeR);
        mtiR = AEPSConstants.SB_MTI_R;
        logger.info("Reversal MTI:" + mtiR);
        if (mtiR == null) {
            logger.info("Bank Reversal Constans are not defined");
            status = "S5";
            reason = "Bank Reversal Constans are not defined";
            return false;
        }


        mtiR = AEPSConstants.RB_MTI_R;
        logger.info("Reversal MTI:" + mtiR);
        if (mtiR == null) {
            logger.info("Bank Reversal Constans are not defined");
            status = "S5";
            reason = "Bank Reversal Constans are not defined";
            return false;
        }


        RB_BC_LoginProcessor loginProcessor = new RB_BC_LoginProcessor();

        boolean flag = loginProcessor.doLogin(bcoId);
        if (!flag) {
            status = "S5";
            reason = loginProcessor.getReason();
            return false;
        } else {
            freshnessFactor = loginProcessor.getFreshnessFactor();
        }

        return true;



    }

    @Override
    public boolean saveReversalRequest() {
        TransactionDao transDao = new TransactionDao();
        try {
            return transDao.insertIsoRequestDetails(transID, srcAadhaarNo, dstAadhaarNo, stanR + "", procCode, field60, transAmt, serviceType, rrnR,
                    mtiR, field90, nwMsgId, aiic, srcIINNo, dstIINNo, cancelId, cancelMob, ccyCode, pan, branchId,
                    serviceProvider, cancelCustId, ucidR);
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;
        } finally {
            transDao.closeDBConnections();
        }
    }

    @Override
    public boolean sendReversalRequest() {
        return sendServerRequest();
    }

    @Override
    public boolean readReversalResponse() {
        try {
            respProcCodeR = serverResponse.get(AEPSConstants.PROCCODE) == null ? null : serverResponse.get(AEPSConstants.PROCCODE).toString();
            logger.info("respProcCode:" + respProcCodeR);
            respTransAmtR = serverResponse.get(AEPSConstants.TRANSAMT) == null ? null : serverResponse.get(AEPSConstants.TRANSAMT).toString();
            logger.info("respTransAmtR:" + respTransAmtR);
            respStanR = serverResponse.get(AEPSConstants.STAN) == null ? null : serverResponse.get(AEPSConstants.STAN).toString();
            logger.info("respStanR:" + respStanR);
            respDatetimeR = serverResponse.get(AEPSConstants.TRANSDATETIME) == null ? null : serverResponse.get(AEPSConstants.TRANSDATETIME).toString();
            logger.info("respDatetimeR:" + respDatetimeR);
            respCodeR = serverResponse.get(AEPSConstants.RESPCODE) == null ? null : serverResponse.get(AEPSConstants.RESPCODE).toString();
            logger.info("respCodeR:" + respCodeR);
            respMtiR = serverResponse.get(AEPSConstants.MTI) == null ? null : serverResponse.get(AEPSConstants.MTI).toString();
            logger.info("respMtiR:" + respMtiR);

            balanceR = serverResponse.get(AEPSConstants.BALANCE) == null ? null : serverResponse.get(AEPSConstants.BALANCE).toString();
            logger.info("respMtiR:" + balanceR);

            return true;
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            return false;
        }


    }

    @Override
    public boolean saveReversalResponse() {
        TransactionDao transDao = new TransactionDao();
        try {
            if (respCode != null && respCode.equalsIgnoreCase("00")) {
                if (stan != Long.valueOf(respStan)) {
                    respCode = "S21";
                    transStatus = "Fail";
                } else {
                    transStatus = "Success";
                }
            }
            logger.info("Req Stan:" + stanR);
            logger.info("Response Stan:" + respStanR);

            return transDao.insertIsoResponseDetails(transID, custMobile, DstMobile, String.valueOf(stanR), respProcCodeR,
                    field60, respCodeR, respTransAmtR, balanceR, respMtiR, respAiic, field90, field54, serviceProvider, emailStatus, miniStmt, 0, 0, bcoId, respDatetimeR, 0);
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;

        } finally {
            transDao.closeDBConnections();
        }
    }
}
