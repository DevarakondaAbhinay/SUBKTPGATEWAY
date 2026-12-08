package com.uniphore.action;

import com.TPStatic.StaticClass;
import com.subk.util.ParseInputStream;
import java.net.*;
import com.uniphore.base64Coder.MasterEncoderDecoder;
import javax.servlet.RequestDispatcher;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.forms.CustomerFPRegForm;
import com.uniphore.forms.CustomerFPRegWithPINForm;
import com.uniphore.forms.StaffLoginForm;
import com.uniphore.forms.TransactionForm;
//import com.uniphore.forms.RegistrationForm;
//import com.uniphore.forms.Response;
import com.uniphore.base64Coder.Base64Coder;

import com.uniphore.common.UniphoreSUBK;
import com.uniphore.util.TripleDES;
import java.io.InputStream;
import java.util.HashMap;
import java.util.ResourceBundle;
import org.bouncycastle.util.encoders.Base64;

/**
 *
 * @author Thaneswaran KC
 *
 */
public class TransactionAction extends Action {

    public static com.uniphore.log.Log log = new com.uniphore.log.Log();
    org.apache.log4j.Logger logger;
    ResourceBundle rb = ResourceBundle.getBundle("com.uniphore.Resources/uniphoreResource");
    private final String key = rb.getString("tripleDESKey");

    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {


        logger = log.getLogger(TransactionAction.class);
        TransactionForm transGeneralForm = null;
        logger.info("@@@@@@@@@@@@@@@@@@@@@@@@@@@@Transaction Action-MAIN@@@@@@@@@@@@@@@@@@@@@@@@@@@@");
        String User = null;
        String pass = null;
        String auth = null;

        String serviceType = null;
        String urlPassword = null;
        String urlUserName = null;
        String urlAuthKey = null;
        String bcoMobile = null;
        String bcoPin = null;
        String bcoNPin = null;
        String cusMobileNo = null;
        String managerMobile = null;
        String managerPin = null;
        String staffMobile = null;
        String staffPin = null;
        String srcCUSMob = null;
        String srcCUSPIN = null;
        String dstCUSMob = null;
        String transAMT = null;
        String channel = null;
        String regFPFlag = null;
        String subscrID = null;
        String servicePro = null;
        String sysMacID = null;
        try {



            try {
                InetAddress LocalIp = InetAddress.getLocalHost();
                request.getHeader("x-forwarded-for");
                String ClientAddr = request.getRemoteAddr();
                String ClientHost = request.getRemoteHost();
                //  System.out.println("IP:"+thisIp.getHostAddress());
                logger.info("LocalIp :" + LocalIp);
                logger.info("ClientAddr :" + ClientAddr);
                logger.info("ClientHost :" + ClientHost);

                //thread


                logger.info("Thread ID :" + Thread.currentThread().getId());
                logger.info("Thread Name :" + Thread.currentThread().getName());


            } catch (Exception IPe) {
                logger.info("IP error :" + IPe);
            }


            try {

                //transGeneralForm = (TransactionForm) form;


                //Code to get parse inputstream.
                transGeneralForm = new TransactionForm();

                try {
                    InputStream is = request.getInputStream();
                    ParseInputStream pis = new ParseInputStream();
                    HashMap hm = pis.parseByDom(is);

//                    logger.info("Req:" + hm);
                    if (hm.get("SERVICE_TYPE") != null) {
                        transGeneralForm.setServiceType(hm.get("SERVICE_TYPE").toString());
                    }

                    if (hm.get("TRANS_TYPE") != null) {
                        transGeneralForm.setTransType(hm.get("TRANS_TYPE").toString());
                    }


                    if (hm.get("BCO_MOBILE") != null) {
                        transGeneralForm.setBcoMobile(hm.get("BCO_MOBILE").toString());
                    }
                    if (hm.get("BCO_PIN") != null) {
                        transGeneralForm.setBcoPin(hm.get("BCO_PIN").toString());
                    }

                    if (hm.get("BCO_NEW_PIN") != null) {
                        transGeneralForm.setnewPin(hm.get("BCO_NEW_PIN").toString());
                    }


                    if (hm.get("SOURCE_CUST_MOBILE") != null) {
                        transGeneralForm.setSrcCUSMob(hm.get("SOURCE_CUST_MOBILE").toString());
                        transGeneralForm.setCusMobileNo(hm.get("SOURCE_CUST_MOBILE").toString());
                    }
                    if (hm.get("SOURCE_CUST_PIN") != null) {
                        transGeneralForm.setSrcCUSPIN(hm.get("SOURCE_CUST_PIN").toString());

                    }
                    if (hm.get("DEST_CUST_MOBILE") != null) {
                        transGeneralForm.setDstCUSMob(hm.get("DEST_CUST_MOBILE").toString());
                    }
                    if (hm.get("AUTH_TYPE") != null) {
                        transGeneralForm.setAuthType(hm.get("AUTH_TYPE").toString());
                    }
//                if (hm.get("IS_DUMMY") != null) {
//                    transGeneralForm.setIsDummy(hm.get("IS_DUMMY").toString());
//                }
                    if (hm.get("TRANS_AMOUNT") != null) {
                        transGeneralForm.setTransAMT(hm.get("TRANS_AMOUNT").toString());
                    }
                    if (hm.get("CHANNEL") != null) {
                        transGeneralForm.setChannel(hm.get("CHANNEL").toString());
                    }
                    if (hm.get("USER_ID") != null) {
                        transGeneralForm.setUserID(hm.get("USER_ID").toString());
                    }
                    if (hm.get("PASSWORD") != null) {
                        transGeneralForm.setPassWord(hm.get("PASSWORD").toString());
                    }
                    if (hm.get("AUTH_KEY") != null) {
                        transGeneralForm.setAuthKey(hm.get("AUTH_KEY").toString());
                    }

                    if (hm.get("BIO_DATA") != null) {
                        transGeneralForm.setFingerPrint(hm.get("BIO_DATA").toString());
                    }
                    // logger.info("Customer FP:"+transGeneralForm.getFingerPrint());




                    if (hm.get("SUBSCRIBER_ID") != null) {
                        transGeneralForm.setSubscrID(hm.get("SUBSCRIBER_ID").toString());
                    }

                    if (hm.get("SERVICE_PRO") != null) {
                        transGeneralForm.setServicePro(hm.get("SERVICE_PRO").toString());
                    }

                    if (hm.get("MANAGER_MOBILE") != null) {
                        transGeneralForm.setManagerMobile(hm.get("MANAGER_MOBILE").toString());
                    }
                    if (hm.get("MANAGER_PIN") != null) {
                        transGeneralForm.setManagerPin(hm.get("MANAGER_PIN").toString());
                    }


                    if (hm.get("STAFF_MOBILE") != null) {
                        transGeneralForm.setStaffMobile(hm.get("STAFF_MOBILE").toString());
                    }

                    if (hm.get("STAFF_PIN") != null) {
                        transGeneralForm.setStaffPin(hm.get("STAFF_PIN").toString());
                    }

                    if (hm.get("CUS_MOBILE") != null) {
                        transGeneralForm.setCusMobileNo(hm.get("CUS_MOBILE").toString());
                    }

                    if (hm.get("CUS_PIN") != null) {
                        transGeneralForm.setCusPin(hm.get("CUS_PIN").toString());
                    }

                    if (hm.get("REG_FP_FLAG") != null) {
                        transGeneralForm.setRegFPFlag(hm.get("REG_FP_FLAG").toString());
                    }

                    if (hm.get("SYS_MAC_ID") != null) {
                        transGeneralForm.setSysMacID(hm.get("SYS_MAC_ID").toString());
                    }




                } catch (Exception e) {
                    //e.printStackTrace();
                    logger.info("Exception while parsing inputsteam:" + e.getMessage());
                    return mapping.findForward("Error");
                }


                sysMacID=transGeneralForm.getSysMacID();
                logger.info("sysMacID:"+sysMacID);



                UniphoreSUBK us = new UniphoreSUBK();
                User = us.getUsername();
                pass = us.getPassword();
                auth = us.getMSG();



                MasterEncoderDecoder mes = MasterEncoderDecoder.getInstance();
                TripleDES tres = new TripleDES(key);
                // logger.info("service encr-->"+mes.encoder(serviceType));
                // logger.info("service decr-->>"+mes.decoder(MasterEncoderDecoder.encoder(serviceType)));
                if (transGeneralForm.getServiceType() != null) {
                    serviceType = tres.decrypt(transGeneralForm.getServiceType());
                    // transGeneralForm.setServiceType(serviceType);
                }
                logger.info("serviceType :" + serviceType);
                if (transGeneralForm.getPassWord() != null) {
                    urlPassword = tres.decrypt(transGeneralForm.getPassWord());
                }
                logger.info("urlPassword :" + urlPassword);
                if (transGeneralForm.getUserID() != null) {
                    urlUserName = tres.decrypt(transGeneralForm.getUserID());
                }
                logger.info("urlUserName :" + urlUserName);
                if (transGeneralForm.getAuthKey() != null) {
                    urlAuthKey = tres.decrypt(transGeneralForm.getAuthKey());
                }
                logger.info("urlAuthKey :" + urlAuthKey);
                if (transGeneralForm.getBcoMobile() != null) {
                    bcoMobile = tres.decrypt(transGeneralForm.getBcoMobile());
                    logger.info("bcoMobile :" + bcoMobile);
                }
                logger.info("bcoMobile :" + bcoMobile);
                System.out.println("bcoMobile :" + bcoMobile);
                if (transGeneralForm.getBcoPin() != null) {
                    bcoPin = tres.decrypt(transGeneralForm.getBcoPin());
//                    logger.info("bcoPin :" + bcoPin);
                }
//                logger.info("bcoPin :" + bcoPin);


                if (transGeneralForm.getnewPin() != null) {
                    bcoNPin = tres.decrypt(transGeneralForm.getnewPin());
//                    logger.info("bcoNewPin :" + bcoNPin);
                }
//                logger.info("bcoNewPin :" + bcoNPin);

                if (transGeneralForm.getCusMobileNo() != null) {
                    cusMobileNo =tres.decrypt(transGeneralForm.getCusMobileNo());
                }
                logger.info("cusMobileNo :" + cusMobileNo);
                //logger.info("cusMobileNo :"+cusMobileNo);



                if (transGeneralForm.getManagerMobile() != null) {
                    managerMobile = tres.decrypt(transGeneralForm.getManagerMobile());
                }
                logger.info("managerMobile :" + managerMobile);
                //logger.info("staffMobile :"+staffMobile);
                if (transGeneralForm.getManagerPin() != null) {
                    managerPin = tres.decrypt(transGeneralForm.getManagerPin());
                }
//                logger.info("managerPin :" + managerPin);



                if (transGeneralForm.getStaffMobile() != null) {
                    staffMobile = tres.decrypt(transGeneralForm.getStaffMobile());
                }
                logger.info("staffMobile :" + staffMobile);
                //logger.info("staffMobile :"+staffMobile);
                if (transGeneralForm.getStaffPin() != null) {
                    staffPin = tres.decrypt(transGeneralForm.getStaffPin());
                }
//                logger.info("staffPin :" + staffPin);
                //logger.info("staffPin :"+staffPin);
                if (transGeneralForm.getSrcCUSMob() != null) {
                    srcCUSMob = tres.decrypt(transGeneralForm.getSrcCUSMob());
                }
                logger.info("srcCUSMob :" + srcCUSMob);
                //logger.info("srcCUSMob :"+srcCUSMob);
                //""channel="+transGeneralForm.getChannel()+"";
                if (transGeneralForm.getSrcCUSPIN() != null) {
                    srcCUSPIN = tres.decrypt(transGeneralForm.getSrcCUSPIN());
                }
//                logger.info("srcCUSPIN :" + srcCUSPIN);
//                System.out.println("srcCUSPINN :" + srcCUSPIN);
                if (transGeneralForm.getDstCUSMob() != null) {
                    dstCUSMob = tres.decrypt(transGeneralForm.getDstCUSMob());
                }
                logger.info("dstCUSMob :" + dstCUSMob);
//            if (transGeneralForm.getIsDummy() != null) {
//                isDummy = mes.decoder(transGeneralForm.getIsDummy());
//            }
//            logger.info("isDummy :" + isDummy);
                if (transGeneralForm.getTransAMT() != null) {
                    transAMT = tres.decrypt(transGeneralForm.getTransAMT());
                }
                logger.info("transAMT :" + transAMT);
                if (transGeneralForm.getChannel() != null) {
                    channel = tres.decrypt(transGeneralForm.getChannel());
                }
                logger.info("channel :" + channel);
                ////
                if (transGeneralForm.getSubscrID() != null) {
                    subscrID = tres.decrypt(transGeneralForm.getSubscrID());
                }
                logger.info("subscrID :" + subscrID);
                if (transGeneralForm.getServicePro() != null) {
                    servicePro = tres.decrypt(transGeneralForm.getServicePro());
                }
                logger.info("servicePro :" + servicePro);
                ////
                if (transGeneralForm.getRegFPFlag() != null) {
                    regFPFlag = tres.decrypt(transGeneralForm.getRegFPFlag());
                }
                logger.info("regFPFlag :" + regFPFlag);
//            if (transGeneralForm.getAuthType() != null) {
//                authType = mes.decoder(transGeneralForm.getAuthType());
//            }
//            logger.info("authType :" + authType);
                // String srcCUSMob = mes.decoder(transGeneralForm.getSrcCUSMob());
                System.out.println("chaneel" + channel);
                if (channel == null) {
                    request.setAttribute("channelForRes", "WEB");
                } else {
                    request.setAttribute("channelForRes", channel);
                }

                if (serviceType == null || urlPassword == null || urlAuthKey == null || urlUserName == null || serviceType.equals("") || urlPassword.equals("") || urlAuthKey.equals("") || urlUserName.equals("")) //if( transGeneralForm.getServiceType().equals("") || transGeneralForm.getServiceType() ==null)
                {
                    logger.info("Service type Check for null");
                    return mapping.findForward("Error");
                }

                if (!urlUserName.equals(User) || !urlPassword.equals(pass) || !urlAuthKey.equals(auth)) {
                    logger.info("urlUserName" + urlUserName);
                    logger.info("User" + User);
//                    logger.info("urlPassword" + urlPassword);
                    logger.info("pass" + pass);
//                    logger.info("urlAuthKey" + urlAuthKey);
                    logger.info("auth" + auth);
                    logger.info("UID && PID && AID");
                    return mapping.findForward("Invalid");

                }


                //Code to check duplicate request

//                try {
//                    logger.info("Sessions in static:" + StaticClass.UIDMAP);
//                    if (cusMobileNo!=null && StaticClass.UIDMAP.put(cusMobileNo, Thread.currentThread()) != null) {
//                        BCOLoginForm bcoLogin = new BCOLoginForm();
//                        request.setAttribute("bcologinfrom", bcoLogin);
//                        logger.info("Duplicate request");
//                        Thread.sleep(20000);
//                        bcoLogin.setBcoReason("S5");
//                        bcoLogin.setBcoDesp("Transaction is in process");
//                        StaticClass.UIDMAP.remove(cusMobileNo);
//                        return mapping.findForward("Fail");
//                    }
//                } catch (Exception e) {
//                    logger.error("Exception while checking static table:" + e.getMessage());
//                }



                if (serviceType.equals("111")) {
//                    return mapping.findForward("Error");
                DTHServiceProviderAction action = new DTHServiceProviderAction();
                action.service(request, transGeneralForm.getTransType());
                return mapping.findForward("DTHServiceProviderResp");
                } else if (serviceType.equals("112")) {
                    ChangeStaffPinAction action = new ChangeStaffPinAction();
                    action.changeCusPin(request, transGeneralForm.getStaffMobile(), transGeneralForm.getnewPin());
                    return mapping.findForward("ChangeStaffPinResp");
                } else if (serviceType.equals("113")) {
                    return mapping.findForward("Error");
//                PassbookDeliveryAction action = new PassbookDeliveryAction();
//                action.service(request, bcoMobile, cusMobileNo, channel);
//                return mapping.findForward("PassbookDeliveryResp");
                } else if (serviceType.equals("114")) {
                    FSAuthRequiredAction action = new FSAuthRequiredAction();
                    action.service(request, bcoMobile, channel, transGeneralForm.getFsAuthRequired());
                    return mapping.findForward("FSAuthRequiredResp");
                } else if (serviceType.equals("115")) {
                    BCORegistrationAction bcoregistration = new BCORegistrationAction();
                    bcoregistration.registration(request, bcoMobile, transGeneralForm.getnewPin(), staffMobile);
                    return mapping.findForward("BCORegistrationResp");
                } else if (serviceType.equals("116")) {
                    ChangeBcoPinAction bcoregistration = new ChangeBcoPinAction();
                    bcoregistration.changeBcoPin(request, transGeneralForm.getBcoMobile(), transGeneralForm.getBcoPin(), transGeneralForm.getnewPin());
                    return mapping.findForward("BCOChangePinResp");
                }



                //check null for all service
                if (!serviceType.equals("107")) {
                    if (!serviceType.equals("108") && !serviceType.equals("110") && !serviceType.equals("109")) {
                        if (bcoMobile == null || bcoMobile.equals("")) //if( transGeneralForm.getServiceType().equals("") || transGeneralForm.getServiceType() ==null)
                        {
                            logger.info("Mobile number");
                            return mapping.findForward("Error");
                        }



                        if (bcoPin == null || bcoPin.equals("")) //if( transGeneralForm.getServiceType().equals("") || transGeneralForm.getServiceType() ==null)
                        {
                            logger.info("PIN");
                            return mapping.findForward("Error");
                        }
                    }//108
                }//107 null

                // null check for  all transaction service
                if (!serviceType.equals("105")) {
                    logger.info("check 105");
                    if (!serviceType.equals("106")) {
                        logger.info("check 106");
                        if (!serviceType.equals("107")) {
                            logger.info("check 107");
                            if (!serviceType.equals("108") && !serviceType.equals("110")) {
                                logger.info("check 108/120");
                                //logger.info("thaneswaran");
                                //logger.info("1"+ srcCUSMob.equals(""));
                                //logger.info("2"+ dstCUSMob.equals(""));
                                //logger.info("3"+ authType.equals(""));
                                //logger.info( "4"+transAMT.equals(""));
                                //logger.info( "5"+channel.equals(""));

                                if (serviceType.equals("001")) {

                                    if (srcCUSMob == null || srcCUSMob.equals("") || transAMT == null || transAMT.equals("") || channel.equals("") || channel == null) {
                                        logger.info("srcCUSMob" + srcCUSMob);
//                                        logger.info("srcCUSPIN" + srcCUSPIN);
                                        logger.info("dstCUSMob" + dstCUSMob);
                                        //   logger.info("authType" + authType);
                                        //    logger.info("isDummy" + isDummy);
                                        logger.info("transAMT" + transAMT);
                                        logger.info("channel" + channel);
                                        return mapping.findForward("Error");
                                    }
                                } else if (serviceType.equals("004")) {

                                    if (srcCUSMob == null || srcCUSMob.equals("") || transAMT == null || transAMT.equals("") || channel.equals("") || channel == null) {
                                        logger.info("srcCUSMob" + srcCUSMob);
//                                        logger.info("srcCUSPIN" + srcCUSPIN);
                                        //   logger.info("dstCUSMob" + dstCUSMob);
                                        //   logger.info("authType" + authType);
                                        //  logger.info("isDummy" + isDummy);
                                        logger.info("transAMT" + transAMT);
                                        logger.info("channel" + channel);

                                        return mapping.findForward("Error");
                                    }
                                } else if (serviceType.equals("009")) {

                                    if (transAMT == null || transAMT.equals("") || channel.equals("") || channel == null) {

                                        //  logger.info("authType" + authType);
                                        //  logger.info("isDummy" + isDummy);
                                        logger.info("transAMT" + transAMT);
                                        logger.info("channel" + channel);

                                        return mapping.findForward("Error");
                                    }
                                } else if (serviceType.equals("008")) {
                                    logger.info("1-008" + srcCUSMob.equals(""));
                                    logger.info("1-008" + srcCUSPIN.equals(""));
                                    // logger.info("2-008" + dstCUSMob.equals(""));
                                    //  logger.info("3-008" + authType.equals(""));
                                    // logger.info("3-008" + isDummy.equals(""));
                                    //   logger.info("4-008" + transAMT.equals(""));
                                    logger.info("5-008" + channel.equals(""));
                                    if (srcCUSMob == null || srcCUSMob.equals("") || srcCUSPIN == null || srcCUSPIN.equals("") || channel.equals("") || channel == null) {
                                        logger.info("srcCUSMob" + srcCUSMob);
//                                        logger.info("srcCUSPIN" + srcCUSPIN);
                                        // logger.info("dstCUSMob" + dstCUSMob);
                                        //  logger.info("authType" + authType);
                                        //logger.info("isDummy" + isDummy);
                                        //  logger.info("transAMT" + transAMT);
                                        logger.info("channel" + channel);


                                        return mapping.findForward("Error");
                                    }
                                } else if (serviceType.equals("005")) {
                                    logger.info("1-005" + srcCUSMob.equals(""));
                                    logger.info("1-005" + srcCUSPIN.equals(""));
                                    //     logger.info("2-005" + dstCUSMob.equals(""));
                                    //  logger.info("3-005" + authType.equals(""));
                                    //   logger.info("3-005" + isDummy.equals(""));
                                    //  logger.info("4-005" + transAMT.equals(""));
                                    logger.info("5-005" + channel.equals(""));
                                    if (srcCUSMob == null || srcCUSMob.equals("") || srcCUSPIN == null || srcCUSPIN.equals("") || channel.equals("") || channel == null) {
                                        logger.info("srcCUSMob" + srcCUSMob);
                                        logger.info("srcCUSPIN" + srcCUSPIN);
                                        //    logger.info("dstCUSMob" + dstCUSMob);
                                        //  logger.info("authType" + authType);
                                        //     logger.info("isDummy" + isDummy);
                                        //   logger.info("transAMT" + transAMT);
                                        logger.info("channel" + channel);

                                        return mapping.findForward("Error");
                                    }

                                } else if (serviceType.equals("109")) {
                                    logger.info("1-005" + managerMobile.equals(""));
                                    logger.info("1-005" + managerPin.equals(""));
                                    //     logger.info("2-005" + dstCUSMob.equals(""));
                                    //  logger.info("3-005" + authType.equals(""));
                                    //   logger.info("3-005" + isDummy.equals(""));
                                    //  logger.info("4-005" + transAMT.equals(""));
                                    logger.info("5-005" + staffMobile.equals(""));
                                    logger.info("5-005" + staffPin.equals(""));

                                    if (managerMobile == null || managerPin.equals("") || staffMobile == null || staffPin.equals("") || channel.equals("") || channel == null) {
                                        logger.info("srcCUSMob" + srcCUSMob);
                                        logger.info("srcCUSPIN" + srcCUSPIN);
                                        //    logger.info("dstCUSMob" + dstCUSMob);
                                        //  logger.info("authType" + authType);
                                        //     logger.info("isDummy" + isDummy);
                                        //   logger.info("transAMT" + transAMT);
                                        logger.info("channel" + channel);

                                        return mapping.findForward("Error");
                                    }

                                } else {
                                    if (srcCUSMob == null || srcCUSMob.equals("") || srcCUSPIN == null || srcCUSPIN.equals("") || transAMT == null || transAMT.equals("") || channel.equals("") || channel == null) {
                                        logger.info("srcCUSMob" + srcCUSMob);
                                        logger.info("srcCUSPIN" + srcCUSPIN);
                                        // logger.info("dstCUSMob" + dstCUSMob);
                                        //    logger.info("authType" + authType);
                                        // logger.info("isDummy" + isDummy);
                                        logger.info("transAMT" + transAMT);
                                        logger.info("channel" + channel);

                                        return mapping.findForward("Error");
                                    }
                                }
                            }//108
                        }// 107
                    }// if 106

                }///if 105


                //check UID &&  Psw && AuthhKey



                //check channel
		/*
		 
                 */

                //BCO Login
                if (serviceType.equals("105")) {

                    logger.info("BCO Login");
                    //String para ="serviceType="+serviceType+"&"+"bcoMobile="+bcoMobile+"&"+"bcoPin="+bcoPin+"";
                    //response.sendRedirect("bcoLogin.do?"+para+"");
                    BCOLoginForm loginForm = new BCOLoginForm();
                    //BCOLoginForm loginForm =(BCOLoginForm) form;
                    loginForm.setServiceType(serviceType);
                    loginForm.setBcoMobile(bcoMobile);
                    loginForm.setBcoPin(bcoPin);
                    loginForm.setSysMacID(sysMacID);
//                    logger.info("BCo pin   " + loginForm.getBcoPin());

                    //return mapping.findForward("login"); 
                    String para = formRequestParams(transGeneralForm);
                    RequestDispatcher rd = request.getRequestDispatcher("/bcoLogin.do?" + para + "");
//                    System.out.println("BcoRequest: "+org.apache.commons.io.IOUtils.toString(request.getInputStream()));
                    rd.forward(request, response);
                } //Customer details
                else if (serviceType.equals("106")) {

                    //service=106&cusMobileNo=1111003861&bcoMobile=8885588706&bcoPin=1234
                    logger.info("Customer Details");
                    //String para ="service="+serviceType+"&"+"bcoMobile="+bcoMobile+"&"+"bcoPin="+bcoPin+"&"+"cusMobileNo="+cusMobileNo+"";
                    //response.sendRedirect("customer_details.do?"+para+"");
//				return mapping.findForward("customer_details"); 
                    String para = formRequestParams(transGeneralForm);
                    RequestDispatcher rd = request.getRequestDispatcher("/customer_details.do?" + para + "");
                    rd.forward(request, response);

                } //staff Login
                else if (serviceType.equals("107")) {
                    logger.info("Staff Login");
                    if (staffMobile == null || staffMobile.equals("")) //if( transGeneralForm.getServiceType().equals("") || transGeneralForm.getServiceType() ==null)
                    {
                        logger.info("Staff Mobile number");
                        return mapping.findForward("Error");
                    }

                    if (staffPin == null || staffPin.equals("")) //if( transGeneralForm.getServiceType().equals("") || transGeneralForm.getServiceType() ==null)
                    {
                        logger.info("Staff PIN");
                        return mapping.findForward("Error");
                    }
                    //String para ="serviceType="+serviceType+"&"+"staffMobile="+bcoMobile+"&"+"staffPin="+bcoPin+"";
                    //response.sendRedirect("bcoLogin.do?"+para+"");
                    StaffLoginForm loginForm = new StaffLoginForm();
                    //BCOLoginForm loginForm =(BCOLoginForm) form;
                    loginForm.setServiceType(serviceType);

                    loginForm.setStaffMobile(staffMobile);
                    loginForm.setStaffPin(staffPin);
                    logger.info("Trans Staff pin  : " + loginForm.getStaffPin());
                    logger.info("trans Staff MOB   :" + loginForm.getStaffMobile());


                    //request.getRequestDispatcher("/servlet/com.uniphore.action"+"BCOLoginAction").forward(request, response);
                    //return mapping.findForward("stafflogin"); 
                    //  String para = formRequestParams(transGeneralForm);
                    String para = "serviceType=" + transGeneralForm.getServiceType() + "&staffMobile=" + transGeneralForm.getStaffMobile() + "&staffPin=" + transGeneralForm.getStaffPin();
                    System.out.println("Para:" + para);
                    RequestDispatcher rd = request.getRequestDispatcher("/staffLogin.do?" + para + "");
                    rd.forward(request, response);

                } //FS registration
                else if (serviceType.equals("109")) {
                    logger.info("FS registration");
                    if (staffMobile == null || staffPin == null || transGeneralForm.getManagerMobile() == null || transGeneralForm.getManagerPin() == null || transGeneralForm.getFingerPrint() == null) {

                        return mapping.findForward("Error");
                    }
                    String para = "serviceType=" + transGeneralForm.getServiceType() + "&managerMobile=" + transGeneralForm.getManagerMobile() + "&managerPin=" + transGeneralForm.getManagerPin() + "&staffMobile=" + transGeneralForm.getStaffMobile() + "&staffPin=" + transGeneralForm.getStaffPin() + "&fingerPrint=" + new String(Base64.encode(transGeneralForm.getFingerPrint().getBytes()));
                    System.out.println("Para:" + para);
                    RequestDispatcher rd = request.getRequestDispatcher("/fsRegistration.do?" + para + "");
                    rd.forward(request, response);
                } //CUS FP registeration
                else if (serviceType.equals("108")) {


                    logger.info("CUS FP Registration");
                    if (cusMobileNo == null || cusMobileNo.equals("")) //if( transGeneralForm.getServiceType().equals("") || transGeneralForm.getServiceType() ==null)
                    {
                        logger.info("cusMobileNo number");
                        return mapping.findForward("Error");
                    }
                    if (regFPFlag == null || regFPFlag.equals("")) //if( transGeneralForm.getServiceType().equals("") || transGeneralForm.getServiceType() ==null)
                    {
                        logger.info("Flag");
                        return mapping.findForward("Error");
                    }
                    if (!regFPFlag.equalsIgnoreCase("yes")) //if( transGeneralForm.getServiceType().equals("") || transGeneralForm.getServiceType() ==null)
                    {
                        if (!regFPFlag.equalsIgnoreCase("no")) {
                            logger.info("Flag");
                            return mapping.findForward("Error32");
                        }
                    }
                    CustomerFPRegForm loginForm = new CustomerFPRegForm();
                    //BCOLoginForm loginForm =(BCOLoginForm) form;
                    loginForm.setServiceType(serviceType);
                    loginForm.setCusMobileNo(cusMobileNo);
                    //return mapping.findForward("cusFPRegtran"); 

                    String para = formRequestParams(transGeneralForm);
                    RequestDispatcher rd = request.getRequestDispatcher("/cusFPRegtran.do?" + para + "");
                    rd.forward(request, response);
                } //CUS_FP_REG_WITH_PIN
                else if (serviceType.equals("110")) {


                    logger.info("CUS FP Registration with PIN");
                    if (cusMobileNo == null || cusMobileNo.equals("")) //if( transGeneralForm.getServiceType().equals("") || transGeneralForm.getServiceType() ==null)
                    {
                        logger.info("cusMobileNo number is missing");
                        return mapping.findForward("Error");
                    }
                    if (regFPFlag == null || regFPFlag.equals("")) //if( transGeneralForm.getServiceType().equals("") || transGeneralForm.getServiceType() ==null)
                    {
                        logger.info("regFlag is missing");
                        return mapping.findForward("Error");
                    }/*
                     if (!regFPFlag.equalsIgnoreCase("yes")) //if( transGeneralForm.getServiceType().equals("") || transGeneralForm.getServiceType() ==null)
                     {
                     if (!regFPFlag.equalsIgnoreCase("no")) {
                     logger.info("Flag");
                     return mapping.findForward("Error32");
                     }
                     }*/
                    CustomerFPRegWithPINForm loginForm = new CustomerFPRegWithPINForm();
                    //BCOLoginForm loginForm =(BCOLoginForm) form;
                    loginForm.setServiceType(serviceType);
                    loginForm.setCusMobileNo(cusMobileNo);
                    loginForm.setCusPin(srcCUSPIN);

                    //return mapping.findForward("cusFPRegWithPINtran"); 
                    String para = formRequestParams(transGeneralForm);
                    para = para + "&regFPFlag=" + transGeneralForm.getRegFPFlag();

                    RequestDispatcher rd = request.getRequestDispatcher("/cusFpRegWithPin.do?" + para + "");
                    rd.forward(request, response);

                } //Bco reg
                else if (serviceType.equals("101")) {

                    //service=106&cusMobileNo=1111003861&bcoMobile=8885588706&bcoPin=1234
                    //http://10.7.139.13:8080/SUBKTPGATEWAY/BCORegistration.do?staffMobile=<Staff Mobile>&staffPin=<Staff pin>&service=101&bcoMobile=<BCO Mobile>&bcoPin=<BCO PIN>
                    logger.info("BCO Reg");
                    //String para ="service="+serviceType+"&"+"bcoMobile="+bcoMobile+"&"+"bcoPin="+bcoPin+"&"+"staffMobile="+staffMobile+"&"+"staffPin="+staffPin+"";
                    //response.sendRedirect("BCORegistration.do?"+para+"");
                    String para = formRequestParams(transGeneralForm);
                    RequestDispatcher rd = request.getRequestDispatcher("/BCORegistration.do?" + para + "");
                    rd.forward(request, response);

                } //balance Enquiry
                else if (serviceType.equals("005")) {
                    if (!channel.equalsIgnoreCase("IVR")) {
                        if (!channel.equalsIgnoreCase("WEB")) {
                            if (!channel.equalsIgnoreCase("GPRS")) {
                                return mapping.findForward("Invalid_Channel");
                            }
                        }
                    }

                    logger.info("Balance Enquiry");
                    //String para ="serviceType="+serviceType+"&"+"bcoMobile="+bcoMobile+"&"+"bcoPin="+bcoPin+"&"+"srcCUSMob="+srcCUSMob+"&"+"srcCUSPIN="+srcCUSPIN+"&"+"dstCUSMob="+dstCUSMob+"&"+"authType="+authType+"&"+"isDummy="+isDummy+"&"+"transAMT="+transAMT+"&"+"channel="+channel+"";
                    //response.sendRedirect("baltransfrom.do?"+para+"");
                    //return mapping.findForward("Bal"); 
                    String para = formRequestParams(transGeneralForm);
                    RequestDispatcher rd = request.getRequestDispatcher("/baltransfrom.do?" + para + "");
                    rd.forward(request, response);


                } //Mini Statement
                else if (serviceType.equals("008")) {

                    if (!channel.equalsIgnoreCase("IVR")) {
                        if (!channel.equalsIgnoreCase("WEB")) {
                            if (!channel.equalsIgnoreCase("GPRS")) {
                                return mapping.findForward("Invalid_Channel");
                            }
                        }
                    }



                    //String para ="serviceType="+serviceType+"&"+"bcoMobile="+bcoMobile+"&"+"bcoPin="+bcoPin+"&"+"srcCUSMob="+srcCUSMob+"&"+"srcCUSPIN="+srcCUSPIN+"&"+"dstCUSMob="+dstCUSMob+"&"+"authType="+authType+"&"+"isDummy="+isDummy+"&"+"transAMT="+transAMT+"&"+"channel="+channel+"";
                    //response.sendRedirect("minitransfrom.do?"+para+"");
                    //	return mapping.findForward("Mini"); 
                    String para = formRequestParams(transGeneralForm);
                    RequestDispatcher rd = request.getRequestDispatcher("/minitransfrom.do?" + para + "");
                    rd.forward(request, response);

                } //Deposit
                else if (serviceType.equals("001")) {

                    logger.info("Deposit");
                    if (srcCUSMob == null) //if( transGeneralForm.getServiceType().equals("") || transGeneralForm.getServiceType() ==null)
                    {
                        //logger.info("Service type Check for null");
                        return mapping.findForward("Error");
                    }

                    String para = formRequestParams(transGeneralForm);
                    RequestDispatcher rd = request.getRequestDispatcher("/Deposit.do?" + para + "");
                    rd.forward(request, response);
                    //response.sendRedirect("Deposit.do?"+para+"");

                    //RequestDispatcher rd=  request.getRequestDispatcher("/Deposit.do");
//                                return mapping.findForward("Deposit"); 


                } //Withdrawal
                else if (serviceType.equals("002")) {
                    if (bcoMobile == null || bcoMobile.equalsIgnoreCase("") || bcoPin == null || transAMT == null || srcCUSPIN == null || srcCUSMob == null) //if( transGeneralForm.getServiceType().equals("") || transGeneralForm.getServiceType() ==null)
                    {
                        logger.info("Service type Check for null");
                        return mapping.findForward("Error");
                    }

                    logger.info("withdrawal");
                    //String para ="serviceType="+serviceType+"&"+"bcoMobile="+bcoMobile+"&"+"bcoPin="+bcoPin+"&"+"srcCUSMob="+srcCUSMob+"&"+"srcCUSPIN="+srcCUSPIN+"&"+"dstCUSMob="+dstCUSMob+"&"+"authType="+authType+"&"+"isDummy="+isDummy+"&"+"transAMT="+transAMT+"&"+"channel="+channel+"";
                    //response.sendRedirect("WithDrawal.do?"+para+"");
                    //return mapping.findForward("WithDrawal"); 

                    String para = formRequestParams(transGeneralForm);
                    RequestDispatcher rd = request.getRequestDispatcher("/WithDrawal.do?" + para + "");
                    rd.forward(request, response);


                } //Acc to Acc
                else if (serviceType.equals("003")) {
                    if (bcoMobile == null || bcoPin == null || transAMT == null || srcCUSPIN == null || srcCUSMob == null || dstCUSMob == null) //if( transGeneralForm.getServiceType().equals("") || transGeneralForm.getServiceType() ==null)
                    {
                        logger.info("Service type Check for null");
                        return mapping.findForward("Error");
                    }

                    logger.info("Acc to ACC");
                    //String para ="serviceType="+serviceType+"&"+"bcoMobile="+bcoMobile+"&"+"bcoPin="+bcoPin+"&"+"srcCUSMob="+srcCUSMob+"&"+"srcCUSPIN="+srcCUSPIN+"&"+"dstCUSMob="+dstCUSMob+"&"+"authType="+authType+"&"+"isDummy="+isDummy+"&"+"transAMT="+transAMT+"&"+"channel="+channel+"";
                    //response.sendRedirect("FundTransfer.do?"+para+"");
                    //return mapping.findForward("FundTransfer"); 

                    String para = formRequestParams(transGeneralForm);
                    RequestDispatcher rd = request.getRequestDispatcher("/FundTransfer.do?" + para + "");
                    rd.forward(request, response);

                } //Oxigen
                else if (serviceType.equals("004")) {
                    if (bcoMobile == null || bcoPin == null || transAMT == null || srcCUSMob == null) //if( transGeneralForm.getServiceType().equals("") || transGeneralForm.getServiceType() ==null)
                    {
                        logger.info("Service type Check for null");
                        return mapping.findForward("Error");
                    }

                    logger.info("OXIGEN");
                    //String para ="serviceType="+serviceType+"&"+"bcoMobile="+bcoMobile+"&"+"bcoPin="+bcoPin+"&"+"srcCUSMob="+srcCUSMob+"&"+"srcCUSPIN="+srcCUSPIN+"&"+"dstCUSMob="+dstCUSMob+"&"+"authType="+authType+"&"+"isDummy="+isDummy+"&"+"transAMT="+transAMT+"&"+"channel="+channel+"";
                    //response.sendRedirect("OxigenETop.do?"+para+"");
                    //return mapping.findForward("oxi"); 
                    String para = formRequestParams(transGeneralForm);
                    RequestDispatcher rd = request.getRequestDispatcher("/OxigenETop.do?" + para + "");
                    rd.forward(request, response);
                } //OXI-DTH
                else if (serviceType.equals("009")) {
                    if (bcoMobile == null || bcoPin == null || transAMT == null) //if( transGeneralForm.getServiceType().equals("") || transGeneralForm.getServiceType() ==null)
                    {
                        logger.info("Service type Check for null");
                        return mapping.findForward("Error");
                    }

                    logger.info("OXIGEN-DTH");
                    //String para ="serviceType="+serviceType+"&"+"bcoMobile="+bcoMobile+"&"+"bcoPin="+bcoPin+"&"+"srcCUSMob="+srcCUSMob+"&"+"srcCUSPIN="+srcCUSPIN+"&"+"dstCUSMob="+dstCUSMob+"&"+"authType="+authType+"&"+"isDummy="+isDummy+"&"+"transAMT="+transAMT+"&"+"channel="+channel+"&subscrID=" + subscrID+"&servicePro=" + servicePro+"";
                    //response.sendRedirect("OxigenETop.do?"+para+"");
                    //return mapping.findForward("oxidth"); 
                    String para = formRequestParams(transGeneralForm);
                    para += "&subscrID=" + Base64Coder.encodeString(subscrID) + "&servicePro=" + Base64Coder.encodeString(servicePro);
                    RequestDispatcher rd = request.getRequestDispatcher("/OxigenDTH.do?" + para + "");
                    rd.forward(request, response);

                } //Default
                else {
                    logger.info("Invalid Type");
                    return mapping.findForward("Invalid_ServiceType");
                }
                //   return mapping.findForward(serviceType);
                return mapping.findForward("");
            } //try
            catch (Exception ex) {
                //ExceptionManager.handleDAOException(this.getClass(), ex);

                logger.error("ERROR Main server page  :: " + ex.getMessage());
                return mapping.findForward("Error");

            } finally {
                //not require for main module 	
            }

        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return mapping.findForward("Error");
        }
//        finally {
//            logger.info("Sessions in static before close:" + StaticClass.UIDMAP);
//            if(cusMobileNo!=null)StaticClass.UIDMAP.remove(cusMobileNo);
//            logger.info("Sessions in static after close:" + StaticClass.UIDMAP);
//        }

    }

    public String formRequestParams(TransactionForm transForm) {

        String serviceType = null;
        String urlPassword = null;
        String urlUserName = null;
        String urlAuthKey = null;
        String bcoMobile = null;
        String bcoPin = null;
        String cusMobileNo = null;
        String staffMobile = null;
        String staffPin = null;
        String srcCUSMob = null;
        String srcCUSPIN = null;
        String dstCUSMob = null;
        String authType = null;
        String isDummy = null;
        String transAMT = null;
        String channel = null;
        String regFPFlag = null;
        String subscrID = null;
        String servicePro = null;
        String fp = null;
        String cusPin = null;
        String sysMacID = null;
        sysMacID=transForm.getSysMacID();
        if (transForm.getServiceType() == null) {
            serviceType = "";
        } else {
            serviceType = transForm.getServiceType();
        }

        if (transForm.getBcoMobile() == null) {
            bcoMobile = "";
        } else {
            bcoMobile = transForm.getBcoMobile();
        }

        if (transForm.getBcoPin() == null) {
            bcoPin = "";
        } else {
            bcoPin = transForm.getBcoPin();
        }

        if (transForm.getCusMobileNo() == null) {
            cusMobileNo = "";
        } else {
            cusMobileNo = transForm.getCusMobileNo();
        }

        if (transForm.getSrcCUSMob() == null) {
            srcCUSMob = "";
        } else {
            srcCUSMob = transForm.getSrcCUSMob();
        }

        if (transForm.getSrcCUSPIN() == null) {
            srcCUSPIN = "";
        } else {
            srcCUSPIN = transForm.getSrcCUSPIN();
        }

        if (transForm.getDstCUSMob() == null) {
            dstCUSMob = "";
        } else {
            dstCUSMob = transForm.getDstCUSMob();
        }

        if (transForm.getAuthType() == null) {
            authType = "";
        } else {
            authType = transForm.getAuthType();
        }

        if (transForm.getTransAMT() == null) {
            transAMT = "";
        } else {
            transAMT = transForm.getTransAMT();
        }

        if (transForm.getIsDummy() == null) {
            isDummy = "";
        } else {
            isDummy = transForm.getIsDummy();
        }

        if (transForm.getChannel() == null) {
            channel = "";
        } else {
            channel = transForm.getChannel();
        }

        if (transForm.getStaffMobile() == null) {
            staffMobile = "";
        } else {
            staffMobile = transForm.getStaffMobile();
        }

        if (transForm.getStaffPin() == null) {
            staffPin = "";
        } else {
            staffPin = transForm.getStaffPin();
        }

        if (transForm.getRegFPFlag() == null) {
            regFPFlag = "";
        } else {
            regFPFlag = transForm.getRegFPFlag();
        }

        if (transForm.getSubscrID() == null) {
            subscrID = "";
        } else {
            subscrID = transForm.getSubscrID();
        }

        if (transForm.getServicePro() == null) {
            servicePro = "";
        } else {
            servicePro = transForm.getServicePro();
        }

        if (transForm.getFingerPrint() == null) {
            fp = "";
        } else {
            fp = transForm.getFingerPrint();
        }

        if (transForm.getCusPin() == null) {
            cusPin = "";
        } else {
            cusPin = transForm.getCusPin();
        }

        if (transForm.getRegFPFlag() == null) {
            regFPFlag = "";
        } else {
            regFPFlag = transForm.getRegFPFlag();
        }
        String params = "serviceType=" + (serviceType) + "&"
                + "bcoMobile=" + (bcoMobile) + "&"
                + "bcoPin=" + (bcoPin) + "&"
                + "cusMobileNo=" + (cusMobileNo) + "&"
                + "srcCUSMob=" + (srcCUSMob) + "&"
                + "srcCUSPIN=" + (srcCUSPIN) + "&"
                + "dstCUSMob=" + (dstCUSMob) + "&"
                + "isDummy=" + (isDummy) + "&"
                + "transAMT=" + (transAMT) + "&"
                                + "fingerPrint=" + new String(Base64.encode(fp.getBytes()) )+ "&"
//                + "fingerPrint=" + (fp) + "&"
                + "channel=" + (channel) + "&"
                + "regFPFlag=" + (regFPFlag) + "&"
                + "cusPin=" + cusPin + "&"
                + "sysMacID=" + sysMacID;
//        System.out.println("Reguest paramters:" + params);
        return params;
    }

  /*  public String formRequestParams2(TransactionForm transForm) {

        String serviceType = null;
        String urlPassword = null;
        String urlUserName = null;
        String urlAuthKey = null;
        String bcoMobile = null;
        String bcoPin = null;
        String cusMobileNo = null;
        String staffMobile = null;
        String staffPin = null;
        String srcCUSMob = null;
        String srcCUSPIN = null;
        String dstCUSMob = null;
        String authType = null;
        String isDummy = null;
        String transAMT = null;
        String channel = null;
        String regFPFlag = null;
        String subscrID = null;
        String servicePro = null;
        String fp = null;
        String cusPin = null;

        if (transForm.getServiceType() == null) {
            serviceType = "";
        } else {
            serviceType = transForm.getServiceType();
        }

        if (transForm.getBcoMobile() == null) {
            bcoMobile = "";
        } else {
            bcoMobile = transForm.getBcoMobile();
        }

        if (transForm.getBcoPin() == null) {
            bcoPin = "";
        } else {
            bcoPin = transForm.getBcoPin();
        }

        if (transForm.getCusMobileNo() == null) {
            cusMobileNo = "";
        } else {
            cusMobileNo = transForm.getCusMobileNo();
        }

        if (transForm.getSrcCUSMob() == null) {
            srcCUSMob = "";
        } else {
            srcCUSMob = transForm.getSrcCUSMob();
        }

        if (transForm.getSrcCUSPIN() == null) {
            srcCUSPIN = "";
        } else {
            srcCUSPIN = transForm.getSrcCUSPIN();
        }

        if (transForm.getDstCUSMob() == null) {
            dstCUSMob = "";
        } else {
            dstCUSMob = transForm.getDstCUSMob();
        }

        if (transForm.getAuthType() == null) {
            authType = "";
        } else {
            authType = transForm.getAuthType();
        }

        if (transForm.getTransAMT() == null) {
            transAMT = "";
        } else {
            transAMT = transForm.getTransAMT();
        }

        if (transForm.getIsDummy() == null) {
            isDummy = "";
        } else {
            isDummy = transForm.getIsDummy();
        }

        if (transForm.getChannel() == null) {
            channel = "";
        } else {
            channel = transForm.getChannel();
        }

        if (transForm.getStaffMobile() == null) {
            staffMobile = "";
        } else {
            staffMobile = transForm.getStaffMobile();
        }

        if (transForm.getStaffPin() == null) {
            staffPin = "";
        } else {
            staffPin = transForm.getStaffPin();
        }

        if (transForm.getRegFPFlag() == null) {
            regFPFlag = "";
        } else {
            regFPFlag = transForm.getRegFPFlag();
        }

        if (transForm.getSubscrID() == null) {
            subscrID = "";
        } else {
            subscrID = transForm.getSubscrID();
        }

        if (transForm.getServicePro() == null) {
            servicePro = "";
        } else {
            servicePro = transForm.getServicePro();
        }

        if (transForm.getFingerPrint() == null) {
            fp = "";
        } else {
            fp = transForm.getFingerPrint();
        }

        if (transForm.getCusPin() == null) {
            cusPin = "";
        } else {
            cusPin = transForm.getCusPin();
        }

        if (transForm.getRegFPFlag() == null) {
            regFPFlag = "";
        } else {
            regFPFlag = transForm.getRegFPFlag();
        }
        String params = "serviceType=" + (serviceType) + "&"
                + "bcoMobile=" + (bcoMobile) + "&"
                + "bcoPin=" + (bcoPin) + "&"
                + "cusMobileNo=" + (cusMobileNo) + "&"
                + "srcCUSMob=" + (srcCUSMob) + "&"
                + "srcCUSPIN=" + (srcCUSPIN) + "&"
                + "dstCUSMob=" + (dstCUSMob) + "&"
                + "isDummy=" + (isDummy) + "&"
                + "transAMT=" + (transAMT) + "&"
                + "fingerPrint=" + new String(Base64.encode(fp.getBytes())) + "&"
                //                  + "fingerPrint=" + (fp)+ "&"
                + "channel=" + (channel) + "&"
                + "regFPFlag=" + (regFPFlag) + "&"
                + "cusPin=" + cusPin;
//        System.out.println("Reguest paramters:" + params);
        return params;
    }*/
}
