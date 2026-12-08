/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.FS_TransactionDao;
import com.subk.form.FS_TransactionForm;
import com.subk.util.FS_TransactionUtil;
import com.subk.util.ParseInputStream;
import com.subk.util.VersionCompare;
import com.subk.validator.FieldStaffValidator;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.log.Log;
import com.uniphore.util.ResourceBundleObject;
import java.io.InputStream;
import java.util.HashMap;
import java.util.ResourceBundle;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
 *
 * @author Ramakrishna-IT
 */
public class FS_LoginAction extends org.apache.struts.action.Action {

    /* forward name="success" path="" */
    private static final String RESPONSE = "response";
    Log log = new Log();
    Logger logger = null;

    /**
     * This is the action called from the Struts framework.
     *
     * @param mapping The ActionMapping used to select this instance.
     * @param form The optional ActionForm bean for this request.
     * @param request The HTTP Request we are processing.
     * @param response The HTTP Response we are processing.
     * @throws java.lang.Exception
     * @return
     */
    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger = log.getLogger(FS_LoginAction.class);
        logger.info("##############-- FieldStaff Login --##############");
        String status = "";
        String reason = "";
        String fsID = "";
        String fsPin = "";
        String imeiNumber = "";
        String simNo = "";
        String ubiVersion=null;

//        System.out.println("1");
        FS_TransactionForm fstf = (FS_TransactionForm) form;
//        System.out.println("2");
        FieldStaffValidator fieldStaffProfileValidator = new FieldStaffValidator();
//        System.out.println("3");
        FS_TransactionUtil fstu = new FS_TransactionUtil();
//        System.out.println("4");
        try {
            try {
                InputStream is = request.getInputStream();

//               System.out.println("InputStram obj:"+is);
//               logger.info("InputStram obj:"+is);

                ParseInputStream pis = new ParseInputStream();
                HashMap hm = pis.parseByDom(is);
                fstf.initializeParameters(hm);
                fsID = fstf.getFsID();
                fsPin = fstf.getFsPin();
                imeiNumber = fstf.getImeiNo();
                simNo = fstf.getSimNo();
                ubiVersion=String.valueOf(hm.get("UBIVERSION"));
                if (ubiVersion != null) {
                    ubiVersion = Base64Coder.decodeString(ubiVersion);
                }
                logger.info("UBI Version:" + ubiVersion);
                logger.info("FieldStaff ID:" + fsID);
                logger.info("FieldStaff Pin:" + fsPin);
                logger.info("FieldStaff IMEI Number:" + imeiNumber);
                logger.info("FieldStaff SIM No:" + simNo);
            } catch (Exception e) {
                logger.error("Exception:" + e.getMessage());
                status = "S5";
                reason = "Pass all parameters";
                return mapping.findForward(RESPONSE);
            }

            if (fsID == null || fsPin == null || imeiNumber == null || simNo == null) {
                status = "S5";
                reason = "Pass all input parameters";
                return mapping.findForward(RESPONSE);
            }


            if (!fieldStaffProfileValidator.validateFieldStaffProfile(fsID, fsPin, imeiNumber, simNo)) {
                status = fieldStaffProfileValidator.getStatus();
                reason = fieldStaffProfileValidator.getReason();
                return mapping.findForward(RESPONSE);
            } else {
                String designation=fieldStaffProfileValidator.getDesignation();
                String serverUbiVersion=null;
                try{
                    ResourceBundle rb = ResourceBundleObject.getInstance();
                     serverUbiVersion = rb.getString("UBI_Version");
                }catch(Exception e){
                    e.printStackTrace();
                }
//                if("FX".equalsIgnoreCase(designation)){
//                    boolean isValidVersion=true;
//                    int versionFlag=new VersionCompare().compare(ubiVersion, serverUbiVersion);
//                    if(versionFlag!=-1){
//                        if(versionFlag==1||versionFlag==0){
//                        }else
//                            isValidVersion=false;
//                    }else{
//                        logger.info("Version format is unrecognized");
//                        status = "S5";
//                        reason = "Version format is unrecognized";
//                        return mapping.findForward(RESPONSE);
//                    }
//                    if(!isValidVersion){
//                        logger.info("This Is old version,please update to new Version ");
//                        status = "S5";
//                        reason = "This Is old version,please update to new Version";
//                        return mapping.findForward(RESPONSE);
//                    }
//                }
                FS_TransactionDao fsDao = new FS_TransactionDao();
                try {
                    fstu.setFSProfileDetails(fstf);
                    fstu.setFSFloatDetails(fstf);

                    String serviceList = fsDao.findListOfServicesMappedFS(Integer.parseInt(fsID));
                    logger.info("Services List:" + serviceList);
                    fstf.setServicesList(serviceList);
                    String bcoIds = fsDao.findListOfBcsMappedToFS(Integer.parseInt(fsID));
                    logger.info("BCO ids mapped this FS:" + bcoIds);
                    fstf.setBcoIDs(bcoIds);
                } catch (Exception e) {
                    logger.error("Ex:" + e.getMessage());
                } finally {
                    fsDao.closeDBConnections();
                }
                status = "00";
                reason = "SUCCESS";
                return mapping.findForward(RESPONSE);
            }
        } catch (Exception e) {
            status = "S5";
            reason = "Unable to process. Please try again";
            logger.error(reason);
            logger.error(e.getMessage());
            return mapping.findForward(RESPONSE);
        } finally {
            fstf.setStatus(status);
            fstf.setReason(reason);
            fieldStaffProfileValidator.closeDBConnections();
            logger.info("Final Response:" + reason);
            logger.info("--------------End -------------");

        }
    }
}
