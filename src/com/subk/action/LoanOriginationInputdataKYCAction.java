/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.LoanOriginationInputDao;
import com.subk.util.MyException;
import com.subk.util.ParseInputStream;
import com.subk.xml.XMLGenerate;
import com.uniphore.base64Coder.Base64Coder;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Iterator;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
 *
 * @author Suresh
 */
public class LoanOriginationInputdataKYCAction extends Action{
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
    private Logger logger = Logger.getLogger(LoanOriginationInputdataKYCAction.class);

    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBI District KYC input data #########  ");
        PrintWriter out = null;
        String finalResp = "";
        String StateDesc = null;
        String DistrictDesc = null;
        String SubDistrictDesc = null;
        String VillageDesc = null;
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
                        //logger.debug(key + ":" + Base64Coder.decodeString(map.get(key)));
                    } catch (Exception e) {
                    }
                }
                
                searchParameter = Base64Coder.decodeString(map.get("SearchParameter"));
                if(map.get("State")!=null){
                    StateDesc = Base64Coder.decodeString(map.get("State"));
                }
                if(map.get("District")!=null){
                    DistrictDesc = Base64Coder.decodeString(map.get("District"));
                }
                if(map.get("SubDistrict")!=null){
                    SubDistrictDesc = Base64Coder.decodeString(map.get("SubDistrict"));
                }
                if(map.get("Village")!=null){
                    VillageDesc = Base64Coder.decodeString(map.get("Village"));
                }
            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGen.response("S5", "Unable to parse request");
                out.print(finalResp);
                return mapping.findForward("");
            }

            logger.info("StateDesc:" + StateDesc);
            logger.info("DistrictDesc:" + DistrictDesc);
            logger.info("SubDistrictDesc:" + SubDistrictDesc);
            logger.info("VillageDesc:" + VillageDesc);

            LoanOriginationInputDao inputDao = new LoanOriginationInputDao();
            String locationData = null;
//            if (searchParameter == null) {
//                logger.info("Invalid input search parameter");
//                finalResp = xmlGen.response("S5", "Invalid input search parameter");
//                out.print(finalResp);
//                return mapping.findForward("");
//            } else if (searchParameter.equalsIgnoreCase("DISTRICT")) {
//                locationData = inputDao.getLocationDistrictsByStateCode(searchValue);
//            } else if (searchParameter.equalsIgnoreCase("DISTRICTS")) {
//                locationData = inputDao.getLocationDistrictsByAreaStateCode(searchValue);
//            } else if (searchParameter.equalsIgnoreCase("SUBDISTRICT")) {
//                locationData = inputDao.getLocationSubdistrictsByDistrictCode(searchValue);
//            } else if (searchParameter.equalsIgnoreCase("VILLAGE")) {
//                locationData = inputDao.getLocationVillageCodeBySubdistrictCode(searchValue,searchValue1);
//            } else {
//                logger.info("Invalid input search parameter");
//                finalResp = xmlGen.response("S5", "Invalid input search parameter");
//                out.print(finalResp);
//                return mapping.findForward("");
//            }
//
//
//            if (locationData == null) {
//                logger.info(inputDao.getReason());
//                finalResp = xmlGen.response("S5", inputDao.getReason());
//                out.print(finalResp);
//                return mapping.findForward("");
//            }


            HashMap map = new HashMap();
            
            if (searchParameter == null) {
                logger.info("Invalid input search parameter");
                finalResp = xmlGen.response("S5", "Invalid input search parameter");
                out.print(finalResp);
                return mapping.findForward("");
            }else if (searchParameter.equalsIgnoreCase("STATE")){
                locationData = inputDao.getLocationStateByStateDesc(StateDesc);
                if (locationData == null) {
                    logger.info(inputDao.getReason());
                    finalResp = xmlGen.response("S5", inputDao.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
                }
                map.put("Data", locationData.substring(0, locationData.length() - 1));
            }else if (searchParameter.equalsIgnoreCase("DISTRICT")){
                locationData=null;
                locationData = inputDao.getLocationDistrictByDistrictDesc(DistrictDesc,StateDesc);
                if (locationData == null) {
                    logger.info(inputDao.getReason());
                    finalResp = xmlGen.response("S5", inputDao.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
                }
                map.put("Data", locationData.substring(0, locationData.length() - 1));
            }else if (searchParameter.equalsIgnoreCase("SUBDISTRICT")){
                locationData=null;
                locationData = inputDao.getLocationSubDistrictBySubDistrictDesc(SubDistrictDesc,DistrictDesc,StateDesc);
                if (locationData == null) {
                    logger.info(inputDao.getReason());
                    finalResp = xmlGen.response("S5", inputDao.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
                }
                map.put("Data", locationData.substring(0, locationData.length() - 1));
            }else if (searchParameter.equalsIgnoreCase("VILLAGE")){
                locationData=null;
                locationData = inputDao.getLocationVillageByVillageDesc(VillageDesc,SubDistrictDesc,DistrictDesc,StateDesc);
                if (locationData == null) {
                    logger.info(inputDao.getReason());
                    finalResp = xmlGen.response("S5", inputDao.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
                }
                map.put("Data", locationData.substring(0, locationData.length() - 1));
            }
            map.put("Status", "00");
            map.put("Reason", "Success");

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
