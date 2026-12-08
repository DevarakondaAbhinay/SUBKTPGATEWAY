/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.CSCProfileDao;
import com.subk.dao.FS_TransactionDao;
import com.subk.dao.UBILoanReportsDao;
import com.subk.util.MyException;
import com.subk.util.ParseInputStream;
import com.subk.util.UBILoanConstants;
import com.subk.util.UBILoanOriginationConstants;
import com.subk.validator.FieldStaffValidator;
import com.subk.xml.XMLGenerate;
import com.uniphore.base64Coder.Base64Coder;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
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
public class UBIDashboardAPIAction extends DispatchAction{
     /* forward name="success" path="" */
    private static final String SUCCESS = "success";
    
    private Logger logger = Logger.getLogger(UBIDashboardAPIAction.class);
    
    public ActionForward applicationsCount(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBIDashboardAPIAction applicationsCount  #########  ");
         PrintWriter out = null;
         
         String finalResp = "";
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        String loginId = null;
        String password = null;
        String designation = null;
        
        try{
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                System.out.println("map:" + map);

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

            }

            UBILoanReportsDao reportsDao = new UBILoanReportsDao();
            List<String> bcoIdslist = new ArrayList<String>();
            if (designation.equalsIgnoreCase("BC")) {
                int bcoId = reportsDao.getBcoId(loginId);
                bcoIdslist.add(bcoId + "");
            } else {
                FS_TransactionDao fsDao = new FS_TransactionDao();
                String bcos = fsDao.findListOfBcsMappedToFS(Integer.valueOf(loginId));
                logger.info("BCos mapped to Fs:" + bcos);
                if (bcos == null || bcos.equalsIgnoreCase("")) {
                    logger.info("No BC mapped");
                    finalResp = xmlGen.response("S5", "No BC mapped");
                    out.print(finalResp);
                    return mapping.findForward("");
                }

                String[] bcs = bcos.split("\\|");
//                for (String bc : bcs) {
//                    bcoIdslist.add(bc);
//                }

                bcoIdslist = Arrays.asList(bcs);
                logger.info("BCOs list:" + bcoIdslist);

            }
            HashMap map=new HashMap();
            int pending=reportsDao.getPendingForReviewApplicationsCount(bcoIdslist,UBILoanConstants.PROCESS,designation);
            int penATSuper=reportsDao.getPendingAtSuperiorApplicationsCount(bcoIdslist,UBILoanConstants.PROCESS,designation);
            int appCount=reportsDao.getLoansCount(bcoIdslist,UBILoanConstants.APPROVED);
            int rejCount=reportsDao.getLoansCount(bcoIdslist,UBILoanConstants.REJECTED);
            int retCount=reportsDao.getLoansCount(bcoIdslist,UBILoanConstants.RETURNED);
            if(pending==-1||penATSuper==-1||appCount==-1||rejCount==-1||retCount==-1){
                finalResp = xmlGen.response("S5", reportsDao.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }
            if (designation.equalsIgnoreCase("FX")) {
                int completedAppraisalCount=reportsDao.getCompletedAppraisalApplicationsCount(bcoIdslist,designation);
                int pendingAppraisalCount=reportsDao.getPendingForAppraisalApplicationsCount(bcoIdslist,designation);
                if(completedAppraisalCount==-1||pendingAppraisalCount==-1){
                    finalResp = xmlGen.response("S5", reportsDao.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
                }
                map.put("CompletedAppraisal_Loans", completedAppraisalCount);
                map.put("PendingAppraisal_Loans", pendingAppraisalCount);
                System.out.println("completedAppraisalCount="+completedAppraisalCount+"pendingAppraisalCount="+pendingAppraisalCount);
            }
            map.put("Rejected_Loans", rejCount);
            map.put("Approved_Loans", appCount);
            map.put("Pending_At_Superior", penATSuper);
            map.put("Pending_For_Review", pending);
            map.put("Returned_Loans", retCount);
            map.put("Status", "00");
            map.put("Reason", "SUCCESS");
            System.out.println("penATSuper="+penATSuper+",appCount="+appCount+",rejCount="+rejCount+",retCount="+retCount);
            finalResp = xmlGen.response(map);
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
