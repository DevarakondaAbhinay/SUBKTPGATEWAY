/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

/**
 *
 * @author Ramakrishna-IT
 */
public class EKYCDao extends TransactionDao {

    public boolean insertEKYCResponse(Object aadhaarNo, Object respCode, Object respDesc, Object authCode, Object iaskRefId, Object keyForKycResponse, Object rrn, Object ret, Object name, Object dob, Object gender, Object phone, Object email, Object co, Object house, Object vtc, Object dist, Object state, Object pc, Object photo) {

        try {
            String query = "insert into eKYC(AadhaarNo,RespCode,RespDesc,AuthCode,iaskRefId,KeyForKycResponse,rrn,ret,name,dob,gender,phone,email,co,house,vtc,dist,state,pc,photo) values"
                    + "('" + aadhaarNo + "','" + respCode + "','" + respDesc + "','" + authCode + "','" + iaskRefId + "','" + keyForKycResponse + "','" + rrn + "','" + ret + "','" + name + "','" + dob + "','" + gender + "','" + phone + "','" + email + "','" + co + "','" + house + "','" + vtc + "','" + dist + "','" + state + "','" + pc + "','" + photo + "')";

//            logger.info(query);
            int rslt = executeUpdate(query);
            if (rslt == 0) {
                reason = "ekyc details not inserted";
                return false;
            } else {
                return true;
            }

        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            reason = "Unable to insert ekyc data";
            return false;
        }
    }

    public boolean AadhaarSeedingStatusEnquiryResponse(Object communicationId, Object RRN, Object respCode, Object ts, Object bankIIN, Object bankName, Object mappingStatus, Object respDesc, Object uidaiAuthCode, Object txn, Object lastUpdatedTime) {

        try {
            String query = "insert into AadhaarSeeding_Status_Enquiry_Response (communicationId ,RRN ,respCode ,ts,bankIIN ,bankName ,mappingStatus ,respDesc ,uidaiAuthCode ,txn,lastUpdatedTime ) values"
                    + "('" + communicationId + "','" + RRN + "','" + respCode + "','" + ts + "','" + bankIIN + "','" + bankName + "','" + mappingStatus + "','" + respDesc + "','" + uidaiAuthCode + "','" + txn + "','" + lastUpdatedTime + "')";

            logger.info(query);
            int rslt = executeUpdate(query);
            if (rslt == 0) {
                reason = "ekyc details not inserted";
                return false;
            } else {
                return true;
            }

        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            reason = "Unable to insert ekyc data";
            return false;
        }
    }

}
