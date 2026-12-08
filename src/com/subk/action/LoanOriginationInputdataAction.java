/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.CSCProfileDao;
import com.subk.dao.HibernateDAO;
import com.subk.dao.LoanAppStatusHistoryDao;
import com.subk.dao.LoanOriginationDao;
import com.subk.dao.LoanOriginationInputDao;
import com.subk.dao.LoanPreacquisitionDao;
import com.subk.dao.SavingAcProfileDao;
import com.subk.dao.UBILoanReportsDao;
import com.subk.dao.UBILoanUpdateDao;
import com.subk.form.FieldStaffLoginForm;
import com.subk.form.LoanOriginationForm;
import com.subk.util.DateTimeUtil;
import com.subk.util.MyException;
import com.subk.util.ParseInputStream;
import com.subk.util.UBILoanConstants;
import com.subk.util.UBILoanOriginationConstants;
import com.subk.util.UBIOriginationDataPushProcessor;
import com.subk.validator.FieldStaffValidator;
import com.subk.validator.LoanOriginationInputValidator;
import com.subk.validator.LoanOriginationValidator;
import com.subk.xml.UBILoanOriginationXMLGenerate;
import com.subk.xml.XMLGenerate;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.forms.CustomerFPRegWithPINForm;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

/**
 *
 * @author Ramakrishna
 */
public class LoanOriginationInputdataAction extends Action {

    /* forward name="success" path="" */
    private static final String SUCCESS = "success";
    /**
     * This is the action called from the Struts framework.
     *
     * @param mapping The ActionMapping used to select this instance.
     * @param form The optional ActionForm bean for this request.
     * @param request The HTTP Request we are processing.
     * @param response The HTTP Response we are processing.
     * @throws java.lang.Exception
     * @return
     */
    private Logger logger = Logger.getLogger(LoanOriginationInputdataAction.class);

    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBI District input data #########  ");
        PrintWriter out = null;
        String finalResp = "";
        String searchValue = null;
        String searchValue1 = null;
        String searchParameter = null;
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.debug("map:" + map);

                Iterator<String> it = map.keySet().iterator();
                String key = null;
                while (it.hasNext()) {
                    key = it.next();
                    try {
                        logger.debug(key + ":" + Base64Coder.decodeString(map.get(key)));
                    } catch (Exception e) {
                    }
                }

                searchParameter = Base64Coder.decodeString(map.get("SearchParameter"));
                searchValue = Base64Coder.decodeString(map.get("SearchValue"));
                if(map.get("SearchValue1")!=null){
                    searchValue1 = Base64Coder.decodeString(map.get("SearchValue1"));
                }
            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGen.response("S5", "Unable to parse request");
                out.print(finalResp);
                return mapping.findForward("");
            }

            logger.info("Search Parameter:" + searchParameter);
            logger.info("Search data:" + searchValue);



            LoanOriginationInputDao inputDao = new LoanOriginationInputDao();
            String locationData = null;
            if (searchParameter == null) {
                logger.info("Invalid input search parameter");
                finalResp = xmlGen.response("S5", "Invalid input search parameter");
                out.print(finalResp);
                return mapping.findForward("");
            } else if (searchParameter.equalsIgnoreCase("DISTRICT")) {
                locationData = inputDao.getLocationDistrictsByStateCode(searchValue);
            } else if (searchParameter.equalsIgnoreCase("DISTRICTS")) {
                locationData = inputDao.getLocationDistrictsByAreaStateCode(searchValue);
            } else if (searchParameter.equalsIgnoreCase("SUBDISTRICT")) {
                locationData = inputDao.getLocationSubdistrictsByDistrictCode(searchValue);
            } else if (searchParameter.equalsIgnoreCase("VILLAGE")) {
                locationData = inputDao.getLocationVillageCodeBySubdistrictCode(searchValue,searchValue1);
            } else {
                logger.info("Invalid input search parameter");
                finalResp = xmlGen.response("S5", "Invalid input search parameter");
                out.print(finalResp);
                return mapping.findForward("");
            }


            if (locationData == null) {
                logger.info(inputDao.getReason());
                finalResp = xmlGen.response("S5", inputDao.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }


            HashMap map = new HashMap();
            map.put("Status", "00");
            map.put("Reason", "Success");
            map.put("Details", locationData);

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
