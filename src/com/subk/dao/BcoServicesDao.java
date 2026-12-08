/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.util.DateTimeUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna
 */
public class BcoServicesDao extends DatabaseDao {

    Logger logger = Logger.getLogger(BcoServicesDao.class);

    public String getBuildVersion() {
        try {
            String selectQuery = "SELECT Version FROM OTA_NewRelease";
            logger.info(selectQuery);
            List list = executeRawQuery(selectQuery);
            logger.info("List:" + list);
            if (list.isEmpty()) {
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("Version");
        } catch (Exception e) {
            logger.error("Error Retrieving version: " + e.getMessage());
            return null;
        }
    }
    
    //Getting latest App version
    public String getAppVersion() {
        try {
            String selectQuery = "select top 1 versionName from Appversion where active =1 ORDER by createdDateTime desc";
            logger.info(selectQuery);
            List list = executeRawQuery(selectQuery);
            logger.info("List:" + list);
            if (list.isEmpty()) {
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("versionName");
        } catch (Exception e) {
            logger.error("Error Retrieving App version: " + e.getMessage());
            return null;
        }
    }
    
    //Getting latest Web Portal version
    public String getWebPortalVersion() {
        try {
            String selectQuery = "select VersionNumber from WebAppsVersion wav where ApplicationCode ='SUBKMITRPORTAL' order by CreatedDate desc";
            logger.info(selectQuery);
            List list = executeRawQuery(selectQuery);
            logger.info("List:" + list);
            if (list.isEmpty()) {
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("VersionNumber");
        } catch (Exception e) {
            logger.error("Error Retrieving Web Portal version: " + e.getMessage());
            return null;
        }
    }

    public List getServicesMappedToBco(String BCO_Mobile) {
        String SPsql = "EXEC pro_ListOfServices2 ?";   // for stored proc taking 1 parameter        
        List<HashMap> lst = new ArrayList<HashMap>();
        try {
            Connection con = getConnection1();
            PreparedStatement pst = con.prepareStatement(SPsql);
            pst.setEscapeProcessing(true);
            pst.setString(1, BCO_Mobile);
            ResultSet rs = pst.executeQuery();

            ResultSetMetaData mdata = rs.getMetaData();
            while (rs.next()) {
                HashMap ht = new HashMap();
                for (int i = 1; i <= mdata.getColumnCount(); i++) {
                    Object key = mdata.getColumnName(i);
                    Object val = rs.getObject(mdata.getColumnName(i));
//                    System.out.println("V=" + val);
                    ht.put(key, val);
                }
//                logger.info("Map:" + ht);
                lst.add(ht);
            }

        } catch (SQLException ex) {
            logger.error("Ex:" + ex.getMessage());
        }
        return lst;
    }

    public String getServiceRefNo(String serviceName) {
        try {
            String selectQuery = "SELECT Service_Ref FROM ListOfServices WHERE Service_Name='" + serviceName + "'";
//            logger.info(selectQuery);
            List list = executeRawQuery(selectQuery);
//            logger.info("List:" + list);
            if (list.isEmpty()) {
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("Service_Ref");
        } catch (Exception e) {
            logger.error("Error Retrieving version: " + e.getMessage());
            return null;
        }
    }

    public String getUpgradeBuildPath() {
        try {
            String selectQuery = "SELECT Build_Path FROM OTA_NewRelease";
            logger.info(selectQuery);
            List list = executeRawQuery(selectQuery);
            logger.info("List:" + list);
            if (list.isEmpty()) {
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("Build_Path");
        } catch (Exception ex) {
            logger.info("Ex" + ex.getMessage());
            return null;
        }
    }

    public List getserviceDownDetails(String bankid) {
        List list = new ArrayList<HashMap>();
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
            String cDateTime = sdf.format(new Date());
            String query = "SELECT Service_Ref,Service_Name ,Reason FROM ServiceDown_Details where  From_date<'" + cDateTime + "'  and To_date>'" + cDateTime + "' and ( Bank_ID=" + bankid + " or Bank_ID in (3,12) )";
            logger.info(query);
            list = executeRawQuery(query);
            logger.info("List:" + list);
            return list;
        } catch (Exception ex) {
            logger.info("Error adding service down details: " + ex.getMessage());
            return list;
        }
    }

    public boolean saveLoginDetails(int bcoId, String mobileOS) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
            String date = sdf.format(new Date());

            String query = "Insert into BcoLoginAudit(bco_id,Datetime,MobileOS) values(" + bcoId + ",'" + date + "','" + mobileOS + "')";
            logger.info(query);
            int rslt = executeUpdate(query);
            logger.info("Result:" + rslt);
            if (rslt > 0) {
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            logger.error("ex:" + e.getMessage());
            return false;
        }


    }
    
     public boolean saveLoginDetails(int bcoId, String mobileOS,String authType,String Latitude,String Longitude,long imeiNumber,String androidId,String deviceModel) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
            String date = sdf.format(new Date());

            String query = "Insert into BcoLoginAudit(bco_id,Datetime,MobileOS,AuthType,Latitude,Longitude,imei,android_id,device_model) values(" + bcoId + ",'" + date + "','" + mobileOS + "','"+authType+"','"+Latitude+"','"+Longitude+"',"+imeiNumber+",'"+androidId+"','"+deviceModel+"')";
            logger.info(query);
            int rslt = executeUpdate(query);
            logger.info("Result:" + rslt);
            if (rslt > 0) {
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            logger.error("ex:" + e.getMessage());
            return false;
        }


    }

    public boolean updateBcoUUID(String bcoMobile, String bcoUUID) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
            String dNow = sdf.format(new Date());

            String query = "UPDATE BCO_UUID SET "
                    + " BCO_uuid='" + bcoUUID + "',"
                    + " Created_on='" + dNow + "',"
                    + " SourceFrom='" + "" + "'"
                    + " WHERE BCO_MobileNo='" + bcoMobile+"'";

            logger.info(query);
            int rslt = executeUpdate(query);
            logger.info("Result:" + rslt);
            if (rslt > 0) {
                return true;
            } else {
                return false;
            }
        } catch (Exception ex) {
            logger.error("Ex:" + ex.getMessage());
            return false;
        }
    }

    public String getBcoUUID(String bcoMobile) {
        try {
            String query = "select BCO_uuid from bco_uuid where bco_mobileno='" + bcoMobile + "'";
            logger.info(query);
            List list = executeRawQuery(query);
            logger.info("List:" + list);
            if (list.isEmpty()) {
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("BCO_uuid");
        } catch (Exception ex) {
            logger.info("Error adding service down details: " + ex.getMessage());
            return null;
        }
    }
    
    public boolean createBcoUUID(String bcoMobile, String bcoId, String bcoUUID) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
            String dNow = sdf.format(new Date());

            String query = "INSERT INTO BCO_UUID(BCO_ID,BCO_MobileNo,BCO_uuid,Created_on,SourceFrom) VALUES('" + bcoId + "','" + bcoMobile + "','" + bcoUUID + "'," + dNow + ",'" + "" +"')";
            logger.info(query);
            int rslt = executeUpdate(query);
            if (rslt > 0) {
                return true;
            } else {
                return false;
            }
        } catch (Exception ex) {
            logger.error("Ex:" + ex.getMessage());
            return false;
        }
    }
    public void updateAgentLastLogin(int bcoID) {
        try {
            String qry = "UPDATE BCO_Profile SET agent_last_login = '" + DateTimeUtil.getDateTime() + "' WHERE BCO_ID = '" + bcoID + "'";
            logger.info(qry);
            int reslt = executeUpdate(qry);
            if (reslt > 0) {
            } else {
            }

        } catch (Exception e) {
            logger.error("ex:" + e.getMessage());
        }

    }
}
