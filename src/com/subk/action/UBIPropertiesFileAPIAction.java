/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.CSCProfileDao;
import com.subk.dao.HibernateDAO;
import com.subk.form.FieldStaffLoginForm;
import com.subk.util.MyException;
import com.subk.util.ParseInputStream;
import com.subk.util.ResourceBundleObjectForUBI;
import com.subk.util.UBILoanOriginationConstants;
import com.subk.validator.FieldStaffValidator;
import com.subk.xml.XMLGenerate;
import com.uniphore.base64Coder.Base64Coder;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.HashMap;
import java.util.MissingResourceException;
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
 * @author Suresh
 */
public class UBIPropertiesFileAPIAction extends DispatchAction{
    /* forward name="success" path="" */
    private static final String SUCCESS = "success";
    
    private Logger logger = Logger.getLogger(UBIPropertiesFileAPIAction.class);
    
    public ActionForward getInterestProperties(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBIPropertiesFileAPIAction getInterestProperties  #########  ");
        PrintWriter out = null;
        String finalResp = "";
        XMLGenerate xmlGen = new XMLGenerate("UBI_Properties");
        String loginId = null;
        String password = null;
        String designation = null;
        HibernateDAO hDao = null;
        HashMap<String, String> respMap=new HashMap<String, String>();
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                System.out.println("map:" + map);
//                oForm.init(map);
                loginId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                password = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
                designation = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINDESIGNATION));
            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGen.response("S5", "Unable to parse request");
                out.print(finalResp);
                return mapping.findForward("");
            }

            logger.info("LoginId:" + loginId);
            logger.info("Designation:" + designation);

            if (designation == null || designation.equalsIgnoreCase("BC")) {
                designation = "BC";
                CSCProfileDao loginDao = new CSCProfileDao(loginId, password);
                if (!loginDao.isUserExist()) {
                    logger.info("User not found");
                    logger.info(loginDao.getReason());
                    finalResp = xmlGen.response("S5", loginDao.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
                }
            } else {
                FieldStaffValidator staffVal = new FieldStaffValidator();
                if (!staffVal.validateFieldStaffProfile(loginId, password)) {
                    logger.info(staffVal.getReason());
                    finalResp = xmlGen.response("S5", staffVal.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
                }

                hDao = new HibernateDAO();
                FieldStaffLoginForm staffObj = (FieldStaffLoginForm) hDao.loadObject(FieldStaffLoginForm.class, Integer.valueOf(loginId));
                designation = staffObj.getDesignation();
                logger.info("Staff designation:" + designation);

            }
            //Properties file getting code here
            String MCLRL=null,MCLRL_MALE=null,MCLRL_FEMALE=null;
            try{
                // Creating the ResourceBundle object
                ResourceBundle rb1 = ResourceBundleObjectForUBI.getInstance();
                // Getting the Interest rates
                MCLRL = rb1.getString("MCLRL");
                MCLRL_MALE = rb1.getString("MCLRL_MALE");
                MCLRL_FEMALE = rb1.getString("MCLRL_FEMALE");
            }catch(MissingResourceException mse){
                logger.error("MissingResourceException:"+mse.getMessage());
                mse.printStackTrace();         
                finalResp = xmlGen.response("S5", mse.getMessage());
                out.print(finalResp);
                return mapping.findForward("");
            }catch(Exception e){
                logger.error("Exception:"+e);
                e.printStackTrace();       
                finalResp = xmlGen.response("S5", e.getMessage());
                out.print(finalResp);
                return mapping.findForward("");
            }
            respMap.put("Status", "00");
            respMap.put("Reason", "SUCCESS");
            respMap.put("MCLRL", MCLRL);
            respMap.put("MCLRL_MALE", MCLRL_MALE);
            respMap.put("MCLRL_FEMALE", MCLRL_FEMALE);
            finalResp = xmlGen.response(respMap);
            out.print(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.response("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }
      
    }
    
}
