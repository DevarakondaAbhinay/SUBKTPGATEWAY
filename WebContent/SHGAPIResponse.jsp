<%@taglib uri="/WEB-INF/includes/struts-bean.tld"  prefix="bean"%>
<%
System.out.println("SHG API response.jsp");
%>
<SUBK_GATEWAY>
<ACCINFO><bean:write name="SHG_Form" property="accountInfo"/></ACCINFO>  
<STATUS><bean:write name="SHG_Form" property="status"/></STATUS>
<REASON><bean:write name="SHG_Form" property="reason"/></REASON>
</SUBK_GATEWAY>