<%@taglib uri="/WEB-INF/includes/struts-bean.tld" prefix="bean" %>
<%
String channel=request.getAttribute("channelForRes").toString();
if(!channel.equalsIgnoreCase("IVR"))
{
%>
<SUBK_GATEWAY>
<BCOID><bean:write name="baltransfrom" property="bcoID"/></BCOID>  
<BCOMOBILE><bean:write name="baltransfrom" property="bcoMobile"/></BCOMOBILE>
<TRANSID><bean:write name="startBal" property="tranID"/></TRANSID>
<CUSMOBILE><bean:write name="baltransfrom" property="srcCUSMob"/></CUSMOBILE>
<CUSNAME><bean:write name="baltransfrom" property="cusName"/></CUSNAME>
<TRANSTYPE>BALANCE ENQUIRY</TRANSTYPE>
<TRANSAMT><bean:write name="baltransfrom" property="transAMT"/></TRANSAMT>
<TRANSDATETIME><bean:write name="baltransfrom" property="transDateTime"/></TRANSDATETIME>
<BANK><bean:write name="baltransfrom" property="bcoBank"/></BANK>
<CUSTACCNO><bean:write name="startBal" property="cusSRCACC"/></CUSTACCNO>
<BALANCE><bean:write name="startBal" property="srcBal"/></BALANCE>
<STATUS><bean:write name="startBal" property="rescode"/></STATUS>
<REASON><bean:write name="startBal" property="desp"/></REASON>
</SUBK_GATEWAY>
<%
}else{
%>

<bean:write name="baltransfrom" property="bcoID"/>~<bean:write name="baltransfrom" property="bcoMobile"/>~<bean:write name="startBal" property="tranID"/>~<bean:write name="baltransfrom" property="srcCUSMob"/>~ <bean:write name="baltransfrom" property="cusName"/>~BALANCE ENQUIRY~ <bean:write name="baltransfrom" property="transAMT"/>~<bean:write name="baltransfrom" property="transDateTime"/>~<bean:write name="baltransfrom" property="bcoBank"/>~<bean:write name="startBal" property="cusSRCACC"/>~~<bean:write name="startBal" property="srcBal"/>~<bean:write name="startBal" property="rescode"/>~<bean:write name="startBal" property="desp"/>

<%}
%>
