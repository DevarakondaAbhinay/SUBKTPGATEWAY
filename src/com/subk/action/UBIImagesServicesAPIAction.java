/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.CSCProfileDao;
import com.subk.dao.HibernateDAO;
import com.subk.form.FieldStaffLoginForm;
import com.subk.util.MyException;
import com.subk.util.UBILoanOriginationConstants;
import com.subk.validator.FieldStaffValidator;
import com.subk.validator.HOLCValidator;
import com.subk.xml.XMLGenerate;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.util.ResourceBundleObject;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.OutputStream;
import java.util.ResourceBundle;
import javax.imageio.IIOException;
import javax.imageio.ImageIO;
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
public class UBIImagesServicesAPIAction extends org.apache.struts.action.Action{
    
    private static final String RESPONSE = "response";
    
    private Logger logger = Logger.getLogger(UBIImagesServicesAPIAction.class);
    
    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info("##############-- UBIImagesServicesAPIAction --##############");
        String loginId = null;
        String password = null;
        String designation = null;
        String imageType=null;
        HibernateDAO hDao = null;
        String image=request.getParameter("image");
        String imageArry[]=image.split("-");
        String imagesMainDirectory=null;
        String imagesSubDirectory="";
        String imagePath=null;
        String imageFile="";
        String finalResp = "";
        File f=null;
        OutputStream out = response.getOutputStream();
        response.setContentType("image/jpeg");
        String fileNotFountPath=request.getServletContext().getRealPath("/WEB-INF")+"/images/404.jpg";
        String accessDeniedPath=request.getServletContext().getRealPath("/WEB-INF")+"/images/access_denied.png";
        String errorPath=request.getServletContext().getRealPath("/WEB-INF")+"/images/error.jpg";
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        try{
            try {
               
                try{
                    ResourceBundle rb = ResourceBundleObject.getInstance();
                     imagesMainDirectory = rb.getString("UBI_Images_Directory");
                }catch(Exception e){
                        e.printStackTrace();
                }
                imagesMainDirectory+=File.separator;
                for(int i=0;i<imageArry.length-1;i++)
                   imagesSubDirectory+=imageArry[i]+File.separator;
                imagesSubDirectory=imagesSubDirectory.substring(0, imagesSubDirectory.length() - 1);
                imageFile=imageArry[imageArry.length-1];
                imagePath=imagesMainDirectory+imagesSubDirectory+File.separator+imageFile;
                logger.info("imagesDirectory="+imagePath);
                loginId=Base64Coder.decodeString(request.getHeader(UBILoanOriginationConstants.LOGINID));
                password=Base64Coder.decodeString(request.getHeader(UBILoanOriginationConstants.PASSWORD));
                designation = Base64Coder.decodeString(request.getHeader(UBILoanOriginationConstants.LOGINDESIGNATION));
                imageType=request.getHeader("ImageType");
                if(imageType!=null&&imageType.trim()!="")
                    imageType=Base64Coder.decodeString(request.getHeader("ImageType"));
                logger.info("loginId="+loginId);
                logger.info("designation="+designation);
                logger.info("imageType="+imageType);
                if (loginId == null || password == null || designation == null ) {
                    finalResp = xmlGen.response("S5", "Parameter Missing");
                    f=new File(accessDeniedPath);
                    BufferedImage bi = ImageIO.read(f);
                    ImageIO.write(bi, "jpg", out);
                    out.close();
                    return mapping.findForward("");
                }
//
//
                if (designation == null || designation.equalsIgnoreCase("BC")) {
                    designation = "BC";
                    CSCProfileDao loginDao = new CSCProfileDao(loginId, password);
                    if (!loginDao.isUserExist()) {
                        logger.info("User not found");
                        logger.info(loginDao.getReason());
                        finalResp = xmlGen.response("S5", loginDao.getReason());
                        f=new File(accessDeniedPath);
                        BufferedImage bi = ImageIO.read(f);
                        ImageIO.write(bi, "jpg", out);
                        out.close();
                        return mapping.findForward("");
                    }
                }else if("HOLC".equalsIgnoreCase(designation)){
                    HOLCValidator validator=new HOLCValidator();
                    if (!validator.validateHOLCProfile(Integer.parseInt(loginId), password, designation)) {
                        logger.info(validator.getReason());
                        finalResp = xmlGen.response(validator.getStatus(), validator.getReason());
                        f=new File(accessDeniedPath);
                        BufferedImage bi = ImageIO.read(f);
                        ImageIO.write(bi, "jpg", out);
                        out.close();
                        return mapping.findForward("");
                    }
                } else {
                    FieldStaffValidator staffVal = new FieldStaffValidator();
                    if (!staffVal.validateFieldStaffProfile(loginId, password)) {
                        logger.info(staffVal.getReason());
                        finalResp = xmlGen.response("S5", staffVal.getReason());
                        f=new File(accessDeniedPath);
                        BufferedImage bi = ImageIO.read(f);
                        ImageIO.write(bi, "jpg", out);
                        out.close();
                        return mapping.findForward("");
                    }

                    hDao = new HibernateDAO();
                    FieldStaffLoginForm staffObj = (FieldStaffLoginForm) hDao.loadObject(FieldStaffLoginForm.class, Integer.valueOf(loginId));
                    designation = staffObj.getDesignation();
                    logger.info("Staff designation:" + designation);

                }
                if("Thumb".equalsIgnoreCase(imageType)){
                    String fileParts[]=imageFile.split("\\.");
                    f=new File(imagesMainDirectory+imagesSubDirectory+File.separator+fileParts[0]+"_Thumb."+fileParts[1]);
                }
                else
                    f=new File(imagePath);
                BufferedImage bi = ImageIO.read(f);
		ImageIO.write(bi, "jpg", out);
		out.close();

                
            }catch (IIOException iioe){
                iioe.printStackTrace();
                f=new File(fileNotFountPath);
                BufferedImage bi = ImageIO.read(f);
                ImageIO.write(bi, "jpg", out);
                out.close();
                return mapping.findForward("");
            }
            catch (Exception e) {
                e.printStackTrace();
                finalResp = xmlGen.response("S5", "Unable to parse request");
                f=new File(errorPath);
                BufferedImage bi = ImageIO.read(f);
                ImageIO.write(bi, "jpg", out);
                out.close();
                return mapping.findForward("");
            }
           // out.print(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.response("S5", "Unable to process request");
            f=new File(errorPath);
            BufferedImage bi = ImageIO.read(f);
            ImageIO.write(bi, "jpg", out);
            out.close();
            return mapping.findForward("");
        } finally {
//            if (histDao != null) {
//                histDao.closeDBConnections();
//            }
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
