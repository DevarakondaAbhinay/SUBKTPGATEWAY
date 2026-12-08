<%@taglib uri="/WEB-INF/includes/struts-bean.tld"  prefix="bean"%>
<%
String channel=request.getAttribute("channelForRes").toString();
if(!channel.equalsIgnoreCase("IVR"))
{
%>
<SUBK_GATEWAY>
<BCOID><bean:write name="FundTransferForm" property="bcoID"/></BCOID>
<BCOMOBILE><bean:write name="FundTransferForm" property="bcoMobile"/></BCOMOBILE>
<TRANSID><bean:write name="FundTransferForm" property="transid"/></TRANSID>
<CUSMOBILE><bean:write name="FundTransferForm" property="srcCUSMob"/></CUSMOBILE>
<CUSNAME><bean:write name="FundTransferForm" property="cusName"/></CUSNAME>
<TRANSTYPE><bean:write name="FundTransferForm" property="transType"/></TRANSTYPE>
<SERVICE_TYPE><bean:write name="FundTransferForm" property="serviceType"/></SERVICE_TYPE>
<TRANSAMT><bean:write name="FundTransferForm" property="transAMT"/></TRANSAMT>
<TRANSDATETIME><bean:write name="FundTransferForm" property="transDateTime"/></TRANSDATETIME>
<BANK><bean:write name="FundTransferForm" property="bank"/></BANK>
<CUSTACCNO><bean:write name="FundTransferForm" property="saccount"/></CUSTACCNO>
<TCUSTACCNO><bean:write name="FundTransferForm" property="daccount"/></TCUSTACCNO>
<BALANCE><bean:write name="FundTransferForm" property="balance"/></BALANCE>
<STATUS><bean:write name="FundTransferForm" property="status"/></STATUS>
<REASON><bean:write name="FundTransferForm" property="reason"/></REASON>
</SUBK_GATEWAY>
<%
}else{
%>

<bean:write name="FundTransferForm" property="bcoID"/>~<bean:write name="FundTransferForm" property="bcoMobile"/>~<bean:write name="FundTransferForm" property="transid"/>~<bean:write name="FundTransferForm" property="srcCUSMob"/>~<bean:write name="FundTransferForm" property="cusName"/>~<bean:write name="FundTransferForm" property="transType"/>~<bean:write name="FundTransferForm" property="transAMT"/>~<bean:write name="FundTransferForm" property="transDateTime"/>~<bean:write name="FundTransferForm" property="bank"/>~<bean:write name="FundTransferForm" property="saccount"/>~<bean:write name="FundTransferForm" property="daccount"/>~<bean:write name="FundTransferForm" property="balance"/>~<bean:write name="FundTransferForm" property="status"/>~<bean:write name="FundTransferForm" property="reason"/>

<%	
}
%>