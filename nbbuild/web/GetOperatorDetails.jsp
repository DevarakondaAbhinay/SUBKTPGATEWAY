<%@page import="com.subk.dao.OperatorsDao"%>
<%@page import="com.uniphore.base64Coder.Base64Coder"%>
<%@page import="java.io.InputStream"%>
<%


try{
    String serviceType = Base64Coder.decodeString(request.getParameter("serviceType"));
    OperatorsDao oDao = new OperatorsDao();
    String operators = oDao.getOperators(serviceType);
    if(operators!=null && !operators.equalsIgnoreCase(""))
    out.print("<SUBKTPGATEWAY><STATUS>00</STATUS><REASON>SUCCESS</REASON><OPERATOR_DETAILS>" + operators + "</OPERATOR_DETAILS></SUBKTPGATEWAY>");
    else
      out.print("<SUBKTPGATEWAY><STATUS>S5</STATUS><REASON>Operators not found</REASON><OPERATOR_DETAILS>" + operators + "</OPERATOR_DETAILS></SUBKTPGATEWAY>");  
}catch(Exception e){
    e.printStackTrace();
    out.println("<SUBKTPGATEWAY><STATUS>S5</STATUS><REASON>Unable to process</REASON><OPERATOR_DETAILS></OPERATOR_DETAILS></SUBKTPGATEWAY>");
}

%>