/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.subk.action;

import com.subk.fino.FinoRegistrationForm;
import java.io.PrintWriter;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;


/**
 *
 * @author Saiampolu
 */
public class LogoutServlet extends Action {
    
    public static com.uniphore.log.Log log = new com.uniphore.log.Log();
    org.apache.log4j.Logger logger;
//    private Logger logger = LoggerFactory.getLogger(LogoutServlet.class);
    
    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        
        HttpSession session = request.getSession(false);
        String cookie = response.getHeader("Cookie");
        System.out.println("cookie: "+cookie);
        String resp = null;
        String result = null;
        PrintWriter out = null; 
        out = response.getWriter();
        System.out.println("SessionId : "+ session.getId());
//         HttpSession session = request.getSession(false);
            System.out.println(session.isNew());
            System.out.println(request.isRequestedSessionIdValid());
            try{
                if(request.isRequestedSessionIdValid())
            {
//                logger.info("SessionIdValid: "+request.isRequestedSessionIdValid());
                session.invalidate();
                resp = "Success";
            }else{
                    resp = "Error";
                }
            }catch(Exception ex){
                ex.printStackTrace();
                logger.info("Error: "+ex);
                resp = "Error";
            }
            
        result = FormResponse(resp);
        System.out.println(result);
        out.print(result);
        return mapping.findForward("");
    }
    
    public String FormResponse(String response){
        String resp="";
        resp += "<TPGATEWAY>";
        if("Success".equalsIgnoreCase(response)){
            resp += "<STATUS>"+"00"+"</STATUS>";
        }else{
            resp += "<STATUS>"+"S5"+"</STATUS>";
        }
        resp += "<REASON>"+response+"</REASON>";
        resp += "</TPGATEWAY>";
        return resp;
    }
}
