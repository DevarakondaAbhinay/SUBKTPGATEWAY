<%@taglib uri="/WEB-INF/includes/struts-bean.tld" prefix="bean" %>
<!--
function timedRefresh(timeoutPeriod) {
	setTimeout("location.reload(true);",timeoutPeriod);
}
//   -->
<%
String channel=request.getAttribute("channelForRes").toString();
if(!channel.equalsIgnoreCase("IVR"))
{
%>
<body onload="JavaScript:timedRefresh(5000);">
<SUBK_GATEWAY>
<BCOID><bean:write name="baltransfrom" property="bcoID"/></BCOID>  
<BCOMOBILE><bean:write name="baltransfrom" property="bcoMobile"/></BCOMOBILE>
<UCID><bean:write name="baltransfrom" property="ucid"/></UCID>
<CUSMOBILE><bean:write name="baltransfrom" property="srcCUSMob"/></CUSMOBILE>
<CUSNAME><bean:write name="baltransfrom" property="cusName"/></CUSNAME>
<TRANSTYPE><bean:write name="baltransfrom" property="transType"/></TRANSTYPE>
<TRANSAMT><bean:write name="baltransfrom" property="transAMT"/></TRANSAMT>
<BANK><bean:write name="baltransfrom" property="bcoBank"/></BANK>
<STATUS><bean:write name="baltransfrom" property="bcoReason"/></STATUS>
<REASON><bean:write name="baltransfrom" property="bcoDesp"/></REASON>
</SUBK_GATEWAY>
<%
}else{
%>

<bean:write name="baltransfrom" property="bcoID"/>~<bean:write name="baltransfrom" property="bcoMobile"/>~<bean:write name="baltransfrom" property="ucid"/>~<bean:write name="baltransfrom" property="srcCUSMob"/>~<bean:write name="baltransfrom" property="cusName"/>~<bean:write name="baltransfrom" property="transType"/>~<bean:write name="baltransfrom" property="transAMT"/>~<bean:write name="baltransfrom" property="bcoBank"/>~<bean:write name="baltransfrom" property="bcoReason"/>~<bean:write name="baltransfrom" property="bcoDesp"/>

<%}
%>