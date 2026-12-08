/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.util.DateTimeUtil;
import com.subk.util.MyException;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.util.TripleDES;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author Murali
 */
public class BCOProfileDao extends DatabaseDao {

    public BCOLoginForm getBcoProfile(int bcoId) {
        HibernateDAO hDao = new HibernateDAO();

        try {
            List list = hDao.loadObjectsList(BCOLoginForm.class, "bcoID", bcoId);
            if (list.isEmpty()) {
                return null;
            }
            return (BCOLoginForm) list.get(0);
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return null;
        }
    }

    public BCOLoginForm getBcoProfile(String bcoMobile) {
        HibernateDAO hDao = new HibernateDAO();
        try {
            List list = hDao.loadObjectsList(BCOLoginForm.class, "bcoMobile", bcoMobile);
            logger.info("bco Profile : "+list);
            if (list == null || list.isEmpty()) {
                reason = "If the provided details are correct, you will receive an OTP.";
                return null;
            }
            return (BCOLoginForm) list.get(0);
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return null;
        }
    }

    public String getVillageId(String bcoId) throws SQLException {

        String query = "select ISNULL(BD_Village_ID,'0') from bco_profile where BCO_ID=" + bcoId;
        logger.info(query);
        ResultSet rs = executeQuery(query);
        if (rs.next()) {
            return rs.getString(1);
        }
        return null;
    }

    public boolean updateBcoPin(String bcoMobile, String bcoPin) {
        try {
            String key = "THISISASAMPLETRIPLEDESKEY";
            TripleDES myEncryptor = null;
            myEncryptor = new TripleDES(key);
            String secretpin = null;
            secretpin = myEncryptor.encrypt(bcoPin);
            String qry = "update  BCO_Profile set Auth_PIN='" + secretpin + "' where BCO_MobileNo='" + bcoMobile + "'";
            logger.info(qry);
            int result = executeUpdate(qry);
            if (result > 0) {
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return false;
        }
    }
    public boolean updateBcoPassword(String bcoMobile, String bcoPassword) {
        try {
            String key = "THISISASAMPLETRIPLEDESKEY";
            TripleDES myEncryptor = null;
            myEncryptor = new TripleDES(key);
            String secretpin = null;
            secretpin = myEncryptor.encrypt(bcoPassword);
            String qry = "update  BCO_Profile set Password='" + secretpin + "' where BCO_MobileNo='" + bcoMobile + "'";
            logger.info(qry);
            int result = executeUpdate(qry);
            if (result > 0) {
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return false;
        }
    }
    public boolean updateBcoPasswordAndFirstTimeLoginFlag(String bcoMobile, String bcoPassword) {
        try {
            String qry = "update  BCO_Profile set Auth_PIN='" + bcoPassword + "',isfirsttimelogin=0 where BCO_MobileNo='" + bcoMobile + "'";
            logger.info(qry);
            int result = executeUpdate(qry);
            if (result > 0) {
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return false;
        }
    }
    public boolean updateBcoVaccinationDetails(String bcoMobile, String vaccinationStatus) {
        try {
            String qry ="";
            if("FirstAndSecondDose".equalsIgnoreCase(vaccinationStatus))
                qry="update  BCO_Profile set Vaccination_Status='" + vaccinationStatus + "',Vaccination_Datetime='"+new java.sql.Date(new Date().getTime())+"',isVaccinationCompleted=1 where BCO_MobileNo='" + bcoMobile + "'";
            else
                qry = "update  BCO_Profile set Vaccination_Status='" + vaccinationStatus + "',Vaccination_Datetime='"+new java.sql.Date(new Date().getTime())+"' where BCO_MobileNo='" + bcoMobile + "'";
            logger.info(qry);
            int result = executeUpdate(qry);
            if (result > 0) {
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return false;
        }
    }
    public boolean updateAEPSEncryptorKey(String sKey,int bcoId) {
        try {
            String qry = "update  BCO_Profile set AEPSEncryptorKey='" + sKey +"' where BCO_ID=" + bcoId ;
            logger.info(qry);
            int result = executeUpdate(qry);
            if (result > 0) {
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return false;
        }
    }
    
    public boolean updateIsFPCaptured(boolean isFPCaptured,int bcoId) {
        try {
            String qry = "update  BCO_Profile set isFPCaptured='" + isFPCaptured +"',FpAuthentication='YES' where BCO_ID=" + bcoId ;
            logger.info(qry);
            int result = executeUpdate(qry);
            if (result > 0) {
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return false;
        }
    }

    public boolean updatePasswordSessionKey(String sKey,String bcoMobile) {
        try {
            String qry = "update  BCO_Profile set PasswordSessionKey='" + sKey +"' where BCO_MobileNo= '" + bcoMobile + "'";
            logger.info(qry);
            int result = executeUpdate(qry);
            if (result > 0) {
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return false;
        }
    }
    
    public boolean updateFSAuthRequired(String bcoMobile, String fsAuthStatus) {
        try {
            String qry = "UPDATE BCO_Profile SET FS_Auth_Required = '" + fsAuthStatus + "' WHERE BCO_MobileNo = '" + bcoMobile + "'";
            logger.info(qry);
            int reslt = executeUpdate(qry);
            if (reslt > 0) {
                return true;
            } else {
                return false;
            }

        } catch (Exception e) {
            logger.error("ex:" + e.getMessage());
            return false;
        }

    }

    public boolean isBioAuthEnabled(int bcoId) {
        try {
            String query = "select BCO_ID from Bco_Profile where BCO_ID=" + bcoId + " and FpAuthentication='YES'";
            logger.info(query);
            List list = executeRawQuery(query);
            logger.info("Result:" + list);
            if (list.isEmpty()) {
                return false;
            } else {
                return true;
            }
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return false;

        }
    }

    public String getBcAadhaarNo(int bcoId) {
        try {
            String query = "select AadhaarNo from Bco_Profile where BCO_ID=" + bcoId;
            logger.info(query);
            List list = executeRawQuery(query);
            logger.debug("Result:" + list);
            if (list.isEmpty()) {
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("AadhaarNo");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return null;

        }
    }

    public String getAlternateContactNo(int bcoId) {
        try {
            String query = "select Bco_contactno from Bco_Profile where BCO_ID=" + bcoId;
            logger.info(query);
            List list = executeRawQuery(query);
            logger.info("Result:" + list);
            if (list.isEmpty()) {
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("Bco_contactno");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return null;

        }
    }

    public String getBranchId(int bcoId) {
        String query = "select Branch_ID from bco_profile where bco_id="+bcoId;
        logger.info(query);
        try {
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                return null;
            } else {
                HashMap map = (HashMap) list.get(0);
                return (String) map.get("Branch_ID");
            }
        } catch (Exception e) {
            logger.error("error in getSubKIdDetails:" + MyException.getExceptionLog(e));
            reason = "Unable to get branch id";
            return null;
        }
    }

    public void updateSystemMacId(String sysMacID,int bcoID) {
        try {
            String qry = "UPDATE BCO_Profile SET System_Mac_ID = '" + sysMacID + "' WHERE BCO_ID = '" + bcoID + "'";
            logger.info(qry);
            int reslt = executeUpdate(qry);
            if (reslt > 0) {
            } else {
            }

        } catch (Exception e) {
            logger.error("ex:" + e.getMessage());
        }

    }
    
    public boolean updateBCO_UUID(String bcoMobileNo) {
        try {
            SimpleDateFormat df1 = new SimpleDateFormat("yyyyMMddkkmmss");
            String date1 = df1.format(new Date());
            
            ResultSet rs = executeQuery("SELECT bu.BCO_ID FROM BCO_UUID bu,BCO_Profile bp WHERE bp.BCO_ID=bu.BCO_ID and bu.BCO_MobileNo='" + bcoMobileNo + "' and bp.BD_BP_ID='1'");
            if (rs.next()) {
                String bco_UUId_Reset_Query = "UPDATE BCO_UUID set BCO_uuid='0', Created_on='" + date1 + "' where BCO_MobileNo='" + bcoMobileNo + "'";
                logger.info(bco_UUId_Reset_Query);
                int flag = executeUpdate(bco_UUId_Reset_Query);
                if (flag > 0) {
                    logger.info("Reset Successful for BCO Mobile Number " + bcoMobileNo);
                    return true;
                } else {
                    logger.info("Reset Unsuccessful for BCO Mobile Number " + bcoMobileNo);
                    return false;
                }
            } else {
                logger.info("No BCO found with this Mobile Number " + bcoMobileNo);
                return false;
            }
            
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return false;
        }
    }
    
    public boolean updateBcoAadharNo(String aadharNo,String bcoMobile) {
        try {
            String qry = "update  BCO_Profile set AadhaarNo='" + aadharNo +"' where BCO_MobileNo= '" + bcoMobile + "'";
            logger.info(qry);
            int result = executeUpdate(qry);
            if (result > 0) {
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return false;
        }
    }
}
