<%@taglib uri="/WEB-INF/includes/struts-bean.tld" prefix="bean" %>
<%
String channel=request.getAttribute("channelForRes").toString();
if(!channel.equalsIgnoreCase("IVR"))
{
%>
<SUBK_GATEWAY>
<CUSMOBILE><bean:write name="cusFpRegfrom" property="cusMobileNo"/></CUSMOBILE>  
<CUSNAME><bean:write name="cusFpRegfrom" property="cusName"/></CUSNAME>
<FLAG><bean:write name="cusFpRegfrom" property="regFPFlag"/></FLAG>
<BANK><bean:write name="cusFpRegfrom" property="bankAssociated"/></BANK>
<STATUS><bean:write name="cusFpRegfrom" property="returncode"/></STATUS>
<REASON><bean:write name="cusFpRegfrom" property="reason"/></REASON>
</SUBK_GATEWAY>

<%
}else{
%>

<bean:write name="cusFpRegfrom" property="cusMobileNo"/>~<bean:write name="cusFpRegfrom" property="cusName"/>~<bean:write name="cusFpRegfrom" property="regFPFlag"/>~<bean:write name="cusFpRegfrom" property="bankAssociated"/>~<bean:write name="cusFpRegfrom" property="returncode"/>~<bean:write name="cusFpRegfrom" property="reason"/>

<%}
%>