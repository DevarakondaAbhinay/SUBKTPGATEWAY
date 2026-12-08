<%-- 
    Document   : AadhaarSeedingStatusEnquiryResponse
    Created on : 27 Feb, 2020, 4:26:24 PM
    Author     : Karthik
--%>

<%@taglib uri="/WEB-INF/includes/struts-bean.tld"  prefix="bean"%>
<%
System.out.println("Aadhaar Seeding Status Enquiry Response.jsp");
%>
<SUBK_GATEWAY>
 
<BCOMOBILE><bean:write name="AadhaarSeeding_Form" property="bcoMobile"/></BCOMOBILE>     
<SERVICE_TYPE><bean:write name="AadhaarSeeding_Form" property="serviceType"/></SERVICE_TYPE>    
<STATUS><bean:write name="AadhaarSeeding_Form" property="status"/></STATUS>
<REASON><bean:write name="AadhaarSeeding_Form" property="reason"/></REASON> 
<SOURCE_AADHAAR_NO><bean:write name="AadhaarSeeding_Form" property="srcAadhaarNo"/></SOURCE_AADHAAR_NO> 
<BANK_NAME><bean:write name="AadhaarSeeding_Form" property="bankName"/></BANK_NAME> 
<BANKIIN><bean:write name="AadhaarSeeding_Form" property="bankIIN"/></BANKIIN>
<MAPPINGSTATUS><bean:write name="AadhaarSeeding_Form" property="mappingStatus"/></MAPPINGSTATUS>
<RRN><bean:write name="AadhaarSeeding_Form" property="rrn"/></RRN>
</SUBK_GATEWAY>

