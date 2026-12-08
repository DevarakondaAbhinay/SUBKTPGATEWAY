<%@ page isELIgnored="false" %>
<%
System.out.println("Response.jsp");

%>

<SUBK_GATEWAY>
<BCOMOBILE>${InitialDeposit.bcoMobileNo}</BCOMOBILE>
<BCOID>${InitialDeposit.bcoID}</BCOID>
<TRANSID>${InitialDeposit.transid}</TRANSID>
<CUSMOBILE>${InitialDeposit.customerMobileNo}</CUSMOBILE>
<TRANSTYPE>${InitialDeposit.transType}</TRANSTYPE>
<SERVICE_TYPE>${InitialDeposit.serviceType}</SERVICE_TYPE>
<TRANSAMT>${InitialDeposit.amount}</TRANSAMT>
<TRANSDATETIME>${InitialDeposit.transDateTime}</TRANSDATETIME>
<BANK>${InitialDeposit.serviceProvider}</BANK>
<STATUS>${InitialDeposit.status}</STATUS>
<REASON>${InitialDeposit.reason}</REASON>
</SUBK_GATEWAY>

