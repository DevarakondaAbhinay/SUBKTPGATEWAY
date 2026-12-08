<%-- 
    Document   : GetBankIIN
    Created on : Mar 5, 2015, 11:37:53 AM
    Author     : Ramakrishna-IT
--%>

<%@page import="com.subk.dao.BankIINDetailsDao"%>
<%@page import="com.uniphore.base64Coder.Base64Coder"%>
<%@page import="java.io.PrintWriter"%>
<%@page import="java.util.HashMap"%>
<%@page import="com.subk.util.ParseInputStream"%>
<%
    System.out.println("###### Get Bank IIN ######");
    try {
        String bcoBank = request.getParameter("bcobank");
        String serviceType = request.getParameter("serviceType");
        System.out.println("bco Bank:" + bcoBank);
        System.out.println("serviceType:" + serviceType);
        if (bcoBank == null) {
            out.print(formResponse("S5", "Bank name missing", ""));
            return;
        }
        String resp =new BankIINDetailsDao().getBankIIN(bcoBank,serviceType);
        System.out.println("Response:" + resp);
        if (resp == null) {
            out.print(formResponse("S5", "IIN details not found", null));
            return;
        }
        out.print(formResponse("00", "Success", resp));
        return;
    } catch (Exception e) {
        e.printStackTrace();
        String resp = formResponse("S5", "Unable to process", "");
        System.out.println("Response:" + resp);
        out.print(resp);
    }

%>



<%!
    public static String formResponse(String status, String reason, String bankIIN) {
        String response = "";
        response += "<SUBK_GATEWAY>";
        response += "<STATUS>" + status + "</STATUS>";
        response += "<REASON>" + reason + "</REASON>";
        response += "<BANKIIN>" + bankIIN + "</BANKIIN>";
        response += "</SUBK_GATEWAY>";
        System.out.print(response);
        return response;
    }

%>
