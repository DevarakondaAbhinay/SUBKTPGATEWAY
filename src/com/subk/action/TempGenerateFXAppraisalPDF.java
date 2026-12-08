/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.UBILoanReportsDao;
import com.subk.form.FXAppraisalForm;
import com.subk.form.LoanOriginationForm;
import com.subk.util.PDFGeneration;
import java.io.File;
import java.io.InputStream;
import java.io.PrintWriter;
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
 * @author abhilashd
 */
public class TempGenerateFXAppraisalPDF extends DispatchAction{
private Logger logger = Logger.getLogger(TempGenerateFXAppraisalPDF.class);
 private static final ResourceBundle rb = ResourceBundle.getBundle("systempath");
public ActionForward generateFXAppraisalPDFbyapplid(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
     logger.info(" ########## TempGenerateFXAppraisalPDF Start  #########  ");
     PrintWriter out = null;
     InputStream is = null;
     out = response.getWriter();
     String rootdirectory = rb.getString("rootdirectory");
     String applicationId = request.getHeader("Applicationid");
        long procCode = 0l;
        File pdfFilepath = null;
        File kycpdfFilepath = null;
        String applicanphotostringpath = null;
        try {
            UBILoanReportsDao reportsDao = new UBILoanReportsDao();
            PDFGeneration cmpltdPDFGeneration = new PDFGeneration();
            LoanOriginationForm applicationDetails = reportsDao.getApplicationDetails(Long.valueOf(applicationId));
            System.out.println("applicationDetails  " + applicationDetails);
            LoanOriginationForm communicationDetails = reportsDao.getCommunicationAddressDetails(Long.valueOf(applicationId));
            System.out.println("communicationDetails  " + communicationDetails);
            String applicationid = String.valueOf(applicationDetails.getApplicationId());
            String solid_code = applicationDetails.getSolID_CODE();
            FXAppraisalForm appraisalForm = reportsDao.getAppraisalApplicationDetailsById(applicationid);
            String appliphotopath = appraisalForm.getApplicantPhoto();
            String[] appliphotopatharray = appliphotopath.split("-");
            String appliphotopathfilename = appliphotopatharray[2];
            applicanphotostringpath = rootdirectory + File.separator + solid_code + File.separator + appraisalForm.getApplicationId() + File.separator + appliphotopathfilename;
            procCode = applicationDetails.getProductCode();
            if (procCode == 100) {
                String appraisalpdf = cmpltdPDFGeneration.GeneratePDFFile(appraisalForm, solid_code);
                String guarantorpdf = cmpltdPDFGeneration.generateGuarantorPDF(appraisalForm, solid_code);
                String kycdocpdf = cmpltdPDFGeneration.generateKYCDOCPDF(appraisalForm, solid_code);
                pdfFilepath = new File(appraisalpdf);
                kycpdfFilepath = new File(kycdocpdf);
            } else {
                 String pdfFontFile=request.getServletContext().getRealPath("/WEB-INF")+"/pdffonts/Wingdings Regular.ttf";
                String appraisalpdf = cmpltdPDFGeneration.GenerateSamruddhiPlusPDFFile(appraisalForm, solid_code, pdfFontFile, applicationDetails, communicationDetails);
                String guarantorpdf = cmpltdPDFGeneration.generateGuarantorPDF(appraisalForm, solid_code);
                String kycdocpdf = cmpltdPDFGeneration.generateKYCDOCPDF(appraisalForm, solid_code);
                pdfFilepath = new File(appraisalpdf);
                kycpdfFilepath = new File(kycdocpdf);
            }
        } catch (Exception e) {
            e.printStackTrace();
            logger.info(" ########## TempGenerateFXAppraisalPDF Exception  #########  " +e.getMessage());
            out.print("PDF Generation Failed");
        }
        out.print("PDF Generation Success");
         logger.info(" ########## TempGenerateFXAppraisalPDF Exception  #########  ");
        return mapping.findForward("");
}
}
