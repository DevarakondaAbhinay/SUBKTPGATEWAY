/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.dao.HibernateDAO;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.dao.ConnectionManager;
import java.text.DecimalFormat;
import java.util.Hashtable;

/**
 *
 * @author Ramakrishna-IT
 */
public class GenerateSubkID {

    static String application_name = "SUBKDB";
    public static com.uniphore.log.Log log = new com.uniphore.log.Log();
    org.apache.log4j.Logger logger;

    synchronized public static Hashtable getCustomerSubkID(String bcoMobileNo) throws Exception {
        Hashtable respHT = new Hashtable();
        Integer lastCustID = 0;
        Integer villageID = 0;
        String subkID = "";

        HibernateDAO hDao=new HibernateDAO();
        
        BCOLoginForm bcoDetails = new BCOLoginForm();
        bcoDetails = (BCOLoginForm) hDao.loadObject(BCOLoginForm.class, bcoMobileNo);
        String bankName = bcoDetails.getBcoBank();
        if ("CLAB".equalsIgnoreCase(bankName)) {

            String hubID = bcoDetails.getHubID();
            String hubID_Sno = bcoDetails.getHubID_Sno();
            String cusID = bcoDetails.getLastCustID();

            if (hubID == null || "".equalsIgnoreCase(hubID)) {
                respHT.put("STATUS", "S1");
                respHT.put("REASON", "HUB_ID is not set to BC. Please contact Customercare.");
                return respHT;
            } else if (hubID.length() < 4) {
                respHT.put("STATUS", "S1");
                respHT.put("REASON", "HUB_ID should be 4 digits. Please contact Customercare.");
                return respHT;
            } else if (hubID_Sno == null || hubID_Sno.length() == 0) {
                respHT.put("STATUS", "S1");
                respHT.put("REASON", "HUB_ID_Sno is not updated. Please contact Customercare.");
                return respHT;

            } else if (Integer.parseInt(hubID_Sno) >= 9) {
                respHT.put("STATUS", "S1");
                respHT.put("REASON", "HUB_ID_Sno reached maximum limit. Please contact Customercare.");
                return respHT;
            } else if (cusID == null || "".equalsIgnoreCase(cusID)) {
                cusID = "00000";
                bcoDetails.setLastCustID(cusID);
            }
            lastCustID = Integer.parseInt(bcoDetails.getLastCustID());
            System.out.println("1 lastCustID :" + lastCustID);
            Integer lastCustID1 = lastCustID + 1;
            String subkIDSno = "00000";
            subkIDSno = new DecimalFormat(subkIDSno).format(lastCustID1);
            System.out.println("2 lastCustID1 :" + subkIDSno);
            bcoDetails.setLastCustID(subkIDSno);
            subkID = hubID + hubID_Sno + subkIDSno;
            if (subkID.length() < 10) {
                respHT.put("STATUS", "S2");
                respHT.put("REASON", "Unable to Create SubkID. Please contact Customercare.");
                return respHT;
            }
            System.out.println("Customer SubkID:" + subkID);

        } else {

            String vID = bcoDetails.getVillageID();
            String cusID = bcoDetails.getLastCustID();
            System.out.println("VillageID:" + vID);
            System.out.println("LastCustID:" + cusID);
            if (vID == null || "".equalsIgnoreCase(vID)) {
                respHT.put("STATUS", "S1");
                respHT.put("REASON", "Village ID is not set to BC. Please contact Customercare.");
                return respHT;
            } else if (vID.length() < 6) {
                respHT.put("STATUS", "S1");
                respHT.put("REASON", "BC village ID should be 6 digits.Please contact Customercare.");
                return respHT;
            } else if (cusID == null || "".equalsIgnoreCase(cusID)) {
                cusID = "0000";
                bcoDetails.setLastCustID(cusID);
            } else if (Integer.parseInt(cusID) >= 9999) {
                respHT.put("STATUS", "S1");
                respHT.put("REASON", "Customer Series reached maximum limit.Please contact Customercare.");
                return respHT;
            }
            villageID = Integer.parseInt(bcoDetails.getVillageID());
            lastCustID = Integer.parseInt(bcoDetails.getLastCustID());
            System.out.println("1 lastCustID :" + lastCustID);
            Integer lastCustID1 = lastCustID + 1;

            String subkIDSno = "0000";
            //subkIDSno=new DecimalFormat(subkID) .format(lastCustID1);
            subkIDSno = new DecimalFormat("0000").format(lastCustID1);
            System.out.println("2 lastCustID1 :" + subkIDSno);
            bcoDetails.setLastCustID(subkIDSno);

            subkID = vID + subkIDSno;
            //subkID=villageID+""+custSubkID;
            System.out.println("Customer SubkID:" + subkID);

        }


        hDao.saveAndFlush(bcoDetails);

        respHT.put("STATUS", "00");
        respHT.put("REASON", "SUCCESS");
        respHT.put("SUBKID", subkID);
        return respHT;
    }

   
}
