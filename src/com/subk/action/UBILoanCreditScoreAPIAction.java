/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.CSCProfileDao;
import com.subk.dao.FS_TransactionDao;
import com.subk.dao.HibernateDAO;
import com.subk.dao.UBILoanReportsDao;
import com.subk.dao.UBILoanUpdateDao;
import com.subk.form.AppraisalCreditScore;
import com.subk.form.FXAppraisalForm;
import com.subk.form.FieldStaffLoginForm;
import com.subk.jaxb.JAXBUtil;
import com.subk.util.MyException;
import com.subk.util.UBILoanConstants;
import com.subk.validator.FieldStaffValidator;
import com.subk.validator.UBILoan_Appraisal_Validator;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.bind.UnmarshalException;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

/**
 *
 * @author Suresh
 */
public class UBILoanCreditScoreAPIAction extends DispatchAction{
     /* forward name="success" path="" */
    private static final String SUCCESS = "success";
    
    private Logger logger = Logger.getLogger(UBILoanCreditScoreAPIAction.class);
    
    public ActionForward calculateCreditScore(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBILoanCreditScoreAPIAction calculateCreditScore  #########  ");
        PrintWriter out = null;
        InputStream is=null;
        HibernateDAO hDao = null;
        UBILoanReportsDao reportsDao=null;
        FS_TransactionDao fsDao=null;
        UBILoanUpdateDao updateDao =null;
        CSCProfileDao loginDao=null;
        
        FXAppraisalForm appraisalFormRequest=new FXAppraisalForm();
        FXAppraisalForm appraisalFormResponse=new FXAppraisalForm();
        try{
            out = response.getWriter();
            is = request.getInputStream();
            ////////////
           /*java.util.Scanner s = new java.util.Scanner(is);
        s.useDelimiter("\\A");

    String streamString = s.hasNext() ? s.next() : "";
    logger.info("INPUT S="+streamString);*/
            ////////
            appraisalFormRequest=(FXAppraisalForm)new JAXBUtil().convertInputStreamToObject(is, FXAppraisalForm.class);
            System.out.println("INput Object="+appraisalFormRequest.toString());
            appraisalFormRequest=appraisalFormRequest.checkNullInDataAndDecodeModel();
           // appraisalFormRequest.decodeModel();
            System.out.println("INput Object="+appraisalFormRequest.toString());
        }catch(UnmarshalException um){
            logger.info("Exception:"+um);
            um.printStackTrace();
            appraisalFormResponse.setStatus("S5");
            appraisalFormResponse.setReason("Request Xml not in Proper");
            out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            return mapping.findForward("");
        }catch(IllegalArgumentException ia){
            logger.info("Exception:"+ia);
            appraisalFormResponse.setStatus("S5");
            appraisalFormResponse.setReason("Some of the Data not in Base64");
            out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            return mapping.findForward("");
        }
        logger.info("Request="+appraisalFormRequest.toString());
        try{
        

            

             reportsDao= new UBILoanReportsDao();
            
        
        if(appraisalFormRequest.getApplicationId()!=null){
            try{
            Long.parseLong(appraisalFormRequest.getApplicationId());
            }catch(NumberFormatException nfe){
                logger.info("Exception:"+nfe);
                appraisalFormResponse.setStatus("S5");
                appraisalFormResponse.setReason("ApplicationId is Not a Number");
                out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                return mapping.findForward("");
            }
        }else{
            appraisalFormResponse.setStatus("S5");
            appraisalFormResponse.setReason("ApplicationId is Mandatory in request");
            out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            return mapping.findForward("");
        }
        
        hDao=new HibernateDAO();
        
        logger.info("ApplicationId="+appraisalFormRequest.getApplicationId());
        
            //Credit Score here
            AppraisalCreditScore score = reportsDao.getCreditScoreForAppraisalApplication(appraisalFormRequest.getApplicationId());
            if (score == null) {
                logger.info("CreditScore details not fetched:" + reportsDao.getReason());
                appraisalFormResponse.setStatus("S5");
                appraisalFormResponse.setReason(reportsDao.getReason());
                out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                return mapping.findForward("");
            }
            score.calculateCreditScores();
            logger.info("Score="+score.toString());
        out.print("<Status>00</Status>");  
        out.print("<Reason>"+SUCCESS+"</Reason>");
        out.print("<CreditScore>"+score.toString()+"</CreditScore>");
        return mapping.findForward("");
        }catch(Exception e){
            logger.error("Error:" + MyException.getExceptionLog(e));
            appraisalFormResponse.setStatus("S5");
            appraisalFormResponse.setReason("Unable to process request");
            out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            return mapping.findForward("");
        }finally{
           if(out!=null) 
            out.close();
           if(is!=null)
            is.close();
           if(hDao!=null)
            hDao.closeDBConnections();
           if(reportsDao!=null)
            reportsDao.closeDBConnections(); 
           if(fsDao!=null)
            fsDao.closeDBConnections();
           if(updateDao!=null)
            updateDao.closeDBConnections();
           if(loginDao!=null)
            loginDao.closeDBConnections();
            System.out.println("Finally close");
        }
    } 
}
