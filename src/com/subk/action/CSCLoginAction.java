/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.CSCProfileDao;
import com.subk.dao.FloatAccessUsersDao;
import com.subk.dao.HibernateDAO;
import com.subk.dao.TransactionDao;
import com.subk.util.ParseInputStream;
import com.subk.util.VersionCompare;
import com.subk.validator.TransactionValidator;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.forms.BCOFloatForm;
import com.uniphore.log.Log;
import com.uniphore.util.ResourceBundleObject;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.ResourceBundle;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
 *
 * @author Ramakrishna
 */
public class CSCLoginAction extends Action {

    Logger logger = new Log().getLogger(CSCLoginAction.class);

    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
        logger.info("############  CSC login ########");
        String cscMobile = null;
        String password = null;
        String ubiVersion=null;
        String result = null;
        PrintWriter out = null;

        try {

            out = response.getWriter();
            try {
                HashMap<String, String> map = new ParseInputStream().parseByDom(request.getInputStream());
                cscMobile = map.get("CSCMOBILE");
                cscMobile = Base64Coder.decodeString(cscMobile);
                logger.info("CSC Mobile:" + cscMobile);
                password = map.get("PASSWORD");
                System.out.println("Password:" + password);
                password = Base64Coder.decodeString(password);
                ubiVersion = map.get("UBIVERSION");
                if(ubiVersion!=null)
                ubiVersion = Base64Coder.decodeString(ubiVersion);
                logger.info("UBI Version:" + ubiVersion);

            } catch (Exception e) {
                logger.error("Exception while decoding input data:" + e.getMessage());
                result = formResponse("S5", "Invalid input Data");
                out.print(result);
                return mapping.findForward("");
            }

            if (cscMobile == null || password == null) {
                logger.info("Paramer missing");
                result = formResponse("S5", "Paramer missing");
                out.print(result);
                return mapping.findForward("");
            }

            CSCProfileDao loginDao = new CSCProfileDao(cscMobile, password);
            if (!loginDao.isUserExist()) {
                logger.info("User not found");
                result = formResponse("S5", "Invalid CSC");
                out.print(result);
                return mapping.findForward("");
            }

            if (!loginDao.isActive()) {
                logger.info("User not found");
                result = formResponse("S5", "User not found");
                out.print(result);
                return mapping.findForward("");
            }
            String cscBank=loginDao.getBCOBank(cscMobile);
            String serverUbiVersion=null;
            try{
                ResourceBundle rb = ResourceBundleObject.getInstance();
                 serverUbiVersion = rb.getString("UBI_Version");
            }catch(Exception e){
                e.printStackTrace();
            }
            if("UBI".equalsIgnoreCase(cscBank)){
                boolean isValidVersion=true;
                int versionFlag=new VersionCompare().compare(ubiVersion, serverUbiVersion);
                if(versionFlag!=-1){
                    if(versionFlag==1||versionFlag==0){
                    }else
                        isValidVersion=false;
                }else{
                    logger.info("Version format is unrecognized");
                    result = formResponse("S5", "Version format is unrecognized");
                    out.print(result);
                    return mapping.findForward("");
                }
                if(!isValidVersion){
                    logger.info("This Is old version,please update to new Version ");
                    result = formResponse("S5", "This Is old version,please update to new Version");
                    out.print(result);
                    return mapping.findForward("");
                }
            }
            long cscId = loginDao.getBcoId(cscMobile);
            logger.info("CSC Id:"+ cscId);
            String cscName = loginDao.getBCOName(cscMobile);
            logger.info("CSC Name:"+cscName);
            int timeInterval = 0;//loginDao.getBcoTimeInterval(cscMobile);
            logger.info("Tracking Time Interval:"+timeInterval);
            HibernateDAO hDao = new HibernateDAO();
            BCOFloatForm floatForm = (BCOFloatForm) hDao.loadObject(BCOFloatForm.class, cscId);
            float cFloat = floatForm.getCurrentFloatAmount();

            result = formResponse("00", "SUCCESS", (int)cscId, cscName, cFloat,timeInterval);
            out.print(result);

            loginDao.closeDBConnections();
            hDao.closeDBConnections();

            return mapping.findForward("");


        } catch (Exception e) {
            logger.error("Ex in execute():" + e.getMessage());
            result = formResponse("S5", "Unable to process request");
            out.print(result);
            return mapping.findForward("");

        } finally {
            logger.info("-------- END  ---------");
        }
    }

    public String formResponse(String status, String reason) {
        String resp = "";
        resp += "<SUBK>";
        resp += "<STATUS>" + status + "</STATUS>";
        resp += "<REASON>" + reason + "</REASON>";
        resp += "</SUBK>";
        logger.info("Final Response:" + resp);
        return resp;
    }

    public String formResponse(String status, String reason, int cscId, String cscName, float cFloat,int timeInterval) {
        String resp = "";
        resp += "<SUBK>";
        resp += "<STATUS>" + status + "</STATUS>";
        resp += "<REASON>" + reason + "</REASON>";
        resp += "<CSCID>" + cscId + "</CSCID>";
        resp += "<CSCNAME>" + cscName + "</CSCNAME>";
        resp += "<CURRENTFLOAT>" + cFloat + "</CURRENTFLOAT>";
        resp += "<TIMEINTERVAL>" + timeInterval + "</TIMEINTERVAL>";
        resp += "</SUBK>";
        logger.info("Final Response:" + resp);
        return resp;
    }
}
