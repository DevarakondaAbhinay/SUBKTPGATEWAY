<%@taglib uri="/WEB-INF/includes/struts-bean.tld" prefix="bean" %>
<%
String channel=request.getAttribute("channelForRes").toString();
if(!channel.equalsIgnoreCase("IVR"))
{
%>
<SUBK_GATEWAY>
<BCOID><bean:write name="minitransfrom" property="bcoID"/></BCOID>  
<BCOMOBILE><bean:write name="minitransfrom" property="bcoMobile"/></BCOMOBILE>
<TRANSID><bean:write name="minitransfrom" property="tranID"/></TRANSID>
<CUSMOBILE><bean:write name="minitransfrom" property="srcCUSMob"/></CUSMOBILE>
<CUSNAME><bean:write name="minitransfrom" property="cusName"/></CUSNAME>
<TRANSTYPE><bean:write name="minitransfrom" property="transType"/></TRANSTYPE>
<TRANSAMT><bean:write name="minitransfrom" property="transAMT"/></TRANSAMT>
<TRANSDATETIME><bean:write name="minitransfrom" property="transDateTime"/></TRANSDATETIME>
<BANK><bean:write name="minitransfrom" property="bcoBank"/></BANK>
<BALANCE>0</BALANCE>
<STATUS>20</STATUS>
<REASON>VB Auth failed</REASON>
</SUBK_GATEWAY>
<%}
else {
%>

<bean:write name="minitransfrom" property="bcoID"/>~ <bean:write name="minitransfrom" property="bcoMobile"/>~<bean:write name="minitransfrom" property="tranID"/>~<bean:write name="minitransfrom" property="srcCUSMob"/>~<bean:write name="minitransfrom" property="cusName"/>~<bean:write name="minitransfrom" property="transType"/>~<bean:write name="minitransfrom" property="transAMT"/>~<bean:write name="minitransfrom" property="transDateTime"/>~<bean:write name="minitransfrom" property="bcoBank"/>~0~20~VB Auth failed~

<%}%>