

<%@page import="com.subk.dao.NonwalletBcoProfileDao"%>
<%@page import="com.subk.validator.NonWalletBcoProfileValidator"%>
<%@page import="com.subk.dao.NonWalletReplenishmentDao"%>
<%@page import="com.uniphore.base64Coder.Base64Coder"%>
<%@page import="sun.misc.BASE64Decoder"%>
<%@page import="com.subk.form.FS_TransactionForm"%>
<%@page import="java.util.HashMap"%>
<%@page import="com.subk.util.ParseInputStream"%>
<%@page import="java.io.InputStream"%>
<%@page import="com.subk.util.FS_TransactionUtil"%>
<%

    System.out.println("- Fetching Nonwallet BCO Details --");

    InputStream is = request.getInputStream();
    ParseInputStream pis = new ParseInputStream();
    HashMap hm = pis.parseByDom(is);
    String bcoID = String.valueOf(hm.get("BCO_ID"));
    FS_TransactionForm FStransaction = new FS_TransactionForm();
    request.setAttribute("FStransaction", FStransaction);
    if (bcoID == null) {
        FStransaction.setStatus("S1");
        FStransaction.setReason("Invalid bco ID");
        RequestDispatcher rd = request.getRequestDispatcher("FS_TransactionResponse.jsp");
        rd.forward(request, response);
        return;
    }
    bcoID = Base64Coder.decodeString(bcoID);
    FStransaction.setBcoID(bcoID);
    NonWalletReplenishmentDao dao = new NonWalletReplenishmentDao();
    NonwalletBcoProfileDao profileDao = new NonwalletBcoProfileDao(bcoID);
    try {

        String bcoName = profileDao.getBcoName();
        String bcoMobile = profileDao.getBcoMobile();
        if (bcoName == null || bcoMobile == null) {
            FStransaction.setStatus("S5");
            FStransaction.setReason("Details not found");
            RequestDispatcher rd = request.getRequestDispatcher("FS_TransactionResponse.jsp");
            rd.forward(request, response);
            return;
        }
        
       
        FStransaction.setBcoName(bcoName);
        FStransaction.setBcoMobile(bcoMobile);
        FStransaction.setStatus("00");
        FStransaction.setReason("SUCCESS");
        RequestDispatcher rd = request.getRequestDispatcher("FS_TransactionResponse.jsp");
        rd.forward(request, response);
        return;
    } catch (Exception e) {
        e.printStackTrace();
    } finally {
        if (dao != null) {
            dao.closeDBConnections();

        }
        if (profileDao != null) {
            profileDao.closeDBConnections();

        }
    }

%>

