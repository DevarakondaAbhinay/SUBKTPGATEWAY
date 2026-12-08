/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.google.gson.Gson;
import com.subk.core.AndroidVersionDetailsResponse;
import com.subk.core.SendOtpRequest;
import com.subk.core.SendOtpResponse;
import com.subk.dao.BCOProfileDao;
import com.subk.dao.VersionControlDao;
import com.subk.sperry.SendOTP_API_Response;
import com.subk.sperry.SperryAPIService;
import com.subk.sperry.SperryAPIServiceImpl;
import com.subk.util.MyException;
import com.uniphore.util.ResourceBundleObject;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.Date;
import java.util.HashMap;
import java.util.ResourceBundle;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

/**
 *
 * @author suresh
 */
public class VersionControlAPIAction extends DispatchAction{
    private Logger logger = Logger.getLogger(VersionControlAPIAction.class);
    
    public ActionForward getCurrentAndroidVersionDetails(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## VersionControlAPIAction getCurrentAndroidVersionDetails  #########  ");
        PrintWriter out = null;
        VersionControlDao versionControlDao=null;
        AndroidVersionDetailsResponse versionDetailsResponse=new AndroidVersionDetailsResponse();
        try{
            out = response.getWriter();
            
            versionControlDao = new VersionControlDao();
            HashMap map=versionControlDao.getCurrentAndroidVersionDetails();
            
            if(map!=null && !map.isEmpty()) {    
                versionDetailsResponse.setVersionCode((String) map.get("versionCode"));
                versionDetailsResponse.setVersionName((String) map.get("versionName"));
                versionDetailsResponse.setVisibleVersionName((String) map.get("visibleVersionName"));
                versionDetailsResponse.setActive((Boolean) map.get("active"));
                versionDetailsResponse.setCreatedDateTime((Date)map.get("createdDateTime"));
                versionDetailsResponse.setIsMandatory((Boolean) map.get("is_mandatory"));
            }else {
		logger.error("No CurrentAndroidVersionDetails Found");
                versionDetailsResponse.setStatus("S5");
                versionDetailsResponse.setReason("No CurrentAndroidVersionDetails Found");
            }
            out.print(new Gson().toJson(versionDetailsResponse));
            return mapping.findForward("");
        }
        catch (org.hibernate.ObjectNotFoundException obj) {
            logger.error("Error:" + MyException.getExceptionLog(obj));
//            finalResp = xmlGen.response("S5", "No Account Found for A/c No:"+accountNo);
            versionDetailsResponse.setStatus("S5");
            versionDetailsResponse.setReason(MyException.getExceptionLog(obj));
            out.print(new Gson().toJson(versionDetailsResponse));
            return mapping.findForward("");
        }catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
//            finalResp = xmlGen.response("S5", "Unable to process request");
            versionDetailsResponse.setStatus("S5");
            versionDetailsResponse.setReason(MyException.getExceptionLog(e));
            out.print(new Gson().toJson(versionDetailsResponse));
            return mapping.findForward("");
        } finally {
            if(versionControlDao != null){
                versionControlDao.closeDBConnections();
            }
            logger.info("Final response:" + new Gson().toJson(versionDetailsResponse));
            logger.info("--------- END -----------");
        }
    }
    
    public ActionForward getCurrentWebVersionDetails(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## VersionControlAPIAction getCurrentWebVersionDetails  #########  ");
        PrintWriter out = null;
        try{
            out = response.getWriter();
            
//            out.print(new Gson().toJson(versionDetailsResponse));
            return mapping.findForward("");
        }catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
//            finalResp = xmlGen.response("S5", "Unable to process request");
//            versionDetailsResponse.setStatus("S5");
//            versionDetailsResponse.setReason(MyException.getExceptionLog(e));
//            out.print(new Gson().toJson(versionDetailsResponse));
            return mapping.findForward("");
        } finally {
//            if(versionControlDao != null){
//                versionControlDao.closeDBConnections();
//            }
//            logger.info("Final response:" + new Gson().toJson(versionDetailsResponse));
            logger.info("--------- END -----------");
        }
    }
    
}
