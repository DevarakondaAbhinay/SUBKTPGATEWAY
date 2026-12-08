/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.dao.HibernateDAO;
import com.subk.dao.PDS_AEPS_Dao;
import com.subk.form.AEPS_TransactionForm;
import com.subk.util.MyException;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.forms.TransactionDetailsForm;
import java.util.List;

/**
 *
 * @author Ramakrishna-IT
 */
public class PDS_AEPS_ReversalValidator extends AEPS_ReversalValidator {

    AEPS_TransactionForm transForm;
    private String errorCode;

    public String getErrorCode() {
        return errorCode;
    }

    public PDS_AEPS_ReversalValidator(AEPS_TransactionForm transForm) {
        super(transForm);
    }

    @Override
    public boolean isValidBcoProfile(String bcoMobile, String bcoPin) {
        return true;
    }

    @Override
    public boolean isBcoHaveValidFloat(int bcoID, float transAmount, String floatFlag) {
        return true;
    }

    @Override
    public boolean isValidRequestDateTime(String reqDateTime) {
        return true;
    }

    @Override
    public void extraValdiate(AEPS_TransactionForm transForm) {
        if (!isValidNICRRNForReversal(transForm.getRrnReversal()) || !isValidTerminalId(transForm.getTerminalId())  || !isServiceUp(transForm.getServiceType(), transForm.getBcoBank())  ) {
            isValid = false;
            return;
        }

//        PDS_AEPS_Dao pdsDao = new PDS_AEPS_Dao();
//        String shopNo = pdsDao.getShopNo(Integer.valueOf(transForm.getBcoID()));
//        if (shopNo == null) {
//            reason = "ShopNo not mapped";
//            errorCode = "R1";
//            isValid = false;
//        } else {
//            transForm.setShopNo(shopNo);
//        }
//        pdsDao.closeDBConnections();


    }

    public boolean isValidTerminalId(String terminalId) {
        if (terminalId == null) {
            errorCode = "K6";
            reason = "Invalid Terminal Id";
            return false;
        }

        HibernateDAO hDao = new HibernateDAO();
        String bcoBank = null;
        try {
            List<BCOLoginForm> list = (List) hDao.loadObjectsList(BCOLoginForm.class, "terminalId", terminalId);
            if (list == null || list.isEmpty()) {
                errorCode = "K6";
                reason = "Invalid Terminal Id";
                return false;
            }
            BCOLoginForm bcoProfile = list.get(0);

            transForm.setBcoMobile(bcoProfile.getBcoMobile());
            transForm.setBcoID("" + bcoProfile.getBcoID());
            transForm.setBcoBank(bcoProfile.getBcoBank());
            transForm.setBankAssociated(bcoProfile.getBcoBank());
//                bcoBank = bcoProfile.getBcoBank();
//            transForm.setDeviceId(bcoProfile.getDeviceId());
            logger.info("Mapped Device Id:" + bcoProfile.getDeviceId());
            logger.info("Received Device Id:" + transForm.getDeviceId());
            if (transForm.getDeviceId() == null || bcoProfile.getDeviceId() == null || !transForm.getDeviceId().equalsIgnoreCase(bcoProfile.getDeviceId())) {
                errorCode = "R8";
                reason = "Invalid Device Id";
                return false;
            }

            String shopNo = bcoProfile.getPdsShopNo();
            if (shopNo == null) {
                errorCode = "R9";
                reason = "Invalid ShopNo. mapped";
                return false;
            }

            String status = bcoProfile.getBcoStatus();
            logger.info("Bco Status:" + status);
            if (status == null || !status.equalsIgnoreCase("Active")) {
                errorCode = "Y1";
                reason = "Sevice is not available for Agent";
                return false;
            }


            transForm.setShopNo(shopNo);
            return true;
        } catch (Exception e) {
            logger.error("Ex:" + MyException.getExceptionLog(e));

            errorCode = "K6";
            reason = "Invalid Terminal Id";
            return false;
        }

    }

    public boolean isValidNICRRNForReversal(String rrnNIC) {
        if (rrnNIC == null || rrnNIC.length() < 12) {
            reason = "Invalid NIC RRN";
            errorCode = "R3";
            return false;
        }


        PDS_AEPS_Dao pdsDAO = new PDS_AEPS_Dao();
        TransactionDetailsForm tForm = pdsDAO.getNICRRNTransDetails(rrnNIC);
        if (tForm == null) {
            errorCode = "R3";
            reason = "Original transaction not found";
            return false;
        }

        String status = tForm.getTransStatus();
        if (!status.equalsIgnoreCase("Success")) {
            reason = "Reversal can not be done for this transaction";
            return false;
        }

        return true;

    }
}
