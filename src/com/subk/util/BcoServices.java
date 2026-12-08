/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.dao.BcoServicesDao;
import com.subk.dao.TransactionDao;
import com.subk.form.AccessIPDetailsForm;
import com.uniphore.util.ResourceBundleObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.ResourceBundle;
import java.util.Vector;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna
 */
public class BcoServices {

    String bcoMobile;
    Vector reqServices;
    Logger logger = Logger.getLogger(BcoServices.class);

    public BcoServices() {
    }

    public BcoServices(String bcoMobile, Vector reqServices) {
        this.bcoMobile = bcoMobile;
        this.reqServices = reqServices;

    }

    public List getMappedServicesDetails() {
        String binary = null;
        BcoServicesDao serDao = new BcoServicesDao();

        List serDetails = new ArrayList();
        Vector availBCOServices = null;
        Vector Mis_IP = null;
        Vector Trans_IP = null;
        Vector FP_IP = null;
        try {
            binary = serDao.getBuildVersion();
            Vector avail_services = new Vector();
            Vector avail_Mis_IP = new Vector();
            Vector avail_Trans_IP = new Vector();
            Vector avail_FP_IP = new Vector();

            availBCOServices = new Vector();
            Mis_IP = new Vector();
            Trans_IP = new Vector();
            FP_IP = new Vector();

            String serRefNo = null;
            List mappedSer = serDao.getServicesMappedToBco(bcoMobile);

            for (int i = 0; i < mappedSer.size(); i++) {
                HashMap map = (HashMap) mappedSer.get(i);
                serRefNo = serDao.getServiceRefNo((String) map.get("SERVICE_NAME"));
                if (serRefNo != null) {
                    avail_services.addElement(serRefNo);
                    avail_Mis_IP.addElement(map.get("SSM_Mis_IP"));
                    avail_Trans_IP.addElement(map.get("SSM_Trans_IP"));
                    avail_FP_IP.addElement(map.get("SSM_FP_IP"));
                }
            }
            for (int i = 0; i < reqServices.size(); i++) {
                String available_srv = reqServices.elementAt(i).toString();
                if (avail_services.contains(available_srv)) {
                    availBCOServices.addElement(available_srv);
                    Mis_IP.addElement(avail_Mis_IP.elementAt(avail_services.indexOf(available_srv)));
                    Trans_IP.addElement(avail_Trans_IP.elementAt(avail_services.indexOf(available_srv)));
                    FP_IP.addElement(avail_FP_IP.elementAt(avail_services.indexOf(available_srv)));
                    binary = binary + "1";
                } else {
                    binary = binary + "0";
                }
            }

            serDetails.add(availBCOServices);
            serDetails.add(Trans_IP);
            serDetails.add(Mis_IP);
            serDetails.add(FP_IP);
            serDetails.add(binary);

        } catch (Exception ex) {
            logger.info("Error: " + ex.getMessage());
        }
        logger.info("getBinary:" + binary);
        return serDetails;
    }

    public String getDefaultIP() {
        try {
            ResourceBundle rb2 = ResourceBundleObject.getInstance();
            return rb2.getString("defaultIP").trim();
        } catch (Exception ex) {
            logger.error("Ex: " + ex.getMessage());
            return null;
        }
    }

    public AccessIPDetailsForm[] getBcoMappedServicesDetails(Vector reqServices, String bcoMobile, String os) {
        String binary = null;
        BcoServicesDao serDao = new BcoServicesDao();
        AccessIPDetailsForm[] ipdDetails = null;

//        List serDetails = new ArrayList();
        Vector availBCOServices = new Vector();
        Vector Mis_IP = new Vector();
        Vector Trans_IP = new Vector();
        Vector FP_IP = new Vector();

        Vector avail_services = new Vector();
        Vector avail_Mis_IP = new Vector();
        Vector avail_Trans_IP = new Vector();
        Vector avail_FP_IP = new Vector();

        String[] osArray = os.split("\\|");
        String Web_Or_Android = osArray[0];
        String version = osArray[1];

        try {
            binary = serDao.getBuildVersion();

            String serRefNo = null;

            // list of services mapped for  Agetnr
            List mappedSer = serDao.getServicesMappedToBco(bcoMobile);
            String appVersionInDb = serDao.getAppVersion();
            String webVersionInDb = serDao.getWebPortalVersion();
            
            

            //logger.info("Sreni Service list of service:" + mappedSer.toString());
            
            for (int i = 0; i < mappedSer.size(); i++) {
                HashMap map = (HashMap) mappedSer.get(i);
                //commented as service refrence number available in map itself
                //serRefNo = serDao.getServiceRefNo((String) map.get("SERVICE_NAME"));
                serRefNo = map.get("SERVICE_REF").toString();

                if (serRefNo != null) {
                    avail_services.addElement(serRefNo);
                    avail_Mis_IP.addElement(map.get("SSM_Mis_IP"));
                    avail_Trans_IP.addElement(map.get("SSM_Trans_IP"));
                    avail_FP_IP.addElement(map.get("SSM_FP_IP"));
                }
            }
            
            
            logger.info("Sreni reqServices"+reqServices.elements());
            
            for (int i = 0; i < reqServices.size(); i++) {
                String available_srv = reqServices.elementAt(i).toString();
                if (avail_services.contains(available_srv)) {
                    //If OS Version in request and App version in DB are not same,then Insurance service is being disabled temporarily.
                    if (!available_srv.equalsIgnoreCase("228")) {
                        availBCOServices.addElement(available_srv);
                        Mis_IP.addElement(avail_Mis_IP.elementAt(avail_services.indexOf(available_srv)));
                        Trans_IP.addElement(avail_Trans_IP.elementAt(avail_services.indexOf(available_srv)));
                        FP_IP.addElement(avail_FP_IP.elementAt(avail_services.indexOf(available_srv)));
                        binary = binary + "1";
                    } else {
                        logger.info("The service in for loop is " + available_srv);
                        if ("WEB".equalsIgnoreCase(Web_Or_Android)) {
                            if (version.contains(webVersionInDb) || webVersionInDb.equalsIgnoreCase(version)) {
                                logger.info("Enabling Insurance service");
                                availBCOServices.addElement(available_srv);
                                Mis_IP.addElement(avail_Mis_IP.elementAt(avail_services.indexOf(available_srv)));
                                Trans_IP.addElement(avail_Trans_IP.elementAt(avail_services.indexOf(available_srv)));
                                FP_IP.addElement(avail_FP_IP.elementAt(avail_services.indexOf(available_srv)));
                                binary = binary + "1";
                            } else {
                                logger.info("Disabling Insurance service.App is not updated.");
                                binary = binary + "0";
                            }
                        } else {
                            if (version.contains(appVersionInDb) || appVersionInDb.equalsIgnoreCase(version)) {
                                logger.info("Enabling Insurance service");
                                availBCOServices.addElement(available_srv);
                                Mis_IP.addElement(avail_Mis_IP.elementAt(avail_services.indexOf(available_srv)));
                                Trans_IP.addElement(avail_Trans_IP.elementAt(avail_services.indexOf(available_srv)));
                                FP_IP.addElement(avail_FP_IP.elementAt(avail_services.indexOf(available_srv)));
                                binary = binary + "1";
                            } else {
                                logger.info("Disabling Insurance service.App is not updated.");
                                binary = binary + "0";
                            }
                        }
                    }
                } else {
                    binary = binary + "0";
                }
            }
            String defaultIP = getDefaultIP();
            ipdDetails = new AccessIPDetailsForm[availBCOServices.size()];

            for (int i = 0; i < availBCOServices.size(); i++) {
                AccessIPDetailsForm detailsForm = new AccessIPDetailsForm();
                detailsForm.setSerRef(((String) availBCOServices.get(i)) != null ? ((String) availBCOServices.get(i)) : defaultIP);
                detailsForm.setTransIp(((String) Trans_IP.get(i)) != null ? ((String) Trans_IP.get(i)) : defaultIP);
                detailsForm.setMisIp(((String) Mis_IP.get(i)) != null ? ((String) Mis_IP.get(i)) : defaultIP);
                detailsForm.setFpIp(((String) FP_IP.get(i)) != null ? ((String) FP_IP.get(i)) : defaultIP);
                ipdDetails[i] = detailsForm;
            }

        } catch (Exception ex) {
            logger.info("Error: " + ex.getMessage());
        }
        logger.info("getBinary:" + binary);
//        return serDetails;
        return ipdDetails;
    }

    public String checkBcoUUID(String bcoMobile, String bcoUUID) {
        BcoServicesDao serDao = new BcoServicesDao();
        try {
            String serverUUID = serDao.getBcoUUID(bcoMobile);
            if (serverUUID == null) {

                int bcid = new TransactionDao().getBcoId(bcoMobile);
                serDao.createBcoUUID(bcoMobile, String.valueOf(bcid), bcoUUID);
                return "SUCCESS";
            } else if (serverUUID.equalsIgnoreCase("0")) {
                serDao.updateBcoUUID(bcoMobile, bcoUUID);
                return "SUCCESS";
            } else if (serverUUID.equalsIgnoreCase(bcoUUID)) {
                return "SUCCESS";
            } else {
                return "Sorry. You are not autherized to login from this device";
            }

        } catch (Exception ex) {
            logger.error("Error Checking BCO UUID: " + ex.getMessage());
            return "Unable verify UUID";
        }
    }

    public String getBinary(Vector reqServices, AccessIPDetailsForm[] availableServices) {
        String binary = "";
        try {
            for (int i = 0; i < reqServices.size(); i++) {
                boolean isAvailable = false;
                String reqSerRef = (String) reqServices.get(i);
                for (int j = 0; j < availableServices.length; j++) {
                    AccessIPDetailsForm ipsDetails = availableServices[j];
                    if (reqSerRef.equalsIgnoreCase(ipsDetails.getSerRef())) {
                        isAvailable = true;
                        break;
                    }
                }
                if (isAvailable) {
                    binary = binary + "1";
                } else {
                    binary = binary + "0";
                }
            }
        } catch (Exception ex) {
            logger.error("Error generating binary number: " + ex.getMessage());
        }
        logger.info("getBinary response:" + binary);
        return binary;
    }
}
