<%@taglib uri="/WEB-INF/includes/struts-bean.tld" prefix="bean" %>
<%
String channel=request.getAttribute("channelForRes").toString();
if(!channel.equalsIgnoreCase("IVR"))
{
%>
<SUBK_GATEWAY>
<BCOID><bean:write name="baltransfrom" property="bcoID"/></BCOID>  
<BCOMOBILE><bean:write name="baltransfrom" property="bcoMobile"/></BCOMOBILE>
<TRANSID><bean:write name="baltransfrom" property="tranID"/></TRANSID>
<CUSMOBILE><bean:write name="baltransfrom" property="srcCUSMob"/></CUSMOBILE>
<CUSNAME><bean:write name="baltransfrom" property="cusName"/></CUSNAME>
<TRANSTYPE><bean:write name="baltransfrom" property="transType"/></TRANSTYPE>
<TRANSAMT><bean:write name="baltransfrom" property="transAMT"/></TRANSAMT>
<TRANSDATETIME><bean:write name="baltransfrom" property="transDateTime"/></TRANSDATETIME>
<BANK><bean:write name="baltransfrom" property="bcoBank"/></BANK>
<BALANCE>0</BALANCE>
<STATUS>20</STATUS>
<REASON>VB Auth failed</REASON>
</SUBK_GATEWAY>
<% }
else {
%>

<bean:write name="baltransfrom" property="bcoID"/>~<bean:write name="baltransfrom" property="bcoMobile"/>~<bean:write name="baltransfrom" property="tranID"/>~<bean:write name="baltransfrom" property="srcCUSMob"/>~<bean:write name="baltransfrom" property="cusName"/>~<bean:write name="baltransfrom" property="transType"/>~<bean:write name="baltransfrom" property="transAMT"/>~<bean:write name="baltransfrom" property="transDateTime"/>~bean:write name="baltransfrom" property="bcoBank"/>~0~20~VB Auth failed

<%}%>