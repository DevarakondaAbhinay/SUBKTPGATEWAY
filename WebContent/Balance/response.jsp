
<%@taglib uri="/WEB-INF/includes/struts-bean.tld" prefix="bean" %>
<%
    
    System.out.println("--Response.jsp---");
    %>





<SUBK_GATEWAY>
<BCOID><bean:write name="stBalForm" property="bcoID"/></BCOID>  
<BCOMOBILE><bean:write name="stBalForm" property="bcoMobile"/></BCOMOBILE>
<TRANSID><bean:write name="startBal" property="tranID"/></TRANSID>
<CUSMOBILE><bean:write name="stBalForm" property="srcCUSMob"/></CUSMOBILE>
<CUSNAME><bean:write name="stBalForm" property="cusName"/></CUSNAME>
<TRANSTYPE>BALANCE ENQUIRY</TRANSTYPE>
<SERVICE_TYPE><bean:write name="stBalForm" property="serviceType"/></SERVICE_TYPE>
<TRANSAMT><bean:write name="stBalForm" property="transAMT"/></TRANSAMT>
<TRANSDATETIME><bean:write name="stBalForm" property="transDateTime"/></TRANSDATETIME>
<BANK><bean:write name="stBalForm" property="bcoBank"/></BANK>
<CUSTACCNO><bean:write name="startBal" property="srcACC"/></CUSTACCNO>
<BALANCE><bean:write name="startBal" property="srcBal"/></BALANCE>
<STATUS><bean:write name="stBalForm" property="bcoReason"/></STATUS>
<REASON><bean:write name="stBalForm" property="bcoDesp"/></REASON>
</SUBK_GATEWAY>