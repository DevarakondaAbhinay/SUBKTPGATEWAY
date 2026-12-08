<%@taglib uri="/WEB-INF/includes/struts-bean.tld" prefix="bean" %>

<% 
    System.out.println("RemittanceRegResponse.jsp");
    %>
    
<SUBK_GATEWAY>
<BCOID><bean:write name="RemittanceRegistration" property="bcoID"/></BCOID>
<BCOMOBILE><bean:write name="RemittanceRegistration" property="bcoMobile"/></BCOMOBILE>
<CUSMOBILE><bean:write name="RemittanceRegistration" property="cusMobile"/></CUSMOBILE>
<CUSNAME><bean:write name="RemittanceRegistration" property="cusName"/></CUSNAME>
<CUSID><bean:write name="RemittanceRegistration" property="cusID"/></CUSID>
<TRANSTYPE><bean:write name="RemittanceRegistration" property="transType"/></TRANSTYPE>
<SERVICE_TYPE><bean:write name="RemittanceRegistration" property="serviceType"/></SERVICE_TYPE>
<TRANSDATETIME><bean:write name="RemittanceRegistration" property="datetime"/></TRANSDATETIME>
<BANK><bean:write name="RemittanceRegistration" property="bcoBank"/></BANK>
<STATUS><bean:write name="RemittanceRegistration" property="status"/></STATUS>
<REASON><bean:write name="RemittanceRegistration" property="reason"/></REASON>
</SUBK_GATEWAY>