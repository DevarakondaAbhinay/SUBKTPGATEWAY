/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.uniphore.action;

import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.dao.Alert_Messages_Dao;
import com.uniphore.util.XMLParser;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
 *
 * @author c003
 */
public class Alert_Messages_Action extends org.apache.struts.actions.DispatchAction {

    /*
     * forward name="success" path=""
     */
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
    public ActionForward getAlertMessage(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) throws Exception {
        PrintWriter out = response.getWriter();
        
        try {
            InputStream iStrm = request.getInputStream();
            XMLParser parser = new XMLParser();
            HashMap resq_Map = parser.parseByDom(iStrm);
            String bcoMobile = "";
            
            try {
                bcoMobile = Base64Coder.decodeString(resq_Map.get("BCOMOBILENO").toString());
            } catch (Exception e) {
                out.print("<SUBK_TPGATEWAY><STATUS>05</STATUS><REASON>Improper XML</REASON><BCOMOBILENO>" + Base64Coder.encodeString(bcoMobile) + "</BCOMOBILENO><ALERT_MESSAGES></ALERT_MESSAGES></SUBK_TPGATEWAY>");
                return mapping.findForward("");
            }

              Pattern pattern = Pattern.compile("\\d{10}");
              Matcher matcher = pattern.matcher(bcoMobile);

            if (resq_Map.size() != 1) {
                out.print("<SUBK_TPGATEWAY><STATUS>05</STATUS><REASON>Improper XML</REASON><BCOMOBILENO>" + Base64Coder.encodeString(bcoMobile) + "</BCOMOBILENO><ALERT_MESSAGES></ALERT_MESSAGES></SUBK_TPGATEWAY>");
                return mapping.findForward("");
            }
            else if (bcoMobile == null || bcoMobile == "" || bcoMobile.isEmpty() || bcoMobile.equalsIgnoreCase("null") || !matcher.matches()) {
                out.print("<SUBK_TPGATEWAY><STATUS>04</STATUS><REASON>No BCO Mobile Number Found, It should be 10 digit</REASON><BCOMOBILENO></BCOMOBILENO><ALERT_MESSAGES></ALERT_MESSAGES></SUBK_TPGATEWAY>");
                return mapping.findForward("");
            } 
            else {
                Alert_Messages_Dao obj = new Alert_Messages_Dao();
                String mesgs = obj.getMessages(bcoMobile);
                if (mesgs == null || mesgs.isEmpty()) {
                    out.print("<SUBK_TPGATEWAY><STATUS>01</STATUS><REASON>No Messages Found</REASON><BCOMOBILENO>" + Base64Coder.encodeString(bcoMobile) + "</BCOMOBILENO><ALERT_MESSAGES></ALERT_MESSAGES></SUBK_TPGATEWAY>");
                } else {
                    out.print("<SUBK_TPGATEWAY><STATUS>00</STATUS><REASON>SUCCESS</REASON><BCOMOBILENO>" + Base64Coder.encodeString(bcoMobile) + "</BCOMOBILENO><ALERT_MESSAGES>" + Base64Coder.encodeString(mesgs) + "</ALERT_MESSAGES></SUBK_TPGATEWAY>");
                }
                return mapping.findForward("");
            }
        } catch (Exception e) {
            out.print("<SUBK_TPGATEWAY><STATUS>06</STATUS><REASON>Failed due to internal Exception, Please try after some time</REASON></SUBK_TPGATEWAY>");
            return mapping.findForward("");
        }
    }
}
