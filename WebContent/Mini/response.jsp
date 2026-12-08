
<%@taglib uri="/WEB-INF/includes/struts-bean.tld" prefix="bean" %>
<%
    
    System.out.println("--Response1.jsp---");
    %>





<SUBK_GATEWAY>
<BCOID><bean:write name="stMiniForm" property="bcoID"/></BCOID>  
<BCOMOBILE><bean:write name="stMiniForm" property="bcoMobile"/></BCOMOBILE>
<TRANSID><bean:write name="stMiniForm" property="tranID"/></TRANSID>
<CUSMOBILE><bean:write name="stMiniForm" property="srcCUSMob"/></CUSMOBILE>
<CUSNAME><bean:write name="stMiniForm" property="cusName"/></CUSNAME>
<TRANSTYPE>MINI STATEMENT</TRANSTYPE>
<SERVICE_TYPE><bean:write name="stMiniForm" property="serviceType"/></SERVICE_TYPE>
<TRANSAMT><bean:write name="stMiniForm" property="transAMT"/></TRANSAMT>
<TRANSDATETIME><bean:write name="stMiniForm" property="transDateTime"/></TRANSDATETIME>
<BANK><bean:write name="stMiniForm" property="bcoBank"/></BANK>
<CUSTACCNO><bean:write name="stMiniForm" property="srcACC"/></CUSTACCNO>
<BALANCE><bean:write name="stMiniForm" property="srcBal"/></BALANCE>
<STATUS><bean:write name="stMiniForm" property="bcoReason"/></STATUS>
<REASON><bean:write name="stMiniForm" property="bcoDesp"/></REASON>
</SUBK_GATEWAY>