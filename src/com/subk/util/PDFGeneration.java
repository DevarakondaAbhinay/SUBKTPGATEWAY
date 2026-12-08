/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.itextpdf.text.BadElementException;
import com.itextpdf.text.Document;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.subk.action.LoanOriginationAction;
import com.subk.core.ManufacturingAddendum;
import com.subk.core.ManufacturingJson;
import com.subk.core.MovableAssetsAddendum;
import com.subk.core.MovableAssetsJSON;
import com.subk.core.TradersAddendum;
import com.subk.core.TradersListJSON;
import com.subk.dao.UBILoanReportsDao;
import com.subk.form.FXAppraisalForm;
import com.subk.form.LoanOriginationForm;
import java.io.File;
//import com.subk.csc.core.FxAppraisal;
//import com.subk.csc.core.ManufacturingAddendum;
//import com.subk.csc.core.MovableAssetsAddendum;
//import com.subk.csc.core.TradersAddendum;
//import static com.subk.servlet.PdfGeneratorServlet.rb;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import static com.subk.util.DropDownData.citycode;
import static com.subk.util.DropDownData.relation;
import java.awt.BorderLayout;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ResourceBundle;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramya
 */
public class PDFGeneration {

    private Logger logger = Logger.getLogger(PDFGeneration.class);
    public static final ResourceBundle rb = ResourceBundle.getBundle("systempath");

    public String GeneratePDFFile(FXAppraisalForm appraisal, String solid_code) throws IOException {
        System.out.println("***********************PDF Generation method Called***************************");
        String rootdirectory = rb.getString("rootdirectory");
        List<TradersAddendum> tradersList = null;
        List<ManufacturingAddendum> manufList = null;
        List<MovableAssetsAddendum> movableList = null;
        if (appraisal.getTraders() != null && !appraisal.getTraders().equalsIgnoreCase("")) {
            Gson traders = new Gson();
            tradersList = traders.fromJson(appraisal.getTraders(), new TypeToken<List<TradersAddendum>>() {
            }.getType());
        }
        if (appraisal.getManufacturing_Units() != null && !appraisal.getManufacturing_Units().equalsIgnoreCase("")) {
            Gson Manufacturing = new Gson();
            manufList = Manufacturing.fromJson(appraisal.getManufacturing_Units(), new TypeToken<List<ManufacturingAddendum>>() {
            }.getType());
        }
        if (appraisal.getMovableAssets() != null && !appraisal.getMovableAssets().equalsIgnoreCase("")) {
            Gson movableassets = new Gson();
            movableList = movableassets.fromJson(appraisal.getMovableAssets(), new TypeToken<List<MovableAssetsAddendum>>() {
            }.getType());
        }
        Document document = new Document();

//        String rootdirectory = "E:\\FXAppraisalViewPDF";
        String subfilepath = null;
        try {
            Font canFont = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLD);
            //Font canFont = new Font(Font.FontFamily.TIMES_ROMAN, 11, Font.BOLD);
            Font canFont1 = new Font(Font.FontFamily.TIMES_ROMAN, 13, Font.BOLD);
            // Font canFont1 = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLD);
            Font redFont = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.NORMAL);
            // Font redFont = new Font(Font.FontFamily.TIMES_ROMAN, 11, Font.NORMAL);
            Font subFont = new Font(Font.FontFamily.TIMES_ROMAN, 12);
            //Font subFont = new Font(Font.FontFamily.TIMES_ROMAN, 11);
            Font smallBold = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLDITALIC);
            Font canFont2 = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLD);
            //  Font smallBold = new Font(Font.Family.TIMES_ROMAN, 11, Font.BOLDITALI
            String path = rootdirectory + File.separator + solid_code;
            System.out.println("Pathhhhhhhhhhhh  " + path);
            File stimeStampdir = new File(path);
            if (!stimeStampdir.exists()) {
                stimeStampdir.mkdir();
                File ApplicationIDdir = new File(stimeStampdir + File.separator + appraisal.getApplicationId());
                if (!ApplicationIDdir.exists()) {
                    ApplicationIDdir.mkdir();
                    subfilepath = ApplicationIDdir + File.separator + "FxAppraisal_" + appraisal.getApplicationId() + ".pdf";
                } else {
                    subfilepath = ApplicationIDdir + File.separator + "FxAppraisal_" + appraisal.getApplicationId() + ".pdf";
                }

            } else {
                System.out.println("###############ApplicationIDdir################");
                File ApplicationIDdir = new File(stimeStampdir + File.separator + appraisal.getApplicationId());
                if (!ApplicationIDdir.exists()) {
                    ApplicationIDdir.mkdir();
                    subfilepath = ApplicationIDdir + File.separator + "FxAppraisal_" + appraisal.getApplicationId() + ".pdf";
                    System.out.println("Sub File Path   " + subfilepath);
                } else {
                    subfilepath = ApplicationIDdir + File.separator + "FxAppraisal_" + appraisal.getApplicationId() + ".pdf";
                    System.out.println("Sub File Path   " + subfilepath);
                }
            }
            PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(subfilepath));
            document.open();
            Paragraph pv1 = new Paragraph("Date:");
            pv1.add(underLine(""));
            document.add(pv1);
            Paragraph pv2 = new Paragraph("Name of the Applicant:");
            pv2.add((appraisal.getApplicantname() != null && !appraisal.getApplicantname().equalsIgnoreCase("null")) ? underLine(appraisal.getApplicantname()) : underLine(" "));
            pv2.add("                                                    Mobile No.:");
            pv2.add((appraisal.getMobileNo() != null && !appraisal.getMobileNo().equalsIgnoreCase("null")) ? underLine(appraisal.getMobileNo()) : underLine(" "));
            document.add(pv2);

            //need to add this to change font size
            //  document.add(new Paragraph("Name of the Applicant:"+(appraisal.getApplicantName() != null && !appraisal.getApplicantName().equalsIgnoreCase("null")) ? underLine(appraisal.getApplicantName()) : underLine(" ")+"                                                    Mobile No.:"+(appraisal.getApplicantMobileNo() != null && !appraisal.getApplicantMobileNo().equalsIgnoreCase("null")) ? underLine(appraisal.getApplicantMobileNo()) : underLine(" ")),FontFactory.getFont(FontFactory.TIMES_ROMAN,11));
            Paragraph pv3 = new Paragraph("Name of FX:");
            pv3.add((appraisal.getFX_Name() != null && !appraisal.getFX_Name().equalsIgnoreCase("null")) ? underLine(appraisal.getFX_Name()) : underLine(" "));
            pv3.add("                                                           Name of UH/CM:");
            pv3.add((appraisal.getUH_Name() != null && !appraisal.getUH_Name().equalsIgnoreCase("null")) ? underLine(appraisal.getUH_Name()) : underLine(" "));
            document.add(pv3);

            //need to add this to change font size
//            document.add(new Paragraph("Date:"+underLine("")+"\n"));
//            document.add(new Paragraph("Name of the Applicant: "+((appraisal.getApplicantname() != null && !appraisal.getApplicantname().equalsIgnoreCase("null")) ? underLine(appraisal.getApplicantname()) : underLine(" "))+"                           Mobile No.: "+((appraisal.getMobileNo() != null && !appraisal.getMobileNo().equalsIgnoreCase("null")) ? underLine(appraisal.getMobileNo()) : underLine(" ")),FontFactory.getFont(FontFactory.TIMES_ROMAN,11)));
//            document.add(new Paragraph("Name of FX: "+((appraisal.getFX_Name() != null && !appraisal.getFX_Name().equalsIgnoreCase("null")) ? underLine(appraisal.getFX_Name()) : underLine(" "))+"                                                           Name of UH/CM: "+((appraisal.getUH_Name() != null && !appraisal.getUH_Name().equalsIgnoreCase("null")) ? underLine(appraisal.getUH_Name()) : underLine(" ")),FontFactory.getFont(FontFactory.TIMES_ROMAN,11)));
            Paragraph v1 = new Paragraph("1.HOUSE VERIFICATION\n\n", canFont);
            v1.setAlignment(Element.ALIGN_LEFT);
            document.add(v1);

            PdfPTable tablev1 = new PdfPTable(6);
            tablev1.setWidthPercentage(100f);

            tablev1.setWidths(new float[]{5, 2, 3, 2, 3, 2});
            tablev1.setHorizontalAlignment(Element.ALIGN_CENTER);
            PdfPCell cv1 = new PdfPCell(new Phrase("No.of Dependents"));
            cv1.setHorizontalAlignment(Element.ALIGN_CENTER);
            //  c1.setHorizontalAlignment(Element.ALIGN_CENTER);
            tablev1.addCell(cv1);

            cv1 = new PdfPCell(new Phrase((appraisal.getNo_of_Dependents() != null && !appraisal.getNo_of_Dependents().equalsIgnoreCase("null")) ? (appraisal.getNo_of_Dependents()) : (" ")));
            cv1.setHorizontalAlignment(Element.ALIGN_CENTER);
            tablev1.addCell(cv1);

            cv1 = new PdfPCell(new Phrase("Adults"));
            cv1.setHorizontalAlignment(Element.ALIGN_CENTER);
            tablev1.addCell(cv1);

            cv1 = new PdfPCell(new Phrase((appraisal.getNo_of_Adults() != null && !appraisal.getNo_of_Adults().equalsIgnoreCase("null")) ? (appraisal.getNo_of_Adults()) : (" ")));
            cv1.setHorizontalAlignment(Element.ALIGN_CENTER);
            tablev1.addCell(cv1);

            cv1 = new PdfPCell(new Phrase("Children"));
            cv1.setHorizontalAlignment(Element.ALIGN_CENTER);
            tablev1.addCell(cv1);

            cv1 = new PdfPCell(new Phrase((appraisal.getNo_of_Children() != null && !appraisal.getNo_of_Children().equalsIgnoreCase("null")) ? (appraisal.getNo_of_Children()) : (" ")));
            cv1.setHorizontalAlignment(Element.ALIGN_CENTER);
            tablev1.addCell(cv1);
            tablev1.setHeaderRows(1);

            document.add(tablev1);

            PdfPTable tablev2 = new PdfPTable(4);
            tablev2.setWidthPercentage(100f);

            tablev2.setWidths(new float[]{5, 3, 5, 3});
            tablev2.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev2.addCell(new Phrase("Are children going School"));
            tablev2.addCell(new Phrase((appraisal.getIsChildrenGoingToSchool() != null && !appraisal.getIsChildrenGoingToSchool().equalsIgnoreCase("null")) ? (appraisal.getIsChildrenGoingToSchool()) : (" ")));
            tablev2.addCell(new Phrase("Latest house Electricity bill payment"));
            tablev2.addCell(new Phrase((appraisal.getLatest_House_Electricity_Payment() != null && !appraisal.getLatest_House_Electricity_Payment().equalsIgnoreCase("null")) ? (appraisal.getLatest_House_Electricity_Payment()) : (" ")));

            tablev2.addCell(new Phrase("House Ownership"));
            tablev2.addCell(new Phrase((appraisal.getHouse_Ownership() != null && !appraisal.getHouse_Ownership().equalsIgnoreCase("null")) ? (appraisal.getHouse_Ownership()) : (" ")));
            tablev2.addCell(new Phrase("If owned, details	"));
            tablev2.addCell(new Phrase((appraisal.getOwned_Details() != null && !appraisal.getOwned_Details().equalsIgnoreCase("null")) ? (appraisal.getOwned_Details()) : (" ")));

            tablev2.addCell(new Phrase("Residing in current house since"));

            String housesinceyrs = ((appraisal.getResidingIn_CurrentHouse_Since() != null && !appraisal.getResidingIn_CurrentHouse_Since().equalsIgnoreCase("null")) ? (appraisal.getResidingIn_CurrentHouse_Since()) : "0");

            tablev2.addCell(new Phrase(underLine(housesinceyrs) + " Years"));
            tablev2.addCell(new Phrase(""));
            tablev2.addCell(new Phrase(""));

            // tablev2.addCell(new Phrase(""));
            PdfPCell cellv2 = new PdfPCell(new Phrase("Is client living in the same house as mentioned in the Loan Application Form?"));
            cellv2.setColspan(2);
            tablev2.addCell(cellv2);

            PdfPCell cellv3 = new PdfPCell(new Phrase((appraisal.getIsClient_LivingIn_SameHouse_AsPer_LoanApplication() != null && !appraisal.getIsClient_LivingIn_SameHouse_AsPer_LoanApplication().equalsIgnoreCase("null")) ? (appraisal.getIsClient_LivingIn_SameHouse_AsPer_LoanApplication()) : (" ")));
            cellv3.setColspan(2);
            tablev2.addCell(cellv3);

            document.add(tablev2);

            Paragraph v2 = new Paragraph("2.	ORIGINAL SEEN AND VERIFIED\n\n", canFont);
            v2.setAlignment(Element.ALIGN_LEFT);
            document.add(v2);

            PdfPTable tablev3 = new PdfPTable(5);
            tablev3.setWidthPercentage(100f);

            tablev3.setWidths(new float[]{5, 2, 2, 3, 2});
            tablev3.setHorizontalAlignment(Element.ALIGN_CENTER);

            PdfPCell cellv4 = new PdfPCell(new Phrase("Clients"));
            cellv4.setColspan(2);
            tablev3.addCell(cellv4);

            PdfPCell cellv5 = new PdfPCell(new Phrase(""));
            tablev3.addCell(cellv5);

            PdfPCell cellv6 = new PdfPCell(new Phrase("Guarantor"));
            cellv6.setColspan(2);
            tablev3.addCell(cellv6);

            tablev3.addCell(new Phrase("Identity Proof"));
            tablev3.addCell(new Phrase((appraisal.getOriginal_Client_IdentityProof() != null && !appraisal.getOriginal_Client_IdentityProof().equalsIgnoreCase("null")) ? (appraisal.getOriginal_Client_IdentityProof()) : (" ")));
            tablev3.addCell(new Phrase(""));
            tablev3.addCell(new Phrase("Identity Proof"));
            tablev3.addCell(new Phrase((appraisal.getOriginal_Guarantor_IdentityProof() != null && !appraisal.getOriginal_Guarantor_IdentityProof().equalsIgnoreCase("null")) ? (appraisal.getOriginal_Guarantor_IdentityProof()) : (" ")));

            tablev3.addCell(new Phrase("Address Proof"));
            tablev3.addCell(new Phrase((appraisal.getOriginal_Client_AddressProof() != null && !appraisal.getOriginal_Client_AddressProof().equalsIgnoreCase("null")) ? (appraisal.getOriginal_Client_AddressProof()) : (" ")));
            tablev3.addCell(new Phrase(""));
            tablev3.addCell(new Phrase("Address Proof"));
            tablev3.addCell(new Phrase((appraisal.getOriginal_Guarantor_AddressProof() != null && !appraisal.getOriginal_Guarantor_AddressProof().equalsIgnoreCase("null")) ? (appraisal.getOriginal_Guarantor_AddressProof()) : (" ")));

            tablev3.addCell(new Phrase("OwernerShip Proof"));
            tablev3.addCell(new Phrase((appraisal.getOriginal_Client_OwnershipProof() != null && !appraisal.getOriginal_Client_OwnershipProof().equalsIgnoreCase("null")) ? (appraisal.getOriginal_Client_OwnershipProof()) : (" ")));
            tablev3.addCell(new Phrase(""));
            PdfPCell cellv7 = new PdfPCell(new Phrase(""));
            cellv7.setColspan(2);
            tablev3.addCell(cellv7);

            tablev3.addCell(new Phrase("Utilities Bills"));
            tablev3.addCell(new Phrase((appraisal.getOriginal_Client_UtilityBillsProof() != null && !appraisal.getOriginal_Client_UtilityBillsProof().equalsIgnoreCase("null")) ? (appraisal.getOriginal_Client_UtilityBillsProof()) : (" ")));
            tablev3.addCell(new Phrase(""));
            PdfPCell cellv8 = new PdfPCell(new Phrase(""));
            cellv8.setColspan(2);
            tablev3.addCell(cellv8);

            document.add(tablev3);

            Paragraph v3 = new Paragraph("3.REFERENCE CHECK AT HOUSE LOCATION\n\n", canFont);
            v3.setAlignment(Element.ALIGN_LEFT);
            document.add(v3);

            Paragraph v4 = new Paragraph("(If negative, please reject the application)\n\n", canFont);
            v4.setAlignment(Element.ALIGN_LEFT);
            document.add(v4);

            PdfPTable tablev4 = new PdfPTable(4);
            tablev4.setWidthPercentage(100f);

            tablev4.setWidths(new float[]{5, 4, 5, 4});
            tablev4.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev4.addCell(new Phrase("Name of the reference1"));
            tablev4.addCell(new Phrase((appraisal.getHouseLoc_Ref1_Name() != null && !appraisal.getHouseLoc_Ref1_Name().equalsIgnoreCase("null")) ? (appraisal.getHouseLoc_Ref1_Name()) : (" ")));
            tablev4.addCell(new Phrase("Occupation"));
            tablev4.addCell(new Phrase((appraisal.getHouseLoc_Ref1_Occupation() != null && !appraisal.getHouseLoc_Ref1_Occupation().equalsIgnoreCase("null")) ? (appraisal.getHouseLoc_Ref1_Occupation()) : (" ")));

            tablev4.addCell(new Phrase("Relation to the ( Applicant Ensure that (the client is not a (relative)))"));
            tablev4.addCell(new Phrase((appraisal.getHouseLoc_Ref1_Relation() != null && !appraisal.getHouseLoc_Ref1_Relation().equalsIgnoreCase("null")) ? relation.get((appraisal.getHouseLoc_Ref1_Relation())) : (" ")));
            tablev4.addCell(new Phrase("Length of time known"));
            tablev4.addCell(new Phrase((appraisal.getHouseLoc_Ref1_LengthOfTimeKnown() != null && !appraisal.getHouseLoc_Ref1_LengthOfTimeKnown().equalsIgnoreCase("null")) ? (appraisal.getHouseLoc_Ref1_LengthOfTimeKnown()) : (" ")));

            PdfPCell cellv9 = new PdfPCell(new Phrase("Feedback about the client (Enquire about previous credit history, occupation, reputation, social relationships etc.)" + " \n\n" + (appraisal.getHouseLoc_Ref1_Feedback() != null && !appraisal.getHouseLoc_Ref1_Feedback().equalsIgnoreCase("null") ? (appraisal.getHouseLoc_Ref1_Feedback()) : (" "))));
            cellv9.setColspan(4);
            tablev4.addCell(cellv9);

            document.add(tablev4);
            document.add(new Paragraph((" ")));
            tablev4.setSpacingAfter(5f);
            PdfPTable tablev5 = new PdfPTable(4);
            tablev5.setWidthPercentage(100f);

            tablev5.setWidths(new float[]{5, 4, 5, 4});
            tablev5.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev5.addCell(new Phrase("Name of the reference2"));
            tablev5.addCell(new Phrase((appraisal.getHouseLoc_Ref2_Name() != null && !appraisal.getHouseLoc_Ref2_Name().equalsIgnoreCase("null")) ? (appraisal.getHouseLoc_Ref2_Name()) : (" ")));
            tablev5.addCell(new Phrase("Occupation"));
            tablev5.addCell(new Phrase((appraisal.getHouseLoc_Ref2_Occupation() != null && !appraisal.getHouseLoc_Ref2_Occupation().equalsIgnoreCase("null")) ? (appraisal.getHouseLoc_Ref2_Occupation()) : (" ")));

            tablev5.addCell(new Phrase("Relation to the ( Applicant Ensure that (the client is not a (relative)))"));
            tablev5.addCell(new Phrase((appraisal.getHouseLoc_Ref2_Relation() != null && !appraisal.getHouseLoc_Ref2_Relation().equalsIgnoreCase("null")) ? relation.get((appraisal.getHouseLoc_Ref2_Relation())) : (" ")));
            tablev5.addCell(new Phrase("Length of time known"));
            tablev5.addCell(new Phrase((appraisal.getHouseLoc_Ref2_LengthOfTimeKnown() != null && !appraisal.getHouseLoc_Ref2_LengthOfTimeKnown().equalsIgnoreCase("null")) ? (appraisal.getHouseLoc_Ref2_LengthOfTimeKnown()) : (" ")));

            PdfPCell cellv10 = new PdfPCell(new Phrase("Feedback about the client (Enquire about previous credit history, occupation, reputation, social relationships etc.)" + "\n\n " + (appraisal.getHouseLoc_Ref2_Feedback() != null && !appraisal.getHouseLoc_Ref2_Feedback().equalsIgnoreCase("null") ? (appraisal.getHouseLoc_Ref2_Feedback()) : (" "))));
            cellv10.setColspan(4);
            tablev5.addCell(cellv10);
            document.add(tablev5);
//            document.newPage();
            Paragraph v5 = new Paragraph("4.REFERENCE CHECK AT BUSINESS LOCATION\n", canFont);
            v5.setAlignment(Element.ALIGN_LEFT);
            document.add(v5);
            document.add(v4);

            PdfPTable tablev6 = new PdfPTable(4);
            tablev6.setWidthPercentage(100f);

            tablev6.setWidths(new float[]{5, 4, 5, 4});
            tablev6.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev6.addCell(new Phrase("Name of the reference3"));
            tablev6.addCell(new Phrase((appraisal.getBusinessLoc_Ref1_Name() != null && !appraisal.getBusinessLoc_Ref1_Name().equalsIgnoreCase("null")) ? (appraisal.getBusinessLoc_Ref1_Name()) : (" ")));
            tablev6.addCell(new Phrase("Occupation"));
            tablev6.addCell(new Phrase((appraisal.getBusinessLoc_Ref1_Occupation() != null && !appraisal.getBusinessLoc_Ref1_Occupation().equalsIgnoreCase("null")) ? (appraisal.getBusinessLoc_Ref1_Occupation()) : (" ")));

            tablev6.addCell(new Phrase("Relation to the ( Applicant Ensure that (the client is not a (relative)))"));
            tablev6.addCell(new Phrase((appraisal.getBusinessLoc_Ref1_Relation() != null && !appraisal.getBusinessLoc_Ref1_Relation().equalsIgnoreCase("null")) ? relation.get((appraisal.getBusinessLoc_Ref1_Relation())) : (" ")));
            tablev6.addCell(new Phrase("Length of time known"));
            tablev6.addCell(new Phrase((appraisal.getBusinessLoc_Ref1_LengthOfTimeKnown() != null && !appraisal.getBusinessLoc_Ref1_LengthOfTimeKnown().equalsIgnoreCase("null")) ? (appraisal.getBusinessLoc_Ref1_LengthOfTimeKnown()) : (" ")));

            //Add feedback
            PdfPCell cellv11 = new PdfPCell(new Phrase("Feedback about the client (Enquire about previous credit history, occupation, reputation, social relationships etc.)" + " \n" + (appraisal.getBusinessLoc_Ref1_Feedback() != null && !appraisal.getBusinessLoc_Ref1_Feedback().equalsIgnoreCase("null") ? appraisal.getBusinessLoc_Ref1_Feedback() : " ")));
            cellv11.setColspan(4);
            tablev6.addCell(cellv11);

            document.add(tablev6);

            document.add(new Paragraph(" "));
            tablev6.setSpacingAfter(5f);

            PdfPTable tablev7 = new PdfPTable(4);
            tablev7.setWidthPercentage(100f);

            tablev7.setWidths(new float[]{5, 4, 5, 4});
            tablev7.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev7.addCell(new Phrase("Name of the reference4"));
            tablev7.addCell(new Phrase((appraisal.getBusinessLoc_Ref2_Name() != null && !appraisal.getBusinessLoc_Ref2_Name().equalsIgnoreCase("null")) ? (appraisal.getBusinessLoc_Ref2_Name()) : (" ")));
            tablev7.addCell(new Phrase("Occupation"));
            tablev7.addCell(new Phrase((appraisal.getBusinessLoc_Ref2_Occupation() != null && !appraisal.getBusinessLoc_Ref2_Occupation().equalsIgnoreCase("null")) ? (appraisal.getBusinessLoc_Ref2_Occupation()) : (" ")));

            tablev7.addCell(new Phrase("Relation to the ( Applicant Ensure that (the client is not a (relative)))"));
            tablev7.addCell(new Phrase((appraisal.getBusinessLoc_Ref2_Relation() != null && !appraisal.getBusinessLoc_Ref2_Relation().equalsIgnoreCase("null")) ? relation.get((appraisal.getBusinessLoc_Ref2_Relation())) : (" ")));
            tablev7.addCell(new Phrase("Length of time known"));
            tablev7.addCell(new Phrase((appraisal.getBusinessLoc_Ref2_LengthOfTimeKnown() != null && !appraisal.getBusinessLoc_Ref2_LengthOfTimeKnown().equalsIgnoreCase("null")) ? (appraisal.getBusinessLoc_Ref2_LengthOfTimeKnown()) : (" ")));

            PdfPCell cellv12 = new PdfPCell(new Phrase("Feedback about the client (Enquire about previous credit history, occupation, reputation, social relationships etc.)" + "\n" + (appraisal.getBusinessLoc_Ref2_Feedback() != null && !appraisal.getBusinessLoc_Ref2_Feedback().equalsIgnoreCase("null") ? appraisal.getBusinessLoc_Ref2_Feedback() : " ")));
            cellv12.setColspan(4);
            tablev7.addCell(cellv12);
            document.add(tablev7);

            Paragraph v6 = new Paragraph("5.REFERENCE CHECK WITH SUPPLIERS\n", canFont);
            v6.setAlignment(Element.ALIGN_LEFT);
            document.add(v6);
            document.add(new Paragraph("(Collect supplier name and mobile number only ? Supplier feedback would be taken on phone after FX returns to office)\n", canFont));
            document.add(v4);

            PdfPTable tablev8 = new PdfPTable(6);
            tablev8.setWidthPercentage(100f);

            tablev8.setWidths(new float[]{4, 4, 4, 2, 3, 2});
            tablev8.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev8.addCell("Name of the supplier");
            PdfPCell cellv13 = new PdfPCell(new Phrase(appraisal.getSupplier1_Name() != null && !appraisal.getSupplier1_Name().equalsIgnoreCase("null") ? (appraisal.getSupplier1_Name()) : (" ")));
            cellv13.setColspan(3);
            tablev8.addCell(cellv13);
            tablev8.addCell("Mobile Number");
            tablev8.addCell(new Phrase(appraisal.getSupplier1_MobileNo() != null && !appraisal.getSupplier1_MobileNo().equalsIgnoreCase("null") ? (appraisal.getSupplier1_MobileNo()) : (" ")));

            tablev8.addCell("Frequency of Purchases");
            tablev8.addCell(new Phrase(appraisal.getSupplier1_FrequencyOfPurchasesPerYr() != null && !appraisal.getSupplier1_FrequencyOfPurchasesPerYr().equalsIgnoreCase("null") ? (appraisal.getSupplier1_FrequencyOfPurchasesPerYr()) : (" ")));
            tablev8.addCell("Known the client Since");
            tablev8.addCell(new Phrase(appraisal.getSupplier1_ClientSinceKnow() != null && !appraisal.getSupplier1_ClientSinceKnow().equalsIgnoreCase("null") ? (appraisal.getSupplier1_ClientSinceKnow()) : (" ")));
            tablev8.addCell("Average Purchase Time");
            tablev8.addCell(new Phrase(appraisal.getSupplier1_AvgPurchase_EachTime() != null && !appraisal.getSupplier1_AvgPurchase_EachTime().equalsIgnoreCase("null") ? (appraisal.getSupplier1_AvgPurchase_EachTime()) : (" ")));

            PdfPCell cellv14 = new PdfPCell(new Phrase("Feedback about the client\n" + (appraisal.getSupplier1_Feedback() != null && !appraisal.getSupplier1_Feedback().equalsIgnoreCase("null") ? appraisal.getSupplier1_Feedback() : " ")));
            cellv14.setColspan(6);
            tablev8.addCell(cellv14);
            document.add(tablev8);
            document.add(new Paragraph(" "));
            tablev8.setSpacingAfter(5f);

            PdfPTable tablev9 = new PdfPTable(6);
            tablev9.setWidthPercentage(100f);

            tablev9.setWidths(new float[]{4, 4, 4, 2, 3, 2});
            tablev9.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev9.addCell("Name of the supplier");
            PdfPCell cellv15 = new PdfPCell(new Phrase(appraisal.getSupplier2_Name() != null && !appraisal.getSupplier2_Name().equalsIgnoreCase("null") ? (appraisal.getSupplier2_Name()) : (" ")));
            cellv15.setColspan(3);
            tablev9.addCell(cellv15);
            tablev9.addCell("Mobile Number");
            tablev9.addCell(new Phrase(appraisal.getSupplier2_MobileNo() != null && !appraisal.getSupplier2_MobileNo().equalsIgnoreCase("null") ? (appraisal.getSupplier2_MobileNo()) : (" ")));

            tablev9.addCell("Frequency of Purchases");
            tablev9.addCell(new Phrase(appraisal.getSupplier2_FrequencyOfPurchasesPerYr() != null && !appraisal.getSupplier2_FrequencyOfPurchasesPerYr().equalsIgnoreCase("null") ? (appraisal.getSupplier2_FrequencyOfPurchasesPerYr()) : (" ")));
            tablev9.addCell("Known the client Since");
            tablev9.addCell(new Phrase(appraisal.getSupplier2_ClientSinceKnow() != null && !appraisal.getSupplier2_ClientSinceKnow().equalsIgnoreCase("null") ? (appraisal.getSupplier2_ClientSinceKnow()) : (" ")));
            tablev9.addCell("Average Purchase Time");
            tablev9.addCell(new Phrase(appraisal.getSupplier2_AvgPurchase_EachTime() != null && !appraisal.getSupplier2_AvgPurchase_EachTime().equalsIgnoreCase("null") ? (appraisal.getSupplier2_AvgPurchase_EachTime()) : (" ")));

            PdfPCell cellv16 = new PdfPCell(new Phrase("Feedback about the client\n" + (appraisal.getSupplier2_Feedback() != null && !appraisal.getSupplier2_Feedback().equalsIgnoreCase("null") ? appraisal.getSupplier2_Feedback() : " ")));
            cellv16.setColspan(6);
            tablev9.addCell(cellv16);
            document.add(tablev9);

            Paragraph v7 = new Paragraph("6.EMPLOYEE/ WORKER DETAILS\n\n", canFont);
            v7.setAlignment(Element.ALIGN_LEFT);
            document.add(v7);

            String noofFamilymenbs = ((appraisal.getNo_Of_FullTime_FamilyMembers_AsEmp() != null) && !(appraisal.getNo_Of_FullTime_FamilyMembers_AsEmp().equalsIgnoreCase(""))) ? appraisal.getNo_Of_FullTime_FamilyMembers_AsEmp() : "0";
            String noofpartimefamilymembs = ((appraisal.getNo_Of_PartTime_FamilyMembers_AsEmp() != null) && !(appraisal.getNo_Of_PartTime_FamilyMembers_AsEmp().equalsIgnoreCase(""))) ? appraisal.getNo_Of_PartTime_FamilyMembers_AsEmp() : "0";
            String nooffulltimeemplys = ((appraisal.getNo_Of_FullTime_EmpOrWorkers() != null) && !(appraisal.getNo_Of_FullTime_EmpOrWorkers().equalsIgnoreCase(""))) ? appraisal.getNo_Of_FullTime_EmpOrWorkers() : "0";
            String noofparttimeemplys = ((appraisal.getNo_Of_PartTime_EmpOrWorkers() != null) && !(appraisal.getNo_Of_PartTime_EmpOrWorkers().equalsIgnoreCase(""))) ? appraisal.getNo_Of_PartTime_EmpOrWorkers() : "0";
            String totalfultimeemplys = String.valueOf(Integer.parseInt(noofFamilymenbs) + Integer.parseInt(noofpartimefamilymembs));
            String totalparttimeemplys = String.valueOf(Integer.parseInt(nooffulltimeemplys) + Integer.parseInt(noofparttimeemplys));

            PdfPTable tablev10 = new PdfPTable(4);
            tablev10.setWidthPercentage(100f);

            tablev10.setWidths(new float[]{4, 4, 4, 4});
            tablev10.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev10.addCell("Full Time");
            tablev10.addCell("Number");
            tablev10.addCell("Part Time");
            tablev10.addCell("Number");

            tablev10.addCell("No. of family members");
            tablev10.addCell(new Phrase(noofFamilymenbs));
            tablev10.addCell("No. of family members	");
            tablev10.addCell(new Phrase(noofpartimefamilymembs));

            tablev10.addCell("No. of employees/ workers");
            tablev10.addCell(new Phrase(nooffulltimeemplys));
            tablev10.addCell("No. of employees/ workers");
            tablev10.addCell(new Phrase(noofparttimeemplys));

            tablev10.addCell("Total full time employees/ workers	");
            tablev10.addCell(totalfultimeemplys);
            tablev10.addCell("Total part time employees/ workers	");
            tablev10.addCell(totalparttimeemplys);

            document.add(tablev10);
//            document.newPage();
            Paragraph v8 = new Paragraph("7.NON FINANCIAL INFORMATION OF BUSINESS\n\n", canFont);
            v8.setAlignment(Element.ALIGN_LEFT);
            document.add(v8);

            PdfPTable tablev11 = new PdfPTable(3);
            tablev11.setWidthPercentage(100f);

            tablev11.setWidths(new float[]{5, 5, 5});
            tablev11.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev11.addCell("Business relocation risk");
            tablev11.addCell(new Phrase(appraisal.getBusiness_Relocation_Risk() != null && !appraisal.getBusiness_Relocation_Risk().equalsIgnoreCase("null") ? appraisal.getBusiness_Relocation_Risk() : " "));
            tablev11.addCell("(If Medium to High Risk ? do not recommend the loan)");

            tablev11.addCell("Who manages the business?");
            tablev11.addCell(new Phrase(appraisal.getBusiness_ManagedBy() != null && !appraisal.getBusiness_ManagedBy().equalsIgnoreCase("null") ? appraisal.getBusiness_ManagedBy() : " "));
            tablev11.addCell("(Circle all that are applicable)");

            tablev11.addCell("Whether the borrower is having valid documents to conduct business? (Shop & Est. License)");
            tablev11.addCell(new Phrase(appraisal.getIsBorrower_having_valid_BusinessDocuments() != null && !appraisal.getIsBorrower_having_valid_BusinessDocuments().equalsIgnoreCase("null") ? appraisal.getIsBorrower_having_valid_BusinessDocuments() : " "));
            tablev11.addCell("");

            tablev11.addCell("Market reputation of the borrower");
            tablev11.addCell(new Phrase(appraisal.getMarket_Reputation() != null && !appraisal.getMarket_Reputation().equalsIgnoreCase("null") ? appraisal.getMarket_Reputation() : " "));
            tablev11.addCell("(If poor, do not recommend)");

            tablev11.addCell("Social reputation of the borrower");
            tablev11.addCell(new Phrase(appraisal.getSocial_Reputation() != null && !appraisal.getSocial_Reputation().equalsIgnoreCase("null") ? appraisal.getSocial_Reputation() : " "));
            tablev11.addCell("(If poor, do not recommend)");

            tablev11.addCell("Latest business electricity bill paid on time");
            tablev11.addCell(new Phrase(appraisal.getLatest_Shop_Electricity_Payment() != null && !appraisal.getLatest_Shop_Electricity_Payment().equalsIgnoreCase("null") ? appraisal.getLatest_Shop_Electricity_Payment() : " "));
            tablev11.addCell("");

            tablev11.addCell("Housekeeping of Business Premises");
            tablev11.addCell(new Phrase(appraisal.getHousekeeping_Of_BusinessPremises() != null && !appraisal.getHousekeeping_Of_BusinessPremises().equalsIgnoreCase("null") ? appraisal.getHousekeeping_Of_BusinessPremises() : " "));
            tablev11.addCell("");

            tablev11.addCell("Business Records/ book keeping (Purchase Record)");
            tablev11.addCell(new Phrase(appraisal.getBusiness_PurchaseRecords() != null && !appraisal.getBusiness_PurchaseRecords().equalsIgnoreCase("null") ? appraisal.getBusiness_PurchaseRecords() : " "));
            tablev11.addCell("");

            tablev11.addCell("Business Records/ book keeping (Sales Record)");
            tablev11.addCell(new Phrase(appraisal.getBusiness_SalesRecords() != null && !appraisal.getBusiness_SalesRecords().equalsIgnoreCase("null") ? (appraisal.getBusiness_SalesRecords()) : " "));
            tablev11.addCell("");

            tablev11.addCell("Preferred repayment mode Note: Inform the applicant about the different repayment modes, and ask for their preference");
            tablev11.addCell(new Phrase(appraisal.getPreferred_RepaymentMode() != null && !appraisal.getPreferred_RepaymentMode().equalsIgnoreCase("null") ? appraisal.getPreferred_RepaymentMode() : " "));
            tablev11.addCell("");

            document.add(tablev11);

            Paragraph v9 = new Paragraph("CASH-FLOWS (Also refer to the Cash-flow Addendum at the end)\n\n", canFont);
            v9.setAlignment(Element.ALIGN_LEFT);
            document.add(v9);

            Paragraph v10 = new Paragraph("8.MONTHLY BUSINESS SALES (A)\n\n", canFont);
            v10.setAlignment(Element.ALIGN_LEFT);
            document.add(v10);

            String mainbuss = ((appraisal.getMonthly_Main_BusinessSales() != null) && !(appraisal.getMonthly_Main_BusinessSales().equalsIgnoreCase(""))) ? appraisal.getMonthly_Main_BusinessSales() : "0";
            String otherbussiness1 = ((appraisal.getMonthly_Other_BusinessSales1() != null) && !(appraisal.getMonthly_Other_BusinessSales1().equalsIgnoreCase(""))) ? appraisal.getMonthly_Other_BusinessSales1() : "0";
            String otherbussiness2 = ((appraisal.getMonthly_Other_BusinessSales2() != null) && !(appraisal.getMonthly_Other_BusinessSales2().equalsIgnoreCase(""))) ? appraisal.getMonthly_Other_BusinessSales2() : "0";
            String totalmonthlybussinessSale = String.valueOf(Integer.parseInt(mainbuss) + Integer.parseInt(otherbussiness1) + Integer.parseInt(otherbussiness2));

            String goodsPurPriceMain = ((appraisal.getMonthly_InputCost_For_MainBusinessExpenditure() != null) && !(appraisal.getMonthly_InputCost_For_MainBusinessExpenditure().equalsIgnoreCase(""))) ? appraisal.getMonthly_InputCost_For_MainBusinessExpenditure() : "0";
            String goodsPurPriceOther = ((appraisal.getMonthly_InputCost_For_OtherBusinessExpenditure() != null) && !(appraisal.getMonthly_InputCost_For_OtherBusinessExpenditure().equalsIgnoreCase(""))) ? appraisal.getMonthly_InputCost_For_OtherBusinessExpenditure() : "0";
            String salaries = ((appraisal.getMonthly_BusinessExpenditure_Salaries() != null) && !(appraisal.getMonthly_BusinessExpenditure_Salaries().equalsIgnoreCase(""))) ? appraisal.getMonthly_BusinessExpenditure_Salaries() : "0";
            String rent = ((appraisal.getMonthly_BusinessExpenditure_Rent() != null) && !(appraisal.getMonthly_BusinessExpenditure_Rent().equalsIgnoreCase(""))) ? appraisal.getMonthly_BusinessExpenditure_Rent() : "0";
            String utilities = ((appraisal.getMonthly_BusinessExpenditure_Utilities() != null) && !(appraisal.getMonthly_BusinessExpenditure_Utilities().equalsIgnoreCase(""))) ? appraisal.getMonthly_BusinessExpenditure_Utilities() : "0";
            String electricity = ((appraisal.getMonthly_BusinessExpenditure_Electricity() != null) && !(appraisal.getMonthly_BusinessExpenditure_Electricity().equalsIgnoreCase(""))) ? appraisal.getMonthly_BusinessExpenditure_Electricity() : "0";
            String water = ((appraisal.getMonthly_BusinessExpenditure_Water() != null) && !(appraisal.getMonthly_BusinessExpenditure_Water().equalsIgnoreCase(""))) ? appraisal.getMonthly_BusinessExpenditure_Water() : "0";
            String communication = ((appraisal.getMonthly_BusinessExpenditure_Telephone() != null) && !(appraisal.getMonthly_BusinessExpenditure_Telephone().equalsIgnoreCase(""))) ? appraisal.getMonthly_BusinessExpenditure_Telephone() : "0";
            String internet = ((appraisal.getMonthly_BusinessExpenditure_Internet() != null) && !(appraisal.getMonthly_BusinessExpenditure_Internet().equalsIgnoreCase(""))) ? appraisal.getMonthly_BusinessExpenditure_Internet() : "0";
            String cable = ((appraisal.getMonthly_BusinessExpenditure_Cable() != null) && !(appraisal.getMonthly_BusinessExpenditure_Cable().equalsIgnoreCase(""))) ? appraisal.getMonthly_BusinessExpenditure_Cable() : "0";
            String transportation = ((appraisal.getMonthly_BusinessExpenditure_Transportation() != null) && !(appraisal.getMonthly_BusinessExpenditure_Transportation().equalsIgnoreCase(""))) ? appraisal.getMonthly_BusinessExpenditure_Transportation() : "0";
            String shopInsuPrem = ((appraisal.getMonthly_BusinessExpenditure_ShopInsurance() != null) && !(appraisal.getMonthly_BusinessExpenditure_ShopInsurance().equalsIgnoreCase(""))) ? appraisal.getMonthly_BusinessExpenditure_ShopInsurance() : "0";
            String tax = ((appraisal.getMonthly_BusinessExpenditure_Tax() != null) && !(appraisal.getMonthly_BusinessExpenditure_Tax().equalsIgnoreCase(""))) ? appraisal.getMonthly_BusinessExpenditure_Tax() : "0";
            String maintenance = ((appraisal.getMonthly_BusinessExpenditure_Maintenance() != null) && !(appraisal.getMonthly_BusinessExpenditure_Maintenance().equalsIgnoreCase(""))) ? appraisal.getMonthly_BusinessExpenditure_Maintenance() : "0";
            String loanRepayment = ((appraisal.getMonthly_BusinessExpenditure_LoanRepayments() != null) && !(appraisal.getMonthly_BusinessExpenditure_LoanRepayments().equalsIgnoreCase(""))) ? appraisal.getMonthly_BusinessExpenditure_LoanRepayments() : "0";
            String otherExp = ((appraisal.getMonthly_BusinessExpenditure_OtherExpenses() != null) && !(appraisal.getMonthly_BusinessExpenditure_OtherExpenses().equalsIgnoreCase(""))) ? appraisal.getMonthly_BusinessExpenditure_OtherExpenses() : "0";
            String TotalMonthlybussinessExp = String.valueOf(Integer.parseInt(goodsPurPriceMain) + Integer.parseInt(goodsPurPriceOther) + Integer.parseInt(salaries) + Integer.parseInt(rent) + Integer.parseInt(utilities) + Integer.parseInt(electricity) + Integer.parseInt(water) + Integer.parseInt(communication) + Integer.parseInt(internet) + Integer.parseInt(cable) + Integer.parseInt(transportation) + Integer.parseInt(shopInsuPrem) + Integer.parseInt(tax) + Integer.parseInt(maintenance) + Integer.parseInt(loanRepayment) + Integer.parseInt(otherExp));

            PdfPTable tablev12 = new PdfPTable(2);
            tablev12.setWidthPercentage(100f);

            tablev12.setWidths(new float[]{5, 5});
            tablev12.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev12.addCell("Particulars");
            tablev12.addCell("Monthly Sales (INR)");
            tablev12.addCell("Main Business");
            tablev12.addCell(new Phrase(mainbuss));
            tablev12.addCell("Other Business 1");
            tablev12.addCell(new Phrase(otherbussiness1));
            tablev12.addCell("Other Business 2");
            tablev12.addCell(new Phrase(otherbussiness2));
            tablev12.addCell("Total Monthly Business Sales (A)");
            tablev12.addCell(totalmonthlybussinessSale);

            document.add(tablev12);
            Paragraph v11 = new Paragraph("(Note: Monthly Sales information should be verified with purchase/ sales records, stock register and through observation of stocks ? refer to Cash-flow Addendum to record details)\n\n", canFont);
            v11.setAlignment(Element.ALIGN_LEFT);
            document.add(v11);

            Paragraph v12 = new Paragraph("9.	MONTHLY BUSINESS EXPENDITURE (B)\n\n", canFont);
            v12.setAlignment(Element.ALIGN_LEFT);
            document.add(v12);

            PdfPTable tablev13 = new PdfPTable(3);
            tablev13.setWidthPercentage(100f);

            tablev13.setWidths(new float[]{1, 5, 5});
            tablev13.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev13.addCell("Sl.No.");
            tablev13.addCell("Particulars");
            tablev13.addCell("Monthly Bussiness Expenses (INR)");

            tablev13.addCell("1");
            tablev13.addCell("Purchase price of Goods Sold / Input Cost for main Business");
            tablev13.addCell(new Phrase(goodsPurPriceMain));

            tablev13.addCell("2");
            tablev13.addCell("Purchase price of Goods Sold / Input Cost for Other Business");
            //tablev13.addCell(new Phrase(appraisal.getMonthlyinputcostforotherbusinessExpenditure() != null && !appraisal.getMonthlyinputcostforotherbusinessExpenditure().equalsIgnoreCase("null")?appraisal.getMonthlyinputcostforotherbusinessExpenditure():" "));
            tablev13.addCell(new Phrase(goodsPurPriceOther));

            tablev13.addCell("3");
            tablev13.addCell("Salaries/Wages");
            //tablev13.addCell(new Phrase(appraisal.getMonthlybusinessexpenditureSalaries() != null && !appraisal.getMonthlybusinessexpenditureSalaries().equalsIgnoreCase("null")?appraisal.getMonthlybusinessexpenditureSalaries():" "));
            tablev13.addCell(new Phrase(salaries));

            tablev13.addCell("4");
            tablev13.addCell("Rent");
            // tablev13.addCell(new Phrase(appraisal.getMonthlybusinessexpenditureRent() != null && !appraisal.getMonthlybusinessexpenditureRent().equalsIgnoreCase("null")?appraisal.getMonthlybusinessexpenditureRent():""));
            tablev13.addCell(new Phrase(rent));

            tablev13.addCell("5");
            tablev13.addCell("Utilities");
            // tablev13.addCell(new Phrase(appraisal.getMonthlybusinessexpenditureUtilities() != null && !appraisal.getMonthlybusinessexpenditureUtilities().equalsIgnoreCase("null")?appraisal.getMonthlybusinessexpenditureUtilities():" "));
            tablev13.addCell(new Phrase(utilities));

            tablev13.addCell("5.1");
            tablev13.addCell("Electricity");
            // tablev13.addCell(new Phrase(appraisal.getMonthlybusinessexpenditureElectricity() != null && !appraisal.getMonthlybusinessexpenditureElectricity().equalsIgnoreCase("null")?appraisal.getMonthlybusinessexpenditureElectricity():" "));
            tablev13.addCell(new Phrase(electricity));

            tablev13.addCell("5.2");
            tablev13.addCell("Water");
            // tablev13.addCell(new Phrase(appraisal.getMonthlybusinessexpenditureWater() != null && !appraisal.getMonthlybusinessexpenditureWater().equalsIgnoreCase("null")?appraisal.getMonthlybusinessexpenditureWater():" "));
            tablev13.addCell(new Phrase(water));

            tablev13.addCell("5.3");
            tablev13.addCell("Communication (load and telephone)");
            //tablev13.addCell(new Phrase(appraisal.getMonthlybusinessexpendituretelephone() != null && !appraisal.getMonthlybusinessexpendituretelephone().equalsIgnoreCase("null")?appraisal.getMonthlybusinessexpendituretelephone():" "));
            tablev13.addCell(new Phrase(communication));

            tablev13.addCell("5.4");
            tablev13.addCell("Internet");
            //tablev13.addCell(new Phrase(appraisal.getMonthlybusinessexpenditureInternet() != null && !appraisal.getMonthlybusinessexpenditureInternet().equalsIgnoreCase("null")?appraisal.getMonthlybusinessexpenditureInternet():" "));
            tablev13.addCell(new Phrase(internet));

            tablev13.addCell("5.5");
            tablev13.addCell("Cable");
            //  tablev13.addCell(new Phrase(appraisal.getMonthlybusinessexpenditureCable() != null && !appraisal.getMonthlybusinessexpenditureCable().equalsIgnoreCase("null")?appraisal.getMonthlybusinessexpenditureCable():" "));
            tablev13.addCell(new Phrase(cable));

            tablev13.addCell("6");
            tablev13.addCell("Transportation for business related travel");
            //tablev13.addCell(new Phrase(appraisal.getMonthlybusinessexpenditureTransportation() != null && !appraisal.getMonthlybusinessexpenditureTransportation().equalsIgnoreCase("null")?appraisal.getMonthlybusinessexpenditureTransportation():" "));
            tablev13.addCell(new Phrase(transportation));

            tablev13.addCell("7");
            tablev13.addCell("Shop insurance premium");
            // tablev13.addCell(new Phrase(appraisal.getMonthlybusinessexpenditureshopInsurance() != null && !appraisal.getMonthlybusinessexpenditureshopInsurance().equalsIgnoreCase("null")?appraisal.getMonthlybusinessexpenditureshopInsurance():" "));
            tablev13.addCell(new Phrase(shopInsuPrem));

            tablev13.addCell("8");
            tablev13.addCell("Permits/License/Tax");
            // tablev13.addCell(new Phrase(appraisal.getMonthlybusinessexpenditureTax() != null && !appraisal.getMonthlybusinessexpenditureTax().equalsIgnoreCase("null")?appraisal.getMonthlybusinessexpenditureTax():" "));
            tablev13.addCell(new Phrase(tax));

            tablev13.addCell("9");
            tablev13.addCell("Maintenance/Replacement (Please specify expense head below)");
            //tablev13.addCell(new Phrase(appraisal.getMonthlybusinessexpenditureMaintenance() != null && !appraisal.getMonthlybusinessexpenditureMaintenance().equalsIgnoreCase("null")?appraisal.getMonthlybusinessexpenditureMaintenance():" "));
            tablev13.addCell(new Phrase(maintenance));

            tablev13.addCell("10");
            tablev13.addCell("Maintenance/Replacement (Please specify expense head below)");
            // tablev13.addCell(new Phrase(appraisal.getMonthlybusinessexpenditureloanRepayments() != null && !appraisal.getMonthlybusinessexpenditureloanRepayments().equalsIgnoreCase("null")?appraisal.getMonthlybusinessexpenditureloanRepayments():" "));
            tablev13.addCell(new Phrase(loanRepayment));

            tablev13.addCell("11");
            tablev13.addCell("Any other expenses, specify");
            //tablev13.addCell(new Phrase(appraisal.getMonthlybusinessexpenditureotherExpenses() != null && !appraisal.getMonthlybusinessexpenditureotherExpenses().equalsIgnoreCase("null")?appraisal.getMonthlybusinessexpenditureotherExpenses():" "));
            tablev13.addCell(new Phrase(otherExp));

            tablev13.addCell("");
            tablev13.addCell("Total Monthly Business Expenses (B)");
            tablev13.addCell(TotalMonthlybussinessExp);

            document.add(tablev13);

            // document.newPage();
            Paragraph v13 = new Paragraph("10.MONTHLY HOUSEHOLD INCOME (C)\n\n", canFont);
            v13.setAlignment(Element.ALIGN_LEFT);
            document.add(v13);

            PdfPTable tablev14 = new PdfPTable(2);
            tablev14.setWidthPercentage(100f);

            tablev14.setWidths(new float[]{5, 5});
            tablev14.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev14.addCell("Particulars");
            tablev14.addCell("Monthly Household Income (INR)");
            tablev14.addCell("Monthly Household Income (C)");
            tablev14.addCell(appraisal.getMonthly_Household_Income() != null && !appraisal.getMonthly_Household_Income().equalsIgnoreCase("null") ? appraisal.getMonthly_Household_Income() : " ");

            document.add(tablev14);
            Paragraph v14 = new Paragraph("Note: Contribution to overall income from other sources of income, for example, rental income, salary/income of other members, government transfers such as pension, remittances, etc.\n\n", canFont);
            v14.setAlignment(Element.ALIGN_LEFT);
            document.add(v14);

            Paragraph v15 = new Paragraph("11.	MONTHLY HOUSEHOLD EXPENSES (D)\n\n", canFont);
            v15.setAlignment(Element.ALIGN_LEFT);
            document.add(v15);

            String houseHoldGoods = ((appraisal.getMonthly_HouseholdExpenses_Goods() != null) && !(appraisal.getMonthly_HouseholdExpenses_Goods().equalsIgnoreCase(""))) ? appraisal.getMonthly_HouseholdExpenses_Goods() : "0";
            String houseRent = ((appraisal.getMonthly_HouseholdExpenses_Rent() != null) && !(appraisal.getMonthly_HouseholdExpenses_Rent().equalsIgnoreCase(""))) ? appraisal.getMonthly_HouseholdExpenses_Rent() : "0";
            String avgMedicine = ((appraisal.getMonthly_HouseholdExpenses_AvgMedicine() != null) && !(appraisal.getMonthly_HouseholdExpenses_AvgMedicine().equalsIgnoreCase(""))) ? appraisal.getMonthly_HouseholdExpenses_AvgMedicine() : "0";
            String education = ((appraisal.getMonthly_HouseholdExpenses_Education() != null) && !(appraisal.getMonthly_HouseholdExpenses_Education().equalsIgnoreCase(""))) ? appraisal.getMonthly_HouseholdExpenses_Education() : "0";
//        String houseUtilities = ((appraisal.getMonthlyhouseholdexpensesUtilities() != null) && !(appraisal.getMonthlyhouseholdexpensesUtilities().equalsIgnoreCase(""))) ? appraisal.getMonthlyhouseholdexpensesUtilities() : "0";
            String houseElectricity = ((appraisal.getMonthly_HouseholdExpenses_Electricity() != null) && !(appraisal.getMonthly_HouseholdExpenses_Electricity().equalsIgnoreCase(""))) ? appraisal.getMonthly_HouseholdExpenses_Electricity() : "0";
            String houseWater = ((appraisal.getMonthly_HouseholdExpenses_Water() != null) && !(appraisal.getMonthly_HouseholdExpenses_Water().equalsIgnoreCase(""))) ? appraisal.getMonthly_HouseholdExpenses_Water() : "0";
            String houseCommunication = ((appraisal.getMonthly_HouseholdExpenses_Communication() != null) && !(appraisal.getMonthly_HouseholdExpenses_Communication().equalsIgnoreCase(""))) ? appraisal.getMonthly_HouseholdExpenses_Communication() : "0";
            String houseCable = ((appraisal.getMonthly_HouseholdExpenses_Cable() != null) && !(appraisal.getMonthly_HouseholdExpenses_Cable().equalsIgnoreCase(""))) ? appraisal.getMonthly_HouseholdExpenses_Cable() : "0";
            String housetTansportation = ((appraisal.getMonthly_HouseholdExpenses_Transportation() != null) && !(appraisal.getMonthly_HouseholdExpenses_Transportation().equalsIgnoreCase(""))) ? appraisal.getMonthly_HouseholdExpenses_Transportation() : "0";
            String healthInsurance = ((appraisal.getMonthly_HouseholdExpenses_HealthInsurance() != null) && !(appraisal.getMonthly_HouseholdExpenses_HealthInsurance().equalsIgnoreCase(""))) ? appraisal.getMonthly_HouseholdExpenses_HealthInsurance() : "0";
            String lifeInsurance = ((appraisal.getMonthly_HouseholdExpenses_LifeInsurance() != null) && !(appraisal.getMonthly_HouseholdExpenses_LifeInsurance().equalsIgnoreCase(""))) ? appraisal.getMonthly_HouseholdExpenses_LifeInsurance() : "0";
            String accidentalInsurance = ((appraisal.getMonthly_HouseholdExpenses_AccidentInsurance() != null) && !(appraisal.getMonthly_HouseholdExpenses_AccidentInsurance().equalsIgnoreCase(""))) ? appraisal.getMonthly_HouseholdExpenses_AccidentInsurance() : "0";
            String compulsorySaving = ((appraisal.getMonthly_HouseholdExpenses_Savings() != null) && !(appraisal.getMonthly_HouseholdExpenses_Savings().equalsIgnoreCase(""))) ? appraisal.getMonthly_HouseholdExpenses_Savings() : "0";
            String supportToRelatives = ((appraisal.getMonthly_HouseholdExpenses_FinanSupportToRelatives() != null) && !(appraisal.getMonthly_HouseholdExpenses_FinanSupportToRelatives().equalsIgnoreCase(""))) ? appraisal.getMonthly_HouseholdExpenses_FinanSupportToRelatives() : "0";
            String houseLoanRepayment = ((appraisal.getMonthly_HouseholdExpenses_LoanRepayments() != null) && !(appraisal.getMonthly_HouseholdExpenses_LoanRepayments().equalsIgnoreCase(""))) ? appraisal.getMonthly_HouseholdExpenses_LoanRepayments() : "0";
            String houseOtherExp = ((appraisal.getMonthly_HouseholdExpenses_Other() != null) && !(appraisal.getMonthly_HouseholdExpenses_Other().equalsIgnoreCase(""))) ? appraisal.getMonthly_HouseholdExpenses_Other() : "0";
            String totalmonthlyhouseholdexp = String.valueOf(Integer.parseInt(houseHoldGoods) + Integer.parseInt(houseRent) + Integer.parseInt(avgMedicine) + Integer.parseInt(education) + Integer.parseInt(houseElectricity) + Integer.parseInt(houseWater) + Integer.parseInt(houseCommunication) + Integer.parseInt(houseCable) + Integer.parseInt(housetTansportation) + Integer.parseInt(healthInsurance) + Integer.parseInt(lifeInsurance) + Integer.parseInt(accidentalInsurance) + Integer.parseInt(compulsorySaving) + Integer.parseInt(supportToRelatives) + Integer.parseInt(houseLoanRepayment) + Integer.parseInt(houseOtherExp));
            PdfPTable tablev15 = new PdfPTable(3);
            tablev15.setWidthPercentage(100f);

            tablev15.setWidths(new float[]{1, 5, 5});
            tablev15.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev15.addCell("Sl. No.");
            tablev15.addCell("Particulars");
            tablev15.addCell("Monthly Household Expenses (INR)");

            tablev15.addCell("1");
            tablev15.addCell("Food and household goods");
            // tablev15.addCell(new Phrase(appraisal.getMonthlyhouseholdexpensesGoods() != null && !appraisal.getMonthlyhouseholdexpensesGoods().equalsIgnoreCase("null")?appraisal.getMonthlyhouseholdexpensesGoods():" "));
            tablev15.addCell(new Phrase(houseHoldGoods));

            tablev15.addCell("2");
            tablev15.addCell("Rent");
            // tablev15.addCell(new Phrase(appraisal.getMonthlyhouseholdexpensesRent() != null && !appraisal.getMonthlyhouseholdexpensesRent().equalsIgnoreCase("null")?appraisal.getMonthlyhouseholdexpensesRent():" "));
            tablev15.addCell(new Phrase(houseRent));

            tablev15.addCell("3");
            tablev15.addCell("Average Hospital/medicine");
            //tablev15.addCell(new Phrase(appraisal.getMonthlyhouseholdexpensesavgMedicine() != null && !appraisal.getMonthlyhouseholdexpensesavgMedicine().equalsIgnoreCase("null")?appraisal.getMonthlyhouseholdexpensesavgMedicine():" "));
            tablev15.addCell(new Phrase(avgMedicine));

            tablev15.addCell("4");
            tablev15.addCell("Education");
            // tablev15.addCell(new Phrase(appraisal.getMonthlyhouseholdexpensesEducation() != null && !appraisal.getMonthlyhouseholdexpensesEducation().equalsIgnoreCase("null")?appraisal.getMonthlyhouseholdexpensesEducation():" "));
            tablev15.addCell(new Phrase(education));

            tablev15.addCell("5");
            tablev15.addCell("Utilities");
            tablev15.addCell(new Phrase(appraisal.getMonthly_HouseholdExpenses_LoanRepayments() != null && !appraisal.getMonthly_HouseholdExpenses_LoanRepayments().equalsIgnoreCase("null") ? appraisal.getMonthly_HouseholdExpenses_LoanRepayments() : " "));//getMonthlyhouseholdexpensesUtilities
//tablev15.addCell(new Phrase());

            tablev15.addCell("5.1");
            tablev15.addCell("Electricity");
            //tablev15.addCell(new Phrase(appraisal.getMonthlyhouseholdexpensesElectricity() != null && !appraisal.getMonthlyhouseholdexpensesElectricity().equalsIgnoreCase("null")?appraisal.getMonthlyhouseholdexpensesElectricity():" "));
            tablev15.addCell(new Phrase(houseElectricity));

            tablev15.addCell("5.2");
            tablev15.addCell("Water");
            //tablev15.addCell(new Phrase(appraisal.getMonthlyhouseholdexpensesWater() != null && !appraisal.getMonthlyhouseholdexpensesWater().equalsIgnoreCase("null")?appraisal.getMonthlyhouseholdexpensesWater():" "));
            tablev15.addCell(new Phrase(houseWater));

            tablev15.addCell("5.3");
            tablev15.addCell("Cable");
            //tablev15.addCell(new Phrase(appraisal.getMonthlyhouseholdexpensesCable() != null && !appraisal.getMonthlyhouseholdexpensesCable().equalsIgnoreCase("null")?appraisal.getMonthlyhouseholdexpensesCable():" "));
            tablev15.addCell(new Phrase(houseCable));

            tablev15.addCell("5.4");
            tablev15.addCell("Communication (mobile, telephone and internet)");
            // tablev15.addCell(new Phrase(appraisal.getMonthlyhouseholdexpensesCommunication() != null && !appraisal.getMonthlyhouseholdexpensesCommunication().equalsIgnoreCase("null")?appraisal.getMonthlyhouseholdexpensesCommunication():" "));
            tablev15.addCell(new Phrase(houseCommunication));

            tablev15.addCell("6");
            tablev15.addCell("Transportation for household travel");
            //tablev15.addCell(new Phrase(appraisal.getMonthlyhouseholdexpensesTransportation() != null && !appraisal.getMonthlyhouseholdexpensesTransportation().equalsIgnoreCase("null")?appraisal.getMonthlyhouseholdexpensesTransportation():" "));
            tablev15.addCell(new Phrase(housetTansportation));

            tablev15.addCell("7");
            tablev15.addCell("Insurance");
            tablev15.addCell("");
//tablev15.addCell(new Phrase());

            tablev15.addCell("");
            tablev15.addCell("Health Insurance");
            //ablev15.addCell(new Phrase(appraisal.getMonthlyhouseholdexpenseshealthInsurance() != null && !appraisal.getMonthlyhouseholdexpenseshealthInsurance().equalsIgnoreCase("null")?appraisal.getMonthlyhouseholdexpenseshealthInsurance():" "));
            tablev15.addCell(new Phrase(healthInsurance));

            tablev15.addCell("");
            tablev15.addCell("Life Insurance");
            // tablev15.addCell(new Phrase(appraisal.getMonthlyhouseholdexpensesLifeInsurance() != null && !appraisal.getMonthlyhouseholdexpensesLifeInsurance().equalsIgnoreCase("null")?appraisal.getMonthlyhouseholdexpensesLifeInsurance():" "));
            tablev15.addCell(new Phrase(lifeInsurance));

            tablev15.addCell("");
            tablev15.addCell("Personal Accident Insurance");
            //tablev15.addCell(new Phrase(appraisal.getMonthlyhouseholdexpensesAccidentInsurance() != null && !appraisal.getMonthlyhouseholdexpensesAccidentInsurance().equalsIgnoreCase("null")?appraisal.getMonthlyhouseholdexpensesAccidentInsurance():" "));
            tablev15.addCell(new Phrase(accidentalInsurance));

            tablev15.addCell("8");
            tablev15.addCell("Compulsory Savings");
            tablev15.addCell("");

            tablev15.addCell("");
            tablev15.addCell("(SHG/ RD/ Beesi, chit funds etc.)");
            // tablev15.addCell(new Phrase(appraisal.getMonthlyhouseholdexpensesSavings() != null && !appraisal.getMonthlyhouseholdexpensesSavings().equalsIgnoreCase("null")?appraisal.getMonthlyhouseholdexpensesSavings():" "));
            tablev15.addCell(new Phrase(compulsorySaving));

            tablev15.addCell("9");
            tablev15.addCell("Financial support to relatives/ friends");
            //tablev15.addCell(new Phrase(appraisal.getMonthlyhouseholdexpensesfinansupporttoRelatives() != null && !appraisal.getMonthlyhouseholdexpensesfinansupporttoRelatives().equalsIgnoreCase("null")?appraisal.getMonthlyhouseholdexpensesfinansupporttoRelatives():" "));
            tablev15.addCell(new Phrase(supportToRelatives));

            tablev15.addCell("10");
            tablev15.addCell("Loan repayments");
            //  tablev15.addCell(new Phrase(appraisal.getMonthlyhouseholdexpensesloanRepayments() != null && !appraisal.getMonthlyhouseholdexpensesloanRepayments().equalsIgnoreCase("null")?appraisal.getMonthlyhouseholdexpensesloanRepayments():" "));
            tablev15.addCell(new Phrase(houseLoanRepayment));

            tablev15.addCell("11");
            tablev15.addCell("Any other expenses. Please specify.");
            //tablev15.addCell(new Phrase(appraisal.getMonthlyhouseholdexpensesOther() != null && !appraisal.getMonthlyhouseholdexpensesOther().equalsIgnoreCase("null")?appraisal.getMonthlyhouseholdexpensesOther():" "));
            tablev15.addCell(new Phrase(houseOtherExp));

            tablev15.addCell("");
            tablev15.addCell("Monthly Household Expenses (D)");
            tablev15.addCell(totalmonthlyhouseholdexp);

            document.add(tablev15);
//            document.newPage();
            Paragraph v16 = new Paragraph("12.SUMMARY OF CASHFLOWS (All values are in INR)\n\n", canFont);
            v16.setAlignment(Element.ALIGN_LEFT);
            document.add(v16);

            String monthlyhouseholdincome = ((appraisal.getMonthly_Household_Income() != null) && !(appraisal.getMonthly_Household_Income().equalsIgnoreCase(""))) ? appraisal.getMonthly_Household_Income() : "0";
            String totalmonthlyIncome = String.valueOf(Integer.parseInt(totalmonthlybussinessSale) + Integer.parseInt(monthlyhouseholdincome));
            String totalmonthlyexpenses = String.valueOf(Integer.parseInt(TotalMonthlybussinessExp) + Integer.parseInt(totalmonthlyhouseholdexp));

            PdfPTable tablev16 = new PdfPTable(6);
            tablev16.setWidthPercentage(100f);

            tablev16.setWidths(new float[]{2, 4, 2, 4, 2, 4});
            tablev16.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev16.addCell("Total Monthly Business Sales (A)	");
            tablev16.addCell(totalmonthlybussinessSale);
            tablev16.addCell("Total Monthly Household Income (C)");
            tablev16.addCell(appraisal.getMonthly_Household_Income());
            tablev16.addCell("Total Monthly IncomeX = A+C");
            tablev16.addCell(totalmonthlyIncome);

            tablev16.addCell("Total Monthly Business Expenses (B) ");
            tablev16.addCell(TotalMonthlybussinessExp);
            tablev16.addCell("Total Monthly Household expenses (D)");
            tablev16.addCell(totalmonthlyhouseholdexp);
            tablev16.addCell("Total Monthly ExpensesY = B+D");
            tablev16.addCell(totalmonthlyexpenses);
            String netmonthlySurplus = String.valueOf(Integer.parseInt(totalmonthlyIncome) - Integer.parseInt(totalmonthlyexpenses));
            PdfPCell cellv17 = new PdfPCell(new Phrase("                             Net Monthly Surplus (S = X-Y)\n" + " "));
            cellv17.setColspan(4);
            tablev16.addCell(cellv17);
            PdfPCell cellv17a = new PdfPCell(new Phrase(netmonthlySurplus));
            cellv17a.setColspan(2);
            tablev16.addCell(cellv17a);

            PdfPCell cellv18 = new PdfPCell(new Phrase("                             Monthly Loan Installment Amount (I)\n" + " "));
            cellv18.setColspan(4);
            tablev16.addCell(cellv18);

            PdfPCell cellv18a = new PdfPCell(new Phrase(appraisal.getMonthly_InstalmentAmount() != null && !appraisal.getMonthly_InstalmentAmount().equalsIgnoreCase("null") ? appraisal.getMonthly_InstalmentAmount() : " "));
            cellv18a.setColspan(2);
            tablev16.addCell(cellv18a);
            String debtratio = String.valueOf(Integer.parseInt(netmonthlySurplus) / Integer.parseInt(appraisal.getMonthly_InstalmentAmount()));

            PdfPCell cellv19 = new PdfPCell(new Phrase("                            Debt Service Coverage Ratio ? DSCR (S/I)"
                    + "                            (If DSCR is less than 2, then reject the application)	\n" + " "));
            cellv19.setColspan(4);
            tablev16.addCell(cellv19);

            PdfPCell cellv19a = new PdfPCell(new Phrase(debtratio));
            cellv19a.setColspan(2);
            tablev16.addCell(cellv19a);

            PdfPCell cellv20 = new PdfPCell(new Phrase("                            Preferred EMI Mentioned by Customer to CSR\n" + " "));
            cellv20.setColspan(4);
            tablev16.addCell(cellv20);

            PdfPCell cellv20a = new PdfPCell(new Phrase(appraisal.getMonthly_HouseholdExpenses_PreferredEMIByCustomerToCSR() != null && !appraisal.getMonthly_HouseholdExpenses_PreferredEMIByCustomerToCSR().equalsIgnoreCase("null") ? appraisal.getMonthly_HouseholdExpenses_PreferredEMIByCustomerToCSR() : " "));
            cellv20a.setColspan(2);
            tablev16.addCell(cellv20a);

            document.add(tablev16);
            document.add(new Paragraph(" "));
            tablev16.setSpacingAfter(5f);
            PdfPTable tablev17 = new PdfPTable(1);
            tablev17.setWidthPercentage(100f);
            tablev17.setWidths(new float[]{10});
            tablev17.setHorizontalAlignment(Element.ALIGN_CENTER);

            PdfPCell cellv21 = new PdfPCell(new Phrase("Credit Scoring Tool Score: " + underLine("") + " \n" + "Note: FX to use the MicroSave Credit Scoring Tool excel to generate this score)\n"
                    + "(If the credit scoring tool is less than 600, then reject the application)", canFont));
            //cellv21.setColspan(6);
            tablev17.addCell(cellv21);
            document.add(tablev17);
            document.add(new Paragraph(" "));
            tablev17.setSpacingAfter(5f);
            PdfPTable tablev18 = new PdfPTable(1);
            tablev18.setWidthPercentage(100f);
            tablev18.setWidths(new float[]{10});
            tablev18.setHorizontalAlignment(Element.ALIGN_CENTER);

            PdfPCell cellv22 = new PdfPCell(new Phrase("FX Comments: \n" + (appraisal.getFX_Appraisal_Comments() != null && !appraisal.getFX_Appraisal_Comments().equalsIgnoreCase("null") ? appraisal.getFX_Appraisal_Comments() : " ")));
            // cellv22.setColspan(6);
            tablev18.addCell(cellv22);

//            PdfPCell cellv23 = new PdfPCell(new Phrase());
            String fxRecommendedLoanAmount = (appraisal.getFX_Recommended_LoanAmount() != null && !appraisal.getFX_Recommended_LoanAmount().equalsIgnoreCase("null") ? (appraisal.getFX_Recommended_LoanAmount()) : "0");
            String fxRecommendedInstalmentAmount = (appraisal.getFX_Recommended_InstalmentAmount() != null && !appraisal.getFX_Recommended_InstalmentAmount().equalsIgnoreCase("null") ? (appraisal.getFX_Recommended_InstalmentAmount()) : (" "));
            String fxRecommendedNoOfMonths = (appraisal.getFX_Recommended_NoOfMonths() != null && !appraisal.getFX_Recommended_NoOfMonths().equalsIgnoreCase("null") ? (appraisal.getFX_Recommended_NoOfMonths()) : (" "));
// cellv23.setColspan(6);
            tablev18.addCell("FX Loan Recommendation:  \n" + "I recommend a loan of INR " + ((underLine(fxRecommendedLoanAmount)) + " to be repaid in monthly instalments of INR " + (underLine(fxRecommendedInstalmentAmount)) + " in " + (underLine(fxRecommendedNoOfMonths)) + " months. \n\n "));

            document.add(tablev18);

            Paragraph pv4 = new Paragraph("FX Signature:");
            pv4.add(underLine(""));
            pv4.add("                           Date: ");
            pv4.add(underLine(""));
            document.add(pv4);
            document.add(new Paragraph("\n"));
            //  document.add(new Paragraph("FX Signature: ___________________            Date: ___________________\n\n"));

            PdfPTable tablev19 = new PdfPTable(1);
            tablev19.setWidthPercentage(100f);
            tablev19.setWidths(new float[]{10});
            tablev19.setHorizontalAlignment(Element.ALIGN_CENTER);

            PdfPCell cellv24 = new PdfPCell(new Phrase("Sub-K UH/CM Comments:  \n" + (appraisal.getUH_Appraisal_Comments() != null && !appraisal.getUH_Appraisal_Comments().equalsIgnoreCase("null") ? appraisal.getUH_Appraisal_Comments() : " ")));
            // cellv24.setColspan(6);
            tablev19.addCell(cellv24);

//            PdfPCell cellv25 = new PdfPCell(new Phrase());
            //cellv25.setColspan(6);
            String uhRecommendedLoanAmount = (appraisal.getUH_Recommended_LoanAmount() != null && !appraisal.getUH_Recommended_LoanAmount().equalsIgnoreCase("null") ? (appraisal.getUH_Recommended_LoanAmount()) : "0");
            String uhRecommendedInstalmentAmount = (appraisal.getUH_Recommended_InstalmentAmount() != null && !appraisal.getUH_Recommended_InstalmentAmount().equalsIgnoreCase("null") ? (appraisal.getUH_Recommended_InstalmentAmount()) : (" "));
            String uhRecommendedNoOfMonths = (appraisal.getUH_Recommended_NoOfMonths() != null && !appraisal.getUH_Recommended_NoOfMonths().equalsIgnoreCase("null") ? (appraisal.getUH_Recommended_NoOfMonths()) : (" "));
// cellv23.setColspan(6);
            tablev19.addCell("Sub-K UH/CM Loan Recommendation:  \n" + "I recommend a loan of INR " + ((underLine(uhRecommendedLoanAmount)) + " to be repaid in monthly instalments of INR " + (underLine(uhRecommendedInstalmentAmount)) + " to be repaid in monthly instalments of INR " + (underLine(uhRecommendedNoOfMonths)) + " months. \n\n "));
//            tablev19.addCell(cellv25);
            document.add(tablev19);
            Paragraph pv5 = new Paragraph("CM/UH Signature:");
            pv5.add(underLine(""));
            pv5.add("                           Date: ");
            pv5.add(underLine(""));
            document.add(pv5);
            //document.add(new Paragraph("CM/UH Signature: ___________________             	Date: ________________"));

//            document.newPage();
            Paragraph v17 = new Paragraph("Cash-flow Addendum ?\n\n", canFont);
            v17.setAlignment(Element.ALIGN_LEFT);
            document.add(v17);

            Paragraph v18 = new Paragraph("(Please attach 2 photographs of the enterprise to verify below information ? 1 inside the enterprise and 1 outside ? both photographs should include the entrepreneur)\n\n", canFont);
            v18.setAlignment(Element.ALIGN_LEFT);
            document.add(v18);

            Paragraph v19 = new Paragraph("For Traders\n\n", canFont);
            v19.setAlignment(Element.ALIGN_LEFT);
            document.add(v19);

            PdfPTable tablev20 = new PdfPTable(4);
            tablev20.setWidthPercentage(100f);

            tablev20.setWidths(new float[]{1, 5, 4, 4});
            tablev20.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev20.addCell("Sl. No.");
            tablev20.addCell("Current stocks of major items (group wise)");
            tablev20.addCell("Purchase Value (INR)");
            tablev20.addCell("Sales Value (INR)");

            if (tradersList != null && !tradersList.isEmpty()) {

                int tradersSize = tradersList.size();
                if (tradersSize == 1) {
                    if (tradersList.get(0) != null) {
                        tablev20.addCell("1");
                        tablev20.addCell(new Phrase(tradersList.get(0).getCurrentStocks()));
                        tablev20.addCell(new Phrase(tradersList.get(0).getPurchaseValue()));
                        tablev20.addCell(new Phrase(tradersList.get(0).getSalesValue()));
                    } else {
                        tablev20.addCell("1");

                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                    }

                } else if (tradersSize == 2) {
                    if (tradersList.get(0) != null) {
                        tablev20.addCell("1");
                        tablev20.addCell(new Phrase(tradersList.get(0).getCurrentStocks()));
                        tablev20.addCell(new Phrase(tradersList.get(0).getPurchaseValue()));
                        tablev20.addCell(new Phrase(tradersList.get(0).getSalesValue()));
                    } else {
                        tablev20.addCell("1");

                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                    }
                    if (tradersList.get(1) != null) {
                        tablev20.addCell("2");
                        tablev20.addCell(new Phrase(tradersList.get(1).getCurrentStocks()));
                        tablev20.addCell(new Phrase(tradersList.get(1).getPurchaseValue()));
                        tablev20.addCell(new Phrase(tradersList.get(1).getSalesValue()));
                    } else {
                        tablev20.addCell("2");

                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                    }

                } else if (tradersSize == 3) {
                    if (tradersList.get(0) != null) {
                        tablev20.addCell("1");
                        tablev20.addCell(new Phrase(tradersList.get(0).getCurrentStocks()));
                        tablev20.addCell(new Phrase(tradersList.get(0).getPurchaseValue()));
                        tablev20.addCell(new Phrase(tradersList.get(0).getSalesValue()));
                    } else {
                        tablev20.addCell("1");

                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                    }
                    if (tradersList.get(1) != null) {
                        tablev20.addCell("2");
                        tablev20.addCell(new Phrase(tradersList.get(1).getCurrentStocks()));
                        tablev20.addCell(new Phrase(tradersList.get(1).getPurchaseValue()));
                        tablev20.addCell(new Phrase(tradersList.get(1).getSalesValue()));
                    } else {
                        tablev20.addCell("2");

                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                    }

                    if (tradersList.get(2) != null) {
                        tablev20.addCell("3");
                        tablev20.addCell(new Phrase(tradersList.get(2).getCurrentStocks()));
                        tablev20.addCell(new Phrase(tradersList.get(2).getPurchaseValue()));
                        tablev20.addCell(new Phrase(tradersList.get(2).getSalesValue()));
                    } else {
                        tablev20.addCell("3");

                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                    }
                } else if (tradersSize == 4) {
                    if (tradersList.get(0) != null) {
                        tablev20.addCell("1");
                        tablev20.addCell(new Phrase(tradersList.get(0).getCurrentStocks()));
                        tablev20.addCell(new Phrase(tradersList.get(0).getPurchaseValue()));
                        tablev20.addCell(new Phrase(tradersList.get(0).getSalesValue()));
                    } else {
                        tablev20.addCell("1");

                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                    }
                    if (tradersList.get(1) != null) {
                        tablev20.addCell("2");
                        tablev20.addCell(new Phrase(tradersList.get(1).getCurrentStocks()));
                        tablev20.addCell(new Phrase(tradersList.get(1).getPurchaseValue()));
                        tablev20.addCell(new Phrase(tradersList.get(1).getSalesValue()));
                    } else {
                        tablev20.addCell("2");

                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                    }

                    if (tradersList.get(2) != null) {
                        tablev20.addCell("3");
                        tablev20.addCell(new Phrase(tradersList.get(2).getCurrentStocks()));
                        tablev20.addCell(new Phrase(tradersList.get(2).getPurchaseValue()));
                        tablev20.addCell(new Phrase(tradersList.get(2).getSalesValue()));
                    } else {
                        tablev20.addCell("3");

                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                    }
                    if (tradersList.get(3) != null) {
                        tablev20.addCell("4");
                        tablev20.addCell(new Phrase(tradersList.get(3).getCurrentStocks()));
                        tablev20.addCell(new Phrase(tradersList.get(3).getPurchaseValue()));
                        tablev20.addCell(new Phrase(tradersList.get(3).getSalesValue()));
                    } else {
                        tablev20.addCell("4");

                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                    }

                } else if (tradersSize == 5) {
                    if (tradersList.get(0) != null) {
                        tablev20.addCell("1");
                        tablev20.addCell(new Phrase(tradersList.get(0).getCurrentStocks()));
                        tablev20.addCell(new Phrase(tradersList.get(0).getPurchaseValue()));
                        tablev20.addCell(new Phrase(tradersList.get(0).getSalesValue()));
                    } else {
                        tablev20.addCell("1");

                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                    }
                    if (tradersList.get(1) != null) {
                        tablev20.addCell("2");
                        tablev20.addCell(new Phrase(tradersList.get(1).getCurrentStocks()));
                        tablev20.addCell(new Phrase(tradersList.get(1).getPurchaseValue()));
                        tablev20.addCell(new Phrase(tradersList.get(1).getSalesValue()));
                    } else {
                        tablev20.addCell("2");

                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                    }

                    if (tradersList.get(2) != null) {
                        tablev20.addCell("3");
                        tablev20.addCell(new Phrase(tradersList.get(2).getCurrentStocks()));
                        tablev20.addCell(new Phrase(tradersList.get(2).getPurchaseValue()));
                        tablev20.addCell(new Phrase(tradersList.get(2).getSalesValue()));
                    } else {
                        tablev20.addCell("3");

                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                    }
                    if (tradersList.get(3) != null) {
                        tablev20.addCell("4");
                        tablev20.addCell(new Phrase(tradersList.get(3).getCurrentStocks()));
                        tablev20.addCell(new Phrase(tradersList.get(3).getPurchaseValue()));
                        tablev20.addCell(new Phrase(tradersList.get(3).getSalesValue()));
                    } else {
                        tablev20.addCell("4");

                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                    }
                    if (tradersList.get(4) != null) {
                        tablev20.addCell("5");
                        tablev20.addCell(new Phrase(tradersList.get(4).getCurrentStocks()));
                        tablev20.addCell(new Phrase(tradersList.get(4).getPurchaseValue()));
                        tablev20.addCell(new Phrase(tradersList.get(4).getSalesValue()));
                    } else {
                        tablev20.addCell("5");

                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                    }
                } else if (tradersSize == 6) {
                    if (tradersList.get(0) != null) {
                        tablev20.addCell("1");
                        tablev20.addCell(new Phrase(tradersList.get(0).getCurrentStocks()));
                        tablev20.addCell(new Phrase(tradersList.get(0).getPurchaseValue()));
                        tablev20.addCell(new Phrase(tradersList.get(0).getSalesValue()));
                    } else {
                        tablev20.addCell("1");

                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                    }
                    if (tradersList.get(1) != null) {
                        tablev20.addCell("2");
                        tablev20.addCell(new Phrase(tradersList.get(1).getCurrentStocks()));
                        tablev20.addCell(new Phrase(tradersList.get(1).getPurchaseValue()));
                        tablev20.addCell(new Phrase(tradersList.get(1).getSalesValue()));
                    } else {
                        tablev20.addCell("2");

                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                    }

                    if (tradersList.get(2) != null) {
                        tablev20.addCell("3");
                        tablev20.addCell(new Phrase(tradersList.get(2).getCurrentStocks()));
                        tablev20.addCell(new Phrase(tradersList.get(2).getPurchaseValue()));
                        tablev20.addCell(new Phrase(tradersList.get(2).getSalesValue()));
                    } else {
                        tablev20.addCell("3");

                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                    }
                    if (tradersList.get(3) != null) {
                        tablev20.addCell("4");
                        tablev20.addCell(new Phrase(tradersList.get(3).getCurrentStocks()));
                        tablev20.addCell(new Phrase(tradersList.get(3).getPurchaseValue()));
                        tablev20.addCell(new Phrase(tradersList.get(3).getSalesValue()));
                    } else {
                        tablev20.addCell("4");

                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                    }
                    if (tradersList.get(4) != null) {
                        tablev20.addCell("5");
                        tablev20.addCell(new Phrase(tradersList.get(4).getCurrentStocks()));
                        tablev20.addCell(new Phrase(tradersList.get(4).getPurchaseValue()));
                        tablev20.addCell(new Phrase(tradersList.get(4).getSalesValue()));
                    } else {
                        tablev20.addCell("5");

                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                    }
                    if (tradersList.get(5) != null) {
                        tablev20.addCell("6");
                        tablev20.addCell(new Phrase(tradersList.get(5).getCurrentStocks()));
                        tablev20.addCell(new Phrase(tradersList.get(5).getPurchaseValue()));
                        tablev20.addCell(new Phrase(tradersList.get(5).getSalesValue()));
                    } else {
                        tablev20.addCell("6");

                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                    }
                } else if (tradersSize == 7) {
                    if (tradersList.get(0) != null) {
                        tablev20.addCell("1");
                        tablev20.addCell(new Phrase(tradersList.get(0).getCurrentStocks()));
                        tablev20.addCell(new Phrase(tradersList.get(0).getPurchaseValue()));
                        tablev20.addCell(new Phrase(tradersList.get(0).getSalesValue()));
                    } else {
                        tablev20.addCell("1");

                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                    }
                    if (tradersList.get(1) != null) {
                        tablev20.addCell("2");
                        tablev20.addCell(new Phrase(tradersList.get(1).getCurrentStocks()));
                        tablev20.addCell(new Phrase(tradersList.get(1).getPurchaseValue()));
                        tablev20.addCell(new Phrase(tradersList.get(1).getSalesValue()));
                    } else {
                        tablev20.addCell("2");

                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                    }

                    if (tradersList.get(2) != null) {
                        tablev20.addCell("3");
                        tablev20.addCell(new Phrase(tradersList.get(2).getCurrentStocks()));
                        tablev20.addCell(new Phrase(tradersList.get(2).getPurchaseValue()));
                        tablev20.addCell(new Phrase(tradersList.get(2).getSalesValue()));
                    } else {
                        tablev20.addCell("3");

                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                    }
                    if (tradersList.get(3) != null) {
                        tablev20.addCell("4");
                        tablev20.addCell(new Phrase(tradersList.get(3).getCurrentStocks()));
                        tablev20.addCell(new Phrase(tradersList.get(3).getPurchaseValue()));
                        tablev20.addCell(new Phrase(tradersList.get(3).getSalesValue()));
                    } else {
                        tablev20.addCell("4");

                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                    }
                    if (tradersList.get(4) != null) {
                        tablev20.addCell("5");
                        tablev20.addCell(new Phrase(tradersList.get(4).getCurrentStocks()));
                        tablev20.addCell(new Phrase(tradersList.get(4).getPurchaseValue()));
                        tablev20.addCell(new Phrase(tradersList.get(4).getSalesValue()));
                    } else {
                        tablev20.addCell("5");

                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                    }
                    if (tradersList.get(5) != null) {
                        tablev20.addCell("6");
                        tablev20.addCell(new Phrase(tradersList.get(5).getCurrentStocks()));
                        tablev20.addCell(new Phrase(tradersList.get(5).getPurchaseValue()));
                        tablev20.addCell(new Phrase(tradersList.get(5).getSalesValue()));
                    } else {
                        tablev20.addCell("6");

                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                    }
                    if (tradersList.get(6) != null) {
                        tablev20.addCell("7");
                        tablev20.addCell(new Phrase(tradersList.get(6).getCurrentStocks()));
                        tablev20.addCell(new Phrase(tradersList.get(6).getPurchaseValue()));
                        tablev20.addCell(new Phrase(tradersList.get(6).getSalesValue()));
                    } else {
                        tablev20.addCell("7");

                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                    }
                } else if (tradersSize == 8) {
                    if (tradersList.get(0) != null) {
                        tablev20.addCell("1");
                        tablev20.addCell(new Phrase(tradersList.get(0).getCurrentStocks()));
                        tablev20.addCell(new Phrase(tradersList.get(0).getPurchaseValue()));
                        tablev20.addCell(new Phrase(tradersList.get(0).getSalesValue()));
                    } else {
                        tablev20.addCell("1");

                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                    }
                    if (tradersList.get(1) != null) {
                        tablev20.addCell("2");
                        tablev20.addCell(new Phrase(tradersList.get(1).getCurrentStocks()));
                        tablev20.addCell(new Phrase(tradersList.get(1).getPurchaseValue()));
                        tablev20.addCell(new Phrase(tradersList.get(1).getSalesValue()));
                    } else {
                        tablev20.addCell("2");

                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                    }

                    if (tradersList.get(2) != null) {
                        tablev20.addCell("3");
                        tablev20.addCell(new Phrase(tradersList.get(2).getCurrentStocks()));
                        tablev20.addCell(new Phrase(tradersList.get(2).getPurchaseValue()));
                        tablev20.addCell(new Phrase(tradersList.get(2).getSalesValue()));
                    } else {
                        tablev20.addCell("3");

                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                    }
                    if (tradersList.get(3) != null) {
                        tablev20.addCell("4");
                        tablev20.addCell(new Phrase(tradersList.get(3).getCurrentStocks()));
                        tablev20.addCell(new Phrase(tradersList.get(3).getPurchaseValue()));
                        tablev20.addCell(new Phrase(tradersList.get(3).getSalesValue()));
                    } else {
                        tablev20.addCell("4");

                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                    }
                    if (tradersList.get(4) != null) {
                        tablev20.addCell("5");
                        tablev20.addCell(new Phrase(tradersList.get(4).getCurrentStocks()));
                        tablev20.addCell(new Phrase(tradersList.get(4).getPurchaseValue()));
                        tablev20.addCell(new Phrase(tradersList.get(4).getSalesValue()));
                    } else {
                        tablev20.addCell("5");

                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                    }
                    if (tradersList.get(5) != null) {
                        tablev20.addCell("6");
                        tablev20.addCell(new Phrase(tradersList.get(5).getCurrentStocks()));
                        tablev20.addCell(new Phrase(tradersList.get(5).getPurchaseValue()));
                        tablev20.addCell(new Phrase(tradersList.get(5).getSalesValue()));
                    } else {
                        tablev20.addCell("6");

                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                    }
                    if (tradersList.get(6) != null) {
                        tablev20.addCell("7");
                        tablev20.addCell(new Phrase(tradersList.get(6).getCurrentStocks()));
                        tablev20.addCell(new Phrase(tradersList.get(6).getPurchaseValue()));
                        tablev20.addCell(new Phrase(tradersList.get(6).getSalesValue()));
                    } else {
                        tablev20.addCell("7");

                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                    }
                    if (tradersList.get(7) != null) {
                        tablev20.addCell("8");
                        tablev20.addCell(new Phrase(tradersList.get(7).getCurrentStocks()));
                        tablev20.addCell(new Phrase(tradersList.get(7).getPurchaseValue()));
                        tablev20.addCell(new Phrase(tradersList.get(7).getSalesValue()));
                    } else {
                        tablev20.addCell("8");

                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                        tablev20.addCell(new Phrase(""));
                    }
                }
            }

//            tablev20.addCell("2");
//            tablev20.addCell("");
//            tablev20.addCell("");
//            tablev20.addCell("");
//
//            tablev20.addCell("3");
//            tablev20.addCell("");
//            tablev20.addCell("");
//            tablev20.addCell("");
//
//            tablev20.addCell("4");
//            tablev20.addCell("");
//            tablev20.addCell("");
//            tablev20.addCell("");
//
//            tablev20.addCell("5");
//            tablev20.addCell("");
//            tablev20.addCell("");
//            tablev20.addCell("");
//
//            tablev20.addCell("6");
//            tablev20.addCell("");
//            tablev20.addCell("");
//            tablev20.addCell("");
//
//            tablev20.addCell("7");
//            tablev20.addCell("");
//            tablev20.addCell("");
//            tablev20.addCell("");
//
//            tablev20.addCell("8");
//            tablev20.addCell("");
//            tablev20.addCell("");
//            tablev20.addCell("");
            document.add(tablev20);

            Paragraph v20 = new Paragraph("For manufacturing units\n\n", canFont);
            v20.setAlignment(Element.ALIGN_LEFT);
            document.add(v20);

            PdfPTable tablev21 = new PdfPTable(3);
            tablev21.setWidthPercentage(100f);

            tablev21.setWidths(new float[]{1, 5, 4});
            tablev21.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev21.addCell("Sl.No.");
            tablev21.addCell("Major items");
            tablev21.addCell("Sales Value (INR)");
            if (manufList != null && !manufList.isEmpty()) {
                int manufListsize = manufList.size();
                if (manufListsize == 1) {
                    if (manufList.get(0) != null) {

                        tablev21.addCell("1");
                        tablev21.addCell(new Phrase(manufList.get(0).getItemName()));
                        tablev21.addCell(new Phrase(manufList.get(0).getSalesValue()));
                    } else {
                        tablev21.addCell("1");
                        tablev21.addCell(" ");
                        tablev21.addCell(" ");

                    }
                }
                if (manufListsize == 2) {
                    if (manufList.get(0) != null) {

                        tablev21.addCell("1");
                        tablev21.addCell(new Phrase(manufList.get(0).getItemName()));
                        tablev21.addCell(new Phrase(manufList.get(0).getSalesValue()));
                    } else {
                        tablev21.addCell("1");
                        tablev21.addCell(" ");
                        tablev21.addCell(" ");

                    }
                    if (manufList != null && manufList.get(1) != null) {
                        tablev21.addCell("2");
                        tablev21.addCell(new Phrase(manufList.get(1).getItemName()));
                        tablev21.addCell(new Phrase(manufList.get(1).getSalesValue()));

                    } else {
                        tablev21.addCell("2");
                        tablev21.addCell(" ");
                        tablev21.addCell(" ");

                    }

                }
                if (manufListsize == 3) {
                    if (manufList.get(0) != null) {

                        tablev21.addCell("1");
                        tablev21.addCell(new Phrase(manufList.get(0).getItemName()));
                        tablev21.addCell(new Phrase(manufList.get(0).getSalesValue()));
                    } else {
                        tablev21.addCell("1");
                        tablev21.addCell(" ");
                        tablev21.addCell(" ");

                    }
                    if (manufList != null && manufList.get(1) != null) {
                        tablev21.addCell("2");
                        tablev21.addCell(new Phrase(manufList.get(1).getItemName()));
                        tablev21.addCell(new Phrase(manufList.get(1).getSalesValue()));

                    } else {
                        tablev21.addCell("2");
                        tablev21.addCell(" ");
                        tablev21.addCell(" ");

                    }
                    if (manufList != null && manufList.get(2) != null) {

                        tablev21.addCell("3");
                        tablev21.addCell(new Phrase(manufList.get(2).getItemName()));
                        tablev21.addCell(new Phrase(manufList.get(2).getSalesValue()));
                    } else {
                        tablev21.addCell("3");
                        tablev21.addCell(" ");
                        tablev21.addCell(" ");

                    }
                }
                if (manufListsize == 4) {
                    if (manufList.get(0) != null) {

                        tablev21.addCell("1");
                        tablev21.addCell(new Phrase(manufList.get(0).getItemName()));
                        tablev21.addCell(new Phrase(manufList.get(0).getSalesValue()));
                    } else {
                        tablev21.addCell("1");
                        tablev21.addCell(" ");
                        tablev21.addCell(" ");

                    }
                    if (manufList != null && manufList.get(1) != null) {
                        tablev21.addCell("2");
                        tablev21.addCell(new Phrase(manufList.get(1).getItemName()));
                        tablev21.addCell(new Phrase(manufList.get(1).getSalesValue()));

                    } else {
                        tablev21.addCell("2");
                        tablev21.addCell(" ");
                        tablev21.addCell(" ");

                    }
                    if (manufList != null && manufList.get(2) != null) {

                        tablev21.addCell("3");
                        tablev21.addCell(new Phrase(manufList.get(2).getItemName()));
                        tablev21.addCell(new Phrase(manufList.get(2).getSalesValue()));
                    } else {
                        tablev21.addCell("3");
                        tablev21.addCell(" ");
                        tablev21.addCell(" ");

                    }
                    if (manufList != null && manufList.get(3) != null) {

                        tablev21.addCell("4");
                        tablev21.addCell(new Phrase(manufList.get(3).getItemName()));
                        tablev21.addCell(new Phrase(manufList.get(3).getSalesValue()));
                    } else {
                        tablev21.addCell("4");
                        tablev21.addCell(" ");
                        tablev21.addCell(" ");

                    }

                }

            }

//            
//            tablev21.addCell("2");
//            tablev21.addCell("");
//            tablev21.addCell("");
//
//            tablev21.addCell("3");
//            tablev21.addCell("");
//            tablev21.addCell("");
//
//            tablev21.addCell("4");
//            tablev21.addCell("");
//            tablev21.addCell("");
            document.add(tablev21);

            Paragraph v21 = new Paragraph("Details of movable assets in the enterprise ? for all units\n\n", canFont);
            v21.setAlignment(Element.ALIGN_LEFT);
            document.add(v21);

            PdfPTable tablev22 = new PdfPTable(3);
            tablev22.setWidthPercentage(100f);

            tablev22.setWidths(new float[]{1, 5, 4});
            tablev22.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev22.addCell("Sl.No.");
            tablev22.addCell("Assets/ Equipment");
            tablev22.addCell("Estimated market value (INR)");

            if (movableList != null && !movableList.isEmpty()) {
                int movableListsize = movableList.size();
                if (movableListsize == 1) {
                    if (movableList.get(0) != null) {

                        tablev22.addCell("1");
                        tablev22.addCell(new Phrase(movableList.get(0).getAssetsOrEquipment()));
                        tablev22.addCell(new Phrase(movableList.get(0).getEstimatedMarketValue()));
                    } else {
                        tablev22.addCell("1");
                        tablev22.addCell(" ");
                        tablev22.addCell(" ");
                    }

                } else if (movableListsize == 2) {
                    if (movableList.get(0) != null) {

                        tablev22.addCell("1");
                        tablev22.addCell(new Phrase(movableList.get(0).getAssetsOrEquipment()));
                        tablev22.addCell(new Phrase(movableList.get(0).getEstimatedMarketValue()));
                    } else {
                        tablev22.addCell("1");
                        tablev22.addCell(" ");
                        tablev22.addCell(" ");
                    }
                    if (movableList != null && movableList.get(1) != null) {
                        tablev22.addCell("2");
                        tablev22.addCell(new Phrase(movableList.get(1).getAssetsOrEquipment()));
                        tablev22.addCell(new Phrase(movableList.get(1).getEstimatedMarketValue()));
                    } else {
                        tablev22.addCell("2");
                        tablev22.addCell(" ");
                        tablev22.addCell(" ");
                    }

                } else if (movableListsize == 3) {
                    if (movableList.get(0) != null) {

                        tablev22.addCell("1");
                        tablev22.addCell(new Phrase(movableList.get(0).getAssetsOrEquipment()));
                        tablev22.addCell(new Phrase(movableList.get(0).getEstimatedMarketValue()));
                    } else {
                        tablev22.addCell("1");
                        tablev22.addCell(" ");
                        tablev22.addCell(" ");
                    }
                    if (movableList != null && movableList.get(1) != null) {
                        tablev22.addCell("2");
                        tablev22.addCell(new Phrase(movableList.get(1).getAssetsOrEquipment()));
                        tablev22.addCell(new Phrase(movableList.get(1).getEstimatedMarketValue()));
                    } else {
                        tablev22.addCell("2");
                        tablev22.addCell(" ");
                        tablev22.addCell(" ");
                    }
                    if (movableList != null && movableList.get(2) != null) {
                        tablev22.addCell("3");
                        tablev22.addCell(new Phrase(movableList.get(2).getAssetsOrEquipment()));
                        tablev22.addCell(new Phrase(movableList.get(2).getEstimatedMarketValue()));
                    } else {
                        tablev22.addCell("3");
                        tablev22.addCell(" ");
                        tablev22.addCell(" ");
                    }

                } else if (movableListsize == 4) {
                    if (movableList.get(0) != null) {

                        tablev22.addCell("1");
                        tablev22.addCell(new Phrase(movableList.get(0).getAssetsOrEquipment()));
                        tablev22.addCell(new Phrase(movableList.get(0).getEstimatedMarketValue()));
                    } else {
                        tablev22.addCell("1");
                        tablev22.addCell(" ");
                        tablev22.addCell(" ");
                    }
                    if (movableList != null && movableList.get(1) != null) {
                        tablev22.addCell("2");
                        tablev22.addCell(new Phrase(movableList.get(1).getAssetsOrEquipment()));
                        tablev22.addCell(new Phrase(movableList.get(1).getEstimatedMarketValue()));
                    } else {
                        tablev22.addCell("2");
                        tablev22.addCell(" ");
                        tablev22.addCell(" ");
                    }
                    if (movableList != null && movableList.get(2) != null) {
                        tablev22.addCell("3");
                        tablev22.addCell(new Phrase(movableList.get(2).getAssetsOrEquipment()));
                        tablev22.addCell(new Phrase(movableList.get(2).getEstimatedMarketValue()));
                    } else {
                        tablev22.addCell("3");
                        tablev22.addCell(" ");
                        tablev22.addCell(" ");
                    }
                    if (movableList != null && movableList.get(3) != null) {
                        tablev22.addCell("4");
                        tablev22.addCell(new Phrase(movableList.get(3).getAssetsOrEquipment()));
                        tablev22.addCell(new Phrase(movableList.get(3).getEstimatedMarketValue()));
                    } else {
                        tablev22.addCell("4");
                        tablev22.addCell(" ");
                        tablev22.addCell(" ");
                    }
                }

            }
            document.add(tablev22);
//            document.newPage();
//            String insidePicture = appraisal.getInsidePicture1();
//            byte[] imageBytes = convert.decodeImage(insidePicture);
//            Image img3 = Image.getInstance(imageBytes);
//            PdfPTable imagetable = new PdfPTable(1);
//            imagetable.setWidthPercentage(50);
//            Paragraph p = new Paragraph("The quick brown ");
//            p.add(new Chunk(img3, 0, 0, true));
//            PdfPCell cell = new PdfPCell();
//            cell.addElement(p);
//            imagetable.addCell(cell);
//            document.newPage();
            document.add(new Paragraph(""));
            tablev22.setSpacingAfter(5f);
            document.add(new Paragraph(""));

            PdfPTable tablev23 = new PdfPTable(2);
            tablev23.setWidthPercentage(100f);

            tablev23.setWidths(new float[]{5, 5});
            tablev23.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev23.addCell("Name of Applicant");
            tablev23.addCell(appraisal.getApplicantname() != null && !appraisal.getApplicantname().equalsIgnoreCase("null") ? appraisal.getApplicantname() : " ");
            tablev23.addCell("Application Number");
            tablev23.addCell(appraisal.getApplicationId() != null && !appraisal.getApplicationId().equalsIgnoreCase("null") ? appraisal.getApplicationId() : " ");

            document.add(tablev23);
            tablev23.setSpacingAfter(5f);
            document.add(new Paragraph(" "));

            PdfPTable tablev24 = new PdfPTable(2);
            tablev24.setWidthPercentage(100f);

            tablev24.setWidths(new float[]{5, 5});
            tablev24.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev24.addCell("Credit Score.");
//            double creditScored = appraisal.getCredit_Score();
            String creditScore = appraisal.getCredit_Score();
            tablev24.addCell(creditScore != null && !creditScore.equalsIgnoreCase("null") ? creditScore : "0.0");

            tablev24.addCell("Recommendation");
            tablev24.addCell("");
            document.add(tablev24);

            document.add(new Paragraph(" "));
            tablev24.setSpacingAfter(5f);

            PdfPTable tablev25 = new PdfPTable(2);
            tablev25.setWidthPercentage(100f);

            tablev25.setWidths(new float[]{5, 5});
            tablev25.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev25.addCell("Field Executive (Signature)");
            tablev25.addCell("");

            tablev25.addCell("Field Executive (Name)");
            tablev25.addCell(appraisal.getFX_Name() != null && !appraisal.getFX_Name().equalsIgnoreCase("null") ? appraisal.getFX_Name() : " ");

            tablev25.addCell("Date of Appraisal");
            tablev25.addCell(appraisal.getApplicationDate() != null && !appraisal.getApplicationDate().equalsIgnoreCase("null") ? appraisal.getApplicationDate() : " ");

            document.add(tablev25);
            document.add(new Paragraph(""));
            tablev25.setSpacingAfter(5f);

//            document.newPage();
            //Removing Guarantor Details
//            document.newPage();
//            
//             
//            Paragraph v22=new Paragraph("Annexure 2 � Guarantor details\n\n",canFont);
//           v22.setAlignment(Element.ALIGN_CENTER);
//           document.add(v22); 
//           
//            Paragraph v23=new Paragraph("(to be filled by FX)\n\n",canFont);
//           v23.setAlignment(Element.ALIGN_CENTER);
//           document.add(v23);
//           
//           Paragraph pv6=new Paragraph("Name of Applicant:");
//            pv6.add(underLine(""));
//            pv6.add("                      Contact No:  ");
//            pv6.add(underLine(""));
//           document.add(pv6);
//            Paragraph pv7=new Paragraph("Name of Guarantor:");
//            pv7.add(underLine(""));
//           document.add(pv7);
//            Paragraph pv8=new Paragraph("Relationship of Guarantor with applicant:");
//            pv8.add(underLine(""));
//            document.add(pv8);
//         //  document.add(new Paragraph("Name of Applicant:___________________  Contact No: ___________________   "));
//           //document.add(new Paragraph("Name of Guarantor:___________________ "));
//           
//          // document.add(new Paragraph("Relationship of Guarantor with applicant:___________________"));
//           
//           Paragraph v24=new Paragraph("(Guarantor should not be a blood relation. In case of blood relation, the guarantor must not be sharing the same house and should not be dependent on the client.)\n\n",canFont);
//           v24.setAlignment(Element.ALIGN_LEFT);
//           document.add(v24);
//           
//            Paragraph v25=new Paragraph("Guarantor Address\n\n",canFont);
//           v25.setAlignment(Element.ALIGN_LEFT);
//           document.add(v25);
//           
//            PdfPTable tablev26 = new PdfPTable(4);
//             tablev26.setWidthPercentage(100f);
//  
//            tablev26.setWidths(new float[]{3,5,5,5});
//            tablev26.setHorizontalAlignment(Element.ALIGN_CENTER); 
//            
//            tablev26.addCell("");
//            tablev26.addCell(new Phrase("Current Address (Residence)",canFont));
//            tablev26.addCell(new Phrase("Business Address",canFont));
//            tablev26.addCell(new Phrase("Permanent Address",canFont));
//           
//            tablev26.addCell("Address");
//            tablev26.addCell("");
//            tablev26.addCell("");
//            tablev26.addCell("");
//            
//             tablev26.addCell("PIN");
//            tablev26.addCell("");
//            tablev26.addCell("");
//            tablev26.addCell("");
//            
//             tablev26.addCell("Landmark");
//            tablev26.addCell("");
//            tablev26.addCell("");
//            tablev26.addCell("");
//            
//             tablev26.addCell("Contact Number");
//            tablev26.addCell("");
//            tablev26.addCell("");
//            tablev26.addCell("");
//            
//            document.add(tablev26);
//           
//            document.add(new Paragraph(" "));
//           tablev26.setSpacingAfter(5f);
            document.close();
            writer.close();

        } catch (DocumentException e) {
            e.printStackTrace();
        }
        System.out.println("***********************PDF Generation method END***************************");
        return subfilepath;
    }

    public String generateGuarantorPDF(FXAppraisalForm appraisal, String solid_code) throws IOException {
        Document document = new Document();
//        UnderLine lineaa = new UnderLine();
        String rootdirectory = rb.getString("rootdirectory");
        try {
            Font canFont = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLD);
            //Font canFont = new Font(Font.FontFamily.TIMES_ROMAN, 11, Font.BOLD);
            Font canFont1 = new Font(Font.FontFamily.TIMES_ROMAN, 13, Font.BOLD);
            // Font canFont1 = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLD);
            Font redFont = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.NORMAL);
            // Font redFont = new Font(Font.FontFamily.TIMES_ROMAN, 11, Font.NORMAL);
            Font subFont = new Font(Font.FontFamily.TIMES_ROMAN, 12);
            //Font subFont = new Font(Font.FontFamily.TIMES_ROMAN, 11);
            Font smallBold = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLDITALIC);
            Font canFont2 = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLD);
            //  Font smallBold = new Font(Font.Family.TIMES_ROMAN, 11, Font.BOLDITALIC

//            String rootdirectory = "E:\\FXAppraisalViewPDF";
            String subfilepath = null;
            File stimeStampdir = new File(rootdirectory + File.separator + solid_code);
            if (!stimeStampdir.exists()) {
                stimeStampdir.mkdir();
                File ApplicationIDdir = new File(stimeStampdir + File.separator + appraisal.getApplicationId());
                if (!ApplicationIDdir.exists()) {
                    ApplicationIDdir.mkdir();
                    subfilepath = ApplicationIDdir + File.separator + "Guarantor_" + appraisal.getApplicationId() + ".pdf";
                } else {
                    subfilepath = ApplicationIDdir + File.separator + "Guarantor_" + appraisal.getApplicationId() + ".pdf";
                }

            } else {
                File ApplicationIDdir = new File(stimeStampdir + File.separator + appraisal.getApplicationId());
                if (!ApplicationIDdir.exists()) {
                    ApplicationIDdir.mkdir();
                    subfilepath = ApplicationIDdir + File.separator + "Guarantor_" + appraisal.getApplicationId() + ".pdf";
                } else {
                    subfilepath = ApplicationIDdir + File.separator + "Guarantor_" + appraisal.getApplicationId() + ".pdf";
                }
            }

            PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(subfilepath));
            document.open();
            //FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)  Add this line to change font size
            Paragraph v22 = new Paragraph("Annexure 2 – Guarantor details\n\n", canFont);
            v22.setAlignment(Element.ALIGN_CENTER);
            document.add(v22);
            Paragraph v23 = new Paragraph("(to be filled by FX)\n\n", canFont);
            v23.setAlignment(Element.ALIGN_CENTER);
            document.add(v23);
            //Need to add this to change font size
            document.add(new Paragraph("Date: " + underLine("") + "\n"));
            document.add(new Paragraph("Name of the Applicant: " + ((appraisal.getApplicantname() != null && !appraisal.getApplicantname().equalsIgnoreCase("null")) ? underLine(appraisal.getApplicantname()) : underLine(" ")) + "                           Mobile No.: " + ((appraisal.getMobileNo() != null && !appraisal.getMobileNo().equalsIgnoreCase("null")) ? underLine(appraisal.getMobileNo()) : underLine(" ")), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            document.add(new Paragraph("Name of Guarantor: " + ((appraisal.getGuarantorName() != null && !appraisal.getGuarantorName().equalsIgnoreCase("null")) ? underLine(appraisal.getGuarantorName()) : underLine(" ")), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            document.add(new Paragraph("Relationship of Guarantor with applicant: " + ((appraisal.getGuarantorRelationshipWithApplicant() != null && !appraisal.getGuarantorRelationshipWithApplicant().equalsIgnoreCase("null")) ? DropDownData.relation.get(appraisal.getGuarantorRelationshipWithApplicant()) : underLine(" ")), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
//            Paragraph pv6 = new Paragraph("Name of Applicant:");
//            pv6.add((appraisal.getApplicantname() != null && !appraisal.getApplicantname().equalsIgnoreCase("null")) ? underLine(appraisal.getApplicantname()) : underLine(" "));
//            pv6.add("                      Contact No:  ");
//            pv6.add((appraisal.getMobileNo() != null && !appraisal.getMobileNo().equalsIgnoreCase("null")) ? underLine(appraisal.getMobileNo()) : underLine(" "));
//            document.add(pv6);
//            Paragraph pv7 = new Paragraph("Name of Guarantor:");
//            pv7.add(appraisal.getGuarantorName() != null && !appraisal.getGuarantorName().equalsIgnoreCase("null") ? underLine(appraisal.getGuarantorName()) : underLine(" "));
//            document.add(pv7);
//            Paragraph pv8 = new Paragraph("Relationship of Guarantor with applicant:");
//            String guarantorrelationwithapplicant = appraisal.getGuarantorRelationshipWithApplicant();
//            pv8.add((guarantorrelationwithapplicant != null && !guarantorrelationwithapplicant.equalsIgnoreCase("null") ? DropDownData.relation.get(guarantorrelationwithapplicant) :" "));
//            document.add(pv8);
//            Paragraph v24 = new Paragraph("(Guarantor should not be a blood relation. In case of blood relation, the guarantor must not be sharing the same house and should not be dependent on the client.)\n\n", canFont);
//            v24.setAlignment(Element.ALIGN_LEFT);
//            document.add(v24);

            Paragraph v25 = new Paragraph("Guarantor Address\n\n", canFont);
            v25.setAlignment(Element.ALIGN_LEFT);
            document.add(v25);

            PdfPTable tablev26 = new PdfPTable(4);
            tablev26.setWidthPercentage(100f);

            tablev26.setWidths(new float[]{3, 5, 5, 5});
            tablev26.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev26.addCell("");
            tablev26.addCell(new Phrase("Current Address (Residence)", canFont));
            tablev26.addCell(new Phrase("Business Address", canFont));
            tablev26.addCell(new Phrase("Permanent Address", canFont));

            String GuarantorCurrentAddressHNo = (appraisal.getGuarantorCurrentAddressHNo() != null && !appraisal.getGuarantorCurrentAddressHNo().equalsIgnoreCase("null") ? (appraisal.getGuarantorCurrentAddressHNo() + ",") : " ");
            String GuarantorCurrentAddressFloor = (appraisal.getGuarantorCurrentAddressFloor() != null && !appraisal.getGuarantorCurrentAddressFloor().equalsIgnoreCase("null") ? (appraisal.getGuarantorCurrentAddressFloor() + ",") : " ");
            String GuarantorCurrentAddressStreet = (appraisal.getGuarantorCurrentAddressStreet() != null && !appraisal.getGuarantorCurrentAddressStreet().equalsIgnoreCase("null") ? (appraisal.getGuarantorCurrentAddressStreet() + ",") : " ");
            String GuarantorCurrentAddressPlace = (appraisal.getGuarantorCurrentAddressPlace() != null && !appraisal.getGuarantorCurrentAddressPlace().equalsIgnoreCase("null") ? (appraisal.getGuarantorCurrentAddressPlace() + ",") : " ");
            String GuarantorCurrentAddressDist = (appraisal.getGuarantorCurrentAddressDist() != null && !appraisal.getGuarantorCurrentAddressDist().equalsIgnoreCase("null") ? (appraisal.getGuarantorCurrentAddressDist() + " ") : " ");
            String GuarantorBusinessAddressShopName = (appraisal.getGuarantorBusinessAddressShopName() != null && !appraisal.getGuarantorBusinessAddressShopName().equalsIgnoreCase("null") ? (appraisal.getGuarantorBusinessAddressShopName() + ",") : " ");
            String GuarantorBusinessAddressHNo = (appraisal.getGuarantorBusinessAddressHNo() != null && !appraisal.getGuarantorBusinessAddressHNo().equalsIgnoreCase("null") ? (appraisal.getGuarantorBusinessAddressHNo() + ",") : " ");
            String GuarantorBusinessAddressFloor = (appraisal.getGuarantorBusinessAddressFloor() != null && !appraisal.getGuarantorBusinessAddressFloor().equalsIgnoreCase("null") ? (appraisal.getGuarantorBusinessAddressFloor() + ",") : " ");
            String GuarantorBusinessAddressStreet = (appraisal.getGuarantorBusinessAddressStreet() != null && !appraisal.getGuarantorBusinessAddressStreet().equalsIgnoreCase("null") ? (appraisal.getGuarantorBusinessAddressStreet() + ",") : " ");
            String GuarantorBusinessAddressPlace = (appraisal.getGuarantorBusinessAddressPlace() != null && !appraisal.getGuarantorBusinessAddressPlace().equalsIgnoreCase("null") ? (appraisal.getGuarantorBusinessAddressPlace() + ",") : " ");
            String GuarantorBusinessAddressDist = (appraisal.getGuarantorBusinessAddressDist() != null && !appraisal.getGuarantorBusinessAddressDist().equalsIgnoreCase("null") ? (appraisal.getGuarantorBusinessAddressDist() + " ") : " ");
            String GuarantorPermanentAddressShopName = (appraisal.getGuarantorBusinessAddressHNo() != null && !appraisal.getGuarantorBusinessAddressHNo().equalsIgnoreCase("null") ? (appraisal.getGuarantorBusinessAddressHNo() + ",") : " ");
            String GuarantorPermanentAddressHNo = (appraisal.getGuarantorPermanentAddressHNo() != null && !appraisal.getGuarantorPermanentAddressHNo().equalsIgnoreCase("null") ? (appraisal.getGuarantorPermanentAddressHNo() + ",") : " ");
            String GuarantorPermanentAddressStreet = (appraisal.getGuarantorPermanentAddressStreet() != null && !appraisal.getGuarantorPermanentAddressStreet().equalsIgnoreCase("null") ? (appraisal.getGuarantorPermanentAddressStreet() + ",") : " ");
            String GuarantorPermanentAddressFloor = (appraisal.getGuarantorPermanentAddressFloor() != null && !appraisal.getGuarantorPermanentAddressFloor().equalsIgnoreCase("null") ? (appraisal.getGuarantorPermanentAddressFloor() + ",") : " ");
            String GuarantorPermanentAddressPlace = (appraisal.getGuarantorPermanentAddressPlace() != null && !appraisal.getGuarantorPermanentAddressPlace().equalsIgnoreCase("null") ? (appraisal.getGuarantorPermanentAddressPlace() + ",") : " ");
            String GuarantorPermanentAddressDist = (appraisal.getGuarantorPermanentAddressDist() != null && !appraisal.getGuarantorPermanentAddressDist().equalsIgnoreCase("null") ? (appraisal.getGuarantorPermanentAddressDist() + " ") : " ");

            tablev26.addCell("Address");
            tablev26.addCell(GuarantorCurrentAddressHNo + GuarantorCurrentAddressFloor + GuarantorCurrentAddressStreet + GuarantorCurrentAddressPlace + GuarantorCurrentAddressDist);
            tablev26.addCell(GuarantorBusinessAddressShopName + GuarantorBusinessAddressHNo + GuarantorBusinessAddressFloor + GuarantorBusinessAddressStreet + GuarantorBusinessAddressPlace + GuarantorBusinessAddressDist);
            tablev26.addCell(GuarantorPermanentAddressShopName + GuarantorPermanentAddressHNo + GuarantorPermanentAddressFloor + GuarantorPermanentAddressStreet + GuarantorPermanentAddressPlace + GuarantorPermanentAddressDist);

            tablev26.addCell("PIN");
            tablev26.addCell(appraisal.getGuarantorCurrentAddressPin() != null && !appraisal.getGuarantorCurrentAddressPin().equalsIgnoreCase("null") ? appraisal.getGuarantorCurrentAddressPin() : " ");
            tablev26.addCell(appraisal.getGuarantorBusinessAddressPin() != null && !appraisal.getGuarantorBusinessAddressPin().equalsIgnoreCase("null") ? appraisal.getGuarantorBusinessAddressPin() : " ");
            tablev26.addCell(appraisal.getGuarantorPermanentAddressPin() != null && !appraisal.getGuarantorPermanentAddressPin().equalsIgnoreCase("null") ? appraisal.getGuarantorPermanentAddressPin() : " ");

            tablev26.addCell("Landmark");
            tablev26.addCell(appraisal.getGuarantorCurrentAddressLandmark() != null && !appraisal.getGuarantorCurrentAddressLandmark().equalsIgnoreCase("null") ? appraisal.getGuarantorCurrentAddressLandmark() : " ");
            tablev26.addCell(appraisal.getGuarantorBusinessAddressLandmark() != null && !appraisal.getGuarantorBusinessAddressLandmark().equalsIgnoreCase("null") ? appraisal.getGuarantorBusinessAddressLandmark() : " ");
            tablev26.addCell(appraisal.getGuarantorPermanentAddressLandmark() != null && !appraisal.getGuarantorPermanentAddressLandmark().equalsIgnoreCase("null") ? appraisal.getGuarantorPermanentAddressLandmark() : " ");

            tablev26.addCell("Contact Number");
            tablev26.addCell(appraisal.getGuarantorContactNo() != null && !appraisal.getGuarantorContactNo().equalsIgnoreCase("null") ? appraisal.getGuarantorContactNo() : " ");
            tablev26.addCell(appraisal.getGuarantorContactNo() != null && !appraisal.getGuarantorContactNo().equalsIgnoreCase("null") ? appraisal.getGuarantorContactNo() : " ");
            tablev26.addCell(appraisal.getGuarantorContactNo() != null && !appraisal.getGuarantorContactNo().equalsIgnoreCase("null") ? appraisal.getGuarantorContactNo() : " ");

            document.add(tablev26);

            document.add(new Paragraph(" "));
            tablev26.setSpacingAfter(5f);
            document.close();
            writer.close();

        } catch (DocumentException e) {
            e.printStackTrace();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        return null;
    }

    public String generateKYCDOCPDF(FXAppraisalForm appraisal, String solid_code) throws IOException, DocumentException {
        System.out.println("#############generateKYCDOCPDF###################");
        String rootdirectory = rb.getString("rootdirectory");
        String subfilepath = null;
        Document document = null;
        PdfWriter writer = null;
        try {
            Font canFont = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLD);
            document = new Document();
            File stimeStampdir = new File(rootdirectory + File.separator + solid_code);
            if (!stimeStampdir.exists()) {
                stimeStampdir.mkdir();
                File ApplicationIDdir = new File(stimeStampdir + File.separator + appraisal.getApplicationId());
                if (!ApplicationIDdir.exists()) {
                    ApplicationIDdir.mkdir();
                    subfilepath = ApplicationIDdir + File.separator + "KYC_" + appraisal.getApplicationId() + ".pdf";
                } else {
                    subfilepath = ApplicationIDdir + File.separator + "KYC_" + appraisal.getApplicationId() + ".pdf";
                }

            } else {
                File ApplicationIDdir = new File(stimeStampdir + File.separator + appraisal.getApplicationId());
                if (!ApplicationIDdir.exists()) {
                    ApplicationIDdir.mkdir();
                    subfilepath = ApplicationIDdir + File.separator + "KYC_" + appraisal.getApplicationId() + ".pdf";
                } else {
                    subfilepath = ApplicationIDdir + File.separator + "KYC_" + appraisal.getApplicationId() + ".pdf";
                }
            }
            writer = PdfWriter.getInstance(document, new FileOutputStream(subfilepath));
            document.open();
            Paragraph v22 = new Paragraph(underLine("KYC Documents") + "\n\n", canFont);
            v22.setAlignment(Element.ALIGN_CENTER);
            document.add(v22);
            //
            PdfPTable idprooftable = new PdfPTable(1);
            idprooftable.setWidthPercentage(100f);
            idprooftable.setWidths(new float[]{13});
            idprooftable.setHorizontalAlignment(Element.ALIGN_CENTER);
//            idproofimg.scalePercent(20f);
//            idproofimg.scaleAbsolute(60f, 60f);
            PdfPCell idproofcell = new PdfPCell();
            Paragraph idproofp = new Paragraph("ID Proof Type:  " + DropDownData.idproof.get(appraisal.getIDProofType()) + "\n\n", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11));
            idproofp.setAlignment(Element.ALIGN_LEFT);
            idproofcell.addElement(idproofp);
            idproofcell.setHorizontalAlignment(Element.ALIGN_LEFT);
            String idproofuploadpath = appraisal.getIDProofUpload();
            if (idproofuploadpath != null && !idproofuploadpath.equalsIgnoreCase("")) {
                String[] array = idproofuploadpath.split("-");
                String filename = array[2];
                String idproofimagepath = rootdirectory + File.separator + solid_code + File.separator + appraisal.getApplicationId() + File.separator + filename;
                System.out.println("File Name From DB:::::::::::::::::::::   " + idproofimagepath);
                Image idproofimg = Image.getInstance(idproofimagepath);
                idproofimg.scaleAbsolute(8f / 2.54f * 72f, 12f / 2.54f * 72f);
                idproofimg.setAbsolutePosition(100, 200);
                idproofcell.addElement(idproofimg);
            } else {
                idproofcell.addElement(new Paragraph("No Image to Display"));
            }
            idproofcell.setBorder(PdfPCell.NO_BORDER);
            idprooftable.addCell(idproofcell);
            document.add(idprooftable);
            //
            PdfPTable addresstable = new PdfPTable(1);
            addresstable.setWidthPercentage(100f);
            addresstable.setWidths(new float[]{13});
            addresstable.setHorizontalAlignment(Element.ALIGN_CENTER);
//            addressimg.scalePercent(20f);
//            addressimg.scaleAbsolute(60f, 60f);
            PdfPCell addresscell = new PdfPCell();
            Paragraph addressp = new Paragraph("Address Proof Type:  " + DropDownData.addproof.get(appraisal.getAddressProofType()) + "\n\n", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11));
            addressp.setAlignment(Element.ALIGN_LEFT);
            addresscell.addElement(addressp);
            addresscell.setHorizontalAlignment(Element.ALIGN_LEFT);
            String imageurl = appraisal.getAddressProofUpload();
            if (imageurl != null && !imageurl.equalsIgnoreCase("")) {
                String[] imageurlarray = imageurl.split("-");
                String addressprooffilename = imageurlarray[2];
                String addressprooffilepath = rootdirectory + File.separator + solid_code + File.separator + appraisal.getApplicationId() + File.separator + addressprooffilename;
                System.out.println("addressprooffilepath::::::::::::::  " + addressprooffilepath);
                Image addressimg = Image.getInstance(addressprooffilepath);
                addressimg.scaleAbsolute(8f / 2.54f * 72f, 12f / 2.54f * 72f);
                addressimg.setAbsolutePosition(100, 200);
                addresscell.addElement(addressimg);
            } else {
                addresscell.addElement(new Paragraph("No Image to Display"));
            }
            addresscell.setBorder(PdfPCell.NO_BORDER);
            addresstable.addCell(addresscell);
            document.add(addresstable);
            //
            PdfPTable applphototable = new PdfPTable(1);
            applphototable.setWidthPercentage(100f);
            applphototable.setWidths(new float[]{13});
            applphototable.setHorizontalAlignment(Element.ALIGN_CENTER);
//            applphotoimg.scalePercent(20f);
//            applphotoimg.scaleAbsolute(60f, 60f);
            PdfPCell applphotocell = new PdfPCell();
            Paragraph applphotop = new Paragraph("Applicant Photo:  " + "Applicant photo\n\n", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11));
            applphotop.setAlignment(Element.ALIGN_LEFT);
            applphotocell.addElement(applphotop);
            applphotocell.setHorizontalAlignment(Element.ALIGN_LEFT);
            String appliphotopath = appraisal.getApplicantPhoto();
            if (appliphotopath != null && !appliphotopath.equalsIgnoreCase("")) {
                String[] appliphotopatharray = appliphotopath.split("-");
                String appliphotopathfilename = appliphotopatharray[2];
                String applicanphotostringpath = rootdirectory + File.separator + solid_code + File.separator + appraisal.getApplicationId() + File.separator + appliphotopathfilename;
                System.out.println("applicanphotostringpath:  " + applicanphotostringpath);
                Image applphotoimg = Image.getInstance(applicanphotostringpath);
                applphotoimg.scaleAbsolute(8f / 2.54f * 72f, 12f / 2.54f * 72f);
                applphotoimg.setAbsolutePosition(100, 200);
                applphotocell.addElement(applphotoimg);
            } else {
                applphotocell.addElement(new Paragraph("No Image to Display"));
            }
            applphotocell.setBorder(PdfPCell.NO_BORDER);
            applphototable.addCell(applphotocell);
            document.add(applphototable);

            document.close();
        } catch (BadElementException ex) {
            ex.printStackTrace();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        return subfilepath;
    }

    public String GenerateSamruddhiPlusPDFFile(FXAppraisalForm fxapplication, String solid_code, String pdfFontFile, LoanOriginationForm applicationDetails, LoanOriginationForm communAddress) throws IOException {
        logger.info("******************GenerateSamruddhiPlusPDFFile***************************");
        logger.info("FX Appraisal Data in PDF Generation:::::::::::::   " + fxapplication.toString());
        logger.info("FX Appraisal Data in PDF Generation:::::::::::::   " + applicationDetails.toString());
        String rootdirectory = rb.getString("rootdirectory");
        List<TradersAddendum> tradersList = null;
        List<ManufacturingAddendum> manufList = null;
        List<MovableAssetsAddendum> movableList = null;
        UBILoanReportsDao dao = new UBILoanReportsDao();
        String branchname = dao.getBranchNamebySolid(solid_code);
        System.out.println("branchname.........." + branchname);
        if (fxapplication.getTraders() != null && !fxapplication.getTraders().equalsIgnoreCase("")) {
            Gson traders = new Gson();
            tradersList = traders.fromJson(fxapplication.getTraders(), new TypeToken<List<TradersAddendum>>() {
            }.getType());
        }
        if (fxapplication.getManufacturing_Units() != null && !fxapplication.getManufacturing_Units().equalsIgnoreCase("")) {
            Gson Manufacturing = new Gson();
            manufList = Manufacturing.fromJson(fxapplication.getManufacturing_Units(), new TypeToken<List<ManufacturingAddendum>>() {
            }.getType());
        }
        if (fxapplication.getMovableAssets() != null && !fxapplication.getMovableAssets().equalsIgnoreCase("")) {
            Gson movableassets = new Gson();
            movableList = movableassets.fromJson(fxapplication.getMovableAssets(), new TypeToken<List<MovableAssetsAddendum>>() {
            }.getType());
        }
        Document document = new Document();

//        String rootdirectory = "E:\\FXAppraisalViewPDF";
        String subfilepath = null;
        try {
            Font canFont = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLD);
            Font canFont11 = new Font(Font.FontFamily.TIMES_ROMAN, 11, Font.BOLD);
            Font canFont1 = new Font(Font.FontFamily.TIMES_ROMAN, 13, Font.BOLD);
            Font font14n = new Font(Font.FontFamily.TIMES_ROMAN, 14, Font.NORMAL);
            Font font14b = new Font(Font.FontFamily.TIMES_ROMAN, 14, Font.BOLD);
            Font font13b = new Font(Font.FontFamily.TIMES_ROMAN, 13, Font.BOLD);
            Font font13bu = new Font(Font.FontFamily.TIMES_ROMAN, 13, Font.BOLD);
            Font font12n = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.NORMAL);
            Font font12bi = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLDITALIC);
            Font font12b = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLD);
            Font font12bu = new Font(Font.FontFamily.TIMES_ROMAN, 11, Font.BOLD);

            File stimeStampdir = new File(rootdirectory + File.separator + solid_code);
            if (!stimeStampdir.exists()) {
                stimeStampdir.mkdir();
                File ApplicationIDdir = new File(stimeStampdir + File.separator + fxapplication.getApplicationId());
                if (!ApplicationIDdir.exists()) {
                    ApplicationIDdir.mkdir();
                    subfilepath = ApplicationIDdir + File.separator + "FxAppraisalPlus_" + fxapplication.getApplicationId() + ".pdf";
                } else {
                    subfilepath = ApplicationIDdir + File.separator + "FxAppraisalPlus_" + fxapplication.getApplicationId() + ".pdf";
                }

            } else {
                File ApplicationIDdir = new File(stimeStampdir + File.separator + fxapplication.getApplicationId());
                if (!ApplicationIDdir.exists()) {
                    ApplicationIDdir.mkdir();
                    subfilepath = ApplicationIDdir + File.separator + "FxAppraisalPlus_" + fxapplication.getApplicationId() + ".pdf";
                } else {
                    subfilepath = ApplicationIDdir + File.separator + "FxAppraisalPlus_" + fxapplication.getApplicationId() + ".pdf";
                }
            }
            PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(subfilepath));
            document.open();
            BaseFont base = BaseFont.createFont(pdfFontFile, BaseFont.IDENTITY_H, false);
            Font font = new Font(base, 11f, Font.NORMAL);
            char checked = '\u00FE';
            char unchecked = '\u00A8';
            String checkboxChecked = String.valueOf(checked);
            String checkboxUnchecked = String.valueOf(unchecked);
//            document.add(new Paragraph(checkboxUnchecked,font));
            //Declaration of all variables

            System.out.println("Product Code::::::::::::::::::  " + fxapplication.getProductCode());
            String ProductCode = (fxapplication.getProductCode() != null && !fxapplication.getProductCode().equalsIgnoreCase("")) ? fxapplication.getProductCode() : "";

            String nameOfTheAccount = (fxapplication.getNameOfTheAccount() != null && !fxapplication.getNameOfTheAccount().equalsIgnoreCase("null")) ? fxapplication.getNameOfTheAccount() : "";
            String constitution = (fxapplication.getGeneralConstitution() != null && !fxapplication.getGeneralConstitution().equalsIgnoreCase("null")) ? fxapplication.getGeneralConstitution() : " ";
            String bookDebtOrganizationCode = (fxapplication.getBookDebtOrganizationCode() != null && !fxapplication.getBookDebtOrganizationCode().equalsIgnoreCase("null")) ? fxapplication.getBookDebtOrganizationCode() : "";
            String sectorCode = (fxapplication.getSectorCode() != null && !fxapplication.getSectorCode().equalsIgnoreCase("null")) ? fxapplication.getSectorCode() : "";
            String OccupationActivityCode = (fxapplication.getOccupationActivityCode() != null && !fxapplication.getOccupationActivityCode().equalsIgnoreCase("null")) ? fxapplication.getOccupationActivityCode() : "";
//            String fullAddressOfTheService = (fxapplication.getFullAddressOfTheService() != null && !fxapplication.getFullAddressOfTheService().equalsIgnoreCase("null")) ? fxapplication.getFullAddressOfTheService() : "";
            String commCity = (communAddress.getComm_City_CODE() != null && !communAddress.getComm_City_CODE().equalsIgnoreCase("null")) ? DropDownData.citycode.get(communAddress.getComm_City_CODE()) : "";
            String commDistrict = (communAddress.getComm_District() != null && !communAddress.getComm_District().equalsIgnoreCase("null")) ? DropDownData.districts.get(communAddress.getComm_District()) : "";
            String commState = (communAddress.getComm_State_CODE() != null && !communAddress.getComm_State_CODE().equalsIgnoreCase("null")) ? DropDownData.state.get(communAddress.getComm_State_CODE()) : "";
            String commpincode = (communAddress.getComm_Pincode() != null && !communAddress.getComm_Pincode().equalsIgnoreCase("null")) ? communAddress.getComm_Pincode() : "";
            String commtelephn = (communAddress.getComm_Telephone() != null && !communAddress.getComm_Telephone().equalsIgnoreCase("null")) ? communAddress.getComm_Telephone() : "";
            String communicationAddress = (communAddress.getComm_HouseNoName() + "," + communAddress.getComm_StreetNoName() + "" + communAddress.getComm_LandMark() + "," + commCity + "," + commDistrict + "," + commState + "," + commpincode + "," + commtelephn);

            //Customer Permanent Address
            String perCity = (communAddress.getPermanent_City_CODE() != null && !communAddress.getPermanent_City_CODE().equalsIgnoreCase("null")) ? DropDownData.citycode.get(communAddress.getPermanent_City_CODE()) : "";
            String perDistrict = (communAddress.getPerm_District() != null && !communAddress.getPerm_District().equalsIgnoreCase("null")) ? DropDownData.districts.get(communAddress.getPerm_District()) : "";
            String perState = (communAddress.getPermanent_State_CODE() != null && !communAddress.getPermanent_State_CODE().equalsIgnoreCase("null")) ? DropDownData.state.get(communAddress.getPermanent_State_CODE()) : "";
            String perpincode = (communAddress.getPermanent_Pincode() != null && !communAddress.getPermanent_Pincode().equalsIgnoreCase("null")) ? communAddress.getPermanent_Pincode() : "";
            String pertelephn = (communAddress.getPermTelephone() != null && !communAddress.getPermTelephone().equalsIgnoreCase("null")) ? communAddress.getPermTelephone() : "";

            String permanentAddress = (communAddress.getPerm_HouseNoName() + "," + communAddress.getPerm_StreetNoName() + "" + communAddress.getPerm_LandMark() + "," + perCity + "," + perDistrict + "," + perState + "," + perpincode + "," + pertelephn);

            String landLine = (fxapplication.getLandLine() != null && !fxapplication.getLandLine().equalsIgnoreCase("null")) ? fxapplication.getLandLine() : "";
            String dateOfRegistration = (fxapplication.getDateOfRegistration() != null && !fxapplication.getDateOfRegistration().equalsIgnoreCase("null")) ? fxapplication.getDateOfRegistration() : "";

            String partner1Name = (fxapplication.getPartner1Name() != null && !fxapplication.getPartner1Name().equalsIgnoreCase("null")) ? fxapplication.getPartner1Name() : "";
            String partner1FatherorHusbandName = (fxapplication.getPartner1FatherOrHusbandName() != null && !fxapplication.getPartner1FatherOrHusbandName().equalsIgnoreCase("null")) ? fxapplication.getPartner1FatherOrHusbandName() : "";
            String Partner1DateOfBirth = (fxapplication.getPartner1DateOfBirth() != null && !fxapplication.getPartner1DateOfBirth().equalsIgnoreCase("null")) ? fxapplication.getPartner1DateOfBirth() : "";
            String Partner1ResidenceOwnedOrNot = (fxapplication.getPartner1ResidenceOwnedOrNot() != null && !fxapplication.getPartner1ResidenceOwnedOrNot().equalsIgnoreCase("null")) ? fxapplication.getPartner1ResidenceOwnedOrNot() : "";
            String Partner1PhoneNumber = (fxapplication.getPartner1PhoneNumber() != null && !fxapplication.getPartner1PhoneNumber().equalsIgnoreCase("null")) ? fxapplication.getPartner1PhoneNumber() : "";
            String Partner1Sex = (fxapplication.getPartner1Sex() != null && !fxapplication.getPartner1Sex().equalsIgnoreCase("null")) ? fxapplication.getPartner1Sex() : "";
            String Partner1PANNumber = (fxapplication.getPartner1PANNumber() != null && !fxapplication.getPartner1PANNumber().equalsIgnoreCase("null")) ? fxapplication.getPartner1PANNumber() : "";
            String Partner1FullAddress = (fxapplication.getPartner1FullAddress() != null && !fxapplication.getPartner1FullAddress().equalsIgnoreCase("null")) ? fxapplication.getPartner1FullAddress() : "";
            String Partner1NetWorth = (fxapplication.getPartner1NetWorth() != null && !fxapplication.getPartner1NetWorth().equalsIgnoreCase("null")) ? fxapplication.getPartner1NetWorth() : "";

            String partner2Name = (fxapplication.getPartner2Name() != null && !fxapplication.getPartner2Name().equalsIgnoreCase("null")) ? fxapplication.getPartner2Name() : "";
            String partner2FatherorHusbandName = (fxapplication.getPartner2FatherOrHusbandName() != null && !fxapplication.getPartner2FatherOrHusbandName().equalsIgnoreCase("null")) ? fxapplication.getPartner2FatherOrHusbandName() : "";
            String Partner2DateOfBirth = (fxapplication.getPartner2DateOfBirth() != null && !fxapplication.getPartner2DateOfBirth().equalsIgnoreCase("null")) ? fxapplication.getPartner2DateOfBirth() : "";
            String Partner2ResidenceOwnedOrNot = (fxapplication.getPartner2ResidenceOwnedOrNot() != null && !fxapplication.getPartner2ResidenceOwnedOrNot().equalsIgnoreCase("null")) ? fxapplication.getPartner2ResidenceOwnedOrNot() : "";
            String Partner2PhoneNumber = (fxapplication.getPartner2PhoneNumber() != null && !fxapplication.getPartner2PhoneNumber().equalsIgnoreCase("null")) ? fxapplication.getPartner2PhoneNumber() : "";
            String Partner2Sex = (fxapplication.getPartner2Sex() != null && !fxapplication.getPartner2Sex().equalsIgnoreCase("null")) ? fxapplication.getPartner2Sex() : "";
            String Partner2PANNumber = (fxapplication.getPartner2PANNumber() != null && !fxapplication.getPartner2PANNumber().equalsIgnoreCase("null")) ? fxapplication.getPartner2PANNumber() : "";
            String Partner2FullAddress = (fxapplication.getPartner2FullAddress() != null && !fxapplication.getPartner2FullAddress().equalsIgnoreCase("null")) ? fxapplication.getPartner2FullAddress() : "";
            String Partner2NetWorth = (fxapplication.getPartner2NetWorth() != null && !fxapplication.getPartner2NetWorth().equalsIgnoreCase("null")) ? fxapplication.getPartner2NetWorth() : "";

            String partner3Name = (fxapplication.getPartner3Name() != null && !fxapplication.getPartner3Name().equalsIgnoreCase("null")) ? fxapplication.getPartner3Name() : "";
            String partner3FatherorHusbandName = (fxapplication.getPartner3FatherOrHusbandName() != null && !fxapplication.getPartner3FatherOrHusbandName().equalsIgnoreCase("null")) ? fxapplication.getPartner3FatherOrHusbandName() : "";
            String Partner3DateOfBirth = (fxapplication.getPartner3DateOfBirth() != null && !fxapplication.getPartner3DateOfBirth().equalsIgnoreCase("null")) ? fxapplication.getPartner3DateOfBirth() : "";
            String Partner3ResidenceOwnedOrNot = (fxapplication.getPartner3ResidenceOwnedOrNot() != null && !fxapplication.getPartner3ResidenceOwnedOrNot().equalsIgnoreCase("null")) ? fxapplication.getPartner3ResidenceOwnedOrNot() : "";
            String Partner3PhoneNumber = (fxapplication.getPartner3PhoneNumber() != null && !fxapplication.getPartner3PhoneNumber().equalsIgnoreCase("null")) ? fxapplication.getPartner3PhoneNumber() : "";
            String Partner3Sex = (fxapplication.getPartner3Sex() != null && !fxapplication.getPartner3Sex().equalsIgnoreCase("null")) ? fxapplication.getPartner3Sex() : "";
            String Partner3PANNumber = (fxapplication.getPartner3PANNumber() != null && !fxapplication.getPartner3PANNumber().equalsIgnoreCase("null")) ? fxapplication.getPartner3PANNumber() : "";
            String Partner3FullAddress = (fxapplication.getPartner3FullAddress() != null && !fxapplication.getPartner3FullAddress().equalsIgnoreCase("null")) ? fxapplication.getPartner3FullAddress() : "";
            String Partner3NetWorth = (fxapplication.getPartner3NetWorth() != null && !fxapplication.getPartner3NetWorth().equalsIgnoreCase("null")) ? fxapplication.getPartner3NetWorth() : "";

            String TradeLicenseOrShopRegistrationNo = (fxapplication.getTradeLicenseOrShopRegistrationNo() != null && !fxapplication.getTradeLicenseOrShopRegistrationNo().equalsIgnoreCase("null")) ? fxapplication.getTradeLicenseOrShopRegistrationNo() : "";
            String LicenceIssuingAuthority = (fxapplication.getLicenceIssuingAuthority() != null && !fxapplication.getLicenceIssuingAuthority().equalsIgnoreCase("null")) ? fxapplication.getLicenceIssuingAuthority() : "";
            String LicenceValidityPeriod = (fxapplication.getLicenceValidityPeriod() != null && !fxapplication.getLicenceValidityPeriod().equalsIgnoreCase("null")) ? fxapplication.getLicenceValidityPeriod() : "";

            String ReferenceName1 = (fxapplication.getReferenceName1() != null && !fxapplication.getReferenceName1().equalsIgnoreCase("null")) ? fxapplication.getReferenceName1() : "";
            String ReferenceMobileNo1 = (fxapplication.getReferenceMobileNo1() != null && !fxapplication.getReferenceMobileNo1().equalsIgnoreCase("null")) ? fxapplication.getReferenceMobileNo1() : "";
            String ReferenceName2 = (fxapplication.getReferenceName2() != null && !fxapplication.getReferenceName2().equalsIgnoreCase("null")) ? fxapplication.getReferenceName2() : "";
            String ReferenceMobileNo2 = (fxapplication.getReferenceMobileNo2() != null && !fxapplication.getReferenceMobileNo2().equalsIgnoreCase("null")) ? fxapplication.getReferenceMobileNo2() : "";

            String TermLoanExistingLimit = (fxapplication.getTermLoanExistingLimit() != null && !fxapplication.getTermLoanExistingLimit().equalsIgnoreCase("null")) ? fxapplication.getTermLoanExistingLimit() : "";
            String TermLoanOutStandingBalanceOnDate = (fxapplication.getTermLoanOutStandingBalanceOnDate() != null && !fxapplication.getTermLoanOutStandingBalanceOnDate().equalsIgnoreCase("null")) ? fxapplication.getTermLoanOutStandingBalanceOnDate() : "";
            String TermLoanSubLimitExisting = (fxapplication.getTermLoanSubLimitExisting() != null && !fxapplication.getTermLoanSubLimitExisting().equalsIgnoreCase("null")) ? fxapplication.getTermLoanSubLimitExisting() : "";
            String TermLoanSubLimitProposed = (fxapplication.getTermLoanSubLimitProposed() != null && !fxapplication.getTermLoanSubLimitProposed().equalsIgnoreCase("null")) ? fxapplication.getTermLoanSubLimitProposed() : "";
            String TermLoanRateOfInterestExisting = (fxapplication.getTermLoanRateOfInterestExisting() != null && !fxapplication.getTermLoanRateOfInterestExisting().equalsIgnoreCase("null")) ? fxapplication.getTermLoanRateOfInterestExisting() : "";
            String TermLoanRateOfInterestProposed = (fxapplication.getTermLoanRateOfInterestProposed() != null && !fxapplication.getTermLoanRateOfInterestProposed().equalsIgnoreCase("null")) ? fxapplication.getTermLoanRateOfInterestProposed() : "";
            String TermLoanPrimarySecurityExistingValue = (fxapplication.getTermLoanPrimarySecurityExistingValue() != null && !fxapplication.getTermLoanPrimarySecurityExistingValue().equalsIgnoreCase("null")) ? fxapplication.getTermLoanPrimarySecurityExistingValue() : "";
            String TermLoanPrimarySecurityProposedValue = (fxapplication.getTermLoanPrimarySecurityProposedValue() != null && !fxapplication.getTermLoanPrimarySecurityProposedValue().equalsIgnoreCase("null")) ? fxapplication.getTermLoanPrimarySecurityProposedValue() : "";

            String WorkingCapitalTermLoanExistingLimit = (fxapplication.getWorkingCapitalTermLoanExistingLimit() != null && !fxapplication.getWorkingCapitalTermLoanExistingLimit().equalsIgnoreCase("null")) ? fxapplication.getWorkingCapitalTermLoanExistingLimit() : "";
            String WorkingCapitalTermLoanOutStandingBalanceOnDate = (fxapplication.getWorkingCapitalTermLoanOutStandingBalanceOnDate() != null && !fxapplication.getWorkingCapitalTermLoanOutStandingBalanceOnDate().equalsIgnoreCase("null")) ? fxapplication.getWorkingCapitalTermLoanOutStandingBalanceOnDate() : "";
            String WorkingCapitalTermLoanSubLimitExisting = (fxapplication.getWorkingCapitalTermLoanSubLimitExisting() != null && !fxapplication.getWorkingCapitalTermLoanSubLimitExisting().equalsIgnoreCase("null")) ? fxapplication.getWorkingCapitalTermLoanSubLimitExisting() : "";
            String WorkingCapitalTermLoanSubLimitProposed = (fxapplication.getWorkingCapitalTermLoanSubLimitProposed() != null && !fxapplication.getWorkingCapitalTermLoanSubLimitProposed().equalsIgnoreCase("null")) ? fxapplication.getWorkingCapitalTermLoanSubLimitProposed() : "";
            String WorkingCapitalTermLoanRateOfInterestExisting = (fxapplication.getWorkingCapitalTermLoanRateOfInterestExisting() != null && !fxapplication.getWorkingCapitalTermLoanRateOfInterestExisting().equalsIgnoreCase("null")) ? fxapplication.getWorkingCapitalTermLoanRateOfInterestExisting() : "";
            String WorkingCapitalTermLoanRateOfInterestProposed = (fxapplication.getWorkingCapitalTermLoanRateOfInterestProposed() != null && !fxapplication.getWorkingCapitalTermLoanRateOfInterestProposed().equalsIgnoreCase("null")) ? fxapplication.getWorkingCapitalTermLoanRateOfInterestProposed() : "";
            String WorkingCapitalTermLoanPrimarySecurityExistingValue = (fxapplication.getWorkingCapitalTermLoanPrimarySecurityExistingValue() != null && !fxapplication.getWorkingCapitalTermLoanPrimarySecurityExistingValue().equalsIgnoreCase("null")) ? fxapplication.getWorkingCapitalTermLoanPrimarySecurityExistingValue() : "";
            String WorkingCapitalTermLoanPrimarySecurityProposedValue = (fxapplication.getWorkingCapitalTermLoanPrimarySecurityProposedValue() != null && !fxapplication.getWorkingCapitalTermLoanPrimarySecurityProposedValue().equalsIgnoreCase("null")) ? fxapplication.getWorkingCapitalTermLoanPrimarySecurityProposedValue() : "";

            String TotalExistingLimit = (fxapplication.getTotalExistingLimit() != null && !fxapplication.getTotalExistingLimit().equalsIgnoreCase("null")) ? fxapplication.getTotalExistingLimit() : "";
            String TotalOutStandingBalanceOnDate = (fxapplication.getTotalOutStandingBalanceOnDate() != null && !fxapplication.getTotalOutStandingBalanceOnDate().equalsIgnoreCase("null")) ? fxapplication.getTotalOutStandingBalanceOnDate() : "";
            String TotalSubLimitExisting = (fxapplication.getTotalSubLimitExisting() != null && !fxapplication.getTotalSubLimitExisting().equalsIgnoreCase("null")) ? fxapplication.getTotalSubLimitExisting() : "";
            String TotalSubLimitProposed = (fxapplication.getTotalSubLimitProposed() != null && !fxapplication.getTotalSubLimitProposed().equalsIgnoreCase("null")) ? fxapplication.getTotalSubLimitProposed() : "";
            String TotalRateOfInterestExisting = (fxapplication.getTotalRateOfInterestExisting() != null && !fxapplication.getTotalRateOfInterestExisting().equalsIgnoreCase("null")) ? fxapplication.getTotalRateOfInterestExisting() : "";
            String TotalRateOfInterestProposed = (fxapplication.getTotalRateOfInterestProposed() != null && !fxapplication.getTotalRateOfInterestProposed().equalsIgnoreCase("null")) ? fxapplication.getTotalRateOfInterestProposed() : "";
            String TotalPrimarySecurityExistingValue = (fxapplication.getTotalPrimarySecurityExistingValue() != null && !fxapplication.getTotalPrimarySecurityExistingValue().equalsIgnoreCase("null")) ? fxapplication.getTotalPrimarySecurityExistingValue() : "";
            String TotalPrimarySecurityProposedValue = (fxapplication.getTotalPrimarySecurityProposedValue() != null && !fxapplication.getTotalPrimarySecurityProposedValue().equalsIgnoreCase("null")) ? fxapplication.getTotalPrimarySecurityProposedValue() : "";

            String TangibleNetWorthBenchmarkValues = (fxapplication.getTangibleNetWorthBenchmarkValues() != null && !fxapplication.getTangibleNetWorthBenchmarkValues().equalsIgnoreCase("null")) ? fxapplication.getTangibleNetWorthBenchmarkValues() : "";
            String TangibleNetWorthLastYear1 = (fxapplication.getTangibleNetWorthLastYear1() != null && !fxapplication.getTangibleNetWorthLastYear1().equalsIgnoreCase("null")) ? fxapplication.getTangibleNetWorthLastYear1() : "";
            String TangibleNetWorthLastYear2 = (fxapplication.getTangibleNetWorthLastYear2() != null && !fxapplication.getTangibleNetWorthLastYear2().equalsIgnoreCase("null")) ? fxapplication.getTangibleNetWorthLastYear2() : "";
            String TangibleNetWorthCurrentYear = (fxapplication.getTangibleNetWorthCurrentYear() != null && !fxapplication.getTangibleNetWorthCurrentYear().equalsIgnoreCase("null")) ? fxapplication.getTangibleNetWorthCurrentYear() : "";
            String TangibleNetWorthProjectedNextYear1 = (fxapplication.getTangibleNetWorthProjectedNextYear1() != null && !fxapplication.getTangibleNetWorthProjectedNextYear1().equalsIgnoreCase("null")) ? fxapplication.getTangibleNetWorthProjectedNextYear1() : "";
            String TangibleNetWorthProjectedNextYear2 = (fxapplication.getTangibleNetWorthProjectedNextYear2() != null && !fxapplication.getTangibleNetWorthProjectedNextYear2().equalsIgnoreCase("null")) ? fxapplication.getTangibleNetWorthProjectedNextYear2() : "";
            String TangibleNetWorthProjectedNextYear3 = (fxapplication.getTangibleNetWorthProjectedNextYear3() != null && !fxapplication.getTangibleNetWorthProjectedNextYear3().equalsIgnoreCase("null")) ? fxapplication.getTangibleNetWorthProjectedNextYear3() : "";

            String TermLiabilitiesBenchmarkValues = (fxapplication.getTermLiabilitiesBenchmarkValues() != null && !fxapplication.getTermLiabilitiesBenchmarkValues().equalsIgnoreCase("null")) ? fxapplication.getTermLiabilitiesBenchmarkValues() : "";
            String TermLiabilitiesLastYear1 = (fxapplication.getTermLiabilitiesLastYear1() != null && !fxapplication.getTermLiabilitiesLastYear1().equalsIgnoreCase("null")) ? fxapplication.getTermLiabilitiesLastYear1() : "";
            String TermLiabilitiesLastYear2 = (fxapplication.getTermLiabilitiesLastYear2() != null && !fxapplication.getTermLiabilitiesLastYear2().equalsIgnoreCase("null")) ? fxapplication.getTermLiabilitiesLastYear2() : "";
            String TermLiabilitiesCurrentYear = (fxapplication.getTermLiabilitiesCurrentYear() != null && !fxapplication.getTermLiabilitiesCurrentYear().equalsIgnoreCase("null")) ? fxapplication.getTermLiabilitiesCurrentYear() : "";
            String TermLiabilitiesProjectedNextYear1 = (fxapplication.getTermLiabilitiesProjectedNextYear1() != null && !fxapplication.getTermLiabilitiesProjectedNextYear1().equalsIgnoreCase("null")) ? fxapplication.getTermLiabilitiesProjectedNextYear1() : "";
            String TermLiabilitiesProjectedNextYear2 = (fxapplication.getTermLiabilitiesProjectedNextYear2() != null && !fxapplication.getTermLiabilitiesProjectedNextYear2().equalsIgnoreCase("null")) ? fxapplication.getTermLiabilitiesProjectedNextYear2() : "";
            String TermLiabilitiesProjectedNextYear3 = (fxapplication.getTermLiabilitiesProjectedNextYear3() != null && !fxapplication.getTermLiabilitiesProjectedNextYear3().equalsIgnoreCase("null")) ? fxapplication.getTermLiabilitiesProjectedNextYear3() : "";

            String NetBlockBenchmarkValues = (fxapplication.getNetBlockBenchmarkValues() != null && !fxapplication.getNetBlockBenchmarkValues().equalsIgnoreCase("null")) ? fxapplication.getNetBlockBenchmarkValues() : "";
            String NetBlockLastYear1 = (fxapplication.getNetBlockLastYear1() != null && !fxapplication.getNetBlockLastYear1().equalsIgnoreCase("null")) ? fxapplication.getNetBlockLastYear1() : "";
            String NetBlockLastYear2 = (fxapplication.getNetBlockLastYear2() != null && !fxapplication.getNetBlockLastYear2().equalsIgnoreCase("null")) ? fxapplication.getNetBlockLastYear2() : "";
            String NetBlockCurrentYear = (fxapplication.getNetBlockCurrentYear() != null && !fxapplication.getNetBlockCurrentYear().equalsIgnoreCase("null")) ? fxapplication.getNetBlockCurrentYear() : "";
            String NetBlockProjectedNextYear1 = (fxapplication.getNetBlockProjectedNextYear1() != null && !fxapplication.getNetBlockProjectedNextYear1().equalsIgnoreCase("null")) ? fxapplication.getNetBlockProjectedNextYear1() : "";
            String NetBlockProjectedNextYear2 = (fxapplication.getNetBlockProjectedNextYear2() != null && !fxapplication.getNetBlockProjectedNextYear2().equalsIgnoreCase("null")) ? fxapplication.getNetBlockProjectedNextYear2() : "";
            String NetBlockProjectedNextYear3 = (fxapplication.getNetBlockProjectedNextYear3() != null && !fxapplication.getNetBlockProjectedNextYear3().equalsIgnoreCase("null")) ? fxapplication.getNetBlockProjectedNextYear3() : "";

            String NonCurrentAssetBenchmarkValues = (fxapplication.getNonCurrentAssetBenchmarkValues() != null && !fxapplication.getNonCurrentAssetBenchmarkValues().equalsIgnoreCase("null")) ? fxapplication.getNonCurrentAssetBenchmarkValues() : "";
            String NonCurrentAssetLastYear1 = (fxapplication.getNonCurrentAssetLastYear1() != null && !fxapplication.getNonCurrentAssetLastYear1().equalsIgnoreCase("null")) ? fxapplication.getNonCurrentAssetLastYear1() : "";
            String NonCurrentAssetLastYear2 = (fxapplication.getNonCurrentAssetLastYear2() != null && !fxapplication.getNonCurrentAssetLastYear2().equalsIgnoreCase("null")) ? fxapplication.getNonCurrentAssetLastYear2() : "";
            String NonCurrentAssetCurrentYear = (fxapplication.getNonCurrentAssetCurrentYear() != null && !fxapplication.getNonCurrentAssetCurrentYear().equalsIgnoreCase("null")) ? fxapplication.getNonCurrentAssetCurrentYear() : "";
            String NonCurrentAssetProjectedNextYear1 = (fxapplication.getNonCurrentAssetProjectedNextYear1() != null && !fxapplication.getNonCurrentAssetProjectedNextYear1().equalsIgnoreCase("null")) ? fxapplication.getNonCurrentAssetProjectedNextYear1() : "";
            String NonCurrentAssetProjectedNextYear2 = (fxapplication.getNonCurrentAssetProjectedNextYear2() != null && !fxapplication.getNonCurrentAssetProjectedNextYear2().equalsIgnoreCase("null")) ? fxapplication.getNonCurrentAssetProjectedNextYear2() : "";
            String NonCurrentAssetProjectedNextYear3 = (fxapplication.getNonCurrentAssetProjectedNextYear3() != null && !fxapplication.getNonCurrentAssetProjectedNextYear3().equalsIgnoreCase("null")) ? fxapplication.getNonCurrentAssetProjectedNextYear3() : "";

            String CurrentAssetBenchmarkValues = (fxapplication.getCurrentAssetBenchmarkValues() != null && !fxapplication.getCurrentAssetBenchmarkValues().equalsIgnoreCase("null")) ? fxapplication.getCurrentAssetBenchmarkValues() : "";
            String CurrentAssetLastYear1 = (fxapplication.getCurrentAssetLastYear1() != null && !fxapplication.getCurrentAssetLastYear1().equalsIgnoreCase("null")) ? fxapplication.getCurrentAssetLastYear1() : "";
            String CurrentAssetLastYear2 = (fxapplication.getCurrentAssetLastYear2() != null && !fxapplication.getCurrentAssetLastYear2().equalsIgnoreCase("null")) ? fxapplication.getCurrentAssetLastYear2() : "";
            String CurrentAssetCurrentYear = (fxapplication.getCurrentAssetCurrentYear() != null && !fxapplication.getCurrentAssetCurrentYear().equalsIgnoreCase("null")) ? fxapplication.getCurrentAssetCurrentYear() : "";
            String CurrentAssetProjectedNextYear1 = (fxapplication.getCurrentAssetProjectedNextYear1() != null && !fxapplication.getCurrentAssetProjectedNextYear1().equalsIgnoreCase("null")) ? fxapplication.getCurrentAssetProjectedNextYear1() : "";
            String CurrentAssetProjectedNextYear2 = (fxapplication.getCurrentAssetProjectedNextYear2() != null && !fxapplication.getCurrentAssetProjectedNextYear2().equalsIgnoreCase("null")) ? fxapplication.getCurrentAssetProjectedNextYear2() : "";
            String CurrentAssetProjectedNextYear3 = (fxapplication.getCurrentAssetProjectedNextYear3() != null && !fxapplication.getCurrentAssetProjectedNextYear3().equalsIgnoreCase("null")) ? fxapplication.getCurrentAssetProjectedNextYear3() : "";

            String CurrentLiabilitiesBenchmarkValues = (fxapplication.getCurrentLiabilitiesBenchmarkValues() != null && !fxapplication.getCurrentLiabilitiesBenchmarkValues().equalsIgnoreCase("null")) ? fxapplication.getCurrentLiabilitiesBenchmarkValues() : "";
            String CurrentLiabilitiesLastYear1 = (fxapplication.getCurrentLiabilitiesLastYear1() != null && !fxapplication.getCurrentLiabilitiesLastYear1().equalsIgnoreCase("null")) ? fxapplication.getCurrentLiabilitiesLastYear1() : "";
            String CurrentLiabilitiesLastYear2 = (fxapplication.getCurrentLiabilitiesLastYear2() != null && !fxapplication.getCurrentLiabilitiesLastYear2().equalsIgnoreCase("null")) ? fxapplication.getCurrentLiabilitiesLastYear2() : "";
            String CurrentLiabilitiesCurrentYear = (fxapplication.getCurrentLiabilitiesCurrentYear() != null && !fxapplication.getCurrentLiabilitiesCurrentYear().equalsIgnoreCase("null")) ? fxapplication.getCurrentLiabilitiesCurrentYear() : "";
            String CurrentLiabilitiesProjectedNextYear1 = (fxapplication.getCurrentLiabilitiesProjectedNextYear1() != null && !fxapplication.getCurrentLiabilitiesProjectedNextYear1().equalsIgnoreCase("null")) ? fxapplication.getCurrentLiabilitiesProjectedNextYear1() : "";
            String CurrentLiabilitiesProjectedNextYear2 = (fxapplication.getCurrentLiabilitiesProjectedNextYear2() != null && !fxapplication.getCurrentLiabilitiesProjectedNextYear2().equalsIgnoreCase("null")) ? fxapplication.getCurrentLiabilitiesProjectedNextYear2() : "";
            String CurrentLiabilitiesProjectedNextYear3 = (fxapplication.getCurrentLiabilitiesProjectedNextYear3() != null && !fxapplication.getCurrentLiabilitiesProjectedNextYear3().equalsIgnoreCase("null")) ? fxapplication.getCurrentLiabilitiesProjectedNextYear3() : "";

            String NetWorkingCapitalBenchmarkValues = (fxapplication.getNetWorkingCapitalBenchmarkValues() != null && !fxapplication.getNetWorkingCapitalBenchmarkValues().equalsIgnoreCase("null")) ? fxapplication.getNetWorkingCapitalBenchmarkValues() : "";
            String NetWorkingCapitalLastYear1 = (fxapplication.getNetWorkingCapitalLastYear1() != null && !fxapplication.getNetWorkingCapitalLastYear1().equalsIgnoreCase("null")) ? fxapplication.getNetWorkingCapitalLastYear1() : "";
            String NetWorkingCapitalLastYear2 = (fxapplication.getNetWorkingCapitalLastYear2() != null && !fxapplication.getNetWorkingCapitalLastYear2().equalsIgnoreCase("null")) ? fxapplication.getNetWorkingCapitalLastYear2() : "";
            String NetWorkingCapitalCurrentYear = (fxapplication.getNetWorkingCapitalCurrentYear() != null && !fxapplication.getNetWorkingCapitalCurrentYear().equalsIgnoreCase("null")) ? fxapplication.getNetWorkingCapitalCurrentYear() : "";
            String NetWorkingCapitalProjectedNextYear1 = (fxapplication.getNetWorkingCapitalProjectedNextYear1() != null && !fxapplication.getNetWorkingCapitalProjectedNextYear1().equalsIgnoreCase("null")) ? fxapplication.getNetWorkingCapitalProjectedNextYear1() : "";
            String NetWorkingCapitalProjectedNextYear2 = (fxapplication.getNetWorkingCapitalProjectedNextYear2() != null && !fxapplication.getNetWorkingCapitalProjectedNextYear2().equalsIgnoreCase("null")) ? fxapplication.getNetWorkingCapitalProjectedNextYear2() : "";
            String NetWorkingCapitalProjectedNextYear3 = (fxapplication.getNetWorkingCapitalProjectedNextYear3() != null && !fxapplication.getNetWorkingCapitalProjectedNextYear3().equalsIgnoreCase("null")) ? fxapplication.getNetWorkingCapitalProjectedNextYear3() : "";

            String NetSalesBenchmarkValues = (fxapplication.getNetSalesBenchmarkValues() != null && !fxapplication.getNetSalesBenchmarkValues().equalsIgnoreCase("null")) ? fxapplication.getNetSalesBenchmarkValues() : "";
            String NetSalesLastYear1 = (fxapplication.getNetSalesLastYear1() != null && !fxapplication.getNetSalesLastYear1().equalsIgnoreCase("null")) ? fxapplication.getNetSalesLastYear1() : "";
            String NetSalesLastYear2 = (fxapplication.getNetSalesLastYear2() != null && !fxapplication.getNetSalesLastYear2().equalsIgnoreCase("null")) ? fxapplication.getNetSalesLastYear2() : "";
            String NetSalesCurrentYear = (fxapplication.getNetSalesCurrentYear() != null && !fxapplication.getNetSalesCurrentYear().equalsIgnoreCase("null")) ? fxapplication.getNetSalesCurrentYear() : "";
            String NetSalesProjectedNextYear1 = (fxapplication.getNetSalesProjectedNextYear1() != null && !fxapplication.getNetSalesProjectedNextYear1().equalsIgnoreCase("null")) ? fxapplication.getNetSalesProjectedNextYear1() : "";
            String NetSalesProjectedNextYear2 = (fxapplication.getNetSalesProjectedNextYear2() != null && !fxapplication.getNetSalesProjectedNextYear2().equalsIgnoreCase("null")) ? fxapplication.getNetSalesProjectedNextYear2() : "";
            String NetSalesProjectedNextYear3 = (fxapplication.getNetSalesProjectedNextYear3() != null && !fxapplication.getNetSalesProjectedNextYear3().equalsIgnoreCase("null")) ? fxapplication.getNetSalesProjectedNextYear3() : "";

            String ProfitAfterTaxBenchmarkValues = (fxapplication.getProfitAfterTaxBenchmarkValues() != null && !fxapplication.getProfitAfterTaxBenchmarkValues().equalsIgnoreCase("null")) ? fxapplication.getProfitAfterTaxBenchmarkValues() : "";
            String ProfitAfterTaxLastYear1 = (fxapplication.getProfitAfterTaxLastYear1() != null && !fxapplication.getProfitAfterTaxLastYear1().equalsIgnoreCase("null")) ? fxapplication.getProfitAfterTaxLastYear1() : "";
            String ProfitAfterTaxLastYear2 = (fxapplication.getProfitAfterTaxLastYear2() != null && !fxapplication.getProfitAfterTaxLastYear2().equalsIgnoreCase("null")) ? fxapplication.getProfitAfterTaxLastYear2() : "";
            String ProfitAfterTaxCurrentYear = (fxapplication.getProfitAfterTaxCurrentYear() != null && !fxapplication.getProfitAfterTaxCurrentYear().equalsIgnoreCase("null")) ? fxapplication.getProfitAfterTaxCurrentYear() : "";
            String ProfitAfterTaxProjectedNextYear1 = (fxapplication.getProfitAfterTaxProjectedNextYear1() != null && !fxapplication.getProfitAfterTaxProjectedNextYear1().equalsIgnoreCase("null")) ? fxapplication.getProfitAfterTaxProjectedNextYear1() : "";
            String ProfitAfterTaxProjectedNextYear2 = (fxapplication.getProfitAfterTaxProjectedNextYear2() != null && !fxapplication.getProfitAfterTaxProjectedNextYear2().equalsIgnoreCase("null")) ? fxapplication.getProfitAfterTaxProjectedNextYear2() : "";
            String ProfitAfterTaxProjectedNextYear3 = (fxapplication.getProfitAfterTaxProjectedNextYear3() != null && !fxapplication.getProfitAfterTaxProjectedNextYear3().equalsIgnoreCase("null")) ? fxapplication.getProfitAfterTaxProjectedNextYear3() : "";

            String CashGenerationBenchmarkValues = (fxapplication.getCashGenerationBenchmarkValues() != null && !fxapplication.getCashGenerationBenchmarkValues().equalsIgnoreCase("null")) ? fxapplication.getCashGenerationBenchmarkValues() : "";
            String CashGenerationLastYear1 = (fxapplication.getCashGenerationLastYear1() != null && !fxapplication.getCashGenerationLastYear1().equalsIgnoreCase("null")) ? fxapplication.getCashGenerationLastYear1() : "";
            String CashGenerationLastYear2 = (fxapplication.getCashGenerationLastYear2() != null && !fxapplication.getCashGenerationLastYear2().equalsIgnoreCase("null")) ? fxapplication.getCashGenerationLastYear2() : "";
            String CashGenerationCurrentYear = (fxapplication.getCashGenerationCurrentYear() != null && !fxapplication.getCashGenerationCurrentYear().equalsIgnoreCase("null")) ? fxapplication.getCashGenerationCurrentYear() : "";
            String CashGenerationProjectedNextYear1 = (fxapplication.getCashGenerationProjectedNextYear1() != null && !fxapplication.getCashGenerationProjectedNextYear1().equalsIgnoreCase("null")) ? fxapplication.getCashGenerationProjectedNextYear1() : "";
            String CashGenerationProjectedNextYear2 = (fxapplication.getCashGenerationProjectedNextYear2() != null && !fxapplication.getCashGenerationProjectedNextYear2().equalsIgnoreCase("null")) ? fxapplication.getCashGenerationProjectedNextYear2() : "";
            String CashGenerationProjectedNextYear3 = (fxapplication.getCashGenerationProjectedNextYear3() != null && !fxapplication.getCashGenerationProjectedNextYear3().equalsIgnoreCase("null")) ? fxapplication.getCashGenerationProjectedNextYear3() : "";

            String CurrentRatioBenchmarkValues = (fxapplication.getCurrentRatioBenchmarkValues() != null && !fxapplication.getCurrentRatioBenchmarkValues().equalsIgnoreCase("null")) ? fxapplication.getCurrentRatioBenchmarkValues() : "";
            String CurrentRatioLastYear1 = (fxapplication.getCurrentRatioLastYear1() != null && !fxapplication.getCurrentRatioLastYear1().equalsIgnoreCase("null")) ? fxapplication.getCurrentRatioLastYear1() : "";
            String CurrentRatioLastYear2 = (fxapplication.getCurrentRatioLastYear2() != null && !fxapplication.getCurrentRatioLastYear2().equalsIgnoreCase("null")) ? fxapplication.getCurrentRatioLastYear2() : "";
            String CurrentRatioCurrentYear = (fxapplication.getCurrentRatioCurrentYear() != null && !fxapplication.getCurrentRatioCurrentYear().equalsIgnoreCase("null")) ? fxapplication.getCurrentRatioCurrentYear() : "";
            String CurrentRatioProjectedNextYear1 = (fxapplication.getCurrentRatioProjectedNextYear1() != null && !fxapplication.getCurrentRatioProjectedNextYear1().equalsIgnoreCase("null")) ? fxapplication.getCurrentRatioProjectedNextYear1() : "";
            String CurrentRatioProjectedNextYear2 = (fxapplication.getCurrentRatioProjectedNextYear2() != null && !fxapplication.getCurrentRatioProjectedNextYear2().equalsIgnoreCase("null")) ? fxapplication.getCurrentRatioProjectedNextYear2() : "";
            String CurrentRatioProjectedNextYear3 = (fxapplication.getCurrentRatioProjectedNextYear3() != null && !fxapplication.getCurrentRatioProjectedNextYear3().equalsIgnoreCase("null")) ? fxapplication.getCurrentRatioProjectedNextYear3() : "";

            String TOLorTNW_BenchmarkValues = (fxapplication.getTOLorTNW_BenchmarkValues() != null && !fxapplication.getTOLorTNW_BenchmarkValues().equalsIgnoreCase("null")) ? fxapplication.getTOLorTNW_BenchmarkValues() : "";
            String TOLorTNW_LastYear1 = (fxapplication.getTOLorTNW_LastYear1() != null && !fxapplication.getTOLorTNW_LastYear1().equalsIgnoreCase("null")) ? fxapplication.getTOLorTNW_LastYear1() : "";
            String TOLorTNW_LastYear2 = (fxapplication.getTOLorTNW_LastYear2() != null && !fxapplication.getTOLorTNW_LastYear2().equalsIgnoreCase("null")) ? fxapplication.getTOLorTNW_LastYear2() : "";
            String TOLorTNW_CurrentYear = (fxapplication.getTOLorTNW_CurrentYear() != null && !fxapplication.getTOLorTNW_CurrentYear().equalsIgnoreCase("null")) ? fxapplication.getTOLorTNW_CurrentYear() : "";
            String TOLorTNW_ProjectedNextYear1 = (fxapplication.getTOLorTNW_ProjectedNextYear1() != null && !fxapplication.getTOLorTNW_ProjectedNextYear1().equalsIgnoreCase("null")) ? fxapplication.getTOLorTNW_ProjectedNextYear1() : "";
            String TOLorTNW_ProjectedNextYear2 = (fxapplication.getTOLorTNW_ProjectedNextYear2() != null && !fxapplication.getTOLorTNW_ProjectedNextYear2().equalsIgnoreCase("null")) ? fxapplication.getTOLorTNW_ProjectedNextYear2() : "";
            String TOLorTNW_ProjectedNextYear3 = (fxapplication.getTOLorTNW_ProjectedNextYear3() != null && !fxapplication.getTOLorTNW_ProjectedNextYear3().equalsIgnoreCase("null")) ? fxapplication.getTOLorTNW_ProjectedNextYear3() : "";

            String CommentOnFinancialParametersBenchmarkValues = (fxapplication.getCommentOnFinancialParametersBenchmarkValues() != null && !fxapplication.getCommentOnFinancialParametersBenchmarkValues().equalsIgnoreCase("null")) ? fxapplication.getCommentOnFinancialParametersBenchmarkValues() : "";
            String CommentOnFinancialParametersLastYear1 = (fxapplication.getCommentOnFinancialParametersLastYear1() != null && !fxapplication.getCommentOnFinancialParametersLastYear1().equalsIgnoreCase("null")) ? fxapplication.getCommentOnFinancialParametersLastYear1() : "";
            String CommentOnFinancialParametersLastYear2 = (fxapplication.getCommentOnFinancialParametersLastYear2() != null && !fxapplication.getCommentOnFinancialParametersLastYear2().equalsIgnoreCase("null")) ? fxapplication.getCommentOnFinancialParametersLastYear2() : "";
            String CommentOnFinancialParametersCurrentYear = (fxapplication.getCommentOnFinancialParametersCurrentYear() != null && !fxapplication.getCommentOnFinancialParametersCurrentYear().equalsIgnoreCase("null")) ? fxapplication.getCommentOnFinancialParametersCurrentYear() : "";
            String CommentOnFinancialParametersProjectedNextYear1 = (fxapplication.getCommentOnFinancialParametersProjectedNextYear1() != null && !fxapplication.getCommentOnFinancialParametersProjectedNextYear1().equalsIgnoreCase("null")) ? fxapplication.getCommentOnFinancialParametersProjectedNextYear1() : "";
            String CommentOnFinancialParametersProjectedNextYear2 = (fxapplication.getCommentOnFinancialParametersProjectedNextYear2() != null && !fxapplication.getCommentOnFinancialParametersProjectedNextYear2().equalsIgnoreCase("null")) ? fxapplication.getCommentOnFinancialParametersProjectedNextYear2() : "";
            String CommentOnFinancialParametersProjectedNextYear3 = (fxapplication.getCommentOnFinancialParametersProjectedNextYear3() != null && !fxapplication.getCommentOnFinancialParametersProjectedNextYear3().equalsIgnoreCase("null")) ? fxapplication.getCommentOnFinancialParametersProjectedNextYear3() : "";

            String FixedAssetCoverageRatioBenchmarkValues = (fxapplication.getFixedAssetCoverageRatioBenchmarkValues() != null && !fxapplication.getFixedAssetCoverageRatioBenchmarkValues().equalsIgnoreCase("null")) ? fxapplication.getFixedAssetCoverageRatioBenchmarkValues() : "";
            String FixedAssetCoverageRatioLastYear1 = (fxapplication.getFixedAssetCoverageRatioLastYear1() != null && !fxapplication.getFixedAssetCoverageRatioLastYear1().equalsIgnoreCase("null")) ? fxapplication.getFixedAssetCoverageRatioLastYear1() : "";
            String FixedAssetCoverageRatioLastYear2 = (fxapplication.getFixedAssetCoverageRatioLastYear2() != null && !fxapplication.getFixedAssetCoverageRatioLastYear2().equalsIgnoreCase("null")) ? fxapplication.getFixedAssetCoverageRatioLastYear2() : "";
            String FixedAssetCoverageRatioCurrentYear = (fxapplication.getFixedAssetCoverageRatioCurrentYear() != null && !fxapplication.getFixedAssetCoverageRatioCurrentYear().equalsIgnoreCase("null")) ? fxapplication.getFixedAssetCoverageRatioCurrentYear() : "";
            String FixedAssetCoverageRatioProjectedNextYear1 = (fxapplication.getFixedAssetCoverageRatioProjectedNextYear1() != null && !fxapplication.getFixedAssetCoverageRatioProjectedNextYear1().equalsIgnoreCase("null")) ? fxapplication.getFixedAssetCoverageRatioProjectedNextYear1() : "";
            String FixedAssetCoverageRatioProjectedNextYear2 = (fxapplication.getFixedAssetCoverageRatioProjectedNextYear2() != null && !fxapplication.getFixedAssetCoverageRatioProjectedNextYear2().equalsIgnoreCase("null")) ? fxapplication.getFixedAssetCoverageRatioProjectedNextYear2() : "";
            String FixedAssetCoverageRatioProjectedNextYear3 = (fxapplication.getFixedAssetCoverageRatioProjectedNextYear3() != null && !fxapplication.getFixedAssetCoverageRatioProjectedNextYear3().equalsIgnoreCase("null")) ? fxapplication.getFixedAssetCoverageRatioProjectedNextYear3() : "";

            String CostOfLandAndBuilding = (fxapplication.getCostOfLandAndBuilding() != null && !fxapplication.getCostOfLandAndBuilding().equalsIgnoreCase("null")) ? fxapplication.getCostOfLandAndBuilding() : "";
            String CostOfPlantAndMachinery = (fxapplication.getCostOfPlantAndMachinery() != null && !fxapplication.getCostOfPlantAndMachinery().equalsIgnoreCase("null")) ? fxapplication.getCostOfPlantAndMachinery() : "";
            String CostOfOtherFixedAssets = (fxapplication.getCostOfOtherFixedAssets() != null && !fxapplication.getCostOfOtherFixedAssets().equalsIgnoreCase("null")) ? fxapplication.getCostOfOtherFixedAssets() : "";
            String MarginMoneyOfWorkingCapital = (fxapplication.getMarginMoneyOfWorkingCapital() != null && !fxapplication.getMarginMoneyOfWorkingCapital().equalsIgnoreCase("null")) ? fxapplication.getMarginMoneyOfWorkingCapital() : "";
            String ProvisionForContingencies = (fxapplication.getProvisionForContingencies() != null && !fxapplication.getProvisionForContingencies().equalsIgnoreCase("null")) ? fxapplication.getProvisionForContingencies() : "";
            String PreoperativeExpenses = (fxapplication.getPreoperativeExpenses() != null && !fxapplication.getPreoperativeExpenses().equalsIgnoreCase("null")) ? fxapplication.getPreoperativeExpenses() : "";
            String TotalCostOfProject = (fxapplication.getTotalCostOfProject() != null && !fxapplication.getTotalCostOfProject().equalsIgnoreCase("null")) ? fxapplication.getTotalCostOfProject() : "";
            String PromotersCapital = (fxapplication.getPromotersCapital() != null && !fxapplication.getPromotersCapital().equalsIgnoreCase("null")) ? fxapplication.getPromotersCapital() : "";
            String PromotersTermLoan = (fxapplication.getPromotersTermLoan() != null && !fxapplication.getPromotersTermLoan().equalsIgnoreCase("null")) ? fxapplication.getPromotersTermLoan() : "";
            String TotalMeansOfFinance = (fxapplication.getTotalMeansOfFinance() != null && !fxapplication.getTotalMeansOfFinance().equalsIgnoreCase("null")) ? fxapplication.getTotalMeansOfFinance() : "";
            String RepaymentAverageDSCR = (fxapplication.getRepaymentAverageDSCR() != null && !fxapplication.getRepaymentAverageDSCR().equalsIgnoreCase("null")) ? fxapplication.getRepaymentAverageDSCR() : "";
            String RepaymentPeriod = (fxapplication.getRepaymentPeriod() != null && !fxapplication.getRepaymentPeriod().equalsIgnoreCase("null")) ? fxapplication.getRepaymentPeriod() : "";

            String NetProfit_Projected_FY1 = (fxapplication.getNetProfit_Projected_FY1() != null && !fxapplication.getNetProfit_Projected_FY1().equalsIgnoreCase("null")) ? fxapplication.getNetProfit_Projected_FY1() : "";
            String NetProfit_Projected_FY2 = (fxapplication.getNetProfit_Projected_FY2() != null && !fxapplication.getNetProfit_Projected_FY2().equalsIgnoreCase("null")) ? fxapplication.getNetProfit_Projected_FY2() : "";
            String NetProfit_Projected_FY3 = (fxapplication.getNetProfit_Projected_FY3() != null && !fxapplication.getNetProfit_Projected_FY3().equalsIgnoreCase("null")) ? fxapplication.getNetProfit_Projected_FY3() : "";
            String NetProfit_Projected_FY4 = (fxapplication.getNetProfit_Projected_FY4() != null && !fxapplication.getNetProfit_Projected_FY4().equalsIgnoreCase("null")) ? fxapplication.getNetProfit_Projected_FY4() : "";
            String NetProfit_Projected_FY5 = (fxapplication.getNetProfit_Projected_FY5() != null && !fxapplication.getNetProfit_Projected_FY5().equalsIgnoreCase("null")) ? fxapplication.getNetProfit_Projected_FY5() : "";

            String InterestOnTermLoan_Projected_FY1 = (fxapplication.getInterestOnTermLoan_Projected_FY1() != null && !fxapplication.getInterestOnTermLoan_Projected_FY1().equalsIgnoreCase("null")) ? fxapplication.getInterestOnTermLoan_Projected_FY1() : "";
            String InterestOnTermLoan_Projected_FY2 = (fxapplication.getInterestOnTermLoan_Projected_FY2() != null && !fxapplication.getInterestOnTermLoan_Projected_FY2().equalsIgnoreCase("null")) ? fxapplication.getInterestOnTermLoan_Projected_FY2() : "";
            String InterestOnTermLoan_Projected_FY3 = (fxapplication.getInterestOnTermLoan_Projected_FY3() != null && !fxapplication.getInterestOnTermLoan_Projected_FY3().equalsIgnoreCase("null")) ? fxapplication.getInterestOnTermLoan_Projected_FY3() : "";
            String InterestOnTermLoan_Projected_FY4 = (fxapplication.getInterestOnTermLoan_Projected_FY4() != null && !fxapplication.getInterestOnTermLoan_Projected_FY4().equalsIgnoreCase("null")) ? fxapplication.getInterestOnTermLoan_Projected_FY4() : "";
            String InterestOnTermLoan_Projected_FY5 = (fxapplication.getInterestOnTermLoan_Projected_FY5() != null && !fxapplication.getInterestOnTermLoan_Projected_FY5().equalsIgnoreCase("null")) ? fxapplication.getInterestOnTermLoan_Projected_FY5() : "";

            String DepreciationAndPreoperative_Projected_FY1 = (fxapplication.getDepreciationAndPreoperative_Projected_FY1() != null && !fxapplication.getDepreciationAndPreoperative_Projected_FY1().equalsIgnoreCase("null")) ? fxapplication.getDepreciationAndPreoperative_Projected_FY1() : "";
            String DepreciationAndPreoperative_Projected_FY2 = (fxapplication.getDepreciationAndPreoperative_Projected_FY2() != null && !fxapplication.getDepreciationAndPreoperative_Projected_FY2().equalsIgnoreCase("null")) ? fxapplication.getDepreciationAndPreoperative_Projected_FY2() : "";
            String DepreciationAndPreoperative_Projected_FY3 = (fxapplication.getDepreciationAndPreoperative_Projected_FY3() != null && !fxapplication.getDepreciationAndPreoperative_Projected_FY3().equalsIgnoreCase("null")) ? fxapplication.getDepreciationAndPreoperative_Projected_FY3() : "";
            String DepreciationAndPreoperative_Projected_FY4 = (fxapplication.getDepreciationAndPreoperative_Projected_FY4() != null && !fxapplication.getDepreciationAndPreoperative_Projected_FY4().equalsIgnoreCase("null")) ? fxapplication.getDepreciationAndPreoperative_Projected_FY4() : "";
            String DepreciationAndPreoperative_Projected_FY5 = (fxapplication.getDepreciationAndPreoperative_Projected_FY5() != null && !fxapplication.getDepreciationAndPreoperative_Projected_FY5().equalsIgnoreCase("null")) ? fxapplication.getDepreciationAndPreoperative_Projected_FY5() : "";

            String Total_A_Projected_FY1 = (fxapplication.getTotal_A_Projected_FY1() != null && !fxapplication.getTotal_A_Projected_FY1().equalsIgnoreCase("null")) ? fxapplication.getTotal_A_Projected_FY1() : "";
            String Total_A_Projected_FY2 = (fxapplication.getTotal_A_Projected_FY2() != null && !fxapplication.getTotal_A_Projected_FY2().equalsIgnoreCase("null")) ? fxapplication.getTotal_A_Projected_FY2() : "";
            String Total_A_Projected_FY3 = (fxapplication.getTotal_A_Projected_FY3() != null && !fxapplication.getTotal_A_Projected_FY3().equalsIgnoreCase("null")) ? fxapplication.getTotal_A_Projected_FY3() : "";
            String Total_A_Projected_FY4 = (fxapplication.getTotal_A_Projected_FY4() != null && !fxapplication.getTotal_A_Projected_FY4().equalsIgnoreCase("null")) ? fxapplication.getTotal_A_Projected_FY4() : "";
            String Total_A_Projected_FY5 = (fxapplication.getTotal_A_Projected_FY5() != null && !fxapplication.getTotal_A_Projected_FY5().equalsIgnoreCase("null")) ? fxapplication.getTotal_A_Projected_FY5() : "";

            String PaymentTowardsPrincipal_Projected_FY1 = (fxapplication.getPaymentTowardsPrincipal_Projected_FY1() != null && !fxapplication.getPaymentTowardsPrincipal_Projected_FY1().equalsIgnoreCase("null")) ? fxapplication.getPaymentTowardsPrincipal_Projected_FY1() : "";
            String PaymentTowardsPrincipal_Projected_FY2 = (fxapplication.getPaymentTowardsPrincipal_Projected_FY2() != null && !fxapplication.getPaymentTowardsPrincipal_Projected_FY2().equalsIgnoreCase("null")) ? fxapplication.getPaymentTowardsPrincipal_Projected_FY2() : "";
            String PaymentTowardsPrincipal_Projected_FY3 = (fxapplication.getPaymentTowardsPrincipal_Projected_FY3() != null && !fxapplication.getPaymentTowardsPrincipal_Projected_FY3().equalsIgnoreCase("null")) ? fxapplication.getPaymentTowardsPrincipal_Projected_FY3() : "";
            String PaymentTowardsPrincipal_Projected_FY4 = (fxapplication.getPaymentTowardsPrincipal_Projected_FY4() != null && !fxapplication.getPaymentTowardsPrincipal_Projected_FY4().equalsIgnoreCase("null")) ? fxapplication.getPaymentTowardsPrincipal_Projected_FY4() : "";
            String PaymentTowardsPrincipal_Projected_FY5 = (fxapplication.getPaymentTowardsPrincipal_Projected_FY5() != null && !fxapplication.getPaymentTowardsPrincipal_Projected_FY5().equalsIgnoreCase("null")) ? fxapplication.getPaymentTowardsPrincipal_Projected_FY5() : "";

            String PaymentTowardsInterest_Projected_FY1 = (fxapplication.getPaymentTowardsInterest_Projected_FY1() != null && !fxapplication.getPaymentTowardsInterest_Projected_FY1().equalsIgnoreCase("null")) ? fxapplication.getPaymentTowardsInterest_Projected_FY1() : "";
            String PaymentTowardsInterest_Projected_FY2 = (fxapplication.getPaymentTowardsInterest_Projected_FY2() != null && !fxapplication.getPaymentTowardsInterest_Projected_FY2().equalsIgnoreCase("null")) ? fxapplication.getPaymentTowardsInterest_Projected_FY2() : "";
            String PaymentTowardsInterest_Projected_FY3 = (fxapplication.getPaymentTowardsInterest_Projected_FY3() != null && !fxapplication.getPaymentTowardsInterest_Projected_FY3().equalsIgnoreCase("null")) ? fxapplication.getPaymentTowardsInterest_Projected_FY3() : "";
            String PaymentTowardsInterest_Projected_FY4 = (fxapplication.getPaymentTowardsInterest_Projected_FY4() != null && !fxapplication.getPaymentTowardsInterest_Projected_FY4().equalsIgnoreCase("null")) ? fxapplication.getPaymentTowardsInterest_Projected_FY4() : "";
            String PaymentTowardsInterest_Projected_FY5 = (fxapplication.getPaymentTowardsInterest_Projected_FY5() != null && !fxapplication.getPaymentTowardsInterest_Projected_FY5().equalsIgnoreCase("null")) ? fxapplication.getPaymentTowardsInterest_Projected_FY5() : "";

            String Total_B_Projected_FY1 = (fxapplication.getTotal_B_Projected_FY1() != null && !fxapplication.getTotal_B_Projected_FY1().equalsIgnoreCase("null")) ? fxapplication.getTotal_B_Projected_FY1() : "";
            String Total_B_Projected_FY2 = (fxapplication.getTotal_B_Projected_FY2() != null && !fxapplication.getTotal_B_Projected_FY2().equalsIgnoreCase("null")) ? fxapplication.getTotal_B_Projected_FY2() : "";
            String Total_B_Projected_FY3 = (fxapplication.getTotal_B_Projected_FY3() != null && !fxapplication.getTotal_B_Projected_FY3().equalsIgnoreCase("null")) ? fxapplication.getTotal_B_Projected_FY3() : "";
            String Total_B_Projected_FY4 = (fxapplication.getTotal_B_Projected_FY4() != null && !fxapplication.getTotal_B_Projected_FY4().equalsIgnoreCase("null")) ? fxapplication.getTotal_B_Projected_FY4() : "";
            String Total_B_Projected_FY5 = (fxapplication.getTotal_B_Projected_FY5() != null && !fxapplication.getTotal_B_Projected_FY5().equalsIgnoreCase("null")) ? fxapplication.getTotal_B_Projected_FY5() : "";

            String DSCR_Projected_FY1 = (fxapplication.getDSCR_Projected_FY1() != null && !fxapplication.getDSCR_Projected_FY1().equalsIgnoreCase("null")) ? fxapplication.getDSCR_Projected_FY1() : "";
            String DSCR_Projected_FY2 = (fxapplication.getDSCR_Projected_FY2() != null && !fxapplication.getDSCR_Projected_FY2().equalsIgnoreCase("null")) ? fxapplication.getDSCR_Projected_FY2() : "";
            String DSCR_Projected_FY3 = (fxapplication.getDSCR_Projected_FY3() != null && !fxapplication.getDSCR_Projected_FY3().equalsIgnoreCase("null")) ? fxapplication.getDSCR_Projected_FY3() : "";
            String DSCR_Projected_FY4 = (fxapplication.getDSCR_Projected_FY4() != null && !fxapplication.getDSCR_Projected_FY4().equalsIgnoreCase("null")) ? fxapplication.getDSCR_Projected_FY4() : "";
            String DSCR_Projected_FY5 = (fxapplication.getDSCR_Projected_FY5() != null && !fxapplication.getDSCR_Projected_FY5().equalsIgnoreCase("null")) ? fxapplication.getDSCR_Projected_FY5() : "";

            String AverageDSCR = (fxapplication.getAverageDSCR() != null && !fxapplication.getAverageDSCR().equalsIgnoreCase("null")) ? fxapplication.getAverageDSCR() : "";
            String RepaymentObligation = (fxapplication.getRepaymentObligation() != null && !fxapplication.getRepaymentObligation().equalsIgnoreCase("null")) ? fxapplication.getRepaymentObligation() : "";

            String PromissoryNote_AmountCoveredDocument = (fxapplication.getPromissoryNote_AmountCoveredDocument() != null && !fxapplication.getPromissoryNote_AmountCoveredDocument().equalsIgnoreCase("null")) ? fxapplication.getPromissoryNote_AmountCoveredDocument() : "";
            String PromissoryNote_DateOfExecution = (fxapplication.getPromissoryNote_DateOfExecution() != null && !fxapplication.getPromissoryNote_DateOfExecution().equalsIgnoreCase("null")) ? fxapplication.getPromissoryNote_DateOfExecution() : "";
            String PromissoryNote_ExecutedBy = (fxapplication.getPromissoryNote_ExecutedBy() != null && !fxapplication.getPromissoryNote_ExecutedBy().equalsIgnoreCase("null")) ? fxapplication.getPromissoryNote_ExecutedBy() : "";

            String TermLoanAgreement_AmountCoveredDocument = (fxapplication.getTermLoanAgreement_AmountCoveredDocument() != null && !fxapplication.getTermLoanAgreement_AmountCoveredDocument().equalsIgnoreCase("null")) ? fxapplication.getTermLoanAgreement_AmountCoveredDocument() : "";
            String TermLoanAgreement_DateOfExecution = (fxapplication.getTermLoanAgreement_DateOfExecution() != null && !fxapplication.getTermLoanAgreement_DateOfExecution().equalsIgnoreCase("null")) ? fxapplication.getTermLoanAgreement_DateOfExecution() : "";
            String TermLoanAgreement_ExecutedBy = (fxapplication.getTermLoanAgreement_ExecutedBy() != null && !fxapplication.getTermLoanAgreement_ExecutedBy().equalsIgnoreCase("null")) ? fxapplication.getTermLoanAgreement_ExecutedBy() : "";

            String HypOfPlantAndMachinery_AmountCoveredDocument = (fxapplication.getHypOfPlantAndMachinery_AmountCoveredDocument() != null && !fxapplication.getHypOfPlantAndMachinery_AmountCoveredDocument().equalsIgnoreCase("null")) ? fxapplication.getHypOfPlantAndMachinery_AmountCoveredDocument() : "";
            String HypOfPlantAndMachinery_DateOfExecution = (fxapplication.getHypOfPlantAndMachinery_DateOfExecution() != null && !fxapplication.getHypOfPlantAndMachinery_DateOfExecution().equalsIgnoreCase("null")) ? fxapplication.getHypOfPlantAndMachinery_DateOfExecution() : "";
            String HypOfPlantAndMachinery_ExecutedBy = (fxapplication.getHypOfPlantAndMachinery_ExecutedBy() != null && !fxapplication.getHypOfPlantAndMachinery_ExecutedBy().equalsIgnoreCase("null")) ? fxapplication.getHypOfPlantAndMachinery_ExecutedBy() : "";

            String HypOfStockAndReceivable_AmountCoveredDocument = (fxapplication.getHypOfStockAndReceivable_AmountCoveredDocument() != null && !fxapplication.getHypOfStockAndReceivable_AmountCoveredDocument().equalsIgnoreCase("null")) ? fxapplication.getHypOfStockAndReceivable_AmountCoveredDocument() : "";
            String HypOfStockAndReceivable_DateOfExecution = (fxapplication.getHypOfStockAndReceivable_DateOfExecution() != null && !fxapplication.getHypOfStockAndReceivable_DateOfExecution().equalsIgnoreCase("null")) ? fxapplication.getHypOfStockAndReceivable_DateOfExecution() : "";
            String HypOfStockAndReceivable_ExecutedBy = (fxapplication.getHypOfStockAndReceivable_ExecutedBy() != null && !fxapplication.getHypOfStockAndReceivable_ExecutedBy().equalsIgnoreCase("null")) ? fxapplication.getHypOfStockAndReceivable_ExecutedBy() : "";

            String PersonalGuarantee_AmountCoveredDocument = (fxapplication.getPersonalGuarantee_AmountCoveredDocument() != null && !fxapplication.getPersonalGuarantee_AmountCoveredDocument().equalsIgnoreCase("null")) ? fxapplication.getPersonalGuarantee_AmountCoveredDocument() : "";
            String PersonalGuarantee_DateOfExecution = (fxapplication.getPersonalGuarantee_DateOfExecution() != null && !fxapplication.getPersonalGuarantee_DateOfExecution().equalsIgnoreCase("null")) ? fxapplication.getPersonalGuarantee_DateOfExecution() : "";
            String PersonalGuarantee_ExecutedBy = (fxapplication.getPersonalGuarantee_ExecutedBy() != null && !fxapplication.getPersonalGuarantee_ExecutedBy().equalsIgnoreCase("null")) ? fxapplication.getPersonalGuarantee_ExecutedBy() : "";

            String PersonalGuarantee_ReasonsOfDeficiencyIfAny = (fxapplication.getPersonalGuarantee_ReasonsOfDeficiencyIfAny() != null && !fxapplication.getPersonalGuarantee_ReasonsOfDeficiencyIfAny().equalsIgnoreCase("null")) ? fxapplication.getPersonalGuarantee_ReasonsOfDeficiencyIfAny() : "";

            String Stock_WhetherWthBankClause = (fxapplication.getStock_WhetherWthBankClause() != null && !fxapplication.getStock_WhetherWthBankClause().equalsIgnoreCase("null")) ? fxapplication.getStock_WhetherWthBankClause() : "";
            String Stock_AmountCoveredByInsurance = (fxapplication.getStock_AmountCoveredByInsurance() != null && !fxapplication.getStock_AmountCoveredByInsurance().equalsIgnoreCase("null")) ? fxapplication.getStock_AmountCoveredByInsurance() : "";
            String Stock_ValidUpto = (fxapplication.getStock_ValidUpto() != null && !fxapplication.getStock_ValidUpto().equalsIgnoreCase("null")) ? fxapplication.getStock_ValidUpto() : "";
            String Stock_NameOfTheCompany = (fxapplication.getStock_NameOfTheCompany() != null && !fxapplication.getStock_NameOfTheCompany().equalsIgnoreCase("null")) ? fxapplication.getStock_NameOfTheCompany() : "";

            String PlantMachinery_WhetherWthBankClause = (fxapplication.getPlantMachinery_WhetherWthBankClause() != null && !fxapplication.getPlantMachinery_WhetherWthBankClause().equalsIgnoreCase("null")) ? fxapplication.getPlantMachinery_WhetherWthBankClause() : "";
            String PlantMachinery_AmountCoveredByInsurance = (fxapplication.getPlantMachinery_AmountCoveredByInsurance() != null && !fxapplication.getPlantMachinery_AmountCoveredByInsurance().equalsIgnoreCase("null")) ? fxapplication.getPlantMachinery_AmountCoveredByInsurance() : "";
            String PlantMachinery_ValidUpto = (fxapplication.getPlantMachinery_ValidUpto() != null && !fxapplication.getPlantMachinery_ValidUpto().equalsIgnoreCase("null")) ? fxapplication.getPlantMachinery_ValidUpto() : "";
            String PlantMachinery_NameOfTheCompany = (fxapplication.getPlantMachinery_NameOfTheCompany() != null && !fxapplication.getPlantMachinery_NameOfTheCompany().equalsIgnoreCase("null")) ? fxapplication.getPlantMachinery_NameOfTheCompany() : "";

            String Others_WhetherWthBankClause = (fxapplication.getOthers_WhetherWthBankClause() != null && !fxapplication.getOthers_WhetherWthBankClause().equalsIgnoreCase("null")) ? fxapplication.getOthers_WhetherWthBankClause() : "";
            String Others_AmountCoveredByInsurance = (fxapplication.getOthers_AmountCoveredByInsurance() != null && !fxapplication.getOthers_AmountCoveredByInsurance().equalsIgnoreCase("null")) ? fxapplication.getOthers_AmountCoveredByInsurance() : "";
            String Others_ValidUpto = (fxapplication.getOthers_ValidUpto() != null && !fxapplication.getOthers_ValidUpto().equalsIgnoreCase("null")) ? fxapplication.getOthers_ValidUpto() : "";
            String Others_NameOfTheCompany = (fxapplication.getOthers_NameOfTheCompany() != null && !fxapplication.getOthers_NameOfTheCompany().equalsIgnoreCase("null")) ? fxapplication.getOthers_NameOfTheCompany() : "";

            String LastYear_CreditRelationSince = (fxapplication.getLastYear_CreditRelationSince() != null && !fxapplication.getLastYear_CreditRelationSince().equalsIgnoreCase("null")) ? fxapplication.getLastYear_CreditRelationSince() : "";
            String LastYear_LastReviewOn = (fxapplication.getLastYear_LastReviewOn() != null && !fxapplication.getLastYear_LastReviewOn().equalsIgnoreCase("null")) ? fxapplication.getLastYear_LastReviewOn() : "";
            String LastYear_InterestEarned = (fxapplication.getLastYear_InterestEarned() != null && !fxapplication.getLastYear_InterestEarned().equalsIgnoreCase("null")) ? fxapplication.getLastYear_InterestEarned() : "";
            String LastYear_CommissionEarned = (fxapplication.getLastYear_CommissionEarned() != null && !fxapplication.getLastYear_CommissionEarned().equalsIgnoreCase("null")) ? fxapplication.getLastYear_CommissionEarned() : "";
            String LastYear_ServiceChargesAndOtherIncomeEarned = (fxapplication.getLastYear_ServiceChargesAndOtherIncomeEarned() != null && !fxapplication.getLastYear_ServiceChargesAndOtherIncomeEarned().equalsIgnoreCase("null")) ? fxapplication.getLastYear_ServiceChargesAndOtherIncomeEarned() : "";

            String CurrentYear_CreditRelationSince = (fxapplication.getCurrentYear_CreditRelationSince() != null && !fxapplication.getCurrentYear_CreditRelationSince().equalsIgnoreCase("null")) ? fxapplication.getCurrentYear_CreditRelationSince() : "";
            String CurrentYear_LastReviewOn = (fxapplication.getCurrentYear_LastReviewOn() != null && !fxapplication.getCurrentYear_LastReviewOn().equalsIgnoreCase("null")) ? fxapplication.getCurrentYear_LastReviewOn() : "";
            String CurrentYear_InterestEarned = (fxapplication.getCurrentYear_InterestEarned() != null && !fxapplication.getCurrentYear_InterestEarned().equalsIgnoreCase("null")) ? fxapplication.getCurrentYear_InterestEarned() : "";
            String CurrentYear_CommissionEarned = (fxapplication.getCurrentYear_CommissionEarned() != null && !fxapplication.getCurrentYear_CommissionEarned().equalsIgnoreCase("null")) ? fxapplication.getCurrentYear_CommissionEarned() : "";
            String CurrentYear_ServiceChargesAndOtherIncomeEarned = (fxapplication.getCurrentYear_ServiceChargesAndOtherIncomeEarned() != null && !fxapplication.getCurrentYear_ServiceChargesAndOtherIncomeEarned().equalsIgnoreCase("null")) ? fxapplication.getCurrentYear_ServiceChargesAndOtherIncomeEarned() : "";

            Paragraph p1 = new Paragraph();
            p1.setAlignment(Element.ALIGN_CENTER);
            Chunk heading = new Chunk("Processing Sheet United Samriddhi Scheme ");
            heading.setUnderline(0.1f, -2f);
            p1.add(heading);
            p1.setFont(font14b);
            document.add(p1);
            Chunk branchnameunderline = new Chunk(branchname);
            branchnameunderline.setUnderline(0.1f, -2f);
            Paragraph p2 = new Paragraph();
            p2.setAlignment(Element.ALIGN_CENTER);
            p2.add(branchnameunderline);
            p2.add(" Branch");
            p2.setFont(canFont);
            document.add(p2);

            Paragraph p3 = new Paragraph("1. GENERAL INFORMATION: ", canFont);
            p3.setAlignment(Element.ALIGN_LEFT);
            document.add(p3);

            PdfPTable tablev1 = new PdfPTable(7);
            tablev1.setWidthPercentage(100f);

            tablev1.setWidths(new float[]{6, 5, 4, 2, 4, 3, 5});
            tablev1.setHorizontalAlignment(Element.ALIGN_CENTER);

            //document.add(new Paragraph(checkboxChecked,font));
            //document.add(new Paragraph(checkboxUnchecked,font));
            document.add(new Paragraph("\n"));
            PdfPCell cv1 = new PdfPCell(new Phrase("Proposal for (tick)", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cv1.setHorizontalAlignment(Element.ALIGN_LEFT);
            tablev1.addCell(cv1);

//            
//          
            //Need to add checkboxes for Yes and No and need to add logic for this using validations
            if (ProductCode.equalsIgnoreCase("100")) {

                Phrase p = new Phrase();
                p.add(new Phrase(checkboxChecked, font));
                p.add(new Phrase("  United Samriddhi Scheme               ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                p.add(new Phrase(checkboxUnchecked, font));
                p.add(new Phrase("United Samriddhi Plus Scheme", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                PdfPCell cellv2 = new PdfPCell(p);
                cellv2.setColspan(6);
                tablev1.addCell(cellv2);

            } else if (ProductCode.equalsIgnoreCase("101")) {
//               
                Phrase p = new Phrase();
                p.add(new Phrase(checkboxUnchecked, font));
                p.add(new Phrase("  United Samriddhi Scheme               ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                p.add(new Phrase(checkboxChecked, font));
                p.add(new Phrase("United Samriddhi Plus Scheme", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                PdfPCell cellv2 = new PdfPCell(p);
                cellv2.setColspan(6);
                tablev1.addCell(cellv2);

//                
            }

            PdfPCell cv3 = new PdfPCell(new Phrase("Name of the Account (write the exact name of the individual /shop/establishment/unit/business/service entity/institute as appearing in the concerned identification document", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cv3.setHorizontalAlignment(Element.ALIGN_LEFT);
            tablev1.addCell(cv3);

            PdfPCell cellv4 = new PdfPCell(new Phrase(nameOfTheAccount, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cellv4.setColspan(6);
            tablev1.addCell(cellv4);

            PdfPCell cv5 = new PdfPCell(new Phrase("Constitution (Tick)", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cv5.setHorizontalAlignment(Element.ALIGN_LEFT);
            tablev1.addCell(cv5);

            tablev1.addCell(new Phrase(constitution, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            PdfPCell cellv6 = new PdfPCell(new Phrase("Book Debt Organization Code: " + bookDebtOrganizationCode + "\n" + "Sector Code:- " + sectorCode, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cellv6.setColspan(5);
            cellv6.setRowspan(2);
            tablev1.addCell(cellv6);

            PdfPCell cv7 = new PdfPCell(new Phrase("Purpose/Activity", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cv7.setHorizontalAlignment(Element.ALIGN_LEFT);
            tablev1.addCell(cv7);

            tablev1.addCell(new Phrase(OccupationActivityCode, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

//         
            PdfPCell cv8 = new PdfPCell(new Phrase("Full address of the service / Business entity exactly as appearing in the identification document (License / Deed /Memorandum /Agreement etc.)", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            cv8.setRowspan(2);
            tablev1.addCell(cv8);

            PdfPCell cellv9 = new PdfPCell(new Phrase(communicationAddress, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            cellv9.setRowspan(2);
            tablev1.addCell(cellv9);

            tablev1.addCell(new Phrase("Phone Number", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            PdfPCell cellv10 = new PdfPCell(new Phrase("LandLine- " + landLine, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cellv10.setColspan(4);

            tablev1.addCell(cellv10);

            tablev1.addCell(new Phrase("Date of Registration/ Incorporation ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            PdfPCell cellv11 = new PdfPCell(new Phrase(dateOfRegistration, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cellv11.setColspan(4);

            tablev1.addCell(cellv11);

            PdfPCell cv11 = new PdfPCell(new Phrase(" Name of the Individual /Co Borrower / Proprietor / Partner(s) / Director (s) / Authorized Persons", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cv11.setHorizontalAlignment(Element.ALIGN_LEFT);
            tablev1.addCell(cv11);
            tablev1.addCell(new Phrase("Father's / Husband's name", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev1.addCell(new Phrase("Date of Birth", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev1.addCell(new Phrase("Residence owned or not", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev1.addCell(new Phrase("Phone Number", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev1.addCell(new Phrase("Sex", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev1.addCell(new Phrase("PAN Number", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            PdfPCell cv12 = new PdfPCell(new Phrase("i. " + (applicationDetails.getApplicantName() != null && !applicationDetails.getApplicantName().equalsIgnoreCase("null") ? applicationDetails.getApplicantName() : ""), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cv12.setHorizontalAlignment(Element.ALIGN_LEFT);
            tablev1.addCell(cv12);
            tablev1.addCell(new Phrase((communAddress.getFatherHusbandGuardianName() != null && !communAddress.getFatherHusbandGuardianName().equalsIgnoreCase("null") ? communAddress.getFatherHusbandGuardianName() : ""), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev1.addCell(new Phrase((applicationDetails.getdOB() != null && !applicationDetails.getdOB().equalsIgnoreCase("null") ? applicationDetails.getdOB() : ""), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev1.addCell(new Phrase(Partner1ResidenceOwnedOrNot, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev1.addCell(new Phrase((applicationDetails.getCus_MobileNo() != null && !applicationDetails.getCus_MobileNo().equalsIgnoreCase("null") ? applicationDetails.getCus_MobileNo() : ""), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev1.addCell(new Phrase((applicationDetails.getGender() != null && !applicationDetails.getGender().equalsIgnoreCase("null") ? applicationDetails.getGender() : ""), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev1.addCell(new Phrase((communAddress.getpANGIRNo() != null && !communAddress.getpANGIRNo().equalsIgnoreCase("null") ? communAddress.getpANGIRNo() : ""), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            PdfPCell cv13 = new PdfPCell(new Phrase("ii. " + "", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cv13.setHorizontalAlignment(Element.ALIGN_LEFT);
            tablev1.addCell(cv13);
            tablev1.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev1.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev1.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev1.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev1.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev1.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            PdfPCell cv14 = new PdfPCell(new Phrase("iii. " + "", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cv14.setHorizontalAlignment(Element.ALIGN_LEFT);
            tablev1.addCell(cv14);
            tablev1.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev1.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev1.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev1.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev1.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev1.addCell(new Phrase(Partner3PANNumber, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            PdfPCell cv15 = new PdfPCell(new Phrase("Full address as appearing in identification document of Individual /Co Borrower / Proprietor / Partner (s) / Director (s) / Authorized persons", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cv15.setHorizontalAlignment(Element.ALIGN_LEFT);
            cv15.setRowspan(3);
            tablev1.addCell(cv15);
            System.out.println("Addresss   " + permanentAddress);
            PdfPCell cellv16 = new PdfPCell(new Phrase("i. " + permanentAddress, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cellv16.setColspan(3);
            tablev1.addCell(cellv16);

            PdfPCell cellv17 = new PdfPCell(new Phrase("Net Worth: i) " + Partner1NetWorth, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cellv17.setColspan(3);
            tablev1.addCell(cellv17);

            PdfPCell cellv18 = new PdfPCell(new Phrase("ii. " + Partner2FullAddress, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cellv18.setColspan(3);
            tablev1.addCell(cellv18);

            PdfPCell cellv19 = new PdfPCell(new Phrase("ii. " + Partner2NetWorth, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cellv19.setColspan(3);
            tablev1.addCell(cellv19);

            PdfPCell cellv20 = new PdfPCell(new Phrase("iii. " + Partner3FullAddress, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cellv20.setColspan(3);
            tablev1.addCell(cellv20);

            PdfPCell cellv21 = new PdfPCell(new Phrase("iii. " + Partner3NetWorth, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cellv21.setColspan(3);
            tablev1.addCell(cellv21);

            document.add(tablev1);
            document.newPage();
            Paragraph p4 = new Paragraph("Trade License/Shop Registration No:", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11));
            p4.add(new Phrase(underLine(TradeLicenseOrShopRegistrationNo)));
            p4.setAlignment(Element.ALIGN_LEFT);
            document.add(p4);

            Paragraph p5 = new Paragraph("Issuing Authority:", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11));
            p5.add(new Phrase(underLine(LicenceIssuingAuthority)));
            p5.setAlignment(Element.ALIGN_LEFT);
            document.add(p5);

            Paragraph p6 = new Paragraph("Validity Period:", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11));
            p6.add(new Phrase(underLine(LicenceValidityPeriod)));
            p6.setAlignment(Element.ALIGN_LEFT);
            document.add(p6);

            Paragraph p7 = new Paragraph("Name of two customers (for reference): 1. ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11));
            p7.add(new Phrase(underLine(ReferenceName1)));
            p7.add(new Phrase("  Contact No:"));
            p7.add(new Phrase(underLine(ReferenceMobileNo1)));
            document.add(p7);

            Paragraph p9 = new Paragraph(" 2. ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11));
            p9.add(new Phrase(underLine(ReferenceName2)));
            p9.add(new Phrase("  Contact No: ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            p9.add(new Phrase(underLine(ReferenceMobileNo2)));
            document.add(p9);

            document.add(new Paragraph(" "));
            document.add(new Paragraph(" "));

            // document.newPage();
            PdfPTable tablev2 = new PdfPTable(4);
            tablev2.setWidthPercentage(100f);

            tablev2.setWidths(new float[]{5, 3, 5, 3});
            tablev2.setHorizontalAlignment(Element.ALIGN_CENTER);

            String HouseOwnership = (fxapplication.getHouse_Ownership() != null && !fxapplication.getHouse_Ownership().equalsIgnoreCase("null") ? fxapplication.getHouse_Ownership() : "");
            System.out.println("HouseOwnership  " + HouseOwnership);
            String LatesthouseelectricityPayment = (fxapplication.getLatest_House_Electricity_Payment() != null && !fxapplication.getLatest_House_Electricity_Payment().equalsIgnoreCase("null") ? fxapplication.getLatest_House_Electricity_Payment() : "");
            String OwnedDetails = (fxapplication.getOwned_Details() != null && !fxapplication.getOwned_Details().equalsIgnoreCase("null") ? fxapplication.getOwned_Details() : "");
            String ResidingincurrenthouseSince = (fxapplication.getResidingIn_CurrentHouse_Since() != null && !fxapplication.getResidingIn_CurrentHouse_Since().equalsIgnoreCase("null") ? fxapplication.getResidingIn_CurrentHouse_Since() : "");
            String IsclientlivinginsameHouseasperloanApplication = (fxapplication.getIsClient_LivingIn_SameHouse_AsPer_LoanApplication() != null && !fxapplication.getIsClient_LivingIn_SameHouse_AsPer_LoanApplication().equalsIgnoreCase("null") ? fxapplication.getIsClient_LivingIn_SameHouse_AsPer_LoanApplication() : "");

            tablev2.addCell(new Phrase("Enterprise premises Ownership", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev2.addCell(new Phrase(HouseOwnership, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev2.addCell(new Phrase("Latest house electricity bill payment", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev2.addCell(new Phrase(LatesthouseelectricityPayment, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev2.addCell(new Phrase("House Ownership", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev2.addCell(new Phrase(HouseOwnership, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev2.addCell(new Phrase("If owned, details	", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev2.addCell(new Phrase(OwnedDetails, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev2.addCell(new Phrase("Residing in current house since", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev2.addCell(new Phrase(underLine(ResidingincurrenthouseSince) + " Years", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev2.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev2.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            // tablev2.addCell(new Phrase(""));
            PdfPCell cellv22 = new PdfPCell(new Phrase("Is client living in the same house as mentioned in the Loan Application Form?", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cellv22.setColspan(2);
            tablev2.addCell(cellv22);

            PdfPCell cellv23 = new PdfPCell(new Phrase(IsclientlivinginsameHouseasperloanApplication, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cellv23.setColspan(2);
            tablev2.addCell(cellv23);

            document.add(tablev2);

            //  document.newPage();
            Paragraph v3 = new Paragraph("2.REFERENCE CHECK AT HOUSE LOCATION\n", canFont);
            v3.setAlignment(Element.ALIGN_LEFT);
            document.add(v3);

            Paragraph v4 = new Paragraph("(If negative, please reject the application)\n\n", canFont);
            v4.setAlignment(Element.ALIGN_LEFT);
            document.add(v4);

            PdfPTable tablev4 = new PdfPTable(4);
            tablev4.setWidthPercentage(100f);

            tablev4.setWidths(new float[]{5, 4, 5, 4});
            tablev4.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev4.addCell(new Phrase("Name of the reference1", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev4.addCell(new Phrase((fxapplication.getHouseLoc_Ref1_Name() != null && !fxapplication.getHouseLoc_Ref1_Name().equalsIgnoreCase("null")) ? (fxapplication.getHouseLoc_Ref1_Name()) : (" "), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev4.addCell(new Phrase("Occupation", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev4.addCell(new Phrase((fxapplication.getHouseLoc_Ref1_Occupation() != null && !fxapplication.getHouseLoc_Ref1_Occupation().equalsIgnoreCase("null")) ? (fxapplication.getHouseLoc_Ref1_Occupation()) : (" "), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev4.addCell(new Phrase("Relation to the ( Applicant Ensure that (the client is not a (relative)))", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev4.addCell(new Phrase((fxapplication.getHouseLoc_Ref1_Relation() != null && !fxapplication.getHouseLoc_Ref1_Relation().equalsIgnoreCase("null")) ? relation.get((fxapplication.getHouseLoc_Ref1_Relation())) : (" "), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev4.addCell(new Phrase("Length of time known", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev4.addCell(new Phrase((fxapplication.getHouseLoc_Ref1_LengthOfTimeKnown() != null && !fxapplication.getHouseLoc_Ref1_LengthOfTimeKnown().equalsIgnoreCase("null")) ? (fxapplication.getHouseLoc_Ref1_LengthOfTimeKnown()) : (" "), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            PdfPCell cellv90 = new PdfPCell(new Phrase("Feedback about the client (Enquire about previous credit history, occupation, reputation, social relationships etc.)" + "\n\n " + fxapplication.getHouseLoc_Ref1_Feedback() != null && !fxapplication.getHouseLoc_Ref1_Feedback().equalsIgnoreCase("null") ? (fxapplication.getHouseLoc_Ref1_Feedback()) : (" "), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cellv90.setColspan(4);

            tablev4.addCell(cellv90);

            document.add(tablev4);
            document.add(new Paragraph(" "));
            tablev4.setSpacingAfter(5f);
            PdfPTable tablev5 = new PdfPTable(4);
            tablev5.setWidthPercentage(100f);

            tablev5.setWidths(new float[]{5, 4, 5, 4});
            tablev5.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev5.addCell(new Phrase("Name of the reference2", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev5.addCell(new Phrase((fxapplication.getHouseLoc_Ref2_Name() != null && !fxapplication.getHouseLoc_Ref2_Name().equalsIgnoreCase("null")) ? (fxapplication.getHouseLoc_Ref2_Name()) : (" "), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev5.addCell(new Phrase("Occupation", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev5.addCell(new Phrase((fxapplication.getHouseLoc_Ref2_Occupation() != null && !fxapplication.getHouseLoc_Ref2_Occupation().equalsIgnoreCase("null")) ? (fxapplication.getHouseLoc_Ref2_Occupation()) : (" "), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev5.addCell(new Phrase("Relation to the ( Applicant Ensure that (the client is not a (relative)))", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev5.addCell(new Phrase((fxapplication.getHouseLoc_Ref2_Relation() != null && !fxapplication.getHouseLoc_Ref2_Relation().equalsIgnoreCase("null")) ? relation.get((fxapplication.getHouseLoc_Ref2_Relation())) : (" "), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev5.addCell(new Phrase("Length of time known", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev5.addCell(new Phrase((fxapplication.getHouseLoc_Ref2_LengthOfTimeKnown() != null && !fxapplication.getHouseLoc_Ref2_LengthOfTimeKnown().equalsIgnoreCase("null")) ? (fxapplication.getHouseLoc_Ref2_LengthOfTimeKnown()) : (" "), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            PdfPCell cellv24 = new PdfPCell(new Phrase("Feedback about the client (Enquire about previous credit history, occupation, reputation, social relationships etc.)" + "\n\n " + (fxapplication.getHouseLoc_Ref2_Feedback() != null && !fxapplication.getHouseLoc_Ref2_Feedback().equalsIgnoreCase("null") ? (fxapplication.getHouseLoc_Ref2_Feedback()) : (" ")), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cellv24.setColspan(4);
            tablev5.addCell(cellv24);

            document.add(tablev5);

            Paragraph v5 = new Paragraph("3.REFERENCE CHECK AT BUSINESS LOCATION\n\n", canFont);
            v5.setAlignment(Element.ALIGN_LEFT);
            document.add(v5);
            document.add(v4);

            PdfPTable tablev6 = new PdfPTable(4);
            tablev6.setWidthPercentage(100f);

            tablev6.setWidths(new float[]{5, 4, 5, 4});
            tablev6.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev6.addCell(new Phrase("Name of the reference3", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev6.addCell(new Phrase((fxapplication.getBusinessLoc_Ref1_Name() != null && !fxapplication.getBusinessLoc_Ref1_Name().equalsIgnoreCase("null")) ? (fxapplication.getBusinessLoc_Ref1_Name()) : (" "), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev6.addCell(new Phrase("Occupation", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev6.addCell(new Phrase((fxapplication.getBusinessLoc_Ref1_Occupation() != null && !fxapplication.getBusinessLoc_Ref1_Occupation().equalsIgnoreCase("null")) ? (fxapplication.getBusinessLoc_Ref1_Occupation()) : (" "), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev6.addCell(new Phrase("Relation to the ( Applicant Ensure that (the client is not a (relative)))", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev6.addCell(new Phrase((fxapplication.getBusinessLoc_Ref1_Relation() != null && !fxapplication.getBusinessLoc_Ref1_Relation().equalsIgnoreCase("null")) ? relation.get((fxapplication.getBusinessLoc_Ref1_Relation())) : (" "), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev6.addCell(new Phrase("Length of time known", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev6.addCell(new Phrase((fxapplication.getBusinessLoc_Ref1_LengthOfTimeKnown() != null && !fxapplication.getBusinessLoc_Ref1_LengthOfTimeKnown().equalsIgnoreCase("null")) ? (fxapplication.getBusinessLoc_Ref1_LengthOfTimeKnown()) : (" "), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            PdfPCell cellv110 = new PdfPCell(new Phrase("Feedback about the client (Enquire about previous credit history, occupation, reputation, social relationships etc.)" + "\n\n " + (fxapplication.getBusinessLoc_Ref1_Feedback() != null && !fxapplication.getBusinessLoc_Ref1_Feedback().equalsIgnoreCase("null") ? fxapplication.getBusinessLoc_Ref1_Feedback() : " "), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cellv110.setColspan(4);
            tablev6.addCell(cellv110);

            document.add(tablev6);

            document.add(new Paragraph(""));
            tablev6.setSpacingAfter(5f);

            PdfPTable tablev7 = new PdfPTable(4);
            tablev7.setWidthPercentage(100f);

            tablev7.setWidths(new float[]{5, 4, 5, 4});
            tablev7.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev7.addCell(new Phrase("Name of the reference4", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev7.addCell(new Phrase((fxapplication.getBusinessLoc_Ref2_Name() != null && !fxapplication.getBusinessLoc_Ref2_Name().equalsIgnoreCase("null")) ? (fxapplication.getBusinessLoc_Ref2_Name()) : (" "), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev7.addCell(new Phrase("Occupation", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev7.addCell(new Phrase((fxapplication.getBusinessLoc_Ref2_Occupation() != null && !fxapplication.getBusinessLoc_Ref2_Occupation().equalsIgnoreCase("null")) ? (fxapplication.getBusinessLoc_Ref2_Occupation()) : (" "), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev7.addCell(new Phrase("Relation to the ( Applicant Ensure that (the client is not a (relative)))", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev7.addCell(new Phrase((fxapplication.getBusinessLoc_Ref2_Relation() != null && !fxapplication.getBusinessLoc_Ref2_Relation().equalsIgnoreCase("null")) ? relation.get((fxapplication.getBusinessLoc_Ref2_Relation())) : (" "), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev7.addCell(new Phrase("Length of time known", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev7.addCell(new Phrase((fxapplication.getBusinessLoc_Ref2_LengthOfTimeKnown() != null && !fxapplication.getBusinessLoc_Ref2_LengthOfTimeKnown().equalsIgnoreCase("null")) ? (fxapplication.getBusinessLoc_Ref2_LengthOfTimeKnown()) : (" "), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            PdfPCell cellv12 = new PdfPCell(new Phrase("Feedback about the client (Enquire about previous credit history, occupation, reputation, social relationships etc.)" + "\n\n " + (fxapplication.getBusinessLoc_Ref2_Feedback() != null && !fxapplication.getBusinessLoc_Ref2_Feedback().equalsIgnoreCase("null") ? fxapplication.getBusinessLoc_Ref2_Feedback() : " "), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cellv12.setColspan(4);
            tablev7.addCell(cellv12);

            document.add(tablev7);
//              document.add(new Paragraph(" "));
//           tablev7.setSpacingAfter(5f);

            document.newPage();
            Paragraph v6 = new Paragraph("4.REFERENCE CHECK WITH SUPPLIERS\n", canFont);
            v6.setAlignment(Element.ALIGN_LEFT);
            document.add(v6);
            document.add(new Paragraph("(Collect supplier name and mobile number only ? Supplier feedback would be taken on phone after FX returns to office)\n", canFont));
            document.add(v4);

            PdfPTable tablev8 = new PdfPTable(6);
            tablev8.setWidthPercentage(100f);

            tablev8.setWidths(new float[]{4, 4, 4, 2, 3, 4});
            tablev8.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev8.addCell(new Phrase("Name of the supplier", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            PdfPCell cellv13 = new PdfPCell(new Phrase(fxapplication.getSupplier1_Name() != null && !fxapplication.getSupplier1_Name().equalsIgnoreCase("null") ? (fxapplication.getSupplier1_Name()) : (" "), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cellv13.setColspan(3);
            tablev8.addCell(cellv13);
            tablev8.addCell(new Phrase("Mobile Number", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev8.addCell(new Phrase(fxapplication.getSupplier1_MobileNo() != null && !fxapplication.getSupplier1_MobileNo().equalsIgnoreCase("null") ? (fxapplication.getSupplier1_MobileNo()) : (" "), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev8.addCell(new Phrase("Frequency of Purchases", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev8.addCell(new Phrase(fxapplication.getSupplier1_FrequencyOfPurchasesPerYr() != null && !fxapplication.getSupplier1_FrequencyOfPurchasesPerYr().equalsIgnoreCase("null") ? (fxapplication.getSupplier1_FrequencyOfPurchasesPerYr()) : (" "), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev8.addCell(new Phrase("Known the client Since", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev8.addCell(new Phrase(fxapplication.getSupplier1_ClientSinceKnow() != null && !fxapplication.getSupplier1_ClientSinceKnow().equalsIgnoreCase("null") ? (fxapplication.getSupplier1_ClientSinceKnow()) : (" "), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev8.addCell(new Phrase("Average Purchase Time", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev8.addCell(new Phrase(fxapplication.getSupplier1_AvgPurchase_EachTime() != null && !fxapplication.getSupplier1_AvgPurchase_EachTime().equalsIgnoreCase("null") ? (fxapplication.getSupplier1_AvgPurchase_EachTime()) : (" "), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            PdfPCell cellv14 = new PdfPCell(new Phrase("Feedback about the client\n" + "\n " + (fxapplication.getSupplier1_Feedback() != null && !fxapplication.getSupplier1_Feedback().equalsIgnoreCase("null") ? fxapplication.getSupplier1_Feedback() : " "), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cellv14.setColspan(6);
            tablev8.addCell(cellv14);
            document.add(tablev8);
            document.add(new Paragraph(" "));
            tablev8.setSpacingAfter(5f);

            PdfPTable tablev9 = new PdfPTable(6);
            tablev9.setWidthPercentage(100f);

            tablev9.setWidths(new float[]{4, 4, 4, 2, 3, 4});
            tablev9.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev9.addCell(new Phrase("Name of the supplier", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            PdfPCell cellv15 = new PdfPCell(new Phrase(fxapplication.getSupplier2_Name() != null && !fxapplication.getSupplier2_Name().equalsIgnoreCase("null") ? (fxapplication.getSupplier2_Name()) : (" "), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cellv15.setColspan(3);
            tablev9.addCell(cellv15);
            tablev9.addCell(new Phrase("Mobile Number", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev9.addCell(new Phrase(fxapplication.getSupplier2_MobileNo() != null && !fxapplication.getSupplier2_MobileNo().equalsIgnoreCase("null") ? (fxapplication.getSupplier2_MobileNo()) : (" "), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev9.addCell(new Phrase("Frequency of Purchases", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev9.addCell(new Phrase(fxapplication.getSupplier2_FrequencyOfPurchasesPerYr() != null && !fxapplication.getSupplier2_FrequencyOfPurchasesPerYr().equalsIgnoreCase("null") ? (fxapplication.getSupplier2_FrequencyOfPurchasesPerYr()) : (" "), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev9.addCell(new Phrase("Known the client Since", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev9.addCell(new Phrase(fxapplication.getSupplier2_ClientSinceKnow() != null && !fxapplication.getSupplier2_ClientSinceKnow().equalsIgnoreCase("null") ? (fxapplication.getSupplier2_ClientSinceKnow()) : (" "), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev9.addCell(new Phrase("Average Purchase Time", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev9.addCell(new Phrase(fxapplication.getSupplier2_AvgPurchase_EachTime() != null && !fxapplication.getSupplier2_AvgPurchase_EachTime().equalsIgnoreCase("null") ? (fxapplication.getSupplier2_AvgPurchase_EachTime()) : (" "), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            PdfPCell cellv25 = new PdfPCell(new Phrase("Feedback about the client\n" + "\n " + (fxapplication.getSupplier2_Feedback() != null && !fxapplication.getSupplier2_Feedback().equalsIgnoreCase("null") ? fxapplication.getSupplier2_Feedback() : " "), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cellv25.setColspan(6);
            tablev9.addCell(cellv25);
            document.add(tablev9);

            // document.newPage();
            Paragraph v7 = new Paragraph("5.EMPLOYEE/ WORKER DETAILS\n\n", canFont);
            v7.setAlignment(Element.ALIGN_LEFT);
            document.add(v7);

            PdfPTable tablev10 = new PdfPTable(4);
            tablev10.setWidthPercentage(100f);

            tablev10.setWidths(new float[]{4, 4, 4, 4});
            tablev10.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev10.addCell(new Phrase("Full Time", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev10.addCell(new Phrase("Number", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev10.addCell(new Phrase("Part Time", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev10.addCell(new Phrase("Number", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            String noofFamilymenbs = ((fxapplication.getNo_Of_FullTime_FamilyMembers_AsEmp() != null) && !(fxapplication.getNo_Of_FullTime_FamilyMembers_AsEmp().equalsIgnoreCase(""))) ? fxapplication.getNo_Of_FullTime_FamilyMembers_AsEmp() : "0";
            String noofpartimefamilymembs = ((fxapplication.getNo_Of_PartTime_FamilyMembers_AsEmp() != null) && !(fxapplication.getNo_Of_PartTime_FamilyMembers_AsEmp().equalsIgnoreCase(""))) ? fxapplication.getNo_Of_PartTime_FamilyMembers_AsEmp() : "0";
            String nooffulltimeemplys = ((fxapplication.getNo_Of_FullTime_EmpOrWorkers() != null) && !(fxapplication.getNo_Of_FullTime_EmpOrWorkers().equalsIgnoreCase(""))) ? fxapplication.getNo_Of_FullTime_EmpOrWorkers() : "0";
            String noofparttimeemplys = ((fxapplication.getNo_Of_PartTime_EmpOrWorkers() != null) && !(fxapplication.getNo_Of_PartTime_EmpOrWorkers().equalsIgnoreCase(""))) ? fxapplication.getNo_Of_PartTime_EmpOrWorkers() : "0";
            String totalfultimeemplys = String.valueOf(Integer.parseInt(noofFamilymenbs) + Integer.parseInt(nooffulltimeemplys));
            String totalparttimeemplys = String.valueOf(Integer.parseInt(noofpartimefamilymembs) + Integer.parseInt(noofparttimeemplys));

            tablev10.addCell(new Phrase("No. of family members", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev10.addCell(new Phrase(noofFamilymenbs, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev10.addCell(new Phrase("No. of family members	", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev10.addCell(new Phrase(noofpartimefamilymembs, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev10.addCell(new Phrase("No. of employees/ workers", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev10.addCell(new Phrase(nooffulltimeemplys, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev10.addCell(new Phrase("No. of employees/ workers", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev10.addCell(new Phrase(noofparttimeemplys, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev10.addCell(new Phrase("Total full time employees/ workers	", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev10.addCell(new Phrase(totalfultimeemplys, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev10.addCell(new Phrase("Total part time employees/ workers	", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev10.addCell(new Phrase(totalparttimeemplys, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            document.add(tablev10);

            Paragraph v8 = new Paragraph("6.NON FINANCIAL INFORMATION OF BUSINESS\n\n", canFont);
            v8.setAlignment(Element.ALIGN_LEFT);
            document.add(v8);

            PdfPTable tablev11 = new PdfPTable(3);
            tablev11.setWidthPercentage(100f);

            tablev11.setWidths(new float[]{5, 5, 5});
            tablev11.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev11.addCell(new Phrase("Business relocation risk", canFont11));
            tablev11.addCell(new Phrase(fxapplication.getBusiness_Relocation_Risk() != null && !fxapplication.getBusiness_Relocation_Risk().equalsIgnoreCase("null") ? fxapplication.getBusiness_Relocation_Risk() : " ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev11.addCell(new Phrase("(If Medium to High Risk ? do not recommend the loan)", canFont11));

            tablev11.addCell(new Phrase("Who manages the business?", canFont11));
            tablev11.addCell(new Phrase(fxapplication.getBusiness_ManagedBy() != null && !fxapplication.getBusiness_ManagedBy().equalsIgnoreCase("null") ? fxapplication.getBusiness_ManagedBy() : " ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev11.addCell(new Phrase("(Tick  all that are applicable)", canFont11));

            tablev11.addCell(new Phrase("Whether the borrower is having valid documents to conduct business? (Shop & Est. License)", canFont11));
            tablev11.addCell(new Phrase(fxapplication.getIsBorrower_having_valid_BusinessDocuments() != null && !fxapplication.getIsBorrower_having_valid_BusinessDocuments().equalsIgnoreCase("null") ? fxapplication.getIsBorrower_having_valid_BusinessDocuments() : " ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev11.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev11.addCell(new Phrase("Market reputation of the borrower", canFont11));
            tablev11.addCell(new Phrase(fxapplication.getMarket_Reputation() != null && !fxapplication.getMarket_Reputation().equalsIgnoreCase("null") ? fxapplication.getMarket_Reputation() : " ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev11.addCell(new Phrase("(If poor, do not recommend)", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev11.addCell(new Phrase("Social reputation of the borrower", canFont11));
            tablev11.addCell(new Phrase(fxapplication.getSocial_Reputation() != null && !fxapplication.getSocial_Reputation().equalsIgnoreCase("null") ? fxapplication.getSocial_Reputation() : " ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev11.addCell(new Phrase("(If poor, do not recommend)", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev11.addCell(new Phrase("Latest business electricity bill paid on time", canFont11));
            tablev11.addCell(new Phrase(fxapplication.getLatest_Shop_Electricity_Payment() != null && !fxapplication.getLatest_Shop_Electricity_Payment().equalsIgnoreCase("null") ? fxapplication.getLatest_Shop_Electricity_Payment() : " ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev11.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev11.addCell(new Phrase("Housekeeping of Business Premises", canFont11));
            tablev11.addCell(new Phrase(fxapplication.getHousekeeping_Of_BusinessPremises() != null && !fxapplication.getHousekeeping_Of_BusinessPremises().equalsIgnoreCase("null") ? fxapplication.getHousekeeping_Of_BusinessPremises() : " ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev11.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            // tablev11.addCell(new Phrase("Business Records/ book keeping (Purchase Record)", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            PdfPCell cellv140 = new PdfPCell(new Phrase("Business Records/ book keeping (Purchase Record) ", canFont11));
//            cellv140.setRowspan(3);
            tablev11.addCell(cellv140);

            tablev11.addCell(new Phrase(fxapplication.getBusiness_PurchaseRecords() != null && !fxapplication.getBusiness_PurchaseRecords().equals("null") ? fxapplication.getBusiness_PurchaseRecords() : " ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev11.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

//            tablev11.addCell(new Phrase("Few transactions are Recorded", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
//            tablev11.addCell(new Phrase(fxapplication.getBusiness_()!=null && !fxapplication.getBusiness_PurchaseRecords().equals("null")?fxapplication.getBusiness_PurchaseRecords():" ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
//
//            tablev11.addCell(new Phrase("Transactions are not recorded at all", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
//            tablev11.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            PdfPCell cellv141 = new PdfPCell(new Phrase("Business Records/ book keeping (Sales Record) ", canFont11));
//            cellv141.setRowspan(3);
            tablev11.addCell(cellv141);

            tablev11.addCell(new Phrase(fxapplication.getBusiness_PurchaseRecords() != null && !fxapplication.getBusiness_PurchaseRecords().equals("null") ? fxapplication.getBusiness_PurchaseRecords() : " ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev11.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

//            tablev11.addCell(new Phrase("Few transactions are Recorded", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
//            tablev11.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
//
//            tablev11.addCell(new Phrase("Transactions are not recorded at all", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
//            tablev11.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev11.addCell(new Phrase("Preferred repayment mode Note: Inform the applicant about the different repayment modes, and ask for their preference", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev11.addCell(new Phrase(fxapplication.getPreferred_RepaymentMode() != null && !fxapplication.getPreferred_RepaymentMode().equalsIgnoreCase("null") ? fxapplication.getPreferred_RepaymentMode() : " ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev11.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            document.add(tablev11);

            document.newPage();
            Paragraph v9 = new Paragraph("", canFont);
            v9.add(underLine("CASH-FLOWS\n\n"));
            v9.setAlignment(Element.ALIGN_CENTER);
            document.add(v9);

            Paragraph v10 = new Paragraph("7.MONTHLY BUSINESS SALES (A)\n\n", canFont);
            v10.setAlignment(Element.ALIGN_LEFT);
            document.add(v10);

            PdfPTable tablev12 = new PdfPTable(2);
            tablev12.setWidthPercentage(100f);

            tablev12.setWidths(new float[]{5, 5});
            tablev12.setHorizontalAlignment(Element.ALIGN_CENTER);

            String mainbuss = ((fxapplication.getMonthly_Main_BusinessSales() != null) && !(fxapplication.getMonthly_Main_BusinessSales().equalsIgnoreCase(""))) ? fxapplication.getMonthly_Main_BusinessSales() : "0";
            String otherbussiness1 = ((fxapplication.getMonthly_Other_BusinessSales1() != null) && !(fxapplication.getMonthly_Other_BusinessSales1().equalsIgnoreCase(""))) ? fxapplication.getMonthly_Other_BusinessSales1() : "0";
            String otherbussiness2 = ((fxapplication.getMonthly_Other_BusinessSales2() != null) && !(fxapplication.getMonthly_Other_BusinessSales2().equalsIgnoreCase(""))) ? fxapplication.getMonthly_Other_BusinessSales2() : "0";
            String totalmonthlybussinessSale = String.valueOf(Integer.parseInt(mainbuss) + Integer.parseInt(otherbussiness1) + Integer.parseInt(otherbussiness2));

            tablev12.addCell(new Phrase("Particulars", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev12.addCell(new Phrase("Monthly Sales (INR)", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev12.addCell(new Phrase("Main Business", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev12.addCell(new Phrase(mainbuss, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev12.addCell(new Phrase("Other Business 1", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev12.addCell(new Phrase(otherbussiness1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev12.addCell(new Phrase("Other Business 2", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev12.addCell(new Phrase(otherbussiness2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev12.addCell(new Phrase("Total Monthly Business Sales (A)", canFont));
            tablev12.addCell(new Phrase(totalmonthlybussinessSale, canFont));

            document.add(tablev12);
            Paragraph v11 = new Paragraph("(Note: Monthly Sales information should be verified with purchase/ sales records, stock register and through observation of stocks ? refer to Cash-flow Addendum to record details)\n\n", canFont);
            v11.setAlignment(Element.ALIGN_LEFT);
            document.add(v11);

            Paragraph v12 = new Paragraph("8.	MONTHLY BUSINESS EXPENDITURE (B)\n\n", canFont);
            v12.setAlignment(Element.ALIGN_LEFT);
            document.add(v12);

            PdfPTable tablev13 = new PdfPTable(3);
            tablev13.setWidthPercentage(100f);

            tablev13.setWidths(new float[]{1, 5, 5});
            tablev13.setHorizontalAlignment(Element.ALIGN_CENTER);

            String goodsPurPriceMain = ((fxapplication.getMonthly_InputCost_For_MainBusinessExpenditure() != null) && !(fxapplication.getMonthly_InputCost_For_MainBusinessExpenditure().equalsIgnoreCase(""))) ? fxapplication.getMonthly_InputCost_For_MainBusinessExpenditure() : "0";
            String goodsPurPriceOther = ((fxapplication.getMonthly_InputCost_For_OtherBusinessExpenditure() != null) && !(fxapplication.getMonthly_InputCost_For_OtherBusinessExpenditure().equalsIgnoreCase(""))) ? fxapplication.getMonthly_InputCost_For_OtherBusinessExpenditure() : "0";
            String salaries = ((fxapplication.getMonthly_BusinessExpenditure_Salaries() != null) && !(fxapplication.getMonthly_BusinessExpenditure_Salaries().equalsIgnoreCase(""))) ? fxapplication.getMonthly_BusinessExpenditure_Salaries() : "0";
            String rent = ((fxapplication.getMonthly_BusinessExpenditure_Rent() != null) && !(fxapplication.getMonthly_BusinessExpenditure_Rent().equalsIgnoreCase(""))) ? fxapplication.getMonthly_BusinessExpenditure_Rent() : "0";
            String utilities = ((fxapplication.getMonthly_BusinessExpenditure_Utilities() != null) && !(fxapplication.getMonthly_BusinessExpenditure_Utilities().equalsIgnoreCase(""))) ? fxapplication.getMonthly_BusinessExpenditure_Utilities() : "0";
            String electricity = ((fxapplication.getMonthly_BusinessExpenditure_Electricity() != null) && !(fxapplication.getMonthly_BusinessExpenditure_Electricity().equalsIgnoreCase(""))) ? fxapplication.getMonthly_BusinessExpenditure_Electricity() : "0";
            String water = ((fxapplication.getMonthly_BusinessExpenditure_Water() != null) && !(fxapplication.getMonthly_BusinessExpenditure_Water().equalsIgnoreCase(""))) ? fxapplication.getMonthly_BusinessExpenditure_Water() : "0";
            String communication = ((fxapplication.getMonthly_BusinessExpenditure_Telephone() != null) && !(fxapplication.getMonthly_BusinessExpenditure_Telephone().equalsIgnoreCase(""))) ? fxapplication.getMonthly_BusinessExpenditure_Telephone() : "0";
            String internet = ((fxapplication.getMonthly_BusinessExpenditure_Internet() != null) && !(fxapplication.getMonthly_BusinessExpenditure_Internet().equalsIgnoreCase(""))) ? fxapplication.getMonthly_BusinessExpenditure_Internet() : "0";
            String cable = ((fxapplication.getMonthly_BusinessExpenditure_Cable() != null) && !(fxapplication.getMonthly_BusinessExpenditure_Cable().equalsIgnoreCase(""))) ? fxapplication.getMonthly_BusinessExpenditure_Cable() : "0";
            String transportation = ((fxapplication.getMonthly_BusinessExpenditure_Transportation() != null) && !(fxapplication.getMonthly_BusinessExpenditure_Transportation().equalsIgnoreCase(""))) ? fxapplication.getMonthly_BusinessExpenditure_Transportation() : "0";
            String shopInsuPrem = ((fxapplication.getMonthly_BusinessExpenditure_ShopInsurance() != null) && !(fxapplication.getMonthly_BusinessExpenditure_ShopInsurance().equalsIgnoreCase(""))) ? fxapplication.getMonthly_BusinessExpenditure_ShopInsurance() : "0";
            String tax = ((fxapplication.getMonthly_BusinessExpenditure_Tax() != null) && !(fxapplication.getMonthly_BusinessExpenditure_Tax().equalsIgnoreCase(""))) ? fxapplication.getMonthly_BusinessExpenditure_Tax() : "0";
            String maintenance = ((fxapplication.getMonthly_BusinessExpenditure_Maintenance() != null) && !(fxapplication.getMonthly_BusinessExpenditure_Maintenance().equalsIgnoreCase(""))) ? fxapplication.getMonthly_BusinessExpenditure_Maintenance() : "0";
            String loanRepayment = ((fxapplication.getMonthly_BusinessExpenditure_LoanRepayments() != null) && !(fxapplication.getMonthly_BusinessExpenditure_LoanRepayments().equalsIgnoreCase(""))) ? fxapplication.getMonthly_BusinessExpenditure_LoanRepayments() : "0";
            String otherExp = ((fxapplication.getMonthly_BusinessExpenditure_OtherExpenses() != null) && !(fxapplication.getMonthly_BusinessExpenditure_OtherExpenses().equalsIgnoreCase(""))) ? fxapplication.getMonthly_BusinessExpenditure_OtherExpenses() : "0";
            String sumofbusinessutilitys = String.valueOf(Integer.parseInt(utilities) + Integer.parseInt(electricity) + Integer.parseInt(water) + Integer.parseInt(communication) + Integer.parseInt(internet) + Integer.parseInt(cable));
            String TotalMonthlybussinessExp = String.valueOf(Integer.parseInt(goodsPurPriceMain) + Integer.parseInt(goodsPurPriceOther) + Integer.parseInt(salaries) + Integer.parseInt(rent) + Integer.parseInt(sumofbusinessutilitys) + Integer.parseInt(transportation) + Integer.parseInt(shopInsuPrem) + Integer.parseInt(tax) + Integer.parseInt(maintenance) + Integer.parseInt(loanRepayment) + Integer.parseInt(otherExp));
//            + Integer.parseInt(electricity) + Integer.parseInt(water) + Integer.parseInt(communication) + Integer.parseInt(internet) + Integer.parseInt(cable)
            tablev13.addCell(new Phrase("Sl.No.", canFont11));
            tablev13.addCell(new Phrase("Particulars", canFont11));
            tablev13.addCell(new Phrase("Monthly Bussiness Expenses (INR)", canFont11));

            tablev13.addCell(new Phrase("1", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev13.addCell(new Phrase("Purchase price of Goods Sold / Input Cost for main Business", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev13.addCell(new Phrase(goodsPurPriceMain, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev13.addCell(new Phrase("2", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev13.addCell(new Phrase("Purchase price of Goods Sold / Input Cost for Other Business", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev13.addCell(new Phrase(goodsPurPriceOther, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev13.addCell(new Phrase("3", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev13.addCell(new Phrase("Salaries/Wages", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev13.addCell(new Phrase(salaries, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev13.addCell(new Phrase("4", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev13.addCell(new Phrase("Rent", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev13.addCell(new Phrase(rent, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev13.addCell(new Phrase("5", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev13.addCell(new Phrase("Utilities", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev13.addCell(new Phrase(sumofbusinessutilitys, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev13.addCell(new Phrase("6", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev13.addCell(new Phrase("Transportation for business related travel", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev13.addCell(new Phrase(transportation, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev13.addCell(new Phrase("7", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev13.addCell(new Phrase("Shop insurance premium", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev13.addCell(new Phrase(shopInsuPrem, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev13.addCell(new Phrase("8", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev13.addCell(new Phrase("Permits/License/Tax", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev13.addCell(new Phrase(tax, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev13.addCell(new Phrase("9", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev13.addCell(new Phrase("Maintenance/Replacement (Please specify expense head below)", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev13.addCell(new Phrase(maintenance, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev13.addCell(new Phrase("10", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev13.addCell(new Phrase("Loan Repayments", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev13.addCell(new Phrase(loanRepayment, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev13.addCell(new Phrase("11", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev13.addCell(new Phrase("Any other expenses, specify", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev13.addCell(new Phrase(otherExp, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev13.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev13.addCell(new Phrase("Total Monthly Business Expenses (B)", canFont));
            tablev13.addCell(new Phrase(TotalMonthlybussinessExp));

            document.add(tablev13);

            Paragraph v15 = new Paragraph("9.	MONTHLY HOUSEHOLD EXPENSES (D)\n\n", canFont);
            v15.setAlignment(Element.ALIGN_LEFT);
            document.add(v15);
            PdfPTable tablev15 = new PdfPTable(3);
            tablev15.setWidthPercentage(100f);

            tablev15.setWidths(new float[]{1, 5, 5});
            tablev15.setHorizontalAlignment(Element.ALIGN_CENTER);

            String houseHoldGoods = ((fxapplication.getMonthly_HouseholdExpenses_Goods() != null) && !(fxapplication.getMonthly_HouseholdExpenses_Goods().equalsIgnoreCase(""))) ? fxapplication.getMonthly_HouseholdExpenses_Goods() : "0";
            String houseRent = ((fxapplication.getMonthly_HouseholdExpenses_Rent() != null) && !(fxapplication.getMonthly_HouseholdExpenses_Rent().equalsIgnoreCase(""))) ? fxapplication.getMonthly_HouseholdExpenses_Rent() : "0";
            String avgMedicine = ((fxapplication.getMonthly_HouseholdExpenses_AvgMedicine() != null) && !(fxapplication.getMonthly_HouseholdExpenses_AvgMedicine().equalsIgnoreCase(""))) ? fxapplication.getMonthly_HouseholdExpenses_AvgMedicine() : "0";
            String education = ((fxapplication.getMonthly_HouseholdExpenses_Education() != null) && !(fxapplication.getMonthly_HouseholdExpenses_Education().equalsIgnoreCase(""))) ? fxapplication.getMonthly_HouseholdExpenses_Education() : "0";
//            String houseUtilities = ((fxapplication.getMonthlyhouseholdexpensesUtilities() != null) && !(appraisal.getMonthlyhouseholdexpensesUtilities().equalsIgnoreCase(""))) ? appraisal.getMonthlyhouseholdexpensesUtilities() : "0";

            String houseElectricity = ((fxapplication.getMonthly_HouseholdExpenses_Electricity() != null) && !(fxapplication.getMonthly_HouseholdExpenses_Electricity().equalsIgnoreCase(""))) ? fxapplication.getMonthly_HouseholdExpenses_Electricity() : "0";
            String houseWater = ((fxapplication.getMonthly_HouseholdExpenses_Water() != null) && !(fxapplication.getMonthly_HouseholdExpenses_Water().equalsIgnoreCase(""))) ? fxapplication.getMonthly_HouseholdExpenses_Water() : "0";
            String houseCommunication = ((fxapplication.getMonthly_HouseholdExpenses_Communication() != null) && !(fxapplication.getMonthly_HouseholdExpenses_Communication().equalsIgnoreCase(""))) ? fxapplication.getMonthly_HouseholdExpenses_Communication() : "0";
            String houseCable = ((fxapplication.getMonthly_HouseholdExpenses_Cable() != null) && !(fxapplication.getMonthly_HouseholdExpenses_Cable().equalsIgnoreCase(""))) ? fxapplication.getMonthly_HouseholdExpenses_Cable() : "0";
            String houseUtilities = String.valueOf((Integer.parseInt(houseElectricity) + Integer.parseInt(houseWater) + Integer.parseInt(houseCommunication) + Integer.parseInt(houseCable)));
            String housetTansportation = ((fxapplication.getMonthly_HouseholdExpenses_Transportation() != null) && !(fxapplication.getMonthly_HouseholdExpenses_Transportation().equalsIgnoreCase(""))) ? fxapplication.getMonthly_HouseholdExpenses_Transportation() : "0";
            String healthInsurance = ((fxapplication.getMonthly_HouseholdExpenses_HealthInsurance() != null) && !(fxapplication.getMonthly_HouseholdExpenses_HealthInsurance().equalsIgnoreCase(""))) ? fxapplication.getMonthly_HouseholdExpenses_HealthInsurance() : "0";
            String lifeInsurance = ((fxapplication.getMonthly_HouseholdExpenses_LifeInsurance() != null) && !(fxapplication.getMonthly_HouseholdExpenses_LifeInsurance().equalsIgnoreCase(""))) ? fxapplication.getMonthly_HouseholdExpenses_LifeInsurance() : "0";
            String accidentalInsurance = ((fxapplication.getMonthly_HouseholdExpenses_AccidentInsurance() != null) && !(fxapplication.getMonthly_HouseholdExpenses_AccidentInsurance().equalsIgnoreCase(""))) ? fxapplication.getMonthly_HouseholdExpenses_AccidentInsurance() : "0";
            String sumofinsurence = String.valueOf(Integer.parseInt(healthInsurance) + Integer.parseInt(lifeInsurance) + Integer.parseInt(accidentalInsurance));
            String compulsorySaving = ((fxapplication.getMonthly_HouseholdExpenses_Savings() != null) && !(fxapplication.getMonthly_HouseholdExpenses_Savings().equalsIgnoreCase(""))) ? fxapplication.getMonthly_HouseholdExpenses_Savings() : "0";
            String supportToRelatives = ((fxapplication.getMonthly_HouseholdExpenses_FinanSupportToRelatives() != null) && !(fxapplication.getMonthly_HouseholdExpenses_FinanSupportToRelatives().equalsIgnoreCase(""))) ? fxapplication.getMonthly_HouseholdExpenses_FinanSupportToRelatives() : "0";
            String houseLoanRepayment = ((fxapplication.getMonthly_HouseholdExpenses_LoanRepayments() != null) && !(fxapplication.getMonthly_HouseholdExpenses_LoanRepayments().equalsIgnoreCase(""))) ? fxapplication.getMonthly_HouseholdExpenses_LoanRepayments() : "0";
            String houseOtherExp = ((fxapplication.getMonthly_HouseholdExpenses_Other() != null) && !(fxapplication.getMonthly_HouseholdExpenses_Other().equalsIgnoreCase(""))) ? fxapplication.getMonthly_HouseholdExpenses_Other() : "0";
            String totalmonthlyhouseholdexp = String.valueOf(Integer.parseInt(houseHoldGoods) + Integer.parseInt(houseRent) + Integer.parseInt(avgMedicine) + Integer.parseInt(education) + Integer.parseInt(houseUtilities) + Integer.parseInt(housetTansportation) + Integer.parseInt(sumofinsurence) + Integer.parseInt(compulsorySaving) + Integer.parseInt(supportToRelatives) + Integer.parseInt(houseLoanRepayment) + Integer.parseInt(houseOtherExp));

            tablev15.addCell(new Phrase("Sl. No.", canFont11));
            tablev15.addCell(new Phrase("Particulars", canFont11));
            tablev15.addCell(new Phrase("Monthly Household Expenses (INR)", canFont11));

            tablev15.addCell(new Phrase("1", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev15.addCell(new Phrase("Food and household goods", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev15.addCell(new Phrase(houseHoldGoods, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev15.addCell(new Phrase("2", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev15.addCell(new Phrase("Rent", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev15.addCell(new Phrase(houseRent, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev15.addCell(new Phrase("3", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev15.addCell(new Phrase("Average Hospital/medicine", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev15.addCell(new Phrase(avgMedicine, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev15.addCell(new Phrase("4", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev15.addCell(new Phrase("Education", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev15.addCell(new Phrase(education, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev15.addCell(new Phrase("5", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev15.addCell(new Phrase("Utilities", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev15.addCell(new Phrase(houseUtilities, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev15.addCell(new Phrase("6", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev15.addCell(new Phrase("Transportation for household travel", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev15.addCell(new Phrase(housetTansportation, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev15.addCell(new Phrase("7", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev15.addCell(new Phrase("Insurance(health+life)", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev15.addCell(new Phrase(sumofinsurence, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev15.addCell(new Phrase("8", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev15.addCell(new Phrase("Compulsory Savings", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev15.addCell(new Phrase(compulsorySaving, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev15.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev15.addCell(new Phrase("(SHG/ RD/ Beesi, chit funds etc.)", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev15.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev15.addCell(new Phrase("9", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev15.addCell(new Phrase("Financial support to relatives/ friends", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev15.addCell(new Phrase(supportToRelatives, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev15.addCell(new Phrase("10", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev15.addCell(new Phrase("Loan repayments", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev15.addCell(new Phrase(houseLoanRepayment, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev15.addCell(new Phrase("11", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev15.addCell(new Phrase("Any other expenses. Please specify.", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev15.addCell(new Phrase(houseOtherExp, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev15.addCell(new Phrase(""));
            tablev15.addCell(new Phrase("Monthly Household Expenses (D)", canFont));
            tablev15.addCell(new Phrase(totalmonthlyhouseholdexp));

            document.add(tablev15);

            document.newPage();
            Paragraph v16 = new Paragraph("10.SUMMARY OF CASHFLOWS (All values are in INR)\n\n", canFont);
            v16.setAlignment(Element.ALIGN_LEFT);
            document.add(v16);

            PdfPTable tablev16 = new PdfPTable(6);
            tablev16.setWidthPercentage(100f);

            tablev16.setWidths(new float[]{2, 4, 2, 4, 2, 4});
            tablev16.setHorizontalAlignment(Element.ALIGN_CENTER);

            String monthlyhouseholdincome = ((fxapplication.getMonthly_Household_Income() != null) && !(fxapplication.getMonthly_Household_Income().equalsIgnoreCase(""))) ? fxapplication.getMonthly_Household_Income() : "0";
            String totalmonthlyIncome = String.valueOf(Integer.parseInt(totalmonthlybussinessSale) + Integer.parseInt(monthlyhouseholdincome));
            String totalmonthlyexpenses = String.valueOf(Integer.parseInt(TotalMonthlybussinessExp) + Integer.parseInt(totalmonthlyhouseholdexp));

            tablev16.addCell(new Phrase("Total Monthly Business Sales (A)	", canFont11));
            tablev16.addCell(new Phrase(totalmonthlybussinessSale, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev16.addCell(new Phrase("Other Income Source/Month(C)", canFont11));
            tablev16.addCell(new Phrase(monthlyhouseholdincome, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev16.addCell(new Phrase("Total Monthly Income  X= A+C", canFont11));
            tablev16.addCell(new Phrase(totalmonthlyIncome, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev16.addCell(new Phrase("Total Monthly Business Expenses (B)	", canFont11));
            tablev16.addCell(new Phrase(TotalMonthlybussinessExp, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev16.addCell(new Phrase("Total Monthly Household Expenses (D)", canFont11));
            tablev16.addCell(new Phrase(totalmonthlyhouseholdexp, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev16.addCell(new Phrase("Total Monthly Expenses  Y= B+D", canFont11));
            tablev16.addCell(new Phrase(totalmonthlyexpenses, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            String netmonthlySurplus = String.valueOf(Integer.parseInt(totalmonthlyIncome) - Integer.parseInt(totalmonthlyexpenses));
            PdfPCell cellv30 = new PdfPCell(new Phrase("                             Net Monthly Surplus (S = X-Y)\n" + " ", canFont11));
            cellv30.setColspan(4);
            tablev16.addCell(cellv30);
            PdfPCell cellv17a = new PdfPCell(new Phrase(netmonthlySurplus, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cellv17a.setColspan(2);
            tablev16.addCell(cellv17a);

            PdfPCell cellv29 = new PdfPCell(new Phrase("                             Monthly Loan Installment Amount (I)\n" + " ", canFont11));
            cellv29.setColspan(4);
            tablev16.addCell(cellv29);

            PdfPCell cellv18a = new PdfPCell(new Phrase(fxapplication.getMonthly_InstalmentAmount() != null && !fxapplication.getMonthly_InstalmentAmount().equalsIgnoreCase("null") ? fxapplication.getMonthly_InstalmentAmount() : " ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cellv18a.setColspan(2);
            tablev16.addCell(cellv18a);

            String debtratio = String.valueOf(Integer.parseInt(netmonthlySurplus) / Integer.parseInt(fxapplication.getMonthly_InstalmentAmount()));

            PdfPCell cellv28 = new PdfPCell(new Phrase("                            Debt Service Coverage Ratio ? DSCR (S/I)"
                    + "                            (If DSCR is less than 2, then reject the application)	\n" + " ", canFont11));
            cellv28.setColspan(4);
            tablev16.addCell(cellv28);

            PdfPCell cellv19a = new PdfPCell(new Phrase(debtratio, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cellv19a.setColspan(2);
            tablev16.addCell(cellv19a);

            PdfPCell cellv27 = new PdfPCell(new Phrase("                            Preferred EMI Mentioned by Customer to CSR\n" + " ", canFont11));
            cellv27.setColspan(4);
            tablev16.addCell(cellv27);

            PdfPCell cellv20a = new PdfPCell(new Phrase(fxapplication.getMonthly_HouseholdExpenses_PreferredEMIByCustomerToCSR() != null && !fxapplication.getMonthly_HouseholdExpenses_PreferredEMIByCustomerToCSR().equalsIgnoreCase("null") ? fxapplication.getMonthly_HouseholdExpenses_PreferredEMIByCustomerToCSR() : " ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cellv20a.setColspan(2);
            tablev16.addCell(cellv20a);

            document.add(tablev16);
            document.add(new Paragraph(" "));
            tablev16.setSpacingAfter(5f);

            Paragraph v17 = new Paragraph("11. CREDIT INFORMATION & PROPOSED REQUIREMENT\n\n", canFont);
            v17.setAlignment(Element.ALIGN_LEFT);
            document.add(v17);

            PdfPTable tablev17 = new PdfPTable(9);
            tablev17.setWidthPercentage(100f);

            tablev17.setWidths(new float[]{3, 3, 3, 3, 3, 3, 3, 2, 2});
            tablev17.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev17.addCell(new Phrase("Nature of fund", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev17.addCell(new Phrase("Existing Limit", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev17.addCell(new Phrase("Otg. Balance on", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            PdfPCell cellv32 = new PdfPCell(new Phrase("Sub limit", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cellv32.setColspan(2);
            tablev17.addCell(cellv32);

            PdfPCell cellv33 = new PdfPCell(new Phrase("Rate of interest", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cellv33.setColspan(2);
            tablev17.addCell(cellv33);

            PdfPCell cellv34 = new PdfPCell(new Phrase("Primary Security value", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cellv34.setColspan(2);
            tablev17.addCell(cellv34);

            tablev17.addCell(new Phrase("Dt.", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev17.addCell(new Phrase("Existing", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev17.addCell(new Phrase("Proposed", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev17.addCell(new Phrase("Existing", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev17.addCell(new Phrase("Proposed", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev17.addCell(new Phrase("Existing", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev17.addCell(new Phrase("Proposed", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            PdfPCell cellv35 = new PdfPCell(new Phrase(" ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cellv35.setColspan(2);
            tablev17.addCell(cellv35);

            tablev17.addCell(new Phrase("Term Loan (TL)", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev17.addCell(new Phrase(TermLoanExistingLimit, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev17.addCell(new Phrase(TermLoanOutStandingBalanceOnDate, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev17.addCell(new Phrase(TermLoanSubLimitExisting, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev17.addCell(new Phrase(TermLoanSubLimitProposed, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev17.addCell(new Phrase(TermLoanRateOfInterestExisting, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev17.addCell(new Phrase(TermLoanRateOfInterestProposed, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev17.addCell(new Phrase(TermLoanPrimarySecurityExistingValue, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev17.addCell(new Phrase(TermLoanPrimarySecurityProposedValue, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev17.addCell(new Phrase("Working Capital Term Loan", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev17.addCell(new Phrase(WorkingCapitalTermLoanExistingLimit, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev17.addCell(new Phrase(WorkingCapitalTermLoanOutStandingBalanceOnDate, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev17.addCell(new Phrase(WorkingCapitalTermLoanSubLimitExisting, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev17.addCell(new Phrase(WorkingCapitalTermLoanSubLimitProposed, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev17.addCell(new Phrase(WorkingCapitalTermLoanRateOfInterestExisting, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev17.addCell(new Phrase(WorkingCapitalTermLoanRateOfInterestProposed, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev17.addCell(new Phrase(WorkingCapitalTermLoanPrimarySecurityExistingValue, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev17.addCell(new Phrase(WorkingCapitalTermLoanPrimarySecurityProposedValue, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev17.addCell(new Phrase("Total", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev17.addCell(new Phrase(TotalExistingLimit, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev17.addCell(new Phrase(TotalOutStandingBalanceOnDate, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev17.addCell(new Phrase(TotalSubLimitExisting, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev17.addCell(new Phrase(TotalSubLimitProposed, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev17.addCell(new Phrase(TotalRateOfInterestExisting, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev17.addCell(new Phrase(TotalRateOfInterestProposed, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev17.addCell(new Phrase(TotalPrimarySecurityExistingValue, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev17.addCell(new Phrase(TotalPrimarySecurityProposedValue, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            document.add(tablev17);

            Paragraph v18 = new Paragraph("12. COMPUTATION & ANALYSIS OF FINANCIAL DATA ITEMS: (IF BALANCE SHEET, ITR FORM ETC AVAILABLE)\n\n", canFont);
            v18.setAlignment(Element.ALIGN_LEFT);
            document.add(v18);

            PdfPTable tablev18 = new PdfPTable(8);
            tablev18.setWidthPercentage(100f);

            tablev18.setWidths(new float[]{4, 3, 2, 2, 2, 2, 2, 2});
            tablev18.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev18.addCell(new Phrase("DATA ITEMS", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase("Benchmark Values", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            PdfPCell cellv36 = new PdfPCell(new Phrase(" Last 2 years", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cellv36.setColspan(2);
            tablev18.addCell(cellv36);
            tablev18.addCell(new Phrase("Current Year", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase("Projected next year1", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase("Projected next year2", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase("Projected next year3", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev18.addCell(new Phrase("Tangible Net Worth", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(TangibleNetWorthBenchmarkValues, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(TangibleNetWorthLastYear1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(TangibleNetWorthLastYear2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(TangibleNetWorthCurrentYear, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(TangibleNetWorthProjectedNextYear1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(TangibleNetWorthProjectedNextYear2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(TangibleNetWorthProjectedNextYear3, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev18.addCell(new Phrase("Term Liabilities", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(TermLiabilitiesBenchmarkValues, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(TermLiabilitiesLastYear1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(TermLiabilitiesLastYear2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(TermLiabilitiesCurrentYear, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(TermLiabilitiesProjectedNextYear1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(TermLiabilitiesProjectedNextYear2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(TermLiabilitiesProjectedNextYear3, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev18.addCell(new Phrase("Net Block", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(NetBlockBenchmarkValues, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(NetBlockLastYear1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(NetBlockLastYear2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(NetBlockCurrentYear, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(NetBlockProjectedNextYear1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(NetBlockProjectedNextYear2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(NetBlockProjectedNextYear3, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev18.addCell(new Phrase("Non Current Asset", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(NonCurrentAssetBenchmarkValues, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(NonCurrentAssetLastYear1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(NonCurrentAssetLastYear2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(NonCurrentAssetCurrentYear, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(NonCurrentAssetProjectedNextYear1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(NonCurrentAssetProjectedNextYear2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(NonCurrentAssetProjectedNextYear3, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev18.addCell(new Phrase("Current Asset", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(CurrentAssetBenchmarkValues, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(CurrentAssetLastYear1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(CurrentAssetLastYear2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(CurrentAssetCurrentYear, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(CurrentAssetProjectedNextYear1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(CurrentAssetProjectedNextYear2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(CurrentAssetProjectedNextYear3, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev18.addCell(new Phrase("Current Liabilities", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(CurrentLiabilitiesBenchmarkValues, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(CurrentLiabilitiesLastYear1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(CurrentLiabilitiesLastYear2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(CurrentLiabilitiesCurrentYear, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(CurrentLiabilitiesProjectedNextYear1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(CurrentLiabilitiesProjectedNextYear2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(CurrentLiabilitiesProjectedNextYear3, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev18.addCell(new Phrase("Net Working Capital", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(NetWorkingCapitalBenchmarkValues, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(NetWorkingCapitalLastYear1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(NetWorkingCapitalLastYear2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(NetWorkingCapitalCurrentYear, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(NetWorkingCapitalProjectedNextYear1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(NetWorkingCapitalProjectedNextYear2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(NetWorkingCapitalProjectedNextYear3, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev18.addCell(new Phrase("Net Sales", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(NetSalesBenchmarkValues, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(NetSalesLastYear1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(NetSalesLastYear2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(NetSalesCurrentYear, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(NetSalesProjectedNextYear1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(NetSalesProjectedNextYear2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(NetSalesProjectedNextYear3, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev18.addCell(new Phrase("Profit after Tax", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(ProfitAfterTaxBenchmarkValues, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(ProfitAfterTaxLastYear1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(ProfitAfterTaxLastYear2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(ProfitAfterTaxCurrentYear, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(ProfitAfterTaxProjectedNextYear1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(ProfitAfterTaxProjectedNextYear2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(ProfitAfterTaxProjectedNextYear3, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev18.addCell(new Phrase("Cash Generation", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(CashGenerationBenchmarkValues, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(CashGenerationLastYear1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(CashGenerationLastYear2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(CashGenerationCurrentYear, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(CashGenerationProjectedNextYear1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(CashGenerationProjectedNextYear2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(CashGenerationProjectedNextYear3, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev18.addCell(new Phrase("Current Ratio(=>1.25)", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(CurrentRatioBenchmarkValues, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(CurrentRatioLastYear1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(CurrentRatioLastYear2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(CurrentRatioCurrentYear, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(CurrentRatioProjectedNextYear1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(CurrentRatioProjectedNextYear2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(CurrentRatioProjectedNextYear3, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev18.addCell(new Phrase("TOL/TNW(3:1)", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(TOLorTNW_BenchmarkValues, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(TOLorTNW_LastYear1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(TOLorTNW_LastYear2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(TOLorTNW_CurrentYear, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(TOLorTNW_ProjectedNextYear1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(TOLorTNW_ProjectedNextYear2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(TOLorTNW_ProjectedNextYear3, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev18.addCell(new Phrase("Fixed Asset Coverage Ratio(1.50)", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(FixedAssetCoverageRatioBenchmarkValues, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(FixedAssetCoverageRatioLastYear1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(FixedAssetCoverageRatioLastYear2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(FixedAssetCoverageRatioCurrentYear, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(FixedAssetCoverageRatioProjectedNextYear1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(FixedAssetCoverageRatioProjectedNextYear2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(FixedAssetCoverageRatioProjectedNextYear3, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev18.addCell(new Phrase("Comment on Financial parameters", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(CommentOnFinancialParametersBenchmarkValues, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(CommentOnFinancialParametersLastYear1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(CommentOnFinancialParametersLastYear2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(CommentOnFinancialParametersCurrentYear, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(CommentOnFinancialParametersProjectedNextYear1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(CommentOnFinancialParametersProjectedNextYear2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev18.addCell(new Phrase(CommentOnFinancialParametersProjectedNextYear3, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            document.add(tablev18);

            Paragraph v19 = new Paragraph("\n13. TERM LOAN REQUIREMENT & MEANS OF FINANCE\n\n", canFont);
            v19.setAlignment(Element.ALIGN_LEFT);
            document.add(v19);

            PdfPTable tablev19 = new PdfPTable(4);
            tablev19.setWidthPercentage(100f);

            tablev19.setWidths(new float[]{5, 3, 4, 3});
            tablev19.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev19.addCell(new Phrase("Cost of Project (Utilization of", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev19.addCell(new Phrase("Amount", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev19.addCell(new Phrase("	Means of Finance (Source of", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev19.addCell(new Phrase("Amount", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev19.addCell(new Phrase("Cost of land & Building", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev19.addCell(new Phrase(CostOfLandAndBuilding, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev19.addCell(new Phrase("Promoter's Capital", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev19.addCell(new Phrase(PromotersCapital, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev19.addCell(new Phrase("Cost of Plant & Machinery", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev19.addCell(new Phrase(CostOfPlantAndMachinery, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev19.addCell(new Phrase("	Term Loan", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev19.addCell(new Phrase(PromotersTermLoan, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev19.addCell(new Phrase("Cost of other Fixed assets", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev19.addCell(new Phrase(CostOfOtherFixedAssets, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev19.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev19.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev19.addCell(new Phrase("Margin Money of Working capital", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev19.addCell(new Phrase(MarginMoneyOfWorkingCapital, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev19.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev19.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev19.addCell(new Phrase("Provision for contingencies", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev19.addCell(new Phrase(ProvisionForContingencies, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev19.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev19.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev19.addCell(new Phrase("Preoperative expenses", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev19.addCell(new Phrase(PreoperativeExpenses, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev19.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev19.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev19.addCell(new Phrase("Total", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev19.addCell(new Phrase(TotalCostOfProject, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev19.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev19.addCell(new Phrase(TotalMeansOfFinance, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            PdfPCell cellv37 = new PdfPCell(new Phrase(" Average DSCR (Covering the entire repayment period of the loan)", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cellv37.setColspan(3);
            tablev19.addCell(cellv37);
            tablev19.addCell(new Phrase(RepaymentAverageDSCR, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev19.addCell(new Phrase("Repayment", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            PdfPCell cellv38 = new PdfPCell(new Phrase(RepaymentPeriod, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cellv38.setColspan(3);
            tablev19.addCell(cellv38);

            document.add(tablev19);

            Paragraph v20 = new Paragraph("\nCalculation of DSCR = (PAT+ Depreciation + Interest on Term Loan)/ Principal+ Interest\n\n", canFont);
            v20.setAlignment(Element.ALIGN_LEFT);
            document.add(v20);

            PdfPTable tablev20 = new PdfPTable(6);
            tablev20.setWidthPercentage(100f);

            tablev20.setWidths(new float[]{5, 3, 3, 3, 3, 3});
            tablev20.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev20.addCell(new Phrase("DATA ITEMS", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase("Projected FY:", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase("Projected FY:", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase("Projected FY:", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase("Projected FY:", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase("Projected FY:", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev20.addCell(new Phrase("Net Profit", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(NetProfit_Projected_FY1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(NetProfit_Projected_FY2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(NetProfit_Projected_FY3, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(NetProfit_Projected_FY4, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(NetProfit_Projected_FY5, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev20.addCell(new Phrase("Interest on Term Loan", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(InterestOnTermLoan_Projected_FY1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(InterestOnTermLoan_Projected_FY2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(InterestOnTermLoan_Projected_FY3, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(InterestOnTermLoan_Projected_FY4, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(InterestOnTermLoan_Projected_FY5, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev20.addCell(new Phrase("Depreciation & Pre-operative", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(DepreciationAndPreoperative_Projected_FY1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(DepreciationAndPreoperative_Projected_FY2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(DepreciationAndPreoperative_Projected_FY3, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(DepreciationAndPreoperative_Projected_FY4, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(DepreciationAndPreoperative_Projected_FY5, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev20.addCell(new Phrase("Total (A)", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(Total_A_Projected_FY1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(Total_A_Projected_FY2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(Total_A_Projected_FY3, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(Total_A_Projected_FY4, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(Total_A_Projected_FY5, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev20.addCell(new Phrase("Payment towards Principal", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(PaymentTowardsPrincipal_Projected_FY1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(PaymentTowardsPrincipal_Projected_FY2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(PaymentTowardsPrincipal_Projected_FY3, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(PaymentTowardsPrincipal_Projected_FY4, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(PaymentTowardsPrincipal_Projected_FY5, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev20.addCell(new Phrase("Payment towards Interest", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(PaymentTowardsInterest_Projected_FY1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(PaymentTowardsInterest_Projected_FY2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(PaymentTowardsInterest_Projected_FY3, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(PaymentTowardsInterest_Projected_FY4, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(PaymentTowardsInterest_Projected_FY5, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev20.addCell(new Phrase("Total (B)", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(Total_B_Projected_FY1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(Total_B_Projected_FY2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(Total_B_Projected_FY3, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(Total_B_Projected_FY4, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(Total_B_Projected_FY5, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev20.addCell(new Phrase("Debt service Coverage ratio", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(DSCR_Projected_FY1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(DSCR_Projected_FY2, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(DSCR_Projected_FY3, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(DSCR_Projected_FY4, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(DSCR_Projected_FY5, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev20.addCell(new Phrase("Average DSCR ( Benchmarck:", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase(AverageDSCR, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev20.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            document.add(tablev20);

            Paragraph v21 = new Paragraph("\nRepayment Obligation =  " + RepaymentObligation, canFont);
            v21.setAlignment(Element.ALIGN_LEFT);
            document.add(v21);

            Paragraph v22 = new Paragraph("\n14. DOCUMENTATION \n\n", canFont);
            v22.setAlignment(Element.ALIGN_LEFT);
            document.add(v22);

            PdfPTable tablev22 = new PdfPTable(4);
            tablev22.setWidthPercentage(100f);

            tablev22.setWidths(new float[]{5, 3, 3, 4});
            tablev22.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev22.addCell(new Phrase("Name of the security Document", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev22.addCell(new Phrase("Amount covered document", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev22.addCell(new Phrase("Date of execution", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev22.addCell(new Phrase("Executed by", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev22.addCell(new Phrase("Promissory Note", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev22.addCell(new Phrase(PromissoryNote_AmountCoveredDocument, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev22.addCell(new Phrase(PromissoryNote_DateOfExecution, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev22.addCell(new Phrase(PromissoryNote_ExecutedBy, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev22.addCell(new Phrase("Term Loan Agreement", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev22.addCell(new Phrase(TermLoanAgreement_AmountCoveredDocument, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev22.addCell(new Phrase(TermLoanAgreement_DateOfExecution, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev22.addCell(new Phrase(TermLoanAgreement_ExecutedBy, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev22.addCell(new Phrase("Hyp. of Plant & Machinery", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev22.addCell(new Phrase(HypOfPlantAndMachinery_AmountCoveredDocument, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev22.addCell(new Phrase(HypOfPlantAndMachinery_DateOfExecution, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev22.addCell(new Phrase(HypOfPlantAndMachinery_ExecutedBy, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev22.addCell(new Phrase("Hyp of Stock & receivable", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev22.addCell(new Phrase(HypOfStockAndReceivable_AmountCoveredDocument, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev22.addCell(new Phrase(HypOfStockAndReceivable_DateOfExecution, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev22.addCell(new Phrase(HypOfStockAndReceivable_ExecutedBy, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev22.addCell(new Phrase("Personal Guarantee", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev22.addCell(new Phrase(PersonalGuarantee_AmountCoveredDocument, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev22.addCell(new Phrase(PersonalGuarantee_DateOfExecution, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev22.addCell(new Phrase(PersonalGuarantee_ExecutedBy, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev22.addCell(new Phrase("Reasons of deficiency if any", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            PdfPCell cellv39 = new PdfPCell(new Phrase(PersonalGuarantee_ReasonsOfDeficiencyIfAny, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cellv39.setColspan(3);
            tablev22.addCell(cellv39);

            document.add(tablev22);

            Paragraph v23 = new Paragraph("\n15. Insurance\n ", canFont);
            v23.setAlignment(Element.ALIGN_LEFT);
            document.add(v23);

            PdfPTable tablev23 = new PdfPTable(6);
            tablev23.setWidthPercentage(100f);

            tablev23.setWidths(new float[]{5, 3, 4, 4, 3, 4});
            tablev23.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev23.addCell(new Phrase("Nature Security", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev23.addCell(new Phrase("of", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev23.addCell(new Phrase("	Whether with bank clause", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev23.addCell(new Phrase("Amount covered by insurance", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev23.addCell(new Phrase("Valid upto", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev23.addCell(new Phrase("	Name of the Company", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev23.addCell(new Phrase("Stock", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev23.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev23.addCell(new Phrase(Stock_WhetherWthBankClause, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev23.addCell(new Phrase(Stock_AmountCoveredByInsurance, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev23.addCell(new Phrase(Stock_ValidUpto, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev23.addCell(new Phrase(Stock_NameOfTheCompany, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev23.addCell(new Phrase("Plant Machinery", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev23.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev23.addCell(new Phrase(PlantMachinery_WhetherWthBankClause, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev23.addCell(new Phrase(PlantMachinery_AmountCoveredByInsurance, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev23.addCell(new Phrase(PlantMachinery_ValidUpto, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev23.addCell(new Phrase(PlantMachinery_NameOfTheCompany, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev23.addCell(new Phrase("Others", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev23.addCell(new Phrase("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev23.addCell(new Phrase(Others_WhetherWthBankClause, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev23.addCell(new Phrase(Others_AmountCoveredByInsurance, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev23.addCell(new Phrase(Others_ValidUpto, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev23.addCell(new Phrase(Others_NameOfTheCompany, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            document.add(tablev23);

            Paragraph v24 = new Paragraph("\n16. Value of Connection (in case of existing customer)\n\n", canFont);
            v24.setAlignment(Element.ALIGN_LEFT);
            document.add(v24);

            PdfPTable tablev24 = new PdfPTable(6);
            tablev24.setWidthPercentage(100f);

            tablev24.setWidths(new float[]{4, 3, 3, 3, 3, 4});
            tablev24.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev24.addCell(new Phrase("Period", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev24.addCell(new Phrase("Credit relation since", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev24.addCell(new Phrase("Last review on", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev24.addCell(new Phrase("Interest Earned", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev24.addCell(new Phrase("Commission Earned", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev24.addCell(new Phrase("Service Charges and Other Income Earned", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev24.addCell(new Phrase("Last Year", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev24.addCell(new Phrase(LastYear_CreditRelationSince, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev24.addCell(new Phrase(LastYear_LastReviewOn, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev24.addCell(new Phrase(LastYear_InterestEarned, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev24.addCell(new Phrase(LastYear_CommissionEarned, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev24.addCell(new Phrase(LastYear_ServiceChargesAndOtherIncomeEarned, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev24.addCell(new Phrase("Current Year", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev24.addCell(new Phrase(CurrentYear_CreditRelationSince, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev24.addCell(new Phrase(CurrentYear_LastReviewOn, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev24.addCell(new Phrase(CurrentYear_InterestEarned, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev24.addCell(new Phrase(CurrentYear_CommissionEarned, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev24.addCell(new Phrase(CurrentYear_ServiceChargesAndOtherIncomeEarned, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            document.add(tablev24);

            Paragraph v25 = new Paragraph("CHECK LIST: (The check list is only indicative and not exhaustive and depending upon the local requirements at different places addition could be made as per necessity)\n\n", canFont);
            v25.setAlignment(Element.ALIGN_LEFT);
            document.add(v25);

            PdfPTable tablev25 = new PdfPTable(3);
            tablev25.setWidthPercentage(100f);

            tablev25.setWidths(new float[]{6, 4, 4});
            tablev25.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev25.addCell(new Phrase("Particulars", font12b));

            //Need to add check boxes for Yes and No and need to write logic
            //BaseFont base = BaseFont.createFont(BaseFont.HELVETICA, BaseFont.IDENTITY_H, false);
            //Font font = new Font(base, 16f, Font.BOLD);
            //char checked='\u00FE';
            //char unchecked='\u00A8';
            //document.add(new Paragraph(String.valueOf(checked),font));
            PdfPCell cellv40 = new PdfPCell(new Phrase(" Original seen and verified", font12b));
            cellv40.setColspan(2);
            tablev25.addCell(cellv40);
            tablev25.addCell(new Phrase("Proof of identity -Self certified copy of Voter's ID card / Driving License / PAN Card / Aadhar Card / Passport.", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            if (fxapplication.getProofOfIdentity() != null && !fxapplication.getProofOfIdentity().equalsIgnoreCase("")) {
                if (fxapplication.getProofOfIdentity().equalsIgnoreCase("Yes")) {

                    Phrase p = new Phrase();

                    p.add(new Phrase(checkboxChecked, font));
                    p.add(new Phrase("YES", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv2501 = new PdfPCell(p);

                    tablev25.addCell(cellv2501);
                    Phrase p15 = new Phrase();
                    p15.add(new Phrase(checkboxUnchecked, font));
                    p15.add(new Phrase("NO", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv250 = new PdfPCell(p15);

                    tablev25.addCell(cellv250);

                } else if (fxapplication.getProofOfIdentity().equalsIgnoreCase("No")) {

                    Phrase p1k = new Phrase();

                    p1k.add(new Phrase(checkboxUnchecked, font));
                    p1k.add(new Phrase("YES", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv250 = new PdfPCell(p1k);

                    tablev25.addCell(cellv250);
                    Phrase p25 = new Phrase();
                    p25.add(new Phrase(checkboxChecked, font));
                    p25.add(new Phrase("NO", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv2502 = new PdfPCell(p25);

                    tablev25.addCell(cellv2502);
                }
            } else {

                Phrase p3k = new Phrase();

                p3k.add(new Phrase(checkboxUnchecked, font));
                p3k.add(new Phrase("YES", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                PdfPCell cellv2501 = new PdfPCell(p3k);

                tablev25.addCell(cellv2501);
                Phrase p35 = new Phrase();
                p35.add(new Phrase(checkboxUnchecked, font));
                p35.add(new Phrase("NO", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

                PdfPCell cellv2503 = new PdfPCell(p35);

                tablev25.addCell(cellv2503);
            }
            tablev25.addCell(new Phrase("Proof of Residence -Recent telephone bill, electricity bill, property tax receipt (not older than 2 Months), Voter?s ID card, and Aadhaar Card & Passport of Proprietor/Partners/Directors", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            if (fxapplication.getProofOfResidence() != null && !fxapplication.getProofOfResidence().equalsIgnoreCase("")) {
                if (fxapplication.getProofOfResidence().equalsIgnoreCase("Yes")) {

                    Phrase p4k = new Phrase();

                    p4k.add(new Phrase(checkboxChecked, font));
                    p4k.add(new Phrase("YES", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv2519 = new PdfPCell(p4k);
                    //cellv2519.setColspan(2);
                    tablev25.addCell(cellv2519);
                    Phrase p11k = new Phrase();
                    p11k.add(new Phrase(checkboxUnchecked, font));
                    p11k.add(new Phrase("NO", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

                    PdfPCell cellv251 = new PdfPCell(p11k);
                    // cellv251.setColspan(2);
                    tablev25.addCell(cellv251);

                } else if (fxapplication.getProofOfResidence().equalsIgnoreCase("No")) {
                    Phrase p5k = new Phrase();

                    p5k.add(new Phrase(checkboxUnchecked, font));
                    p5k.add(new Phrase("YES", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv2513 = new PdfPCell(p5k);

                    tablev25.addCell(cellv2513);
                    Phrase p50 = new Phrase();
                    p50.add(new Phrase(checkboxChecked, font));
                    p50.add(new Phrase("NO", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv2514 = new PdfPCell(p50);

                    tablev25.addCell(cellv2514);

                }
            } else {

                Phrase p6k = new Phrase();

                p6k.add(new Phrase(checkboxUnchecked, font));
                p6k.add(new Phrase("YES", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                PdfPCell cellv2517 = new PdfPCell(p6k);

                tablev25.addCell(cellv2517);
                Phrase p121 = new Phrase();
                p121.add(new Phrase(checkboxUnchecked, font));
                p121.add(new Phrase("NO", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                PdfPCell cellv2511 = new PdfPCell(p121);

                tablev25.addCell(cellv2511);

            }
            tablev25.addCell(new Phrase("Proof of SC/ST/OBC/Minority.", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            if (fxapplication.getProofOfCaste() != null && !fxapplication.getProofOfCaste().equalsIgnoreCase("")) {
                if (fxapplication.getProofOfCaste().equalsIgnoreCase("Yes")) {

                    Phrase p7k = new Phrase();

                    p7k.add(new Phrase(checkboxChecked, font));
                    p7k.add(new Phrase("YES", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv2525 = new PdfPCell(p7k);

                    tablev25.addCell(cellv2525);
                    Phrase p23 = new Phrase();
                    p23.add(new Phrase(checkboxUnchecked, font));
                    p23.add(new Phrase("NO", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

                    PdfPCell cellv2523 = new PdfPCell(p23);

                    tablev25.addCell(cellv2523);

                } else if (fxapplication.getProofOfCaste().equalsIgnoreCase("No")) {

                    Phrase p8k = new Phrase();

                    p8k.add(new Phrase(checkboxUnchecked, font));
                    p8k.add(new Phrase("YES", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv2529 = new PdfPCell(p8k);

                    tablev25.addCell(cellv2529);
                    Phrase p66k = new Phrase();
                    p66k.add(new Phrase(checkboxChecked, font));
                    p66k.add(new Phrase("NO", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv2527 = new PdfPCell(p66k);

                    tablev25.addCell(cellv2527);

//                    
//                    tablev25.addCell(new Phrase(checkboxUnchecked + " YES", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
//                    tablev25.addCell(new Phrase(checkboxChecked + " NO", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                }
            } else {

                Phrase p9k = new Phrase();

                p9k.add(new Phrase(checkboxUnchecked, font));
                p9k.add(new Phrase("YES", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                PdfPCell cellv2528 = new PdfPCell(p9k);

                tablev25.addCell(cellv2528);
                Phrase p77k = new Phrase();
                p77k.add(new Phrase(checkboxUnchecked, font));
                p77k.add(new Phrase("NO", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                PdfPCell cellv2529 = new PdfPCell(p77k);

                tablev25.addCell(cellv2529);
            }
            tablev25.addCell(new Phrase("Proof of Identity/Address of the Business Enterprise -Copies of relevant licenses/registration Certificates/other documents pertaining to the ownership, identity and address of business unit", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            if (fxapplication.getProofOfIdentityOrAddressOfTheBusiness() != null && !fxapplication.getProofOfIdentityOrAddressOfTheBusiness().equalsIgnoreCase("")) {
                if (fxapplication.getProofOfIdentityOrAddressOfTheBusiness().equalsIgnoreCase("Yes")) {

                    Phrase p101k = new Phrase();

                    p101k.add(new Phrase(checkboxChecked, font));
                    p101k.add(new Phrase("YES", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv2531 = new PdfPCell(p101k);

                    tablev25.addCell(cellv2531);
                    Phrase p111k = new Phrase();
                    p111k.add(new Phrase(checkboxUnchecked, font));
                    p111k.add(new Phrase("NO", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv2530 = new PdfPCell(p111k);

                    tablev25.addCell(cellv2530);

                } else if (fxapplication.getProofOfIdentityOrAddressOfTheBusiness().equalsIgnoreCase("No")) {
                    Phrase p121k = new Phrase();

                    p121k.add(new Phrase(checkboxUnchecked, font));
                    p121k.add(new Phrase("YES", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv2534 = new PdfPCell(p121k);

                    tablev25.addCell(cellv2534);
                    Phrase p22k = new Phrase();
                    p22k.add(new Phrase(checkboxChecked, font));
                    p22k.add(new Phrase("NO", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv2536 = new PdfPCell(p22k);

                    tablev25.addCell(cellv2536);

                }
            } else {

                Phrase p131k = new Phrase();

                p131k.add(new Phrase(checkboxUnchecked, font));
                p131k.add(new Phrase("YES", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                PdfPCell cellv25301 = new PdfPCell(p131k);

                tablev25.addCell(cellv25301);
                Phrase p88k = new Phrase();
                p88k.add(new Phrase(checkboxUnchecked, font));
                p88k.add(new Phrase("NO", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                PdfPCell cellv253 = new PdfPCell(p88k);

                tablev25.addCell(cellv253);

            }
            tablev25.addCell(new Phrase("Applicant should not be defaulter in any Bank/Financial institution.", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            if (fxapplication.getFinancialInstitution() != null && !fxapplication.getFinancialInstitution().equalsIgnoreCase("")) {
                if (fxapplication.getFinancialInstitution().equalsIgnoreCase("Yes")) {

                    Phrase p141k = new Phrase();

                    p141k.add(new Phrase(checkboxChecked, font));
                    p141k.add(new Phrase("YES", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv2549 = new PdfPCell(p141k);

                    tablev25.addCell(cellv2549);
                    Phrase p999k = new Phrase();
                    p999k.add(new Phrase(checkboxUnchecked, font));
                    p999k.add(new Phrase("NO", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv254 = new PdfPCell(p999k);

                    tablev25.addCell(cellv254);

                } else if (fxapplication.getFinancialInstitution().equalsIgnoreCase("No")) {

                    Phrase p151k = new Phrase();

                    p151k.add(new Phrase(checkboxUnchecked, font));
                    p151k.add(new Phrase("YES", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv25490 = new PdfPCell(p151k);

                    tablev25.addCell(cellv25490);
                    Phrase p555k = new Phrase();
                    p555k.add(new Phrase(checkboxChecked, font));
                    p555k.add(new Phrase("NO", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv25487 = new PdfPCell(p555k);

                    tablev25.addCell(cellv25487);
                    // tablev25.addCell(new Phrase(checkboxChecked + " NO", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                }
            } else {

                Phrase p161k = new Phrase();

                p161k.add(new Phrase(checkboxUnchecked, font));
                p161k.add(new Phrase("YES", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                PdfPCell cellv2546 = new PdfPCell(p161k);

                tablev25.addCell(cellv2546);
                Phrase p333k = new Phrase();
                p333k.add(new Phrase(checkboxUnchecked, font));
                p333k.add(new Phrase("NO", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                PdfPCell cellv2547 = new PdfPCell(p333k);

                tablev25.addCell(cellv2547);

            }
            tablev25.addCell(new Phrase("Statement of bank accounts (for the last six months), from the existing banker, if any", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            if (fxapplication.getStatementOfBankAccounts() != null && !fxapplication.getStatementOfBankAccounts().equalsIgnoreCase("")) {
                if (fxapplication.getStatementOfBankAccounts().equalsIgnoreCase("Yes")) {

                    Phrase p171k = new Phrase();

                    p171k.add(new Phrase(checkboxChecked, font));
                    p171k.add(new Phrase("YES", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv2554 = new PdfPCell(p171k);

                    tablev25.addCell(cellv2554);
                    Phrase p444k = new Phrase();
                    p444k.add(new Phrase(checkboxUnchecked, font));
                    p444k.add(new Phrase("NO", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv255 = new PdfPCell(p444k);

                    tablev25.addCell(cellv255);

                } else if (fxapplication.getStatementOfBankAccounts().equalsIgnoreCase("No")) {
                    Phrase p181k = new Phrase();

                    p181k.add(new Phrase(checkboxUnchecked, font));
                    p181k.add(new Phrase("YES", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv2559 = new PdfPCell(p181k);

                    tablev25.addCell(cellv2559);
                    Phrase p661k = new Phrase();
                    p661k.add(new Phrase(checkboxChecked, font));
                    p661k.add(new Phrase("NO", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv2557 = new PdfPCell(p661k);

                    tablev25.addCell(cellv2557);

                }
            } else {

                Phrase p191k = new Phrase();

                p191k.add(new Phrase(checkboxUnchecked, font));
                p191k.add(new Phrase("YES", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                PdfPCell cellv2553 = new PdfPCell(p191k);

                tablev25.addCell(cellv2553);
                Phrase p551k = new Phrase();
                p551k.add(new Phrase(checkboxUnchecked, font));
                p551k.add(new Phrase("NO", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                PdfPCell cellv25590 = new PdfPCell(p551k);

                tablev25.addCell(cellv25590);
            }
            tablev25.addCell(new Phrase("Last two years balance sheets of the units along with income tax/sales tax return etc.", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            if (fxapplication.getLastTwoYearsBalanceSheets() != null && !fxapplication.getLastTwoYearsBalanceSheets().equalsIgnoreCase("")) {
                if (fxapplication.getLastTwoYearsBalanceSheets().equalsIgnoreCase("Yes")) {

                    Phrase p661k = new Phrase();

                    p661k.add(new Phrase(checkboxChecked, font));
                    p661k.add(new Phrase("YES", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv2567 = new PdfPCell(p661k);
                    tablev25.addCell(cellv2567);
                    Phrase p881k = new Phrase();
                    p881k.add(new Phrase(checkboxUnchecked, font));
                    p881k.add(new Phrase("NO", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv2569 = new PdfPCell(p881k);
                    tablev25.addCell(cellv2569);

                } else if (fxapplication.getLastTwoYearsBalanceSheets().equalsIgnoreCase("No")) {

                    Phrase p555k = new Phrase();

                    p555k.add(new Phrase(checkboxUnchecked, font));
                    p555k.add(new Phrase("YES", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv25669 = new PdfPCell(p555k);
                    tablev25.addCell(cellv25669);
                    Phrase p337k = new Phrase();
                    p337k.add(new Phrase(checkboxChecked, font));
                    p337k.add(new Phrase("NO", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv2568 = new PdfPCell(p337k);
                    tablev25.addCell(cellv2568);

                }
            } else {

                Phrase p555k = new Phrase();

                p555k.add(new Phrase(checkboxUnchecked, font));
                p555k.add(new Phrase("YES", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                PdfPCell cellv25690 = new PdfPCell(p555k);
                tablev25.addCell(cellv25690);
                Phrase p557k = new Phrase();
                p557k.add(new Phrase(checkboxUnchecked, font));
                p557k.add(new Phrase("NO", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                PdfPCell cellv256 = new PdfPCell(p557k);
                tablev25.addCell(cellv256);

            }
            tablev25.addCell(new Phrase("Projected balance sheets for the period of the loan in case of term loan.", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            if (fxapplication.getProjectedBalanceSheets() != null && !fxapplication.getProjectedBalanceSheets().equalsIgnoreCase("")) {
                if (fxapplication.getProjectedBalanceSheets().equalsIgnoreCase("Yes")) {

                    Phrase p689k = new Phrase();

                    p689k.add(new Phrase(checkboxChecked, font));
                    p689k.add(new Phrase("YES", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv2570 = new PdfPCell(p689k);
                    tablev25.addCell(cellv2570);
                    Phrase p447k = new Phrase();
                    p447k.add(new Phrase(checkboxUnchecked, font));
                    p447k.add(new Phrase("NO", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv257 = new PdfPCell(p447k);
                    tablev25.addCell(cellv257);

                } else if (fxapplication.getProjectedBalanceSheets().equalsIgnoreCase("No")) {

                    Phrase p675k = new Phrase();

                    p675k.add(new Phrase(checkboxUnchecked, font));
                    p675k.add(new Phrase("YES", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv2586 = new PdfPCell(p675k);
                    tablev25.addCell(cellv2586);
                    Phrase p765k = new Phrase();
                    p765k.add(new Phrase(checkboxChecked, font));
                    p765k.add(new Phrase("NO", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv258 = new PdfPCell(p765k);
                    tablev25.addCell(cellv258);

                }
            } else {

                Phrase p123k = new Phrase();

                p123k.add(new Phrase(checkboxUnchecked, font));
                p123k.add(new Phrase("YES", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                PdfPCell cellv2585 = new PdfPCell(p123k);
                tablev25.addCell(cellv2585);
                Phrase p541k = new Phrase();
                p541k.add(new Phrase(checkboxUnchecked, font));
                p541k.add(new Phrase("NO", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                PdfPCell cellv2589 = new PdfPCell(p541k);
                tablev25.addCell(cellv2589);
            }
            tablev25.addCell(new Phrase("Sales achieved during the current financial year up to the date of submission of application.", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            if (fxapplication.getSalesAchieved() != null && !fxapplication.getSalesAchieved().equalsIgnoreCase("")) {
                if (fxapplication.getSalesAchieved().equalsIgnoreCase("Yes")) {

                    Phrase p789k = new Phrase();

                    p789k.add(new Phrase(checkboxChecked, font));
                    p789k.add(new Phrase("YES", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv2587 = new PdfPCell(p789k);
                    tablev25.addCell(cellv2587);
                    Phrase p556k = new Phrase();
                    p556k.add(new Phrase(checkboxUnchecked, font));
                    p556k.add(new Phrase("NO", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv2583 = new PdfPCell(p556k);
                    tablev25.addCell(cellv2583);

                } else if (fxapplication.getSalesAchieved().equalsIgnoreCase("No")) {

                    Phrase p665k = new Phrase();

                    p665k.add(new Phrase(checkboxUnchecked, font));
                    p665k.add(new Phrase("YES", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv2581 = new PdfPCell(p665k);
                    tablev25.addCell(cellv2581);
                    Phrase p224k = new Phrase();
                    p224k.add(new Phrase(checkboxChecked, font));
                    p224k.add(new Phrase("NO", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv2584 = new PdfPCell(p224k);
                    tablev25.addCell(cellv2584);
                }
            } else {

                Phrase p963k = new Phrase();

                p963k.add(new Phrase(checkboxUnchecked, font));
                p963k.add(new Phrase("YES", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                PdfPCell cellv25861 = new PdfPCell(p963k);
                tablev25.addCell(cellv25861);
                Phrase p126k = new Phrase();
                p126k.add(new Phrase(checkboxUnchecked, font));
                p126k.add(new Phrase("NO", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                PdfPCell cellv25890 = new PdfPCell(p126k);
                tablev25.addCell(cellv25890);

            }
            tablev25.addCell(new Phrase("Project report (for the proposed project) containing details of technical & economic viability", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            if (fxapplication.getProjectReport() != null && !fxapplication.getProjectReport().equalsIgnoreCase("")) {
                if (fxapplication.getProjectReport().equalsIgnoreCase("Yes")) {

                    Phrase p852k = new Phrase();

                    p852k.add(new Phrase(checkboxChecked, font));
                    p852k.add(new Phrase("YES", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv2599 = new PdfPCell(p852k);
                    tablev25.addCell(cellv2599);
                    Phrase p135k = new Phrase();
                    p135k.add(new Phrase(checkboxUnchecked, font));
                    p135k.add(new Phrase("NO", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv2593 = new PdfPCell(p135k);
                    tablev25.addCell(cellv2593);

                } else if (fxapplication.getProjectReport().equalsIgnoreCase("No")) {

                    Phrase p456k = new Phrase();

                    p456k.add(new Phrase(checkboxUnchecked, font));
                    p456k.add(new Phrase("YES", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv2594 = new PdfPCell(p456k);
                    tablev25.addCell(cellv2594);
                    Phrase p158k = new Phrase();
                    p158k.add(new Phrase(checkboxChecked, font));
                    p158k.add(new Phrase("NO", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                    PdfPCell cellv259 = new PdfPCell(p158k);
                    tablev25.addCell(cellv259);

                }
            } else {

                Phrase p658k = new Phrase();

                p658k.add(new Phrase(checkboxUnchecked, font));
                p658k.add(new Phrase("YES", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                PdfPCell cellv2599 = new PdfPCell(p658k);
                tablev25.addCell(cellv2599);
                Phrase p569k = new Phrase();
                p569k.add(new Phrase(checkboxUnchecked, font));
                p569k.add(new Phrase("NO", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
                PdfPCell cellv25990 = new PdfPCell(p569k);
                tablev25.addCell(cellv25990);
            }
            PdfPCell cellv41 = new PdfPCell(new Phrase(" FX Comments: " + (fxapplication.getFX_Appraisal_Comments() != null && !fxapplication.getFX_Appraisal_Comments().equalsIgnoreCase("null") ? fxapplication.getFX_Appraisal_Comments() : " "), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cellv41.setColspan(3);
            tablev25.addCell(cellv41);

            String fxRecommendedLoanAmount = (fxapplication.getFX_Recommended_LoanAmount() != null && !fxapplication.getFX_Recommended_LoanAmount().equalsIgnoreCase("null") ? (fxapplication.getFX_Recommended_LoanAmount()) : "0");
            String fxRecommendedInstalmentAmount = (fxapplication.getFX_Recommended_InstalmentAmount() != null && !fxapplication.getFX_Recommended_InstalmentAmount().equalsIgnoreCase("null") ? (fxapplication.getFX_Recommended_InstalmentAmount()) : (" "));
            String fxRecommendedNoOfMonths = (fxapplication.getFX_Recommended_NoOfMonths() != null && !fxapplication.getFX_Recommended_NoOfMonths().equalsIgnoreCase("null") ? (fxapplication.getFX_Recommended_NoOfMonths()) : (" "));

            //PdfPCell cellv42=new PdfPCell(new Phrase("FX Loan Recommendation:  \n" + "I recommend a loan of INR " + ((underLine(fxRecommendedLoanAmount)) + " to be repaid in monthly instalments of INR " + (underLine(fxRecommendedInstalmentAmount)) + " in " + (underLine(fxRecommendedNoOfMonths)) + " months. \n\n "),FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
//             Paragraph p=new Paragraph("FX Loan Recommendation: \n");
//             p.add("I recommend a loan of INR ");
//            p.add(((underLine(fxRecommendedLoanAmount))));
//            p.add(" to be repaid in monthly instalments of INR ");
//            p.add((underLine(fxRecommendedInstalmentAmount)) );
//            p.add("in ");
//           p.add((underLine(fxRecommendedNoOfMonths)) );
//           p.add(" months");
//            p.add("\n\n");
//           
//
//            
//            PdfPCell pkv1=new PdfPCell(p);
//            pkv1.setColspan(3);
//            table.addCell(pkv1);
//            
            PdfPCell cellv42 = new PdfPCell();
            cellv42.addElement(new Phrase("FX Loan Recommendation: ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cellv42.addElement(new Phrase("I recommend a loan of INR " + ((underLine(fxRecommendedLoanAmount)) + " to be repaid in monthly instalments of INR " + (underLine(fxRecommendedInstalmentAmount)) + " in " + (underLine(fxRecommendedNoOfMonths)) + " months. \n\n "), canFont11));
//cellv42.addElement(new Phrase("I recommend a loan of INR ",canFont11));
//            cellv42.addElement(new Chunk(underLine(fxRecommendedLoanAmount),FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)) );
//cellv42.addElement(new Phrase(" to be repaid in monthly instalments of INR ",canFont11));
//cellv42.addElement(new Chunk( underLine(fxRecommendedInstalmentAmount),canFont11));
//cellv42.addElement(new Phrase(" in ",canFont11));
//cellv42.addElement(new Chunk( underLine(fxRecommendedNoOfMonths),canFont11 ));
//cellv42.addElement(new Phrase(" months. \n\n ",canFont11));

            cellv42.setColspan(3);
            tablev25.addCell(cellv42);

            document.add(tablev25);

            Paragraph pv4 = new Paragraph("FX Signature:", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11));
            pv4.add(underLine(""));
            pv4.add(new Phrase("                           Date: ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            pv4.add(underLine(""));
            document.add(pv4);
            document.add(new Paragraph("\n"));

            PdfPTable tablev26 = new PdfPTable(1);
            tablev26.setWidthPercentage(100f);
            tablev26.setWidths(new float[]{10});
            tablev26.setHorizontalAlignment(Element.ALIGN_CENTER);

            PdfPCell cellv43 = new PdfPCell(new Phrase("Sub-K UH/CM Comments: \n" + (fxapplication.getUH_Appraisal_Comments() != null && !fxapplication.getUH_Appraisal_Comments().equalsIgnoreCase("null") ? fxapplication.getUH_Appraisal_Comments() : " "), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

// cellv24.setColspan(6);
            tablev26.addCell(cellv43);

            String uhRecommendedLoanAmount = (fxapplication.getUH_Recommended_LoanAmount() != null && !fxapplication.getUH_Recommended_LoanAmount().equalsIgnoreCase("null") ? (fxapplication.getUH_Recommended_LoanAmount()) : "0");
            String uhRecommendedInstalmentAmount = (fxapplication.getUH_Recommended_InstalmentAmount() != null && !fxapplication.getUH_Recommended_InstalmentAmount().equalsIgnoreCase("null") ? (fxapplication.getUH_Recommended_InstalmentAmount()) : (" "));
            String uhRecommendedNoOfMonths = (fxapplication.getUH_Recommended_NoOfMonths() != null && !fxapplication.getUH_Recommended_NoOfMonths().equalsIgnoreCase("null") ? (fxapplication.getUH_Recommended_NoOfMonths()) : (" "));

            PdfPCell cellv44 = new PdfPCell();
            cellv44.addElement(new Phrase("Sub-K UH/CM Loan Recommendation:  ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cellv44.addElement(new Phrase("I recommend a loan of INR " + ((underLine(uhRecommendedLoanAmount)) + " to be repaid in monthly instalments of INR " + (underLine(uhRecommendedInstalmentAmount)) + " to be repaid in monthly instalments of INR " + (underLine(uhRecommendedNoOfMonths)) + " months.  "), canFont11));
//cellv25.setColspan(6);
            tablev26.addCell(cellv44);

            document.add(tablev26);

            Paragraph pv5 = new Paragraph("CM/UH Signature:", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11));
            pv5.add(underLine(""));
            pv5.add(new Phrase("                           Date: ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            pv5.add(underLine(""));
            document.add(pv5);

            document.add(new Paragraph(""));
            document.add(new Paragraph(""));
            document.add(new Paragraph(""));

            document.newPage();
            PdfPTable tablev27 = new PdfPTable(2);
            tablev27.setWidthPercentage(100f);
            tablev27.setWidths(new float[]{5, 5});
            tablev27.setHorizontalAlignment(Element.ALIGN_CENTER);

            PdfPCell cellv45 = new PdfPCell(new Phrase("5. Audit Inspection Comment if any: \n\n"
                    + "6. Comments on Last visit: \n\n ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            cellv45.setColspan(2);
            tablev27.addCell(cellv45);

            tablev27.addCell(new Phrase("7. Other Processing Comments & Remarks\n\n\n" + "Recommending Authority", canFont11));
            tablev27.addCell(new Phrase("\n\nSanctioning Authority\n\n", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            tablev27.addCell(new Phrase("Date", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));
            tablev27.addCell(new Phrase("Date", FontFactory.getFont(FontFactory.TIMES_ROMAN, 11)));

            document.add(tablev27);

            Paragraph v1 = new Paragraph("Cash-flow Addendum ?(Please attach 2 photographs of the enterprise to verify below information ? 1 inside the enterprise and 1 outside ? both photographs should include the entrepreneur)\n\n", canFont);
            v1.setAlignment(Element.ALIGN_LEFT);
            document.add(v1);

//          Paragraph v2=new Paragraph("\n\n",canFont);
//           v2.setAlignment(Element.ALIGN_LEFT);
//           document.add(v2);    
//           
            Paragraph v100 = new Paragraph("For Traders\n\n", canFont);
            v100.setAlignment(Element.ALIGN_LEFT);
            document.add(v100);

            PdfPTable tablev28 = new PdfPTable(4);
            tablev28.setWidthPercentage(100f);

            tablev28.setWidths(new float[]{1, 5, 4, 4});
            tablev28.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev28.addCell(new Phrase("Sl. No.", canFont11));
            tablev28.addCell(new Phrase("Current stocks of major items (group wise)", canFont11));
            tablev28.addCell(new Phrase("Purchase Value (INR)", canFont11));
            tablev28.addCell(new Phrase("Sales Value (INR)", canFont11));

            if (tradersList != null && !tradersList.isEmpty()) {

                int tradersSize = tradersList.size();
                if (tradersSize == 1) {
                    if (tradersList.get(0) != null) {
                        tablev28.addCell("1");
                        tablev28.addCell(new Phrase(tradersList.get(0).getCurrentStocks()));
                        tablev28.addCell(new Phrase(tradersList.get(0).getPurchaseValue()));
                        tablev28.addCell(new Phrase(tradersList.get(0).getSalesValue()));
                    } else {
                        tablev28.addCell("1");

                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                    }

                } else if (tradersSize == 2) {
                    if (tradersList.get(0) != null) {
                        tablev28.addCell("1");
                        tablev28.addCell(new Phrase(tradersList.get(0).getCurrentStocks()));
                        tablev28.addCell(new Phrase(tradersList.get(0).getPurchaseValue()));
                        tablev28.addCell(new Phrase(tradersList.get(0).getSalesValue()));
                    } else {
                        tablev28.addCell("1");

                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                    }
                    if (tradersList.get(1) != null) {
                        tablev28.addCell("2");
                        tablev28.addCell(new Phrase(tradersList.get(1).getCurrentStocks()));
                        tablev28.addCell(new Phrase(tradersList.get(1).getPurchaseValue()));
                        tablev28.addCell(new Phrase(tradersList.get(1).getSalesValue()));
                    } else {
                        tablev28.addCell("2");

                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                    }

                } else if (tradersSize == 3) {
                    if (tradersList.get(0) != null) {
                        tablev28.addCell("1");
                        tablev28.addCell(new Phrase(tradersList.get(0).getCurrentStocks()));
                        tablev28.addCell(new Phrase(tradersList.get(0).getPurchaseValue()));
                        tablev28.addCell(new Phrase(tradersList.get(0).getSalesValue()));
                    } else {
                        tablev28.addCell("1");

                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                    }
                    if (tradersList.get(1) != null) {
                        tablev28.addCell("2");
                        tablev28.addCell(new Phrase(tradersList.get(1).getCurrentStocks()));
                        tablev28.addCell(new Phrase(tradersList.get(1).getPurchaseValue()));
                        tablev28.addCell(new Phrase(tradersList.get(1).getSalesValue()));
                    } else {
                        tablev28.addCell("2");

                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                    }

                    if (tradersList.get(2) != null) {
                        tablev28.addCell("3");
                        tablev28.addCell(new Phrase(tradersList.get(2).getCurrentStocks()));
                        tablev28.addCell(new Phrase(tradersList.get(2).getPurchaseValue()));
                        tablev28.addCell(new Phrase(tradersList.get(2).getSalesValue()));
                    } else {
                        tablev20.addCell("3");

                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                    }
                } else if (tradersSize == 4) {
                    if (tradersList.get(0) != null) {
                        tablev28.addCell("1");
                        tablev28.addCell(new Phrase(tradersList.get(0).getCurrentStocks()));
                        tablev28.addCell(new Phrase(tradersList.get(0).getPurchaseValue()));
                        tablev28.addCell(new Phrase(tradersList.get(0).getSalesValue()));
                    } else {
                        tablev28.addCell("1");

                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                    }
                    if (tradersList.get(1) != null) {
                        tablev28.addCell("2");
                        tablev28.addCell(new Phrase(tradersList.get(1).getCurrentStocks()));
                        tablev28.addCell(new Phrase(tradersList.get(1).getPurchaseValue()));
                        tablev28.addCell(new Phrase(tradersList.get(1).getSalesValue()));
                    } else {
                        tablev28.addCell("2");

                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                    }

                    if (tradersList.get(2) != null) {
                        tablev28.addCell("3");
                        tablev28.addCell(new Phrase(tradersList.get(2).getCurrentStocks()));
                        tablev28.addCell(new Phrase(tradersList.get(2).getPurchaseValue()));
                        tablev28.addCell(new Phrase(tradersList.get(2).getSalesValue()));
                    } else {
                        tablev28.addCell("3");

                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                    }
                    if (tradersList.get(3) != null) {
                        tablev28.addCell("4");
                        tablev28.addCell(new Phrase(tradersList.get(3).getCurrentStocks()));
                        tablev28.addCell(new Phrase(tradersList.get(3).getPurchaseValue()));
                        tablev28.addCell(new Phrase(tradersList.get(3).getSalesValue()));
                    } else {
                        tablev28.addCell("4");

                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                    }

                } else if (tradersSize == 5) {
                    if (tradersList.get(0) != null) {
                        tablev28.addCell("1");
                        tablev28.addCell(new Phrase(tradersList.get(0).getCurrentStocks()));
                        tablev28.addCell(new Phrase(tradersList.get(0).getPurchaseValue()));
                        tablev28.addCell(new Phrase(tradersList.get(0).getSalesValue()));
                    } else {
                        tablev28.addCell("1");

                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                    }
                    if (tradersList.get(1) != null) {
                        tablev28.addCell("2");
                        tablev28.addCell(new Phrase(tradersList.get(1).getCurrentStocks()));
                        tablev28.addCell(new Phrase(tradersList.get(1).getPurchaseValue()));
                        tablev28.addCell(new Phrase(tradersList.get(1).getSalesValue()));
                    } else {
                        tablev28.addCell("2");

                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                    }

                    if (tradersList.get(2) != null) {
                        tablev28.addCell("3");
                        tablev28.addCell(new Phrase(tradersList.get(2).getCurrentStocks()));
                        tablev28.addCell(new Phrase(tradersList.get(2).getPurchaseValue()));
                        tablev28.addCell(new Phrase(tradersList.get(2).getSalesValue()));
                    } else {
                        tablev28.addCell("3");

                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                    }
                    if (tradersList.get(3) != null) {
                        tablev28.addCell("4");
                        tablev28.addCell(new Phrase(tradersList.get(3).getCurrentStocks()));
                        tablev28.addCell(new Phrase(tradersList.get(3).getPurchaseValue()));
                        tablev28.addCell(new Phrase(tradersList.get(3).getSalesValue()));
                    } else {
                        tablev28.addCell("4");

                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                    }
                    if (tradersList.get(4) != null) {
                        tablev28.addCell("5");
                        tablev28.addCell(new Phrase(tradersList.get(4).getCurrentStocks()));
                        tablev28.addCell(new Phrase(tradersList.get(4).getPurchaseValue()));
                        tablev28.addCell(new Phrase(tradersList.get(4).getSalesValue()));
                    } else {
                        tablev28.addCell("5");

                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                    }
                } else if (tradersSize == 6) {
                    if (tradersList.get(0) != null) {
                        tablev28.addCell("1");
                        tablev28.addCell(new Phrase(tradersList.get(0).getCurrentStocks()));
                        tablev28.addCell(new Phrase(tradersList.get(0).getPurchaseValue()));
                        tablev28.addCell(new Phrase(tradersList.get(0).getSalesValue()));
                    } else {
                        tablev28.addCell("1");

                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                    }
                    if (tradersList.get(1) != null) {
                        tablev28.addCell("2");
                        tablev28.addCell(new Phrase(tradersList.get(1).getCurrentStocks()));
                        tablev28.addCell(new Phrase(tradersList.get(1).getPurchaseValue()));
                        tablev28.addCell(new Phrase(tradersList.get(1).getSalesValue()));
                    } else {
                        tablev28.addCell("2");

                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                    }

                    if (tradersList.get(2) != null) {
                        tablev28.addCell("3");
                        tablev28.addCell(new Phrase(tradersList.get(2).getCurrentStocks()));
                        tablev28.addCell(new Phrase(tradersList.get(2).getPurchaseValue()));
                        tablev28.addCell(new Phrase(tradersList.get(2).getSalesValue()));
                    } else {
                        tablev28.addCell("3");

                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                    }
                    if (tradersList.get(3) != null) {
                        tablev28.addCell("4");
                        tablev28.addCell(new Phrase(tradersList.get(3).getCurrentStocks()));
                        tablev28.addCell(new Phrase(tradersList.get(3).getPurchaseValue()));
                        tablev28.addCell(new Phrase(tradersList.get(3).getSalesValue()));
                    } else {
                        tablev28.addCell("4");

                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                    }
                    if (tradersList.get(4) != null) {
                        tablev28.addCell("5");
                        tablev28.addCell(new Phrase(tradersList.get(4).getCurrentStocks()));
                        tablev28.addCell(new Phrase(tradersList.get(4).getPurchaseValue()));
                        tablev28.addCell(new Phrase(tradersList.get(4).getSalesValue()));
                    } else {
                        tablev28.addCell("5");

                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                    }
                    if (tradersList.get(5) != null) {
                        tablev28.addCell("6");
                        tablev28.addCell(new Phrase(tradersList.get(5).getCurrentStocks()));
                        tablev28.addCell(new Phrase(tradersList.get(5).getPurchaseValue()));
                        tablev28.addCell(new Phrase(tradersList.get(5).getSalesValue()));
                    } else {
                        tablev28.addCell("6");

                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                    }
                } else if (tradersSize == 7) {
                    if (tradersList.get(0) != null) {
                        tablev28.addCell("1");
                        tablev28.addCell(new Phrase(tradersList.get(0).getCurrentStocks()));
                        tablev28.addCell(new Phrase(tradersList.get(0).getPurchaseValue()));
                        tablev28.addCell(new Phrase(tradersList.get(0).getSalesValue()));
                    } else {
                        tablev28.addCell("1");

                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                    }
                    if (tradersList.get(1) != null) {
                        tablev28.addCell("2");
                        tablev28.addCell(new Phrase(tradersList.get(1).getCurrentStocks()));
                        tablev28.addCell(new Phrase(tradersList.get(1).getPurchaseValue()));
                        tablev28.addCell(new Phrase(tradersList.get(1).getSalesValue()));
                    } else {
                        tablev28.addCell("2");

                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                    }

                    if (tradersList.get(2) != null) {
                        tablev28.addCell("3");
                        tablev28.addCell(new Phrase(tradersList.get(2).getCurrentStocks()));
                        tablev28.addCell(new Phrase(tradersList.get(2).getPurchaseValue()));
                        tablev28.addCell(new Phrase(tradersList.get(2).getSalesValue()));
                    } else {
                        tablev28.addCell("3");

                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                    }
                    if (tradersList.get(3) != null) {
                        tablev28.addCell("4");
                        tablev28.addCell(new Phrase(tradersList.get(3).getCurrentStocks()));
                        tablev28.addCell(new Phrase(tradersList.get(3).getPurchaseValue()));
                        tablev28.addCell(new Phrase(tradersList.get(3).getSalesValue()));
                    } else {
                        tablev28.addCell("4");

                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                    }
                    if (tradersList.get(4) != null) {
                        tablev28.addCell("5");
                        tablev28.addCell(new Phrase(tradersList.get(4).getCurrentStocks()));
                        tablev28.addCell(new Phrase(tradersList.get(4).getPurchaseValue()));
                        tablev28.addCell(new Phrase(tradersList.get(4).getSalesValue()));
                    } else {
                        tablev28.addCell("5");

                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                    }
                    if (tradersList.get(5) != null) {
                        tablev28.addCell("6");
                        tablev28.addCell(new Phrase(tradersList.get(5).getCurrentStocks()));
                        tablev28.addCell(new Phrase(tradersList.get(5).getPurchaseValue()));
                        tablev28.addCell(new Phrase(tradersList.get(5).getSalesValue()));
                    } else {
                        tablev28.addCell("6");

                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                    }
                    if (tradersList.get(6) != null) {
                        tablev28.addCell("7");
                        tablev28.addCell(new Phrase(tradersList.get(6).getCurrentStocks()));
                        tablev28.addCell(new Phrase(tradersList.get(6).getPurchaseValue()));
                        tablev28.addCell(new Phrase(tradersList.get(6).getSalesValue()));
                    } else {
                        tablev28.addCell("7");

                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                    }
                } else if (tradersSize == 8) {
                    if (tradersList.get(0) != null) {
                        tablev28.addCell("1");
                        tablev28.addCell(new Phrase(tradersList.get(0).getCurrentStocks()));
                        tablev28.addCell(new Phrase(tradersList.get(0).getPurchaseValue()));
                        tablev28.addCell(new Phrase(tradersList.get(0).getSalesValue()));
                    } else {
                        tablev28.addCell("1");

                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                    }
                    if (tradersList.get(1) != null) {
                        tablev28.addCell("2");
                        tablev28.addCell(new Phrase(tradersList.get(1).getCurrentStocks()));
                        tablev28.addCell(new Phrase(tradersList.get(1).getPurchaseValue()));
                        tablev28.addCell(new Phrase(tradersList.get(1).getSalesValue()));
                    } else {
                        tablev20.addCell("2");

                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                    }

                    if (tradersList.get(2) != null) {
                        tablev28.addCell("3");
                        tablev28.addCell(new Phrase(tradersList.get(2).getCurrentStocks()));
                        tablev28.addCell(new Phrase(tradersList.get(2).getPurchaseValue()));
                        tablev28.addCell(new Phrase(tradersList.get(2).getSalesValue()));
                    } else {
                        tablev28.addCell("3");

                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                    }
                    if (tradersList.get(3) != null) {
                        tablev28.addCell("4");
                        tablev28.addCell(new Phrase(tradersList.get(3).getCurrentStocks()));
                        tablev28.addCell(new Phrase(tradersList.get(3).getPurchaseValue()));
                        tablev28.addCell(new Phrase(tradersList.get(3).getSalesValue()));
                    } else {
                        tablev28.addCell("4");

                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                    }
                    if (tradersList.get(4) != null) {
                        tablev28.addCell("5");
                        tablev28.addCell(new Phrase(tradersList.get(4).getCurrentStocks()));
                        tablev28.addCell(new Phrase(tradersList.get(4).getPurchaseValue()));
                        tablev28.addCell(new Phrase(tradersList.get(4).getSalesValue()));
                    } else {
                        tablev28.addCell("5");

                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                    }
                    if (tradersList.get(5) != null) {
                        tablev28.addCell("6");
                        tablev28.addCell(new Phrase(tradersList.get(5).getCurrentStocks()));
                        tablev28.addCell(new Phrase(tradersList.get(5).getPurchaseValue()));
                        tablev28.addCell(new Phrase(tradersList.get(5).getSalesValue()));
                    } else {
                        tablev28.addCell("6");

                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                    }
                    if (tradersList.get(6) != null) {
                        tablev28.addCell("7");
                        tablev28.addCell(new Phrase(tradersList.get(6).getCurrentStocks()));
                        tablev28.addCell(new Phrase(tradersList.get(6).getPurchaseValue()));
                        tablev28.addCell(new Phrase(tradersList.get(6).getSalesValue()));
                    } else {
                        tablev28.addCell("7");

                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                    }
                    if (tradersList.get(7) != null) {
                        tablev28.addCell("8");
                        tablev28.addCell(new Phrase(tradersList.get(7).getCurrentStocks()));
                        tablev28.addCell(new Phrase(tradersList.get(7).getPurchaseValue()));
                        tablev28.addCell(new Phrase(tradersList.get(7).getSalesValue()));
                    } else {
                        tablev28.addCell("8");

                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                        tablev28.addCell(new Phrase(""));
                    }
                }
            }

            document.add(tablev28);

            Paragraph v120 = new Paragraph("For manufacturing units\n\n", canFont);
            v120.setAlignment(Element.ALIGN_LEFT);
            document.add(v120);

            PdfPTable tablev21 = new PdfPTable(3);
            tablev21.setWidthPercentage(100f);

            tablev21.setWidths(new float[]{1, 5, 4});
            tablev21.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev21.addCell(new Phrase("Sl.No.", canFont11));
            tablev21.addCell(new Phrase("Major items", canFont11));
            tablev21.addCell(new Phrase("Sales Value (INR)", canFont11));

            if (manufList != null && !manufList.isEmpty()) {
                int manufListsize = manufList.size();
                if (manufListsize == 1) {
                    if (manufList.get(0) != null) {

                        tablev21.addCell("1");
                        tablev21.addCell(new Phrase(manufList.get(0).getItemName()));
                        tablev21.addCell(new Phrase(manufList.get(0).getSalesValue()));
                    } else {
                        tablev21.addCell("1");
                        tablev21.addCell(" ");
                        tablev21.addCell(" ");

                    }
                }
                if (manufListsize == 2) {
                    if (manufList.get(0) != null) {

                        tablev21.addCell("1");
                        tablev21.addCell(new Phrase(manufList.get(0).getItemName()));
                        tablev21.addCell(new Phrase(manufList.get(0).getSalesValue()));
                    } else {
                        tablev21.addCell("1");
                        tablev21.addCell(" ");
                        tablev21.addCell(" ");

                    }
                    if (manufList != null && manufList.get(1) != null) {
                        tablev21.addCell("2");
                        tablev21.addCell(new Phrase(manufList.get(1).getItemName()));
                        tablev21.addCell(new Phrase(manufList.get(1).getSalesValue()));

                    } else {
                        tablev21.addCell("2");
                        tablev21.addCell(" ");
                        tablev21.addCell(" ");

                    }

                }
                if (manufListsize == 3) {
                    if (manufList.get(0) != null) {

                        tablev21.addCell("1");
                        tablev21.addCell(new Phrase(manufList.get(0).getItemName()));
                        tablev21.addCell(new Phrase(manufList.get(0).getSalesValue()));
                    } else {
                        tablev21.addCell("1");
                        tablev21.addCell(" ");
                        tablev21.addCell(" ");

                    }
                    if (manufList != null && manufList.get(1) != null) {
                        tablev21.addCell("2");
                        tablev21.addCell(new Phrase(manufList.get(1).getItemName()));
                        tablev21.addCell(new Phrase(manufList.get(1).getSalesValue()));

                    } else {
                        tablev21.addCell("2");
                        tablev21.addCell(" ");
                        tablev21.addCell(" ");

                    }
                    if (manufList != null && manufList.get(2) != null) {

                        tablev21.addCell("3");
                        tablev21.addCell(new Phrase(manufList.get(2).getItemName()));
                        tablev21.addCell(new Phrase(manufList.get(2).getSalesValue()));
                    } else {
                        tablev21.addCell("3");
                        tablev21.addCell(" ");
                        tablev21.addCell(" ");

                    }
                }
                if (manufListsize == 4) {
                    if (manufList.get(0) != null) {

                        tablev21.addCell("1");
                        tablev21.addCell(new Phrase(manufList.get(0).getItemName()));
                        tablev21.addCell(new Phrase(manufList.get(0).getSalesValue()));
                    } else {
                        tablev21.addCell("1");
                        tablev21.addCell(" ");
                        tablev21.addCell(" ");

                    }
                    if (manufList != null && manufList.get(1) != null) {
                        tablev21.addCell("2");
                        tablev21.addCell(new Phrase(manufList.get(1).getItemName()));
                        tablev21.addCell(new Phrase(manufList.get(1).getSalesValue()));

                    } else {
                        tablev21.addCell("2");
                        tablev21.addCell(" ");
                        tablev21.addCell(" ");

                    }
                    if (manufList != null && manufList.get(2) != null) {

                        tablev21.addCell("3");
                        tablev21.addCell(new Phrase(manufList.get(2).getItemName()));
                        tablev21.addCell(new Phrase(manufList.get(2).getSalesValue()));
                    } else {
                        tablev21.addCell("3");
                        tablev21.addCell(" ");
                        tablev21.addCell(" ");

                    }
                    if (manufList != null && manufList.get(3) != null) {

                        tablev21.addCell("4");
                        tablev21.addCell(new Phrase(manufList.get(3).getItemName()));
                        tablev21.addCell(new Phrase(manufList.get(3).getSalesValue()));
                    } else {
                        tablev21.addCell("4");
                        tablev21.addCell(" ");
                        tablev21.addCell(" ");

                    }

                }

            }

            document.add(tablev21);

            Paragraph v121 = new Paragraph("Details of movable assets in the enterprise ? for all units\n\n", canFont);
            v121.setAlignment(Element.ALIGN_LEFT);
            document.add(v121);

            PdfPTable tablev30 = new PdfPTable(3);
            tablev30.setWidthPercentage(100f);

            tablev30.setWidths(new float[]{1, 5, 4});
            tablev30.setHorizontalAlignment(Element.ALIGN_CENTER);

            tablev30.addCell(new Phrase("Sl.No.", canFont11));
            tablev30.addCell(new Phrase("Assets/ Equipment", canFont11));
            tablev30.addCell(new Phrase("Estimated market value (INR)", canFont11));

            if (movableList != null && !movableList.isEmpty()) {
                int movableListsize = movableList.size();
                if (movableListsize == 1) {
                    if (movableList.get(0) != null) {

                        tablev30.addCell("1");
                        tablev30.addCell(new Phrase(movableList.get(0).getAssetsOrEquipment()));
                        tablev30.addCell(new Phrase(movableList.get(0).getEstimatedMarketValue()));
                    } else {
                        tablev30.addCell("1");
                        tablev30.addCell(" ");
                        tablev30.addCell(" ");
                    }

                } else if (movableListsize == 2) {
                    if (movableList.get(0) != null) {

                        tablev30.addCell("1");
                        tablev30.addCell(new Phrase(movableList.get(0).getAssetsOrEquipment()));
                        tablev30.addCell(new Phrase(movableList.get(0).getEstimatedMarketValue()));
                    } else {
                        tablev30.addCell("1");
                        tablev30.addCell(" ");
                        tablev30.addCell(" ");
                    }
                    if (movableList != null && movableList.get(1) != null) {
                        tablev30.addCell("2");
                        tablev30.addCell(new Phrase(movableList.get(1).getAssetsOrEquipment()));
                        tablev30.addCell(new Phrase(movableList.get(1).getEstimatedMarketValue()));
                    } else {
                        tablev30.addCell("2");
                        tablev30.addCell(" ");
                        tablev30.addCell(" ");
                    }

                } else if (movableListsize == 3) {
                    if (movableList.get(0) != null) {

                        tablev30.addCell("1");
                        tablev30.addCell(new Phrase(movableList.get(0).getAssetsOrEquipment()));
                        tablev30.addCell(new Phrase(movableList.get(0).getEstimatedMarketValue()));
                    } else {
                        tablev30.addCell("1");
                        tablev30.addCell(" ");
                        tablev30.addCell(" ");
                    }
                    if (movableList != null && movableList.get(1) != null) {
                        tablev30.addCell("2");
                        tablev30.addCell(new Phrase(movableList.get(1).getAssetsOrEquipment()));
                        tablev30.addCell(new Phrase(movableList.get(1).getEstimatedMarketValue()));
                    } else {
                        tablev30.addCell("2");
                        tablev30.addCell(" ");
                        tablev30.addCell(" ");
                    }
                    if (movableList != null && movableList.get(2) != null) {
                        tablev30.addCell("3");
                        tablev30.addCell(new Phrase(movableList.get(2).getAssetsOrEquipment()));
                        tablev30.addCell(new Phrase(movableList.get(2).getEstimatedMarketValue()));
                    } else {
                        tablev30.addCell("3");
                        tablev30.addCell(" ");
                        tablev30.addCell(" ");
                    }

                } else if (movableListsize == 4) {
                    if (movableList.get(0) != null) {

                        tablev30.addCell("1");
                        tablev30.addCell(new Phrase(movableList.get(0).getAssetsOrEquipment()));
                        tablev30.addCell(new Phrase(movableList.get(0).getEstimatedMarketValue()));
                    } else {
                        tablev30.addCell("1");
                        tablev30.addCell(" ");
                        tablev30.addCell(" ");
                    }
                    if (movableList != null && movableList.get(1) != null) {
                        tablev30.addCell("2");
                        tablev30.addCell(new Phrase(movableList.get(1).getAssetsOrEquipment()));
                        tablev30.addCell(new Phrase(movableList.get(1).getEstimatedMarketValue()));
                    } else {
                        tablev30.addCell("2");
                        tablev30.addCell(" ");
                        tablev30.addCell(" ");
                    }
                    if (movableList != null && movableList.get(2) != null) {
                        tablev30.addCell("3");
                        tablev30.addCell(new Phrase(movableList.get(2).getAssetsOrEquipment()));
                        tablev30.addCell(new Phrase(movableList.get(2).getEstimatedMarketValue()));
                    } else {
                        tablev30.addCell("3");
                        tablev30.addCell(" ");
                        tablev30.addCell(" ");
                    }
                    if (movableList != null && movableList.get(3) != null) {
                        tablev30.addCell("4");
                        tablev30.addCell(new Phrase(movableList.get(3).getAssetsOrEquipment()));
                        tablev30.addCell(new Phrase(movableList.get(3).getEstimatedMarketValue()));
                    } else {
                        tablev30.addCell("4");
                        tablev30.addCell(" ");
                        tablev30.addCell(" ");
                    }
                }

            }

            document.add(tablev30);

            //Page-2 start##################################################
        } catch (FileNotFoundException fnf) {
            logger.error("Error:.....!!! " + fnf.getMessage());
        } catch (DocumentException de) {
            logger.error("Error:.....!!! " + de.getMessage());
        } catch (IOException ex) {
            logger.error("Error:.....!!! " + ex.getMessage());
        }
        document.close();

        logger.debug("***********Ended createPdf()***********");
        return subfilepath;
    }

    public Chunk underLine(String data) {
        Paragraph pp9 = new Paragraph();
        pp9.setAlignment(Element.ALIGN_JUSTIFIED);
        Chunk underline1 = new Chunk(data, new Font(Font.FontFamily.TIMES_ROMAN, 10, Font.NORMAL));
        underline1.setUnderline(0.1f, -2f);
        pp9.add(underline1);
        return underline1;
    }

    public String ConverttoDate(String date) {
        System.out.println("Date to Convert::::::::::   " + date);
        String date1 = "";
        String pattern = "dd-MM-yyyy";
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
        if (date != "null" && date.equalsIgnoreCase("null")) {
            date1 = simpleDateFormat.format(date);
        }
        //System.out.println(date);
        return date1;
    }
}
