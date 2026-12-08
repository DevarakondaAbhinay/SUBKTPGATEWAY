/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.dao.RUPAYDao;
import com.subk.form.RUPAY_TransactionForm;
import com.subk.util.DateTimeUtil;

/**
 *
 * @author Ramakrishna
 */
public abstract class RUPAY_Validator extends  TransactionValidator{

    protected boolean isValid;
    protected String FloatChecking;
    public boolean isValid() {
        return isValid;
    }
    
    public String getFloatChecking() {
        return FloatChecking;
    }
    
    public RUPAY_Validator(RUPAY_TransactionForm transForm) {
        initValidate(transForm);
    }

    private void initValidate(RUPAY_TransactionForm transForm) {
        if (!isValidPEDSerialNo(Integer.valueOf(transForm.getBcoID()),transForm.getDeviceSerialNo()) || !isValidPinBlock(transForm.getPinBlock()) || !isValidTrack2(transForm.getTrack2()) || !isKeyExchangeDone(Integer.valueOf(transForm.getBcoID())) || !isServiceUp(transForm.getServiceType(), transForm.getServicePro())) {
            isValid = false;
            return;
        } else {
            isValid = true;
        }

        extraValdiate(transForm);
    }

    public abstract void extraValdiate(RUPAY_TransactionForm transForm);

    public boolean isValidTrack2(String track2) {
        if (track2 == null || track2.length() < 16) {
            reason = "Invalid Track2 data";
            return false;
        } else {
            return true;
        }
    }

    public boolean isValidPinBlock(String pinBlock) {
        if (pinBlock == null) {
            reason = "Invalid Pin block";
            return false;
        } else {
            return true;
        }
    }

    public boolean isValidPEDSerialNo(int bcoId, String serialNo) {
        if (serialNo == null) {
            reason = "Invalid PED serial number";
            return false;
        }
        RUPAYDao rDao = new RUPAYDao();
        String pedSerialNo = rDao.getPEDSerialNo(bcoId);
        if (pedSerialNo == null) {
            reason = "PED serial number is not configured in server.";
            return false;
        } else if (!pedSerialNo.equalsIgnoreCase(serialNo)) {
            reason = "PED serial number mismatch";
            return false;
        } else {
            return true;
        }

    }

    public boolean isKeyExchangeDone(int bcoId) {

        RUPAYDao dao = new RUPAYDao();
        try {
            String exchangeDatetime = dao.getKeyExchangeDatetime(bcoId);

            if (exchangeDatetime == null) {
                reason = "Key exchange not done";
                return false;
            }
            String date = exchangeDatetime.substring(0, 8);

            String today = DateTimeUtil.getDateTime();
            today = today.substring(0, 8);

            if (!today.equalsIgnoreCase(date)) {
                reason = "Key exchange not completed today";
                return false;
            }
            return true;
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            reason = "Unable to verify key exhange date time";
            return false;
        }
    }

    public boolean isValidTransAmt(String transAmt) {
        if (transAmt == null || Integer.valueOf(transAmt) == 0) {
            reason = "Invalid transaction amount";
            return false;
        } else {
            return true;
        }
    }
    
    public boolean isBcoHaveValidFloat(int bcoID, float transAmount, String floatFlag,String bcoMobile,String serviceType){
 
        TransactionValidator tvalidator = new TransactionValidator();
        int floatChecking=isBcoTransTypeValidForFloatChecking(bcoMobile,serviceType);
        if(floatChecking==1){
            if (!tvalidator.isBcoHaveValidFloat(bcoID, transAmount, floatFlag)) {
                reason = tvalidator.getReason();
                return false;
            }
           FloatChecking="YES";
        }else if(floatChecking==2){
           reason = tvalidator.getReason();
           return false;
        }
         return true;
     }
}
