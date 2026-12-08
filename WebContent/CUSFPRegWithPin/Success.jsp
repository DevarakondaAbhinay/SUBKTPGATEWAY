<%@taglib uri="/WEB-INF/includes/struts-bean.tld" prefix="bean" %>
<%
String channel=request.getAttribute("channelForRes").toString();
if(!channel.equalsIgnoreCase("IVR"))
{
%>
<SUBK_GATEWAY>
<CUSMOBILE><bean:write name="cusFpRegWithPinform" property="cusMobileNo"/></CUSMOBILE>  
<CUSNAME><bean:write name="cusFpRegWithPinform" property="cusName"/></CUSNAME>
<FLAG><bean:write name="cusFpRegWithPinform" property="regFPFlag"/></FLAG>
<BANK><bean:write name="cusFpRegWithPinform" property="bankAssociated"/></BANK>
<STATUS><bean:write name="cusFpRegWithPinform" property="returncode"/></STATUS>
<REASON><bean:write name="cusFpRegWithPinform" property="reason"/></REASON>
<TRANSDATETIME><bean:write name="cusFpRegWithPinform" property="transDateTime"/></TRANSDATETIME>
<AC_NO><bean:write name="cusFpRegWithPinform" property="accNo"/></AC_NO>
<BANK_CUSTID><bean:write name="cusFpRegWithPinform" property="bankCustID"/></BANK_CUSTID>



</SUBK_GATEWAY>
<% 
} else {
%>

<bean:write name="cusFpRegWithPinform" property="cusMobileNo"/>~<bean:write name="cusFpRegWithPinform" property="cusName"/>~<bean:write name="cusFpRegWithPinform" property="regFPFlag"/>~<bean:write name="cusFpRegWithPinform" property="bankAssociated"/>~<bean:write name="cusFpRegWithPinform" property="returncode"/>~<bean:write name="cusFpRegWithPinform" property="reason"/>


<%} %>


