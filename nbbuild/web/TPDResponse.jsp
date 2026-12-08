<%-- 
    Document   : TPDResponse
    Created on : 16 Nov, 2017, 12:58:04 PM
    Author     : Suresh
--%>

<%@taglib uri="/WEB-INF/includes/struts-bean.tld"  prefix="bean"%>
<%
System.out.println("TPD response.jsp");
%>
<SUBK_GATEWAY>
 <BCOID><bean:write name="TPD_Form" property="bcoID"/></BCOID>
<BCOMOBILE><bean:write name="TPD_Form" property="bcoMobile"/></BCOMOBILE> 
<TRANSID><bean:write name="TPD_Form" property="transId"/></TRANSID>
<CUSMOBILE><bean:write name="TPD_Form" property="srcCUSMob"/></CUSMOBILE>

<CUSNAME><bean:write name="TPD_Form" property="cusName"/></CUSNAME>
<TRANSTYPE><bean:write name="TPD_Form" property="transType"/></TRANSTYPE>
<SERVICE_TYPE><bean:write name="TPD_Form" property="serviceType"/></SERVICE_TYPE>
<TRANSAMT><bean:write name="TPD_Form" property="transAMT"/></TRANSAMT>
<TRANSDATETIME><bean:write name="TPD_Form" property="transDatetime"/></TRANSDATETIME>
<BANK><bean:write name="TPD_Form" property="servicePro"/></BANK>
<CUSTACCNO><bean:write name="TPD_Form" property="account_No"/></CUSTACCNO>

<BALANCE><bean:write name="TPD_Form" property="balance"/></BALANCE>
<STAN><bean:write name="TPD_Form" property="stan"/></STAN>
<RRN><bean:write name="TPD_Form" property="rrn"/></RRN>

<STATUS><bean:write name="TPD_Form" property="status"/></STATUS>
<REASON><bean:write name="TPD_Form" property="reason"/></REASON>

<BCONAME><bean:write name="TPD_Form" property="bcoName"/></BCONAME>   
<AGENTID><bean:write name="TPD_Form" property="agentId"/></AGENTID>  
<TERMINALLOC><bean:write name="TPD_Form" property="terminalLoc"/></TERMINALLOC>  
<TERMINALID><bean:write name="TPD_Form" property="terminalId"/></TERMINALID>  



</SUBK_GATEWAY>
