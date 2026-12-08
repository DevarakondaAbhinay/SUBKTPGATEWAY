<%@taglib  uri="/WEB-INF/includes/struts-bean.tld" prefix="bean" %>

<%
System.out.println("BankLoanRecovery.jsp");
%>

<SUBK_GATEWAY>
<BCOID><bean:write name="DepositForm" property="bcoID"/></BCOID>
<BCOMOBILE><bean:write name="DepositForm" property="bcoMobile"/></BCOMOBILE>
<TRANSID><bean:write name="DepositForm" property="transid"/></TRANSID>
<CUSMOBILE><bean:write name="DepositForm" property="srcCUSMob"/></CUSMOBILE>
<CUSNAME><bean:write name="DepositForm" property="cusName"/></CUSNAME>
<TRANSTYPE><bean:write name="DepositForm" property="transType"/></TRANSTYPE>
<SERVICE_TYPE><bean:write name="DepositForm" property="serviceType"/></SERVICE_TYPE>
<TRANSAMT><bean:write name="DepositForm" property="transAMT"/></TRANSAMT>
<TRANSDATETIME><bean:write name="DepositForm" property="transDateTime"/></TRANSDATETIME>
<BANK><bean:write name="DepositForm" property="bank"/></BANK>
<CUSTACCNO><bean:write name="DepositForm" property="saccount"/></CUSTACCNO>
<TCUSTACCNO><bean:write name="DepositForm" property="daccount"/></TCUSTACCNO>
<BALANCE><bean:write name="DepositForm" property="balance"/></BALANCE>
<PRIZE_MNY><bean:write name="DepositForm" property="prizeMoney"/></PRIZE_MNY>
<STATUS><bean:write name="DepositForm" property="status"/></STATUS>
<REASON><bean:write name="DepositForm" property="reason"/></REASON>
</SUBK_GATEWAY>
