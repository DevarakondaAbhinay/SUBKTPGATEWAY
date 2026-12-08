/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.google.gson.Gson;
import com.subk.dao.PoolAccsDao;
import com.subk.form.PoolAccountsBanks;
import com.subk.form.PoolAccountsBanksAPIResponse;
import java.io.PrintWriter;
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
 * @author kalpana
 */
public class PoolAccountsAPIAction extends DispatchAction {
    
    private static final String SUCCESS = "success";
    
    private Logger logger = Logger.getLogger(PoolAccountsAPIAction.class);
    
    public ActionForward getAllBanks(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        
        logger.info(" ********** PoolAccountsAPIAction getAllBanks  **********  ");
        PrintWriter out = response.getWriter();
        PoolAccsDao dao = new PoolAccsDao();
        List<PoolAccountsBanks> poolAccountsBanksList = dao.getPoolAccountNum();
        PoolAccountsBanksAPIResponse apiResponse = new PoolAccountsBanksAPIResponse();
        if (poolAccountsBanksList != null) {
            if (poolAccountsBanksList.size() != 0) {
                apiResponse.setPoolAccBanks(poolAccountsBanksList);
            } else {
                apiResponse.setReason("No Pool Accounts found");
                apiResponse.setStatus("S5");
                apiResponse.setPoolAccBanks(poolAccountsBanksList);
            }
            
        } else {
            apiResponse.setStatus("S5");
            apiResponse.setReason("Unable to process");
            apiResponse.setPoolAccBanks(null);
        }
        Gson g = new Gson();
        String result = g.toJson(apiResponse);
        out.print(result);
        return mapping.findForward("");
    }
    
}
