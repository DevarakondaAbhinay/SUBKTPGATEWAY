<%@taglib uri="/WEB-INF/includes/struts-bean.tld"  prefix="bean"%>
<%
System.out.println("AEPS response.jsp");
%>
<SUBK_GATEWAY>
<BCOID><bean:write name="AEPS_Form" property="bcoID"/></BCOID>    
<BCOMOBILE><bean:write name="AEPS_Form" property="bcoMobile"/></BCOMOBILE>     
<TRANSID><bean:write name="AEPS_Form" property="transId"/></TRANSID>    
<TRANSTYPE><bean:write name="AEPS_Form" property="transType"/></TRANSTYPE>
<SERVICE_TYPE><bean:write name="AEPS_Form" property="serviceType"/></SERVICE_TYPE>    
<CUSNAME><bean:write name="AEPS_Form" property="cusName"/></CUSNAME>
<TRANSAMT><bean:write name="AEPS_Form" property="transAMT"/></TRANSAMT>
<TRANSDATETIME><bean:write name="AEPS_Form" property="transDatetime"/></TRANSDATETIME>
<BANK><bean:write name="AEPS_Form" property="servicePro"/></BANK>
<BALANCE><bean:write name="AEPS_Form" property="balance"/></BALANCE>
<STAN><bean:write name="AEPS_Form" property="stan"/></STAN>
<RRN><bean:write name="AEPS_Form" property="rrn"/></RRN>
<SWITCHRRN><bean:write name="AEPS_Form" property="switchRRN"/></SWITCHRRN>
<STATUS><bean:write name="AEPS_Form" property="status"/></STATUS>
<REASON><bean:write name="AEPS_Form" property="reason"/></REASON>
<BCONAME><bean:write name="AEPS_Form" property="bcoName"/></BCONAME>   
<AGENTID><bean:write name="AEPS_Form" property="agentId"/></AGENTID>  
<TERMINALLOC><bean:write name="AEPS_Form" property="terminalLoc"/></TERMINALLOC>  
<TERMINALID><bean:write name="AEPS_Form" property="terminalId"/></TERMINALID>  
<SOURCE_AADHAAR_NO><bean:write name="AEPS_Form" property="srcAadhaarNo"/></SOURCE_AADHAAR_NO> 
<CUSTACCNO><bean:write name="AEPS_Form" property="account_No"/></CUSTACCNO> 
<TCUSTACCNO><bean:write name="AEPS_Form" property="dstAccNo"/></TCUSTACCNO> 
<AUTHCODE><bean:write name="AEPS_Form" property="authCode"/></AUTHCODE>  
<DEST_AADHAAR_NO><bean:write name="AEPS_Form" property="dstAadhaarNo"/></DEST_AADHAAR_NO>  
<CASHBACK_AMOUNT><bean:write name="AEPS_Form" property="cashbackAmount"/></CASHBACK_AMOUNT>
</SUBK_GATEWAY>