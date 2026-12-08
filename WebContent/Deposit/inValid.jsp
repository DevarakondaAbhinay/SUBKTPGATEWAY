<%@taglib uri="/WEB-INF/includes/struts-bean.tld"  prefix="bean"%>
<%
String channel=request.getAttribute("channelForRes").toString();
if(!channel.equalsIgnoreCase("IVR"))
{
%>
<% String status=request.getParameter("status"); 
if(status.equalsIgnoreCase("inBcoMobileNo")) {%>
<SUBK_GATEWAY>
<BCOID><bean:write name="DepositForm" property="bcoID"/></BCOID>
<BCOMOBILE><bean:write name="DepositForm" property="bcoMobile"/></BCOMOBILE>
<TRANSID></TRANSID>
<CUSMOBILE><bean:write name="DepositForm" property="srcCUSMob"/></CUSMOBILE>
<CUSNAME><bean:write name="DepositForm" property="cusName"/></CUSNAME >
<TRANSTYPE><bean:write name="DepositForm" property="transType"/></TRANSTYPE>
<TRANSAMT><bean:write name="DepositForm" property="transAMT"/></TRANSAMT>
<TRANSDATETIME></TRANSDATETIME>
<BANK><bean:write name="DepositForm" property="bank"/></BANK>
<BALANCE><bean:write name="DepositForm" property="balance"/></BALANCE>
<STATUS><bean:message key="Deposit.invalid_bcoMobileno_Status"/></STATUS>
<REASON><bean:message key="Deposit.invalid_bcoMobileno_Reason"/></REASON>
</SUBK_GATEWAY>
<% } 
else if(status.equalsIgnoreCase("MappingServerError")) {%>
<SUBK_GATEWAY>
<BCOID><bean:write name="DepositForm" property="bcoID"/></BCOID>
<BCOMOBILE><bean:write name="DepositForm" property="bcoMobile"/></BCOMOBILE>
<TRANSID></TRANSID>
<CUSMOBILE><bean:write name="DepositForm" property="srcCUSMob"/></CUSMOBILE>
<CUSNAME><bean:write name="DepositForm" property="cusName"/></CUSNAME >
<TRANSTYPE><bean:write name="DepositForm" property="transType"/></TRANSTYPE>
<TRANSAMT><bean:write name="DepositForm" property="transAMT"/></TRANSAMT>
<TRANSDATETIME></TRANSDATETIME>
<BANK><bean:write name="DepositForm" property="bank"/></BANK>
<BALANCE><bean:write name="DepositForm" property="balance"/></BALANCE>
<STATUS><bean:message key="Deposit.MappingServerError_Status"/></STATUS>
<REASON><bean:message key="Deposit.MappingServerError_Reason"/></REASON>
</SUBK_GATEWAY>
<% }

else if(status.equalsIgnoreCase("MappingServerError0")) {%>
<SUBK_GATEWAY>
<BCOID><bean:write name="DepositForm" property="bcoID"/></BCOID>
<BCOMOBILE><bean:write name="DepositForm" property="bcoMobile"/></BCOMOBILE>
<TRANSID></TRANSID>
<CUSMOBILE><bean:write name="DepositForm" property="srcCUSMob"/></CUSMOBILE>
<CUSNAME><bean:write name="DepositForm" property="cusName"/></CUSNAME >
<TRANSTYPE><bean:write name="DepositForm" property="transType"/></TRANSTYPE>
<TRANSAMT><bean:write name="DepositForm" property="transAMT"/></TRANSAMT>
<TRANSDATETIME></TRANSDATETIME>
<BANK><bean:write name="DepositForm" property="bank"/></BANK>
<BALANCE><bean:write name="DepositForm" property="balance"/></BALANCE>
<STATUS><bean:message key="Deposit.MappingServerError_Status0"/></STATUS>
<REASON><bean:message key="Deposit.MappingServerError_Reason0"/></REASON>
</SUBK_GATEWAY>
<% }






else if(status.equalsIgnoreCase("invalid_customer_Bank")) {%>
<SUBK_GATEWAY>
<BCOID><bean:write name="DepositForm" property="bcoID"/></BCOID>
<BCOMOBILE><bean:write name="DepositForm" property="bcoMobile"/></BCOMOBILE>
<TRANSID></TRANSID>
<CUSMOBILE><bean:write name="DepositForm" property="srcCUSMob"/></CUSMOBILE>
<CUSNAME><bean:write name="DepositForm" property="cusName"/></CUSNAME >
<TRANSTYPE><bean:write name="DepositForm" property="transType"/></TRANSTYPE>
<TRANSAMT><bean:write name="DepositForm" property="transAMT"/></TRANSAMT>
<TRANSDATETIME></TRANSDATETIME>
<BANK><bean:write name="DepositForm" property="bank"/></BANK>
<BALANCE><bean:write name="DepositForm" property="balance"/></BALANCE>
<STATUS><bean:message key="Deposit.invalid_customer_Bank_Status"/></STATUS>
<REASON><bean:message key="Deposit.invalid_customer_Bank_Reason"/></REASON>
</SUBK_GATEWAY>
<% }

else if(status.equalsIgnoreCase("invalid_BCO_inactive")) {%>
<SUBK_GATEWAY>
<BCOID><bean:write name="DepositForm" property="bcoID"/></BCOID>
<BCOMOBILE><bean:write name="DepositForm" property="bcoMobile"/></BCOMOBILE>
<TRANSID></TRANSID>
<CUSMOBILE><bean:write name="DepositForm" property="srcCUSMob"/></CUSMOBILE>
<CUSNAME><bean:write name="DepositForm" property="cusName"/></CUSNAME >
<TRANSTYPE><bean:write name="DepositForm" property="transType"/></TRANSTYPE>
<TRANSAMT><bean:write name="DepositForm" property="transAMT"/></TRANSAMT>
<TRANSDATETIME></TRANSDATETIME>
<BANK><bean:write name="DepositForm" property="bank"/></BANK>
<BALANCE><bean:write name="DepositForm" property="balance"/></BALANCE>
<STATUS><bean:message key="Deposit.invalid_BCO_inactive_Status"/></STATUS>
<REASON><bean:message key="Deposit.invalid_BCO_inactive_Reason"/></REASON>
</SUBK_GATEWAY>
<% }


else if(status.equalsIgnoreCase("invalid_Txfailed")) {%>
<SUBK_GATEWAY>
<BCOID><bean:write name="DepositForm" property="bcoID"/></BCOID>
<BCOMOBILE><bean:write name="DepositForm" property="bcoMobile"/></BCOMOBILE>
<TRANSID><bean:write name="DepositForm" property="transid"/></TRANSID>
<CUSMOBILE><bean:write name="DepositForm" property="srcCUSMob"/></CUSMOBILE>
<CUSNAME><bean:write name="DepositForm" property="cusName"/></CUSNAME >
<TRANSTYPE><bean:write name="DepositForm" property="transType"/></TRANSTYPE>
<TRANSAMT><bean:write name="DepositForm" property="transAMT"/></TRANSAMT>
<TRANSDATETIME><bean:write name="DepositForm" property="transDateTime"/></TRANSDATETIME>
<BANK><bean:write name="DepositForm" property="bank"/></BANK>
<CUSTACCNO><bean:write name="DepositForm" property="saccount"/></CUSTACCNO>
<TCUSTACCNO><bean:write name="DepositForm" property="daccount"/></TCUSTACCNO>
<BALANCE><bean:write name="DepositForm" property="balance"/></BALANCE>
<STATUS><bean:message key="Deposit.invalid_Txfailed_Status"/></STATUS>
<REASON><bean:write name="DepositForm" property="reason"/></REASON>
</SUBK_GATEWAY>
<% }

else if(status.equalsIgnoreCase("inSourceCusMob")) {%>
<SUBK_GATEWAY>
<BCOID><bean:write name="DepositForm" property="bcoID"/></BCOID>
<BCOMOBILE><bean:write name="DepositForm" property="bcoMobile"/></BCOMOBILE>
<TRANSID></TRANSID>
<CUSMOBILE><bean:write name="DepositForm" property="srcCUSMob"/></CUSMOBILE>
<CUSNAME><bean:write name="DepositForm" property="cusName"/></CUSNAME >
<TRANSTYPE><bean:write name="DepositForm" property="transType"/></TRANSTYPE>
<TRANSAMT><bean:write name="DepositForm" property="transAMT"/></TRANSAMT>
<TRANSDATETIME></TRANSDATETIME>
<BANK><bean:write name="DepositForm" property="bank"/></BANK>
<BALANCE><bean:write name="DepositForm" property="balance"/></BALANCE>
<STATUS><bean:message key="Deposit.invalid_sourceCusMobile_Status"/></STATUS>
<REASON><bean:message key="Deposit.invalid_sourceCusMobile_Reason"/></REASON>
</SUBK_GATEWAY>
<% }
else if(status.equalsIgnoreCase("inSourceCusPin")) {%>
<SUBK_GATEWAY>
<BCOID><bean:write name="DepositForm" property="bcoID"/></BCOID>
<BCOMOBILE><bean:write name="DepositForm" property="bcoMobile"/></BCOMOBILE>
<TRANSID></TRANSID>
<CUSMOBILE><bean:write name="DepositForm" property="srcCUSMob"/></CUSMOBILE>
<CUSNAME><bean:write name="DepositForm" property="cusName"/></CUSNAME >
<TRANSTYPE><bean:write name="DepositForm" property="transType"/></TRANSTYPE>
<TRANSAMT><bean:write name="DepositForm" property="transAMT"/></TRANSAMT>
<TRANSDATETIME></TRANSDATETIME>
<BANK><bean:write name="DepositForm" property="bank"/></BANK>
<BALANCE><bean:write name="DepositForm" property="balance"/></BALANCE>
<STATUS><bean:message key="Deposit.invalid_sourceCusPIN_Status"/></STATUS>
<REASON><bean:message key="Deposit.invalid_sourceCusPIN_Reason"/></REASON>
</SUBK_GATEWAY>
<% }
else if(status.equalsIgnoreCase("invalid_cusInactive")) {%>
<SUBK_GATEWAY>
<BCOID><bean:write name="DepositForm" property="bcoID"/></BCOID>
<BCOMOBILE><bean:write name="DepositForm" property="bcoMobile"/></BCOMOBILE>
<TRANSID></TRANSID>
<CUSMOBILE><bean:write name="DepositForm" property="srcCUSMob"/></CUSMOBILE>
<CUSNAME><bean:write name="DepositForm" property="cusName"/></CUSNAME >
<TRANSTYPE><bean:write name="DepositForm" property="transType"/></TRANSTYPE>
<TRANSAMT><bean:write name="DepositForm" property="transAMT"/></TRANSAMT>
<TRANSDATETIME></TRANSDATETIME>
<BANK><bean:write name="DepositForm" property="bank"/></BANK>
<BALANCE><bean:write name="DepositForm" property="balance"/></BALANCE>
<STATUS><bean:message key="Deposit.invalid_cusMobile_Status"/></STATUS>
<REASON><bean:message key="Deposit.invalid_cusMobile_Reason"/></REASON>
</SUBK_GATEWAY>
<% }
else if(status.equalsIgnoreCase("inBcoPin")) {%>
<SUBK_GATEWAY>
<BCOID><bean:write name="DepositForm" property="bcoID"/></BCOID>
<BCOMOBILE><bean:write name="DepositForm" property="bcoMobile"/></BCOMOBILE>
<TRANSID></TRANSID>
<CUSMOBILE><bean:write name="DepositForm" property="srcCUSMob"/></CUSMOBILE>
<CUSNAME><bean:write name="DepositForm" property="cusName"/></CUSNAME >
<TRANSTYPE><bean:write name="DepositForm" property="transType"/></TRANSTYPE>
<TRANSAMT><bean:write name="DepositForm" property="transAMT"/></TRANSAMT>
<TRANSDATETIME></TRANSDATETIME>
<BANK><bean:write name="DepositForm" property="bank"/></BANK>
<BALANCE><bean:write name="DepositForm" property="balance"/></BALANCE>
<STATUS><bean:message key="Deposit.invalid_bcoPin_Status"/></STATUS>
<REASON><bean:message key="Deposit.invalid_bcoPin_Reason"/></REASON>
</SUBK_GATEWAY>
<% }
else if(status.equalsIgnoreCase("inBcoMobile")) {%>
<SUBK_GATEWAY>
<BCOID><bean:write name="DepositForm" property="bcoID"/></BCOID>
<BCOMOBILE><bean:write name="DepositForm" property="bcoMobile"/></BCOMOBILE>
<TRANSID></TRANSID>
<CUSMOBILE><bean:write name="DepositForm" property="srcCUSMob"/></CUSMOBILE>
<CUSNAME><bean:write name="DepositForm" property="cusName"/></CUSNAME >
<TRANSTYPE><bean:write name="DepositForm" property="transType"/></TRANSTYPE>
<TRANSAMT><bean:write name="DepositForm" property="transAMT"/></TRANSAMT>
<TRANSDATETIME></TRANSDATETIME>
<BANK><bean:write name="DepositForm" property="bank"/></BANK>
<BALANCE><bean:write name="DepositForm" property="balance"/></BALANCE>
<STATUS><bean:message key="Deposit.invalid_bcoMobile_Status"/></STATUS>
<REASON><bean:message key="Deposit.invalid_bcoMobile_Reason"/></REASON>
</SUBK_GATEWAY>
<% }
else if(status.equalsIgnoreCase("inCustomer")) {%>
<SUBK_GATEWAY>
<BCOID><bean:write name="DepositForm" property="bcoID"/></BCOID>
<BCOMOBILE><bean:write name="DepositForm" property="bcoMobile"/></BCOMOBILE>
<TRANSID></TRANSID>
<CUSMOBILE><bean:write name="DepositForm" property="srcCUSMob"/></CUSMOBILE>
<CUSNAME><bean:write name="DepositForm" property="cusName"/></CUSNAME >
<TRANSTYPE><bean:write name="DepositForm" property="transType"/></TRANSTYPE>
<TRANSAMT><bean:write name="DepositForm" property="transAMT"/></TRANSAMT>
<TRANSDATETIME></TRANSDATETIME>
<BANK><bean:write name="DepositForm" property="bank"/></BANK>
<BALANCE><bean:write name="DepositForm" property="balance"/></BALANCE>
<STATUS><bean:message key="Deposit.invalid_customer_Status"/></STATUS>
<REASON><bean:message key="Deposit.invalid_customer_Reason"/></REASON>
</SUBK_GATEWAY>
<% }
else if(status.equalsIgnoreCase("inBank")) {%>
<SUBK_GATEWAY>
<BCOID><bean:write name="DepositForm" property="bcoID"/></BCOID>
<BCOMOBILE><bean:write name="DepositForm" property="bcoMobile"/></BCOMOBILE>
<TRANSID></TRANSID>
<CUSMOBILE><bean:write name="DepositForm" property="srcCUSMob"/></CUSMOBILE>
<CUSNAME><bean:write name="DepositForm" property="cusName"/></CUSNAME >
<TRANSTYPE><bean:write name="DepositForm" property="transType"/></TRANSTYPE>
<TRANSAMT><bean:write name="DepositForm" property="transAMT"/></TRANSAMT>
<TRANSDATETIME></TRANSDATETIME>
<BANK><bean:write name="DepositForm" property="bank"/></BANK>
<BALANCE><bean:write name="DepositForm" property="balance"/></BALANCE>
<STATUS><bean:message key="Deposit.invalid_Bank_Status"/></STATUS>
<REASON><bean:message key="Deposit.invalid_Bank_Reason"/></REASON>
</SUBK_GATEWAY>
<% }
else if(status.equalsIgnoreCase("inAuth")) {%>
<SUBK_GATEWAY>
<BCOID><bean:write name="DepositForm" property="bcoID"/></BCOID>
<BCOMOBILE><bean:write name="DepositForm" property="bcoMobile"/></BCOMOBILE>
<TRANSID></TRANSID>
<CUSMOBILE><bean:write name="DepositForm" property="srcCUSMob"/></CUSMOBILE>
<CUSNAME><bean:write name="DepositForm" property="cusName"/></CUSNAME >
<TRANSTYPE><bean:write name="DepositForm" property="transType"/></TRANSTYPE>
<TRANSAMT><bean:write name="DepositForm" property="transAMT"/></TRANSAMT>
<TRANSDATETIME></TRANSDATETIME>
<BANK><bean:write name="DepositForm" property="bank"/></BANK>
<BALANCE><bean:write name="DepositForm" property="balance"/></BALANCE>
<STATUS><bean:message key="Deposit.invalid_auth_Status"/></STATUS>
<REASON><bean:message key="Deposit.invalid_auth_Reason"/></REASON>
</SUBK_GATEWAY>
<% }
else if(status.equalsIgnoreCase("inFloatAmount")) {%>
<SUBK_GATEWAY>
<BCOID><bean:write name="DepositForm" property="bcoID"/></BCOID>
<BCOMOBILE><bean:write name="DepositForm" property="bcoMobile"/></BCOMOBILE>
<TRANSID></TRANSID>
<CUSMOBILE><bean:write name="DepositForm" property="srcCUSMob"/></CUSMOBILE>
<CUSNAME><bean:write name="DepositForm" property="cusName"/></CUSNAME >
<TRANSTYPE><bean:write name="DepositForm" property="transType"/></TRANSTYPE>
<TRANSAMT><bean:write name="DepositForm" property="transAMT"/></TRANSAMT>
<TRANSDATETIME></TRANSDATETIME>
<BANK><bean:write name="DepositForm" property="bank"/></BANK>
<BALANCE><bean:write name="DepositForm" property="balance"/></BALANCE>
<STATUS><bean:message key="Deposit.invalid_FloatAmount_Status"/></STATUS>
<REASON><bean:message key="Deposit.invalid_FloatAmount_Reason"/></REASON>
</SUBK_GATEWAY>
<% } 


else if(status.equalsIgnoreCase("TRANSACTION_FAILED")) {%>
<SUBK_GATEWAY>
<BCOID><bean:write name="DepositForm" property="bcoID"/></BCOID>
<BCOMOBILE><bean:write name="DepositForm" property="bcoMobile"/></BCOMOBILE>
<TRANSID></TRANSID>
<CUSMOBILE><bean:write name="DepositForm" property="srcCUSMob"/></CUSMOBILE>
<CUSNAME><bean:write name="DepositForm" property="cusName"/></CUSNAME >
<TRANSTYPE><bean:write name="DepositForm" property="transType"/></TRANSTYPE>
<TRANSAMT><bean:write name="DepositForm" property="transAMT"/></TRANSAMT>
<TRANSDATETIME></TRANSDATETIME>
<BANK><bean:write name="DepositForm" property="bank"/></BANK>
<BALANCE><bean:write name="DepositForm" property="balance"/></BALANCE>
<STATUS><bean:write name="DepositForm" property="status"/></STATUS>
<REASON><bean:write name="DepositForm" property="reason"/></REASON>

</SUBK_GATEWAY>
<% }







else if(status.equalsIgnoreCase("invalid_Channel")) {%>
<SUBK_GATEWAY>
<BCOID><bean:write name="DepositForm" property="bcoID"/></BCOID>
<BCOMOBILE><bean:write name="DepositForm" property="bcoMobile"/></BCOMOBILE>
<TRANSID></TRANSID>
<CUSMOBILE><bean:write name="DepositForm" property="srcCUSMob"/></CUSMOBILE>
<CUSNAME><bean:write name="DepositForm" property="cusName"/></CUSNAME >
<TRANSTYPE><bean:write name="DepositForm" property="transType"/></TRANSTYPE>
<TRANSAMT><bean:write name="DepositForm" property="transAMT"/></TRANSAMT>
<TRANSDATETIME></TRANSDATETIME>
<BANK><bean:write name="DepositForm" property="bank"/></BANK>
<BALANCE><bean:write name="DepositForm" property="balance"/></BALANCE>
<STATUS><bean:message key="Deposit.invalid_Channel_Status"/></STATUS>
<REASON><bean:message key="Deposit.invalid_Channel_Reason"/></REASON>
</SUBK_GATEWAY>
<% } 


else if(status.equalsIgnoreCase("inProcess_Check")) {%>
<SUBK_GATEWAY>
<BCOID><bean:write name="DepositForm" property="bcoID"/></BCOID>
<BCOMOBILE><bean:write name="DepositForm" property="bcoMobile"/></BCOMOBILE>
<TRANSID></TRANSID>
<CUSMOBILE><bean:write name="DepositForm" property="srcCUSMob"/></CUSMOBILE>
<CUSNAME><bean:write name="DepositForm" property="cusName"/></CUSNAME >
<TRANSTYPE><bean:write name="DepositForm" property="transType"/></TRANSTYPE>
<TRANSAMT><bean:write name="DepositForm" property="transAMT"/></TRANSAMT>
<TRANSDATETIME></TRANSDATETIME>
<BANK><bean:write name="DepositForm" property="bank"/></BANK>
<BALANCE><bean:write name="DepositForm" property="balance"/></BALANCE>
<STATUS><bean:message key="Deposit.inProcess_Check_Status"/></STATUS>
<REASON><bean:message key="Deposit.inProcess_Check_Reason"/></REASON>
</SUBK_GATEWAY>
<% } 
else if(status.equalsIgnoreCase("Service_DISABLE_BANK")) {%>
<SUBK_GATEWAY>
<BCOID><bean:write name="DepositForm" property="bcoID"/></BCOID>
<BCOMOBILE><bean:write name="DepositForm" property="bcoMobile"/></BCOMOBILE>
<TRANSID></TRANSID>
<CUSMOBILE><bean:write name="DepositForm" property="srcCUSMob"/></CUSMOBILE>
<CUSNAME><bean:write name="DepositForm" property="cusName"/></CUSNAME >
<TRANSTYPE><bean:write name="DepositForm" property="transType"/></TRANSTYPE>
<TRANSAMT><bean:write name="DepositForm" property="transAMT"/></TRANSAMT>
<TRANSDATETIME></TRANSDATETIME>
<BANK><bean:write name="DepositForm" property="bank"/></BANK>
<BALANCE><bean:write name="DepositForm" property="balance"/></BALANCE>
<STATUS><bean:message key="error.balance.message333_status"/></STATUS>
<REASON><bean:message key="error.balance.message333"/></REASON>
</SUBK_GATEWAY>
<% } 
else if(status.equalsIgnoreCase("invalid_Authtype")) {%>
<SUBK_GATEWAY>
<BCOID><bean:write name="DepositForm" property="bcoID"/></BCOID>
<BCOMOBILE><bean:write name="DepositForm" property="bcoMobile"/></BCOMOBILE>
<TRANSID></TRANSID>
<CUSMOBILE><bean:write name="DepositForm" property="srcCUSMob"/></CUSMOBILE>
<CUSNAME><bean:write name="DepositForm" property="cusName"/></CUSNAME >
<TRANSTYPE><bean:write name="DepositForm" property="transType"/></TRANSTYPE>
<TRANSAMT><bean:write name="DepositForm" property="transAMT"/></TRANSAMT>
<TRANSDATETIME></TRANSDATETIME>
<BANK><bean:write name="DepositForm" property="bank"/></BANK>
<BALANCE><bean:write name="DepositForm" property="balance"/></BALANCE>
<STATUS><bean:message key="Deposit.invalid_Authtype_Status"/></STATUS>
<REASON><bean:message key="check.delayInproces.message33"/></REASON>
</SUBK_GATEWAY>
<% } 

// code to send failure response if service is down
else if(status.equalsIgnoreCase("servicedown")) {%>
<SUBK_GATEWAY>
<BCOID><bean:write name="DepositForm" property="bcoID"/></BCOID>
<BCOMOBILE><bean:write name="DepositForm" property="bcoMobile"/></BCOMOBILE>
<TRANSID></TRANSID>
<CUSMOBILE><bean:write name="DepositForm" property="srcCUSMob"/></CUSMOBILE>
<CUSNAME><bean:write name="DepositForm" property="cusName"/></CUSNAME >
<TRANSTYPE><bean:write name="DepositForm" property="transType"/></TRANSTYPE>
<TRANSAMT><bean:write name="DepositForm" property="transAMT"/></TRANSAMT>
<TRANSDATETIME></TRANSDATETIME>
<BANK><bean:write name="DepositForm" property="bank"/></BANK>
<BALANCE><bean:write name="DepositForm" property="balance"/></BALANCE>
<STATUS>S1</STATUS>
<REASON><bean:write name="DepositForm" property="reason" /></REASON>
</SUBK_GATEWAY>
<% } 


%>
<%
}else{
%>
<% String status=request.getParameter("status"); 
if(status.equalsIgnoreCase("inBcoMobileNo")) {%>

<bean:write name="DepositForm" property="bcoID"/>~<bean:write name="DepositForm" property="bcoMobile"/>~~<bean:write name="DepositForm" property="srcCUSMob"/>~<bean:write name="DepositForm" property="cusName"/>~<bean:write name="DepositForm" property="transType"/>~<bean:write name="DepositForm" property="transAMT"/>~~<bean:write name="DepositForm" property="bank"/>~~~<bean:write name="DepositForm" property="balance"/>~<bean:message key="Deposit.invalid_bcoMobileno_Status"/>~<bean:message key="Deposit.invalid_bcoMobileno_Reason"/>

<% } 
else if(status.equalsIgnoreCase("MappingServerError")) {%>

<bean:write name="DepositForm" property="bcoID"/>~<bean:write name="DepositForm" property="bcoMobile"/>~~<bean:write name="DepositForm" property="srcCUSMob"/>~<bean:write name="DepositForm" property="cusName"/>~<bean:write name="DepositForm" property="transType"/>~<bean:write name="DepositForm" property="transAMT"/>~~<bean:write name="DepositForm" property="bank"/>~~~<bean:write name="DepositForm" property="balance"/>~<bean:message key="Deposit.MappingServerError_Status"/>~<bean:message key="Deposit.MappingServerError_Reason"/>

<% }

else if(status.equalsIgnoreCase("MappingServerError0")) {%>
<bean:write name="DepositForm" property="bcoID"/>~<bean:write name="DepositForm" property="bcoMobile"/>~~<bean:write name="DepositForm" property="srcCUSMob"/>~<bean:write name="DepositForm" property="cusName"/>~<bean:write name="DepositForm" property="transType"/>~<bean:write name="DepositForm" property="transAMT"/>~~<bean:write name="DepositForm" property="bank"/>~~~<bean:write name="DepositForm" property="balance"/>~<bean:message key="Deposit.MappingServerError_Status0"/>~<bean:message key="Deposit.MappingServerError_Reason0"/>

<% }

else if(status.equalsIgnoreCase("invalid_TxionTransAmt")) {%>
<bean:write name="DepositForm" property="bcoID"/>~<bean:write name="DepositForm" property="bcoMobile"/>~~<bean:write name="DepositForm" property="srcCUSMob"/>~<bean:write name="DepositForm" property="cusName"/>~<bean:write name="DepositForm" property="transType"/>~<bean:write name="DepositForm" property="transAMT"/>~~<bean:write name="DepositForm" property="bank"/>~~~<bean:write name="DepositForm" property="balance"/>~<bean:message key="Deposit.invalid_TxionTransAmt_Status"/>~<bean:message key="Deposit.invalid_TxionTransAmt_Reason"/>

<% }
else if(status.equalsIgnoreCase("invalid_customer_Bank")) {%>
<bean:write name="DepositForm" property="bcoID"/>~<bean:write name="DepositForm" property="bcoMobile"/>~~<bean:write name="DepositForm" property="srcCUSMob"/>~<bean:write name="DepositForm" property="cusName"/>~<bean:write name="DepositForm" property="transType"/>~<bean:write name="DepositForm" property="transAMT"/>~~<bean:write name="DepositForm" property="bank"/>~~~<bean:write name="DepositForm" property="balance"/>~<bean:message key="Deposit.invalid_customer_Bank_Status"/>~<bean:message key="Deposit.invalid_customer_Bank_Reason"/>

<% }

else if(status.equalsIgnoreCase("invalid_BCO_inactive")) {%>
<bean:write name="DepositForm" property="bcoID"/>~<bean:write name="DepositForm" property="bcoMobile"/>~~<bean:write name="DepositForm" property="srcCUSMob"/>~<bean:write name="DepositForm" property="cusName"/>~<bean:write name="DepositForm" property="transType"/>~<bean:write name="DepositForm" property="transAMT"/>~~<bean:write name="DepositForm" property="bank"/>~~~<bean:write name="DepositForm" property="balance"/>~<bean:message key="Deposit.invalid_BCO_inactive_Status"/>~<bean:message key="Deposit.invalid_BCO_inactive_Reason"/>

<% }


else if(status.equalsIgnoreCase("invalid_Txfailed")) {%>

<bean:write name="DepositForm" property="bcoID"/>~<bean:write name="DepositForm" property="bcoMobile"/>~<bean:write name="DepositForm" property="transid"/>~<bean:write name="DepositForm" property="srcCUSMob"/>~<bean:write name="DepositForm" property="cusName"/>~<bean:write name="DepositForm" property="transType"/>~<bean:write name="DepositForm" property="transAMT"/>~<bean:write name="DepositForm" property="transDateTime"/>~<bean:write name="DepositForm" property="bank"/>~<bean:write name="DepositForm" property="saccount"/>~<bean:write name="DepositForm" property="daccount"/>~<bean:write name="DepositForm" property="balance"/>~<bean:message key="Deposit.invalid_Txfailed_Status"/>~<bean:write name="DepositForm" property="reason"/>




<% }

else if(status.equalsIgnoreCase("inSourceCusMob")) {%>

<bean:write name="DepositForm" property="bcoID"/>~<bean:write name="DepositForm" property="bcoMobile"/>~~<bean:write name="DepositForm" property="srcCUSMob"/>~<bean:write name="DepositForm" property="cusName"/>~<bean:write name="DepositForm" property="transType"/>~<bean:write name="DepositForm" property="transAMT"/>~~<bean:write name="DepositForm" property="bank"/>~~~<bean:write name="DepositForm" property="balance"/>~<bean:message key="Deposit.invalid_sourceCusMobile_Status"/>~<bean:message key="Deposit.invalid_sourceCusMobile_Reason"/>

<% }
else if(status.equalsIgnoreCase("inSourceCusPin")) {%>
<bean:write name="DepositForm" property="bcoID"/>~<bean:write name="DepositForm" property="bcoMobile"/>~~<bean:write name="DepositForm" property="srcCUSMob"/>~<bean:write name="DepositForm" property="cusName"/>~<bean:write name="DepositForm" property="transType"/>~<bean:write name="DepositForm" property="transAMT"/>~~<bean:write name="DepositForm" property="bank"/>~~~<bean:write name="DepositForm" property="balance"/>~<bean:message key="Deposit.invalid_sourceCusPIN_Status"/>~<bean:message key="Deposit.invalid_sourceCusPIN_Reason"/>

<% }
else if(status.equalsIgnoreCase("invalid_cusInactive")) {%>
<bean:write name="DepositForm" property="bcoID"/>~<bean:write name="DepositForm" property="bcoMobile"/>~~<bean:write name="DepositForm" property="srcCUSMob"/>~<bean:write name="DepositForm" property="cusName"/>~<bean:write name="DepositForm" property="transType"/>~<bean:write name="DepositForm" property="transAMT"/>~~<bean:write name="DepositForm" property="bank"/>~~~<bean:write name="DepositForm" property="balance"/>~<bean:message key="Deposit.invalid_cusMobile_Status"/>~<bean:message key="Deposit.invalid_cusMobile_Reason"/>

<% }
else if(status.equalsIgnoreCase("inBcoPin")) {%>
<bean:write name="DepositForm" property="bcoID"/>~<bean:write name="DepositForm" property="bcoMobile"/>~~<bean:write name="DepositForm" property="srcCUSMob"/>~<bean:write name="DepositForm" property="cusName"/>~<bean:write name="DepositForm" property="transType"/>~<bean:write name="DepositForm" property="transAMT"/>~~<bean:write name="DepositForm" property="bank"/>~~~<bean:write name="DepositForm" property="balance"/>~<bean:message key="Deposit.invalid_bcoPin_Status"/>~<bean:message key="Deposit.invalid_bcoPin_Reason"/>

<% }
else if(status.equalsIgnoreCase("inBcoMobile")) {%>
<bean:write name="DepositForm" property="bcoID"/>~<bean:write name="DepositForm" property="bcoMobile"/>~~<bean:write name="DepositForm" property="srcCUSMob"/>~<bean:write name="DepositForm" property="cusName"/>~<bean:write name="DepositForm" property="transType"/>~<bean:write name="DepositForm" property="transAMT"/>~~<bean:write name="DepositForm" property="bank"/>~~~<bean:write name="DepositForm" property="balance"/>~<bean:message key="Deposit.invalid_bcoMobile_Status"/>~<bean:message key="Deposit.invalid_bcoMobile_Reason"/>

<% }
else if(status.equalsIgnoreCase("inCustomer")) {%>
<bean:write name="DepositForm" property="bcoID"/>~<bean:write name="DepositForm" property="bcoMobile"/>~~<bean:write name="DepositForm" property="srcCUSMob"/>~<bean:write name="DepositForm" property="cusName"/>~<bean:write name="DepositForm" property="transType"/>~<bean:write name="DepositForm" property="transAMT"/>~~<bean:write name="DepositForm" property="bank"/>~~~<bean:write name="DepositForm" property="balance"/>~<bean:message key="Deposit.invalid_customer_Status"/>~<bean:message key="Deposit.invalid_customer_Reason"/>

<% }
else if(status.equalsIgnoreCase("inBank")) {%>
<bean:write name="DepositForm" property="bcoID"/>~<bean:write name="DepositForm" property="bcoMobile"/>~~<bean:write name="DepositForm" property="srcCUSMob"/>~<bean:write name="DepositForm" property="cusName"/>~<bean:write name="DepositForm" property="transType"/>~<bean:write name="DepositForm" property="transAMT"/>~~<bean:write name="DepositForm" property="bank"/>~~~<bean:write name="DepositForm" property="balance"/>~<bean:message key="Deposit.invalid_Bank_Status"/>~<bean:message key="Deposit.invalid_Bank_Reason"/>

<% }
else if(status.equalsIgnoreCase("inAuth")) {%>
<bean:write name="DepositForm" property="bcoID"/>~<bean:write name="DepositForm" property="bcoMobile"/>~~<bean:write name="DepositForm" property="srcCUSMob"/>~<bean:write name="DepositForm" property="cusName"/>~<bean:write name="DepositForm" property="transType"/>~<bean:write name="DepositForm" property="transAMT"/>~~<bean:write name="DepositForm" property="bank"/>~~~<bean:write name="DepositForm" property="balance"/>~<bean:message key="Deposit.invalid_auth_Status"/>~<bean:message key="Deposit.invalid_auth_Reason"/>

<% }
else if(status.equalsIgnoreCase("inFloatAmount")) {%>
<bean:write name="DepositForm" property="bcoID"/>~<bean:write name="DepositForm" property="bcoMobile"/>~~<bean:write name="DepositForm" property="srcCUSMob"/>~<bean:write name="DepositForm" property="cusName"/>~<bean:write name="DepositForm" property="transType"/>~<bean:write name="DepositForm" property="transAMT"/>~~<bean:write name="DepositForm" property="bank"/>~~~<bean:write name="DepositForm" property="balance"/>~<bean:message key="Deposit.invalid_FloatAmount_Status"/>~<bean:message key="Deposit.invalid_FloatAmount_Reason"/>

<% } else if(status.equalsIgnoreCase("inTransAmount10")) {%>
<bean:write name="DepositForm" property="bcoID"/>~<bean:write name="DepositForm" property="bcoMobile"/>~~<bean:write name="DepositForm" property="srcCUSMob"/>~<bean:write name="DepositForm" property="cusName"/>~<bean:write name="DepositForm" property="transType"/>~<bean:write name="DepositForm" property="transAMT"/>~~<bean:write name="DepositForm" property="bank"/>~~~<bean:write name="DepositForm" property="balance"/>~<bean:message key="Deposit.inTransAmount_Status"/>~<bean:message key="Deposit.inTransAmount10_Reason"/>

<% }else if(status.equalsIgnoreCase("inTransAmount1000")) {%>
<bean:write name="DepositForm" property="bcoID"/>~<bean:write name="DepositForm" property="bcoMobile"/>~~<bean:write name="DepositForm" property="srcCUSMob"/>~<bean:write name="DepositForm" property="cusName"/>~<bean:write name="DepositForm" property="transType"/>~<bean:write name="DepositForm" property="transAMT"/>~~<bean:write name="DepositForm" property="bank"/>~~~<bean:write name="DepositForm" property="balance"/>~<bean:message key="Deposit.inTransAmount_Status"/>~<bean:message key="Deposit.inTransAmount1000_Reason"/>

<% } 

else if(status.equalsIgnoreCase("invalid_Channel")) {%>
<bean:write name="DepositForm" property="bcoID"/>~<bean:write name="DepositForm" property="bcoMobile"/>~~<bean:write name="DepositForm" property="srcCUSMob"/>~<bean:write name="DepositForm" property="cusName"/>~<bean:write name="DepositForm" property="transType"/>~<bean:write name="DepositForm" property="transAMT"/>~~<bean:write name="DepositForm" property="bank"/>~~~<bean:write name="DepositForm" property="balance"/>~<bean:message key="Deposit.invalid_Channel_Status"/>~<bean:message key="Deposit.invalid_Channel_Reason"/>

<% } 


else if(status.equalsIgnoreCase("inProcess_Check")) {%>
<bean:write name="DepositForm" property="bcoID"/>~<bean:write name="DepositForm" property="bcoMobile"/>~~<bean:write name="DepositForm" property="srcCUSMob"/>~<bean:write name="DepositForm" property="cusName"/>~<bean:write name="DepositForm" property="transType"/>~<bean:write name="DepositForm" property="transAMT"/>~~<bean:write name="DepositForm" property="bank"/>~~~<bean:write name="DepositForm" property="balance"/>~<bean:message key="Deposit.inProcess_Check_Status"/>~<bean:message key="Deposit.inProcess_Check_Reason"/>

<% } 
else if(status.equalsIgnoreCase("Service_DISABLE_BANK")) {%>
<bean:write name="DepositForm" property="bcoID"/>~<bean:write name="DepositForm" property="bcoMobile"/>~~<bean:write name="DepositForm" property="srcCUSMob"/>~<bean:write name="DepositForm" property="cusName"/>~<bean:write name="DepositForm" property="transType"/>~<bean:write name="DepositForm" property="transAMT"/>~~<bean:write name="DepositForm" property="bank"/>~~~<bean:write name="DepositForm" property="balance"/>~<bean:message key="error.balance.message333_status"/>~<bean:message key="error.balance.message333"/>

<% } 
else if(status.equalsIgnoreCase("invalid_Authtype")) {%>
<bean:write name="DepositForm" property="bcoID"/>~<bean:write name="DepositForm" property="bcoMobile"/>~~<bean:write name="DepositForm" property="srcCUSMob"/>~<bean:write name="DepositForm" property="cusName"/>~<bean:write name="DepositForm" property="transType"/>~<bean:write name="DepositForm" property="transAMT"/>~~<bean:write name="DepositForm" property="bank"/>~~~<bean:write name="DepositForm" property="balance"/>~<bean:message key="Deposit.invalid_Authtype_Status"/>~<bean:message key="check.delayInproces.message33"/>

	<% } %>
<%}
%>