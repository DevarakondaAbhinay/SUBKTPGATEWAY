<%@taglib uri="/WEB-INF/includes/struts-bean.tld" prefix="bean" %>
<SUBK_GATEWAY>
<BCOID><bean:write name="baltransfrom" property="bcoID"/></BCOID>  
<BCOMOBILE><bean:write name="baltransfrom" property="bcoMobile"/></BCOMOBILE>
<TRANSID><bean:write name="baltransfrom" property="bcoName"/></TRANSID>
<CUSMOBILE><bean:write name="baltransfrom" property="srcCUSMob"/></CUSMOBILE>
<CUSNAME><bean:write name="baltransfrom" property="cusName"/></CUSNAME>
<TRANSTYPE><bean:write name="baltransfrom" property="transType"/></TRANSTYPE>
<TRANSAMT><bean:write name="baltransfrom" property="transAMT"/></TRANSAMT>
<TRANSDATETIME><bean:write name="baltransfrom" property="transDateTime"/></TRANSDATETIME>
<BANK><bean:write name="baltransfrom" property="bcoBank"/></BANK>
<BALANCE><bean:write name="baltransfrom" property="srcBal"/></BALANCE>
<STATUS><bean:write name="baltransfrom" property="bcoReason"/></STATUS>
<REASON><bean:write name="baltransfrom" property="bcoDesp"/></REASON>
</SUBK_GATEWAY>

