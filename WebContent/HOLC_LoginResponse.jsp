<%@taglib uri="/WEB-INF/includes/struts-bean.tld" prefix="bean" %>
<%
    System.out.println("HOLC_LoginResponse.jsp");
    %>

<SUBK_GATEWAY>
<HOLC_ID><bean:write name="HOLCtransaction" property="empId"/></HOLC_ID>
<HOLC_NAME><bean:write name="HOLCtransaction" property="empName"/></HOLC_NAME>
<HOLC_DESIGNATION><bean:write name="HOLCtransaction" property="designation"/></HOLC_DESIGNATION>
<ROLE_ID><bean:write name="HOLCtransaction" property="role"/></ROLE_ID>
<STATUS><bean:write name="HOLCtransaction" property="status"/></STATUS>
<REASON><bean:write name="HOLCtransaction" property="reason"/></REASON>
</SUBK_GATEWAY>


