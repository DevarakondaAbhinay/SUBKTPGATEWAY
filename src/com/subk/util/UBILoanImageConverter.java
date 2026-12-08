/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.form.CreditBureauData;
import com.subk.form.FXAppraisalForm;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.util.ResourceBundleObject;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ResourceBundle;
import javax.imageio.ImageIO;
import org.apache.log4j.Logger;

/**
 *
 * @author suresh
 */
public class UBILoanImageConverter {
    private Logger logger = Logger.getLogger(UBILoanImageConverter.class);
    public boolean createFiles(FXAppraisalForm appraisalForm,String solId){
        String imagesMainDirectory=null;
        String imagesSubDirectory="";
        String imagesIP=null;
        try{
        ResourceBundle rb = ResourceBundleObject.getInstance();
         imagesMainDirectory = rb.getString("UBI_Images_Directory");
         imagesIP = rb.getString("UBI_Images_IP");
        }catch(Exception e){
            e.printStackTrace();
        }
        
        imagesMainDirectory+=File.separator;
        imagesSubDirectory+=solId;
        if (!createDirectory(imagesMainDirectory+imagesSubDirectory)) {
            return false;
        }
        imagesSubDirectory+=File.separator+appraisalForm.getApplicationId();
        if (!createDirectory(imagesMainDirectory+imagesSubDirectory)) {
            return false;
        }
        
        appraisalForm.setHousePowerBillPhoto(createFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"HousePowerBillPhoto.jpg",imagesIP,appraisalForm.getHousePowerBillPhoto()));
        appraisalForm.setShopPowerBillPhoto(createFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"ShopPowerBillPhoto.jpg",imagesIP,appraisalForm.getShopPowerBillPhoto()));
        appraisalForm.setRentAgreementPhoto1(createFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"RentAgreementPhoto1.jpg",imagesIP,appraisalForm.getRentAgreementPhoto1()));
        appraisalForm.setRentAgreementPhoto2(createFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"RentAgreementPhoto2.jpg",imagesIP,appraisalForm.getRentAgreementPhoto2()));
        appraisalForm.setShopLicencePhoto(createFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"ShopLicencePhoto.jpg",imagesIP,appraisalForm.getShopLicencePhoto()));
        appraisalForm.setInsidePicture1(createFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"InsidePicture1.jpg",imagesIP,appraisalForm.getInsidePicture1()));
        appraisalForm.setInsidePicture2(createFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"InsidePicture2.jpg",imagesIP,appraisalForm.getInsidePicture2()));
        appraisalForm.setOutsidePicture1(createFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"OutsidePicture1.jpg",imagesIP,appraisalForm.getOutsidePicture1()));
        appraisalForm.setOutsidePicture2(createFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"OutsidePicture2.jpg",imagesIP,appraisalForm.getOutsidePicture2()));
        appraisalForm.setPurchaseBillPhoto1(createFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"PurchaseBillPhoto1.jpg",imagesIP,appraisalForm.getPurchaseBillPhoto1()));
        appraisalForm.setPurchaseBillPhoto2(createFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"PurchaseBillPhoto2.jpg",imagesIP,appraisalForm.getPurchaseBillPhoto2()));
        appraisalForm.setSalesBillPhoto1(createFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"SalesBillPhoto1.jpg",imagesIP,appraisalForm.getSalesBillPhoto1()));
        appraisalForm.setSalesBillPhoto2(createFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"SalesBillPhoto2.jpg",imagesIP,appraisalForm.getSalesBillPhoto2()));
        appraisalForm.setGuarantorPhoto(createFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"GuarantorPhoto.jpg",imagesIP,appraisalForm.getGuarantorPhoto()));
        appraisalForm.setGuarantorIDProofUpload(createFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"GuarantorIDProofUpload.jpg",imagesIP,appraisalForm.getGuarantorIDProofUpload()));
        appraisalForm.setGuarantorAddressProofUpload(createFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"GuarantorAddressProofUpload.jpg",imagesIP,appraisalForm.getGuarantorAddressProofUpload()));
        appraisalForm.setGuarantorAadharBackUpload(createFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"GuarantorAadharBackUpload.jpg",imagesIP,appraisalForm.getGuarantorAadharBackUpload()));
        appraisalForm.setGuarantorIncomeOrAssertUpload(createFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"GuarantorIncomeOrAssertUpload.jpg",imagesIP,appraisalForm.getGuarantorIncomeOrAssertUpload()));
        appraisalForm.setApplicantPhoto(createFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"ApplicantPhoto.jpg",imagesIP,appraisalForm.getApplicantPhoto()));
        appraisalForm.setHousePhoto(createFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"HousePhoto.jpg",imagesIP,appraisalForm.getHousePhoto()));
        
        appraisalForm.setIDProofUpload(createFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"IDProofUpload.jpg",imagesIP,appraisalForm.getIDProofUpload()));
        appraisalForm.setAddressProofUpload(createFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"AddressProofUpload.jpg",imagesIP,appraisalForm.getAddressProofUpload()));
        
        appraisalForm.setGuarantorIdCardUpload(createFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"GuarantorIdCardUpload.jpg",imagesIP,appraisalForm.getGuarantorIdCardUpload()));
        appraisalForm.setGuarantorITRLastYear1Upload(createPdfFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"GuarantorITRLastYear1Upload.pdf",imagesIP,appraisalForm.getGuarantorITRLastYear1Upload()));
        appraisalForm.setGuarantorITRLastYear2Upload(createPdfFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"GuarantorITRLastYear2Upload.pdf",imagesIP,appraisalForm.getGuarantorITRLastYear2Upload()));
        
        appraisalForm.setGuarantorBankStatementUpload(createPdfFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"GuarantorBankStatementUpload.pdf",imagesIP,appraisalForm.getGuarantorBankStatementUpload()));
        appraisalForm.setGuarantorCibilUpload(createPdfFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"GuarantorCibilUpload.pdf",imagesIP,appraisalForm.getGuarantorCibilUpload()));
        
        
        appraisalForm.setApplicant_ITRfy_1upload(createPdfFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"Applicant_ITRfy_1upload.pdf",imagesIP,appraisalForm.getApplicant_ITRfy_1upload()));
        appraisalForm.setApplicant_ITRfy_2upload(createPdfFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"Applicant_ITRfy_2upload.pdf",imagesIP,appraisalForm.getApplicant_ITRfy_2upload()));
        appraisalForm.setApplicant_ITRfy_3upload(createPdfFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"Applicant_ITRfy_3upload.pdf",imagesIP,appraisalForm.getApplicant_ITRfy_3upload()));
        return true;
    }
    public boolean updateGuarantorFiles(FXAppraisalForm appraisalForm,String solId){
        String imagesMainDirectory=null;
        String imagesSubDirectory="";
        String imagesIP=null;
        try{
        ResourceBundle rb = ResourceBundleObject.getInstance();
         imagesMainDirectory = rb.getString("UBI_Images_Directory");
         imagesIP = rb.getString("UBI_Images_IP");
        }catch(Exception e){
            e.printStackTrace();
        }
        
        imagesMainDirectory+=File.separator;
        imagesSubDirectory+=solId;
        if (!createDirectory(imagesMainDirectory+imagesSubDirectory)) {
            return false;
        }
        imagesSubDirectory+=File.separator+appraisalForm.getApplicationId();
        if (!createDirectory(imagesMainDirectory+imagesSubDirectory)) {
            return false;
        }
        
        
        appraisalForm.setGuarantorPhoto(createFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"GuarantorPhoto.jpg",imagesIP,appraisalForm.getGuarantorPhoto()));
        appraisalForm.setGuarantorIDProofUpload(createFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"GuarantorIDProofUpload.jpg",imagesIP,appraisalForm.getGuarantorIDProofUpload()));
        appraisalForm.setGuarantorAddressProofUpload(createFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"GuarantorAddressProofUpload.jpg",imagesIP,appraisalForm.getGuarantorAddressProofUpload()));
        appraisalForm.setGuarantorAadharBackUpload(createFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"GuarantorAadharBackUpload.jpg",imagesIP,appraisalForm.getGuarantorAadharBackUpload()));
        appraisalForm.setGuarantorIncomeOrAssertUpload(createFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"GuarantorIncomeOrAssertUpload.jpg",imagesIP,appraisalForm.getGuarantorIncomeOrAssertUpload()));
        
        appraisalForm.setGuarantorIdCardUpload(createFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"GuarantorIdCardUpload.jpg",imagesIP,appraisalForm.getGuarantorIdCardUpload()));
        appraisalForm.setGuarantorITRLastYear1Upload(createPdfFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"GuarantorITRLastYear1Upload.pdf",imagesIP,appraisalForm.getGuarantorITRLastYear1Upload()));
        appraisalForm.setGuarantorITRLastYear2Upload(createPdfFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"GuarantorITRLastYear2Upload.pdf",imagesIP,appraisalForm.getGuarantorITRLastYear2Upload()));
        
        appraisalForm.setGuarantorBankStatementUpload(createPdfFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"GuarantorBankStatementUpload.pdf",imagesIP,appraisalForm.getGuarantorBankStatementUpload()));
        appraisalForm.setGuarantorCibilUpload(createPdfFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"GuarantorCibilUpload.pdf",imagesIP,appraisalForm.getGuarantorCibilUpload()));
        return true;
    }
    public boolean createCreditBureauKYCFiles(CreditBureauData cbData,String solId,String customerType){
        String imagesMainDirectory=null;
        String imagesSubDirectory="";
        String imagesIP=null;
        try{
        ResourceBundle rb = ResourceBundleObject.getInstance();
         imagesMainDirectory = rb.getString("UBI_Images_Directory");
         imagesIP = rb.getString("UBI_Images_IP");
        }catch(Exception e){
            e.printStackTrace();
        }
        
        imagesMainDirectory+=File.separator;
        imagesSubDirectory+=solId;
        if (!createDirectory(imagesMainDirectory+imagesSubDirectory)) {
            return false;
        }
        if(UBILoanConstants.GuarantorType.Guarantor.toString().equalsIgnoreCase(customerType)||
                UBILoanConstants.GuarantorType.Coapplicant.toString().equalsIgnoreCase(customerType)){
            imagesSubDirectory+=File.separator+cbData.getApplicationId();
            if (!createDirectory(imagesMainDirectory+imagesSubDirectory)) {
                return false;
            }
            imagesSubDirectory+=File.separator+cbData.getAadharNumber();
            if (!createDirectory(imagesMainDirectory+imagesSubDirectory)) {
                return false;
            }
        }
        else{
            imagesSubDirectory+=File.separator+cbData.getCbId();
            if (!createDirectory(imagesMainDirectory+imagesSubDirectory)) {
                return false;
            }
        }
        cbData.setKycUpload1(createFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"KycUpload1.jpg",imagesIP,cbData.getKycUpload1()));
        cbData.setKycUpload2(createFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"KycUpload2.jpg",imagesIP,cbData.getKycUpload2()));
        cbData.setCibilConcernFormUpload(createFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"CibilConcernFormUpload.jpg",imagesIP,cbData.getCibilConcernFormUpload()));
        cbData.setAadharFrontUpload(createFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"AadharFrontUpload.jpg",imagesIP,cbData.getAadharFrontUpload()));
        cbData.setAadharBackUpload(createFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"AadharBackUpload.jpg",imagesIP,cbData.getAadharBackUpload()));
        
        return true;
    }
    public boolean createCreditBureauPDFFiles(CreditBureauData cbData,String solId){
        String imagesMainDirectory=null;
        String imagesSubDirectory="";
        String imagesIP=null;
        try{
        ResourceBundle rb = ResourceBundleObject.getInstance();
         imagesMainDirectory = rb.getString("UBI_Images_Directory");
         imagesIP = rb.getString("UBI_Images_IP");
        }catch(Exception e){
            e.printStackTrace();
        }
        
        imagesMainDirectory+=File.separator;
        imagesSubDirectory+=solId;
        if (!createDirectory(imagesMainDirectory+imagesSubDirectory)) {
            return false;
        }
        if(UBILoanConstants.GuarantorType.Guarantor.toString().equalsIgnoreCase(cbData.getCustomerType())||
                UBILoanConstants.GuarantorType.Coapplicant.toString().equalsIgnoreCase(cbData.getCustomerType())){
            imagesSubDirectory+=File.separator+cbData.getApplicationId();
            if (!createDirectory(imagesMainDirectory+imagesSubDirectory)) {
                return false;
            }
            imagesSubDirectory+=File.separator+cbData.getAadharNumber();
            if (!createDirectory(imagesMainDirectory+imagesSubDirectory)) {
                return false;
            }
        }
        else{
            imagesSubDirectory+=File.separator+cbData.getCbId();
            if (!createDirectory(imagesMainDirectory+imagesSubDirectory)) {
                return false;
            }
        }
        
        cbData.setCibilReportUpload(createPdfFileAndReturnPath(imagesMainDirectory,imagesSubDirectory,"CibilReportUpload.pdf",imagesIP,cbData.getCibilReportUpload()));
        
        return true;
    }
    public boolean createDirectory(String dirPath){
        File applicationIdDir = new File(dirPath);
        if (!applicationIdDir.exists()) {
            try{
                applicationIdDir.mkdir();
            } 
            catch(Exception e){
                //handle it
                e.printStackTrace();
                return false;
            }        
        }
        return true;
    }   
    public String createFileAndReturnPath(String imagesMainDirectory,String imagesSubDirectory,String file,String imagesIP,String data){
        try {
                if(data!=null){
                    if(data.substring(0, 4).equalsIgnoreCase("http"))
                        return data;
                    else{
                        new FileOutputStream(imagesMainDirectory+imagesSubDirectory+File.separator+file).write(Base64Coder.decode(data));
                        createThumbnailImage(imagesMainDirectory,imagesSubDirectory,file);
                    }
                }    
                else
                    return null;
        }
        catch(Exception e){
            e.printStackTrace();
            return null;
        }
        //Windows
        //String imagesSubDirectories[]=imagesSubDirectory.split("\\\\");
        //Linux
        String imagesSubDirectories[]=imagesSubDirectory.split(File.separator);
        String image="";
        for(int i=0;i<imagesSubDirectories.length;i++)
            image+=imagesSubDirectories[i]+"-";
        image+=file;
        logger.info("image="+image);
        return "http://"+imagesIP+"/SUBKTPGATEWAY/ubiImagesServicesAPI.do?image="+image;
    }
    public String createPdfFileAndReturnPath(String imagesMainDirectory,String imagesSubDirectory,String file,String imagesIP,String data){
        try {
                if(data!=null){
                    if(data.substring(0, 4).equalsIgnoreCase("http"))
                        return data;
                    else
                        new FileOutputStream(imagesMainDirectory+imagesSubDirectory+File.separator+file).write(Base64Coder.decode(data));
                }else
                    return null;
        }
        catch(Exception e){
            e.printStackTrace();
            return null;
        }
        //Windows
        //String imagesSubDirectories[]=imagesSubDirectory.split("\\\\");
//        Linux
        String imagesSubDirectories[]=imagesSubDirectory.split(File.separator);
        String pdf="";
        for(int i=0;i<imagesSubDirectories.length;i++)
            pdf+=imagesSubDirectories[i]+"-";
        pdf+=file;
        return "http://"+imagesIP+"/SUBKTPGATEWAY/ubiPdfServicesAPI.do?pdf="+pdf;
    }
    public  void createThumbnailImage(String imagesMainDirectory,String imagesSubDirectory,String filePath){
        try {
            
            String fileParts[]=filePath.split("\\.");
            BufferedImage img = ImageIO.read(new File(imagesMainDirectory+imagesSubDirectory+File.separator+filePath));
            BufferedImage scaledImg = Scalr.resize(img,Scalr.Method.QUALITY, 150, 200, Scalr.OP_ANTIALIAS);
            ImageIO.write(scaledImg, "jpeg", new File(imagesMainDirectory+imagesSubDirectory+File.separator+fileParts[0]+"_Thumb."+fileParts[1]));
                


        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

    }
}
