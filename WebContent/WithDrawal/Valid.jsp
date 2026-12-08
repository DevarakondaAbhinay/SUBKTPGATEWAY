<%@taglib uri="/WEB-INF/includes/struts-bean.tld"  prefix="bean"%>
<%
String channel=request.getAttribute("channelForRes").toString();
if(!channel.equalsIgnoreCase("IVR"))
{
%>
<SUBK_GATEWAY>
<BCOID><bean:write name="WithDrawalForm" property="bcoID"/></BCOID>
<BCOMOBILE><bean:write name="WithDrawalForm" property="bcoMobile"/></BCOMOBILE>
<TRANSID><bean:write name="WithDrawalForm" property="transid"/></TRANSID>
<CUSMOBILE><bean:write name="WithDrawalForm" property="srcCUSMob"/></CUSMOBILE>
<CUSNAME><bean:write name="WithDrawalForm" property="cusName"/></CUSNAME>
<TRANSTYPE><bean:write name="WithDrawalForm" property="transType"/></TRANSTYPE>
<SERVICE_TYPE><bean:write name="WithDrawalForm" property="serviceType"/></SERVICE_TYPE>

<TRANSAMT><bean:write name="WithDrawalForm" property="transAMT"/></TRANSAMT>
<TRANSDATETIME><bean:write name="WithDrawalForm" property="transDateTime"/></TRANSDATETIME>
<BANK><bean:write name="WithDrawalForm" property="bank"/></BANK>
<CUSTACCNO><bean:write name="WithDrawalForm" property="saccount"/></CUSTACCNO>
<TCUSTACCNO><bean:write name="WithDrawalForm" property="daccount"/></TCUSTACCNO>
<BALANCE><bean:write name="WithDrawalForm" property="balance"/></BALANCE>
<PRIZE_MNY><bean:write name="WithDrawalForm" property="prizeMoney"/></PRIZE_MNY>
<STATUS><bean:write name="WithDrawalForm" property="status"/></STATUS>
<REASON><bean:write name="WithDrawalForm" property="reason"/></REASON>
</SUBK_GATEWAY>
<% }
else {
%>

<bean:write name="WithDrawalForm" property="bcoID"/>~<bean:write name="WithDrawalForm" property="bcoMobile"/>~<bean:write name="WithDrawalForm" property="transid"/>~<bean:write name="WithDrawalForm" property="srcCUSMob"/>~<bean:write name="WithDrawalForm" property="cusName"/>~<bean:write name="WithDrawalForm" property="transType"/>~<bean:write name="WithDrawalForm" property="transAMT"/>~<bean:write name="WithDrawalForm" property="transDateTime"/>~<bean:write name="WithDrawalForm" property="bank"/>~<bean:write name="WithDrawalForm" property="saccount"/>~<bean:write name="WithDrawalForm" property="daccount"/>~<bean:write name="WithDrawalForm" property="balance"/>~<bean:write name="WithDrawalForm" property="status"/>~<bean:write name="WithDrawalForm" property="reason"/>

<%}%>