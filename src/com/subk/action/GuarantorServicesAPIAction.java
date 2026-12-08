/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.UBICreditBureauDao;
import com.subk.form.CreditBureauData;
import com.subk.form.CreditBureauResponse;
import com.subk.form.GuarantorServicesResponse;
import com.subk.form.UnitODStatus;
import com.subk.jaxb.JAXBUtil;
import com.subk.util.MyException;
import com.subk.util.ParseInputStream;
import com.subk.util.UBILoanConstants;
import com.subk.util.UBILoanOriginationConstants;
import com.subk.validator.FieldStaffValidator;
import com.subk.xml.XMLGenerate;
import com.uniphore.base64Coder.Base64Coder;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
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
public class GuarantorServicesAPIAction extends DispatchAction{
    private static final String SUCCESS = "success";
    
    private Logger logger = Logger.getLogger(GuarantorServicesAPIAction.class);
    
    public ActionForward getGuarantorOrCoapplicant(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## GuarantorServicesAPIAction getGuarantorOrCoapplicant  #########  ");
        PrintWriter out = null;
        String loginId = null;
        String password = null;
        String designation = null;
        String applicationId=null;
        String finalResp = "";
        UBICreditBureauDao cbDao=null;
        GuarantorServicesResponse  servicesResponse=new GuarantorServicesResponse();
        try{
            out = response.getWriter();
            try{
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.info("map:" + map);
                
                loginId=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                password=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
                designation=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINDESIGNATION));
                applicationId=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.APPLICATIONID));
                
                Iterator<String> it = map.keySet().iterator();
                String key = null;
                while (it.hasNext()) {
                    key = it.next();
                    try {
                        logger.debug(key + ":" + Base64Coder.decodeString(map.get(key)));
                    } catch (Exception e) {
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                //logger.error("Error:" + MyException.getExceptionLog(e));
                servicesResponse.setStatus("S5");
                servicesResponse.setReason("Unable to parse request");
                finalResp = new JAXBUtil().convertObjectToXml(servicesResponse, GuarantorServicesResponse.class);
                out.print(finalResp);
                return mapping.findForward("");
            }
            logger.info("LoginId:" + loginId);
            logger.info("Designation:" + designation);
            if(applicationId==null||applicationId.trim().equalsIgnoreCase("")||applicationId.trim().equalsIgnoreCase("null")){
                logger.info("ApplicationId is Missing in Request");
                servicesResponse.setStatus("S5");
                servicesResponse.setReason("ApplicationId is Missing in Request");
                finalResp = new JAXBUtil().convertObjectToXml(servicesResponse, GuarantorServicesResponse.class);
                out.print(finalResp);
                return mapping.findForward("");
            }
            if(UBILoanConstants.FX.equalsIgnoreCase(designation)
                    ||UBILoanConstants.UH.equalsIgnoreCase(designation)){
                FieldStaffValidator staffVal = new FieldStaffValidator();
                if (!staffVal.validateFieldStaffProfile(loginId, password)) {
                    logger.info(staffVal.getReason());
                    servicesResponse.setStatus("S5");
                    servicesResponse.setReason(staffVal.getReason());
                    finalResp = new JAXBUtil().convertObjectToXml(servicesResponse, GuarantorServicesResponse.class);
                    out.print(finalResp);
                    return mapping.findForward("");
                }
            }else{
                servicesResponse.setStatus("S5");
                servicesResponse.setReason("Invalid Designation");
                finalResp = new JAXBUtil().convertObjectToXml(servicesResponse, GuarantorServicesResponse.class);
                out.print(finalResp);
                return mapping.findForward("");
            }
            
            cbDao=new UBICreditBureauDao();
            HashMap map=cbDao.getOdAndCibilByApplicationId(applicationId);
            if(map!=null){
                int od = (Integer) map.get("OD");
                int cibilScore=(Integer) map.get("Cibil");
                if(od<10){
                    if(cibilScore<750)
                        servicesResponse.setFlag(UBILoanConstants.GuarantorType.Guarantor.toString());
                    else
                        servicesResponse.setFlag(UBILoanConstants.GuarantorType.Coapplicant.toString());
                }else{
                    if(cibilScore<800)
                        servicesResponse.setFlag(UBILoanConstants.GuarantorType.Guarantor.toString());
                    else
                        servicesResponse.setFlag(UBILoanConstants.GuarantorType.Coapplicant.toString());
                }
            }else{
                logger.info("Theres is No ODStatus Percentage for ApplicationId="+applicationId);
                servicesResponse.setStatus("S5");
                servicesResponse.setReason("Theres is No ODStatus Percentage for ApplicationId="+applicationId);
                finalResp = new JAXBUtil().convertObjectToXml(servicesResponse, GuarantorServicesResponse.class);
                out.print(finalResp);
                return mapping.findForward("");
            }
            List<CreditBureauData> list=cbDao.CIBILClearedGuarantorApplicationsByApplicationId(applicationId);
            if(list!=null&&!list.isEmpty()){
                servicesResponse.setCreditBureauApplications(list);
            }else{
                servicesResponse.setStatus("S5");
                servicesResponse.setReason("No Guarantor Available for This Application AT Cibil level");
                finalResp = new JAXBUtil().convertObjectToXml(servicesResponse, GuarantorServicesResponse.class);
                out.print(finalResp);
                return mapping.findForward("");
            }
            servicesResponse.setStatus("00");
            servicesResponse.setReason("Success");
            finalResp = new JAXBUtil().convertObjectToXml(servicesResponse, GuarantorServicesResponse.class);

            out.print(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            servicesResponse.setStatus("S5");
            servicesResponse.setReason("Unable to process request");
            finalResp = new JAXBUtil().convertObjectToXml(servicesResponse, GuarantorServicesResponse.class);
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
            if (cbDao != null) {
                cbDao.closeDBConnections();
            }
//
//            if (hDao != null) {
//                hDao.closeDBConnections();
//            }
//            if (savingDao != null) {
//                savingDao.closeDBConnections();
//            }

            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }
    }
}
