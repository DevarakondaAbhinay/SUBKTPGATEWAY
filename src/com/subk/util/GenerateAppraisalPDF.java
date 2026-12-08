/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.itextpdf.text.DocumentException;
import com.subk.dao.UBILoanReportsDao;
import com.subk.form.FXAppraisalForm;
import com.subk.form.LoanOriginationForm;
import java.io.File;
import java.io.IOException;
import java.util.ResourceBundle;

/**
 *
 * @author abhilashd
 */
public class GenerateAppraisalPDF {

    private static final ResourceBundle rb = ResourceBundle.getBundle("systempath");

    public static void main(String[] args) throws IOException, DocumentException {
        String rootdirectory = rb.getString("rootdirectory");
        String ttfPath = "/home/abhilashd/NetBeansProjects/SVN projects from New Server/SUBKTPGATEWAY/nbbuild/web/WEB-INF";
        String applicationId = "1000320317";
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
                String pdfFontFile = ttfPath + "/pdffonts/Wingdings Regular.ttf";
                String appraisalpdf = cmpltdPDFGeneration.GenerateSamruddhiPlusPDFFile(appraisalForm, solid_code, pdfFontFile, applicationDetails, communicationDetails);
                String guarantorpdf = cmpltdPDFGeneration.generateGuarantorPDF(appraisalForm, solid_code);
                String kycdocpdf = cmpltdPDFGeneration.generateKYCDOCPDF(appraisalForm, solid_code);
                pdfFilepath = new File(appraisalpdf);
                kycpdfFilepath = new File(kycdocpdf);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
