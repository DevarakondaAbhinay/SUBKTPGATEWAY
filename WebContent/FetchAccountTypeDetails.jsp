<%@page import="java.math.BigDecimal"%>
<%@page import="com.subk.dao.InitialDepositDao"%>
<%@page import="com.subk.dao.TransactionDao"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>
<%@page import="com.uniphore.base64Coder.Base64Coder"%>
<%@page import="sun.misc.BASE64Decoder"%>
<%@page import="java.util.HashMap"%>
<%@page import="java.util.Hashtable"%>
<%@page import="com.subk.util.ParseInputStream"%>
<%@page import="java.io.InputStream"%>
<%
    System.out.println("--AccountType Details ---");
    String bcoMobileNo = "";
    String bank = "";
    InitialDepositDao iDao = new InitialDepositDao();
    try {
        InputStream is = request.getInputStream();
        ParseInputStream pis = new ParseInputStream();
        HashMap reqHM = pis.parseByDom(is);

        bcoMobileNo = String.valueOf(reqHM.get("BCO_MOBILE"));
        bank = String.valueOf(reqHM.get("BANK"));
        if (reqHM.get("BCO_MOBILE") != null) {
            bcoMobileNo = Base64Coder.decodeString(bcoMobileNo);
        }
        if (reqHM.get("BANK") != null) {
            bank = Base64Coder.decodeString(bank);
        }

        if (bcoMobileNo.length() < 10) {
            String respCode = "S1";
            String respMsg = iDao.getResponseCodeMessge(respCode, "SUBK");
            String resp = "<SUBK_GATEWAY>"
                    + "<BCO_MOBILE>" + bcoMobileNo + "</BCO_MOBILE>"
                    + "<ACCOUNT_TYPES>0</ACCOUNT_TYPES>"
                    + "<STATUS>" + respCode + "</STATUS>"
                    + "<REASON>" + respMsg + "</REASON>"
                    + "</SUBK_GATEWAY>";
            System.out.println("Resp for customer SubkID:" + resp);
            out.println(resp);
        }

        if (bank.equalsIgnoreCase("null")) {
            String respCode = "S5";

            String resp = "<SUBK_GATEWAY>"
                    + "<BCO_MOBILE>" + bcoMobileNo + "</BCO_MOBILE>"
                    + "<ACCOUNT_TYPES>0</ACCOUNT_TYPES>"
                    + "<STATUS>" + respCode + "</STATUS>"
                    + "<REASON>Bank name is missing</REASON>"
                    + "</SUBK_GATEWAY>";
            System.out.println("Resp for customer SubkID:" + resp);
            out.println(resp);
        }
        String accTypeDetails = "";
        List list = iDao.getAcTypeDetails(bank);
        if (list != null || !list.isEmpty()) {
            String code = null;
            String desc = null;
            String amount = null;
            for (int i = 0; i < list.size(); i++) {
                HashMap map = (HashMap) list.get(i);
                code = (String) map.get("AcCode");
                desc = (String) map.get("AcDesc");
//                amount =""+((BigDecimal) map.get("Amount")).intValue();
//                if (amount == null || Math.round(Float.valueOf(amount)) == 0) {
//                    amount = "";
//                } else {
//                    amount = String.valueOf(Math.round(Float.valueOf(amount)));
//                }
//                accTypeDetails += code + "#" + desc + "#" + amount + "|";
                 accTypeDetails += code + "#" + desc + "|";
            }
        }
        String resp = "<SUBK_GATEWAY>"
                + "<BCO_MOBILE>" + bcoMobileNo + "</BCO_MOBILE>"
                + "<ACCOUNT_TYPES>" + accTypeDetails + "</ACCOUNT_TYPES>"
                + "<STATUS>00</STATUS>"
                + "<REASON>SUCCESS</REASON>"
                + "</SUBK_GATEWAY>";
        System.out.println("Resp for customer SubkID:" + resp);
        out.println(resp);
    } catch (Exception e) {
        e.printStackTrace();
        String respCode = "S5";
        String respMsg = iDao.getResponseCodeMessge(respCode, "SUBK");
        String resp = "<SUBK_GATEWAY>"
                + "<BCO_MOBILE>" + bcoMobileNo + "</BCO_MOBILE>"
                + "<ACCOUNT_TYPES>0</ACCOUNT_TYPES>"
                + "<STATUS>" + respCode + "</STATUS>"
                + "<REASON>" + respMsg + "</REASON>"
                + "</SUBK_GATEWAY>";
        System.out.println("Resp for customer SubkID:" + resp);
        out.println(resp);
    } finally {
        iDao.closeDBConnections();
        System.out.println("---------- End -----");
    }


%>