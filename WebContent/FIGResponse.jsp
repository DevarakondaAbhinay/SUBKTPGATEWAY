<%@taglib uri="/WEB-INF/includes/struts-bean.tld"  prefix="bean"%>
<%
System.out.println("FIG response.jsp");
%>
<SUBK_GATEWAY>
 <BCOID><bean:write name="FIG_Form" property="bcoID"/></BCOID>
<BCOMOBILE><bean:write name="FIG_Form" property="bcoMobile"/></BCOMOBILE> 
<TRANSID><bean:write name="FIG_Form" property="transId"/></TRANSID>
<CUSMOBILE><bean:write name="FIG_Form" property="srcCUSMob"/></CUSMOBILE>

<CUSNAME><bean:write name="FIG_Form" property="cusName"/></CUSNAME>
<TRANSTYPE><bean:write name="FIG_Form" property="transType"/></TRANSTYPE>
<SERVICE_TYPE><bean:write name="FIG_Form" property="serviceType"/></SERVICE_TYPE>
<TRANSAMT><bean:write name="FIG_Form" property="transAMT"/></TRANSAMT>
<TRANSDATETIME><bean:write name="FIG_Form" property="transDatetime"/></TRANSDATETIME>
<BANK><bean:write name="FIG_Form" property="servicePro"/></BANK>
<CUSTACCNO><bean:write name="FIG_Form" property="account_No"/></CUSTACCNO>
<TCUSTACCNO><bean:write name="FIG_Form" property="dstAccNo"/></TCUSTACCNO>

<BALANCE><bean:write name="FIG_Form" property="balance"/></BALANCE>
<STAN><bean:write name="FIG_Form" property="stan"/></STAN>
<RRN><bean:write name="FIG_Form" property="rrn"/></RRN>

<STATUS><bean:write name="FIG_Form" property="status"/></STATUS>
<REASON><bean:write name="FIG_Form" property="reason"/></REASON>

<BCONAME><bean:write name="FIG_Form" property="bcoName"/></BCONAME>   
<AGENTID><bean:write name="FIG_Form" property="agentId"/></AGENTID>  
<TERMINALLOC><bean:write name="FIG_Form" property="terminalLoc"/></TERMINALLOC>  
<TERMINALID><bean:write name="FIG_Form" property="terminalId"/></TERMINALID>  



</SUBK_GATEWAY>