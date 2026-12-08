<%@taglib uri="/WEB-INF/includes/struts-bean.tld" prefix="bean" %>
<%
String channel=request.getAttribute("channelForRes").toString();
 
if(!channel.equalsIgnoreCase("IVR"))
{
%>
<SUBK_GATEWAY>
<BCOID><bean:write name="minitransfrom" property="bcoID"/></BCOID>  
<BCOMOBILE><bean:write name="minitransfrom" property="bcoMobile"/></BCOMOBILE>
<TRANSID><bean:write name="startMini" property="tranID"/></TRANSID>
<CUSMOBILE><bean:write name="minitransfrom" property="srcCUSMob"/></CUSMOBILE>
<CUSNAME><bean:write name="minitransfrom" property="cusName"/></CUSNAME>
<TRANSTYPE>MINI STATEMENT</TRANSTYPE>
<SERVICE_TYPE><bean:write name="minitransfrom" property="serviceType"/></SERVICE_TYPE>
<TRANSAMT><bean:write name="minitransfrom" property="transAMT"/></TRANSAMT>
<TRANSDATETIME><bean:write name="minitransfrom" property="transDateTime"/></TRANSDATETIME>
<BANK><bean:write name="minitransfrom" property="bcoBank"/></BANK>
<CUSTACCNO><bean:write name="startMini" property="cusSRCACC"/></CUSTACCNO>
<BALANCE><bean:write name="startMini" property="srcBal"/></BALANCE>
<STATUS><bean:write name="minitransfrom" property="bcoReason"/></STATUS>
<REASON><bean:write name="minitransfrom" property="bcoDesp"/></REASON>
</SUBK_GATEWAY>

<%
}else{
%>

<bean:write name="minitransfrom" property="bcoID"/>~<bean:write name="minitransfrom" property="bcoMobile"/>~<bean:write name="startMini" property="tranID"/>~<bean:write name="minitransfrom" property="srcCUSMob"/>~<bean:write name="minitransfrom" property="cusName"/>~MINI STATEMENT~<bean:write name="minitransfrom" property="transAMT"/>~<bean:write name="minitransfrom" property="transDateTime"/>~<bean:write name="minitransfrom" property="bcoBank"/>~<bean:write name="startMini" property="cusSRCACC"/>~~<bean:write name="startMini" property="srcBal"/>~<bean:write name="minitransfrom" property="bcoReason"/>~<bean:write name="minitransfrom" property="bcoDesp"/>

<%	
}
%>