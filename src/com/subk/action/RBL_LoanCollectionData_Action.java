/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.HibernateDAO;
import com.subk.form.RBLLoanCollectionData;
import com.subk.util.MyException;
import com.subk.util.ParseInputStream;
import com.subk.util.UBILoanOriginationConstants;
import com.subk.xml.XMLGenerate;
import com.uniphore.base64Coder.Base64Coder;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.HashMap;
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
public class RBL_LoanCollectionData_Action extends DispatchAction{
    
    private Logger logger = Logger.getLogger(RBL_LoanCollectionData_Action.class);
    
    public ActionForward getAccountNameByAccountNo(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## RBL_LoanCollectionData_Action getAccountNameByAccountNo  #########  ");
        PrintWriter out = null;
        String finalResp = "";
        String bcoMobileNo = null;
        String accountNo = null;
        XMLGenerate xmlGen = new XMLGenerate("SUBK_TP");
        try{
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                System.out.println("map:" + map);
//                oForm.init(map);
                bcoMobileNo = Base64Coder.decodeString(map.get("BCO_MOBILE"));
                accountNo = Base64Coder.decodeString(map.get("AccountNo"));
                
            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGen.response("S5", "Unable to parse request");
                out.print(finalResp);
                return mapping.findForward("");
            }

            logger.info("bcoMobileNo:" + bcoMobileNo);
            logger.info("accountNo:" + accountNo);
            
            HibernateDAO hDao=new HibernateDAO();
                
            RBLLoanCollectionData collectionData=(RBLLoanCollectionData)hDao.loadObject(RBLLoanCollectionData.class,accountNo );
            logger.info("collectionData:" + collectionData.toString());
            HashMap resMap=new HashMap();
            
            resMap.put("CusName", collectionData.getCusName());
            resMap.put("CusId", collectionData.getCusId());
            resMap.put("Status", "00");
            resMap.put("Reason", "SUCCESS");
            finalResp = xmlGen.response(resMap);
            ///////
            out.print(finalResp);
            return mapping.findForward("");
        }
        catch (org.hibernate.ObjectNotFoundException obj) {
            logger.error("Error:" + MyException.getExceptionLog(obj));
            finalResp = xmlGen.response("S5", "No Account Found for A/c No:"+accountNo);
            out.print(finalResp);
            return mapping.findForward("");
        }catch (Exception e) {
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
