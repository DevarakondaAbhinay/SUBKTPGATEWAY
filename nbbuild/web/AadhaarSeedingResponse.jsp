<%@taglib uri="/WEB-INF/includes/struts-bean.tld"  prefix="bean"%>
<%
System.out.println("Aadhaar Seeding response.jsp");
%>
<SUBK_GATEWAY>
<BCOID><bean:write name="AadhaarSeeding_Form" property="bcoID"/></BCOID>    
<BCOMOBILE><bean:write name="AadhaarSeeding_Form" property="bcoMobile"/></BCOMOBILE>     
<TRANSTYPE><bean:write name="AadhaarSeeding_Form" property="transType"/></TRANSTYPE>
<SERVICE_TYPE><bean:write name="AadhaarSeeding_Form" property="serviceType"/></SERVICE_TYPE>    
<CUSNAME><bean:write name="AadhaarSeeding_Form" property="cusName"/></CUSNAME>
<TRANSDATETIME><bean:write name="AadhaarSeeding_Form" property="transDatetime"/></TRANSDATETIME>
<BANK><bean:write name="AadhaarSeeding_Form" property="servicePro"/></BANK>
<STATUS><bean:write name="AadhaarSeeding_Form" property="status"/></STATUS>
<REASON><bean:write name="AadhaarSeeding_Form" property="reason"/></REASON>
<BCONAME><bean:write name="AadhaarSeeding_Form" property="bcoName"/></BCONAME>   
<TERMINALLOC><bean:write name="AadhaarSeeding_Form" property="terminalLoc"/></TERMINALLOC>  
<TERMINALID><bean:write name="AadhaarSeeding_Form" property="terminalId"/></TERMINALID>  
<SOURCE_AADHAAR_NO><bean:write name="AadhaarSeeding_Form" property="srcAadhaarNo"/></SOURCE_AADHAAR_NO> 
<CUSTACCNO><bean:write name="AadhaarSeeding_Form" property="account_No"/></CUSTACCNO> 
<CUST_BANK_ID><bean:write name="AadhaarSeeding_Form" property="custBankId"/></CUST_BANK_ID> 
</SUBK_GATEWAY>
