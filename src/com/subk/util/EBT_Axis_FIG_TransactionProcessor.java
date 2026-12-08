/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.dao.EBTDao;
import com.subk.form.FIG_TransactionForm;

/**
 *
 * @author Ramakrishna-IT
 */
public class EBT_Axis_FIG_TransactionProcessor extends Axis_FIG_TransactionProcessor {

    public EBT_Axis_FIG_TransactionProcessor(FIG_TransactionForm figForm) {
        super(figForm);

    }

    @Override
    public void initTransactionFlow() {
        logger.info("EBT_Axis_FIG_TransactionProcessor... initTransactionFlow");
//        this.rootObject = rootObject;
        if (!setVariables() || !setDBVariables() || !generateRRN() || !saveTransDetails() || !saveRequestDetails() || !createServerRequest() || !sendServerRequest() || !readSeverResponse()
                || !saveResponseDetails()) {
            setFinalResponse();
            return;
        }

        if (respCode == null) {
            status = "S5";
            reason = "Mapping server Error";
            transStatus = "Fail";
        } else if (!respCode.equalsIgnoreCase("00")) {
            status = respCode;
//            ResponseCodeMessage2 rcm = new ResponseCodeMessage2(serviceProvider);
//            reason = rcm.getMessge(respCode);
            EBTDao ebtDao = new EBTDao();
            reason = ebtDao.getResponseCodeMessge(respCode, serviceProvider);
            transStatus = "Fail";
        } else {
            status = respCode;
            reason = "Success";
            transStatus = "Success";
            updateBcofloat();
            updateCustomerTxnLimits();
        }
        updateTransStatus();
        setFinalResponse();

//        if(respCode!=null &&respCode.equalsIgnoreCase("00")){
//            respCode="UNI9999";
//        }


        if (respCode != null && respCode.equalsIgnoreCase("UNI9999")) {
            if (serviceType.equalsIgnoreCase(Constants.AXIS_FIG_CASHDEPOSIT) || serviceType.equalsIgnoreCase(Constants.EBT_Type) || serviceType.equalsIgnoreCase(Constants.AXIS_FIG_FUNDTRANSFER)) {
                if (!setReversalVariables() || !generateReversalRRN() || !saveReversalRequest()
                        || !createReversalRequest() || !sendReversalRequest() || !readReversalResponse() || !saveReversalResponse()) {
                    return;
                }
            }
        }
    }

    @Override
    public boolean updateBcofloat() {

        try {
            EBTDao ebtDao = new EBTDao();
            boolean rslt = ebtDao.updateEbtForBcoCustomer(transID, bcoId, custMobile, Integer.valueOf(transAmt));
            logger.info("EBT update status:" + rslt);
            if (!rslt) {
                status = "S30";
                reason = ebtDao.getReason();
                return false;
            }
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;
        }
        return true;
    }
}
