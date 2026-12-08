
<%@taglib uri="/WEB-INF/includes/struts-bean.tld" prefix="bean" %>
<%
String channel=request.getAttribute("channelForRes").toString();
if(!channel.equalsIgnoreCase("IVR"))
{
%>
<SUBK_GATEWAY>
<BCOID><bean:write name="BCORegistration_Actionform" property="bcoID"/></BCOID>
<BCOMOBILE><bean:write name="BCORegistration_Actionform" property="bcoMobile"/></BCOMOBILE>
<STATUS><bean:write name="BCORegistration_Actionform" property="returncode"/></STATUS>
<REASON><bean:write name="BCORegistration_Actionform" property="reason"/></REASON>
</SUBK_GATEWAY>
<%
}else{
%>

<bean:write name="BCORegistration_Actionform" property="bcoID"/>~<bean:write name="BCORegistration_Actionform" property="bcoMobile"/>~<bean:write name="BCORegistration_Actionform" property="returncode"/>~<bean:write name="BCORegistration_Actionform" property="reason"/>~

<%
}
%>