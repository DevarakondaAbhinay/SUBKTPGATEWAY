/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

/**
 *
 * @author Ramakrishna-IT
 */
public class AadhaarSeedingDao extends TransactionDao {


    public boolean saveSeedingDetails(String bcoId, String custAadhaarNo, String custAccountNo, String custBankId, String custName, String dateTime,String ekycRrn) {

        try {
            String query = "insert into aadhaarseeding(AadhaarNo,AccountNo,BcoId,CustomerBankId,CustomerName,CreatedDateTime,eKYCrrn) values "
                    + "('" + custAadhaarNo + "','" + custAccountNo + "','" + bcoId + "','" + custBankId + "','" + custName + "','" + dateTime + "','"+ekycRrn+"')";
            logger.debug(query);
            int rst = executeUpdate(query);
            if (rst == 0) {
                return false;
            }

            return true;
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            return false;
        }
    }
    
    public boolean saveSeedingStatusEnquiryDetails(String custAadhaarNo, String terminalId, String communication_ID, String rrn) {
        logger.info("********" + custAadhaarNo + "','" + terminalId + "','" + communication_ID + "','" + rrn);
        try {
            String query = "insert into AadhaarSeeding_Status_Enquiry_Request (Aadhaar_Number,Terminal_ID ,Communication_ID ,RRN) values "
                    + "('" + custAadhaarNo + "','" + terminalId + "','" + communication_ID + "','" + rrn + "')";
            logger.debug(query);
            int rst = executeUpdate(query);
            if (rst == 0) {
                return false;
            }

            return true;
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            return false;
        }
    }
}
