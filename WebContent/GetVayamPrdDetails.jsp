

<%@page import="com.subk.form.VayamProductForm"%>
<%@page import="com.subk.dao.VayamProdDistributionDao"%>
<%@page import="com.uniphore.base64Coder.Base64Coder"%>
<%@page import="sun.misc.BASE64Decoder"%>
<%@page import="com.subk.form.FS_TransactionForm"%>
<%@page import="java.util.HashMap"%>
<%@page import="com.subk.util.ParseInputStream"%>
<%@page import="java.io.InputStream"%>
<%@page import="com.subk.util.FS_TransactionUtil"%>
<%

    System.out.println("---- Get Vayam prod Details --");
    String result = "";
    String prodDetails = "";

    VayamProdDistributionDao vayamDao = new VayamProdDistributionDao();
    try {
        VayamProductForm[] vayamprods = vayamDao.getProdDetails();
        if (vayamprods == null || vayamprods.length == 0) {
            result += "<SUBK_GATEWAY>";
            result += "<STATUS>S5</STATUS>";
            result += "<REASON>" + vayamDao.getReason() + "</REASON>";
//        result += "<PRODS>" + bankIIN + "</PRODS>";
            result += "</SUBK_GATEWAY>";
             System.out.println(result);
            out.print(result);
            return;
        }
        String prodCode;
        String prodName;
        float price;

        for (int i = 0; i < vayamprods.length; i++) {
            VayamProductForm prod = vayamprods[i];
            prodCode = prod.getProductCode();
            prodName = prod.getProductName();
            price = prod.getPrice();
            prodDetails += prodCode + "|" + prodName + "|" + price + "#";
        }

        result += "<SUBK_GATEWAY>";
        result += "<STATUS>00</STATUS>";
        result += "<REASON>SUCCESS</REASON>";
        result += "<PRODS>" + prodDetails + "</PRODS>";
        result += "</SUBK_GATEWAY>";
        System.out.println(result);
        out.print(result);
        return;


    } catch (Exception e) {
        e.printStackTrace();
    } finally {
        vayamDao.closeDBConnections();
    }




%>

