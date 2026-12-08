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
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.ResourceBundle;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import javax.imageio.IIOException;
import javax.imageio.ImageIO;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.commons.io.IOUtils;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

/**
 *
 * @author abhilashd
 */
public class DownloadAllFxAppraisalDocuments extends org.apache.struts.action.Action {

    private static final String RESPONSE = "response";

    private Logger logger = Logger.getLogger(DownloadAllFxAppraisalDocuments.class);

    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info("##############-- DownloadAllFxAppraisalDocuments --##############");
        String loginId = null;
        String password = null;
        String designation = null;
        HibernateDAO hDao = null;
        String image = request.getParameter("pdf");
        String imageArry[] = image.split("-");
        String imagesMainDirectory = null;
        String imagesSubDirectory = "";
        String pdfPath = null;
        String pdfFile = "";
        String finalResp = "";
        File f = null;
        String foldertozip = "";
        OutputStream out = response.getOutputStream();
        response.setContentType("application/zip");
        String fileNotFountPath = request.getServletContext().getRealPath("/WEB-INF") + "/images/404.jpg";
        String accessDeniedPath = request.getServletContext().getRealPath("/WEB-INF") + "/images/access_denied.png";
        String errorPath = request.getServletContext().getRealPath("/WEB-INF") + "/images/error.jpg";
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        try {
            try {

                try {
                    ResourceBundle rb = ResourceBundleObject.getInstance();
                    imagesMainDirectory = rb.getString("UBI_Images_Directory");
                } catch (Exception e) {
                    e.printStackTrace();
                }
                imagesMainDirectory += File.separator;
                for (int i = 0; i < imageArry.length; i++) {
                    imagesSubDirectory += imageArry[i] + File.separator;
                }
                imagesSubDirectory = imagesSubDirectory.substring(0, imagesSubDirectory.length() - 1);
                pdfPath = imagesMainDirectory + imagesSubDirectory;
                foldertozip = imagesMainDirectory + imagesSubDirectory + ".zip";
                logger.info("imagesDirectory=" + pdfPath);
                System.out.println("imagesDirectory=" + pdfPath);
                loginId = Base64Coder.decodeString(request.getHeader(UBILoanOriginationConstants.LOGINID));
                password = Base64Coder.decodeString(request.getHeader(UBILoanOriginationConstants.PASSWORD));
                designation = Base64Coder.decodeString(request.getHeader(UBILoanOriginationConstants.LOGINDESIGNATION));

                logger.info("loginId=" + loginId);
                if (loginId == null || password == null || designation == null) {
                    finalResp = xmlGen.response("S5", "Parameter Missing");
                    f = new File(accessDeniedPath);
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
                        f = new File(accessDeniedPath);
                        BufferedImage bi = ImageIO.read(f);
                        ImageIO.write(bi, "jpg", out);
                        out.close();
                        return mapping.findForward("");
                    }
                } else if ("HOLC".equalsIgnoreCase(designation)) {
                    HOLCValidator validator = new HOLCValidator();
                    if (!validator.validateHOLCProfile(Integer.parseInt(loginId), password, designation)) {
                        logger.info(validator.getReason());
                        finalResp = xmlGen.response(validator.getStatus(), validator.getReason());
                        f = new File(accessDeniedPath);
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
                        f = new File(accessDeniedPath);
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
                byte[] buffer = new byte[1024];
                ByteArrayOutputStream bos = new ByteArrayOutputStream();
//                FileOutputStream fos = new FileOutputStream(foldertozip);
                ZipOutputStream zos = new ZipOutputStream(bos);
                f = new File(pdfPath);
                if (f.exists()) {
                    File[] files = f.listFiles();
                    for (int i = 0; i < files.length; i++) {
                        if (!files[i].isDirectory()) {
                            System.out.println("Adding file: " + files[i].getName());
                            FileInputStream fis = new FileInputStream(files[i]);
                            // begin writing a new ZIP entry, positions the stream to the start of the entry data
                            zos.putNextEntry(new ZipEntry(files[i].getName()));
                            int length;
                            while ((length = fis.read(buffer)) > 0) {
                                zos.write(buffer, 0, length);
                            }
                            zos.closeEntry();
                            // close the InputStream
                            fis.close();
                        }
                    }
                } else {
                    logger.info("Folder Directory not found..........");
                    System.out.println("ABBBBBBBBBBBBBBB    " + imagesSubDirectory);
                }
                zos.close();
                bos.close();
//                FileInputStream fis = new FileInputStream(f);
                byte bytes[] = bos.toByteArray();
                out.write(bytes);
                out.close();
            } catch (IIOException iioe) {
                iioe.printStackTrace();
                f = new File(fileNotFountPath);
                BufferedImage bi = ImageIO.read(f);
                ImageIO.write(bi, "jpg", out);
                out.close();
                return mapping.findForward("");
            } catch (Exception e) {
                e.printStackTrace();
                finalResp = xmlGen.response("S5", "Unable to parse request");
                f = new File(errorPath);
                BufferedImage bi = ImageIO.read(f);
                ImageIO.write(bi, "jpg", out);
                out.close();
                return mapping.findForward("");
            }
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.response("S5", "Unable to process request");
            f = new File(errorPath);
            BufferedImage bi = ImageIO.read(f);
            ImageIO.write(bi, "jpg", out);
            out.close();
            return mapping.findForward("");
        } finally {
            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }

    }
}
