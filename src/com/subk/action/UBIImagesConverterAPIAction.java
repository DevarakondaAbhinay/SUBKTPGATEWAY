/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.HibernateDAO;
import com.subk.form.FXAppraisalForm;
import com.subk.form.LoanOrigination;
import com.subk.util.MyException;
import com.subk.util.UBILoanImageConverter;
import com.subk.util.UBILoanOriginationConstants;
import com.subk.xml.XMLGenerate;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
 *
 * @author suresh
 */
public class UBIImagesConverterAPIAction extends org.apache.struts.action.Action{
    
    private static final String RESPONSE = "response";
    
    private Logger logger = Logger.getLogger(UBIImagesConverterAPIAction.class);
    
    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
         logger.info("##############-- UBIImagesConverterAPIAction --##############");
         PrintWriter out = null;
         String applicationId=null;
         String finalResp = "";
        XMLGenerate xmlGen = new XMLGenerate("UBI_Images");
        HibernateDAO hDao = null;
         try {
             out = response.getWriter();
             applicationId=request.getHeader(UBILoanOriginationConstants.APPLICATIONID);
             hDao=new HibernateDAO();
             
             LoanOrigination loanOrigination=(LoanOrigination)hDao.loadObject(LoanOrigination.class, Long.parseLong(applicationId));
             FXAppraisalForm FxFormresponse=new FXAppraisalForm();
            List listOfForms=hDao.loadObjectsList(FXAppraisalForm.class,"ApplicationId", applicationId);
            if(!listOfForms.isEmpty()){
                FxFormresponse=(FXAppraisalForm)listOfForms.get(listOfForms.size()-1);
            }
            UBILoanImageConverter converter=new UBILoanImageConverter();
            converter.createFiles(FxFormresponse, loanOrigination.getSolId());
            hDao.UpdateImageUrlsInFXAppraisal(FxFormresponse);
            
            finalResp = xmlGen.response("00", "Success");
            out.print(finalResp);
            return mapping.findForward("");
         } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.response("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
            if(out!=null)
                out.close();
            if(hDao!=null)
                hDao.closeDBConnections();
            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }
    }
}
