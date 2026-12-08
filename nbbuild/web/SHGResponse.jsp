<%@taglib uri="/WEB-INF/includes/struts-bean.tld"  prefix="bean"%>
<%
System.out.println("SHG response.jsp");
%>
<SUBK_GATEWAY>
<BCOID><bean:write name="SHG_Form" property="bcoID"/></BCOID>    
<BCOMOBILE><bean:write name="SHG_Form" property="bcoMobile"/></BCOMOBILE>     
<TRANSID><bean:write name="SHG_Form" property="transId"/></TRANSID>    
<TRANSTYPE><bean:write name="SHG_Form" property="transType"/></TRANSTYPE>
<SERVICE_TYPE><bean:write name="SHG_Form" property="serviceType"/></SERVICE_TYPE>    
<CUSNAME><bean:write name="SHG_Form" property="cusName"/></CUSNAME>
<TRANSAMT><bean:write name="SHG_Form" property="transAMT"/></TRANSAMT>
<TRANSDATETIME><bean:write name="SHG_Form" property="transDatetime"/></TRANSDATETIME>
<BANK><bean:write name="SHG_Form" property="servicePro"/></BANK>
<BALANCE><bean:write name="SHG_Form" property="balance"/></BALANCE>
<STAN><bean:write name="SHG_Form" property="stan"/></STAN>
<RRN><bean:write name="SHG_Form" property="rrn"/></RRN>
<STATUS><bean:write name="SHG_Form" property="status"/></STATUS>
<REASON><bean:write name="SHG_Form" property="reason"/></REASON>
<BCONAME><bean:write name="SHG_Form" property="bcoName"/></BCONAME>   
<AGENTID><bean:write name="SHG_Form" property="agentId"/></AGENTID>  
<TERMINALLOC><bean:write name="SHG_Form" property="terminalLoc"/></TERMINALLOC>  
<TERMINALID><bean:write name="SHG_Form" property="terminalId"/></TERMINALID>  
<SOURCE_AADHAAR_NO><bean:write name="SHG_Form" property="srcAadhaarNo"/></SOURCE_AADHAAR_NO> 
<CUSTACCNO><bean:write name="SHG_Form" property="account_No"/></CUSTACCNO> 
<TCUSTACCNO><bean:write name="SHG_Form" property="dstAccNo"/></TCUSTACCNO> 
<AUTHCODE><bean:write name="SHG_Form" property="authCode"/></AUTHCODE>  
<DEST_AADHAAR_NO><bean:write name="SHG_Form" property="dstAadhaarNo"/></DEST_AADHAAR_NO>  
</SUBK_GATEWAY>