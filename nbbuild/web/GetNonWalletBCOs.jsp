<%-- 
    Document   : GetBankIIN
    Created on : Mar 5, 2015, 11:37:53 AM
    Author     : Ramakrishna-IT
--%>

<%@page import="com.subk.util.FS_TransactionUtil"%>
<%@page import="com.subk.dao.NonWalletReplenishmentDao"%>
<%@page import="com.uniphore.base64Coder.Base64Coder"%>
<%@page import="java.io.PrintWriter"%>
<%@page import="java.util.HashMap"%>
<%@page import="com.subk.util.ParseInputStream"%>
<%
    System.out.println("###### Get Non wallet bcos ######");
    try {
        String fsId = request.getParameter("fsid");
        System.out.println("fsId:" + fsId);
        if (fsId == null || fsId.equalsIgnoreCase("")) {
            String resp = formResponse("S5", "FS Id missing", "","");
            System.out.println("Response:" + resp);
            out.print(resp);
            return;
        }

        NonWalletReplenishmentDao dao = new NonWalletReplenishmentDao();
        String bcos = dao.getNonWalletBcsMappedToFS(Integer.valueOf(fsId));
        System.out.println("bcos:" + bcos);
        if (bcos == null || bcos.equalsIgnoreCase("")) {
            String resp = formResponse("S5", "No Bcos mapped", "","");
            System.out.println("Response:" + resp);
            out.print(resp);
            return;
        }

         FS_TransactionUtil fstu=new FS_TransactionUtil();
        int minAmount=fstu.getNonWalletMinTransAmt();
        
       

        String resp = formResponse("00", "SUCCESS", bcos,String.valueOf(minAmount));

        System.out.println("Response:" + resp);
        out.print(resp);
    } catch (Exception e) {
        e.printStackTrace();
        String resp = formResponse("S5", "Unable to process", "","");
        System.out.println("Response:" + resp);
        out.print(resp);
    }

%>



<%!
    String formResponse(String status, String reason, String bankIIN,String amount) {
        String response = "";
        response += "<SUBK_GATEWAY>";
        response += "<STATUS>" + status + "</STATUS>";
        response += "<REASON>" + reason + "</REASON>";
        response += "<BCO_IDS>" + bankIIN + "</BCO_IDS>";
        response += "<AMOUNT>" + amount + "</AMOUNT>";
        response += "</SUBK_GATEWAY>";
        return response;
    }


%>
