<%@taglib uri="/WEB-INF/includes/struts-bean.tld"  prefix="bean"%>
<SUBK_GATEWAY>
<BCOID><bean:write name="rdResponse" property="bcoID"/></BCOID>
<BCOMOBILE><bean:write name="rdResponse" property="bcoMobile"/></BCOMOBILE>
<TRANSID><bean:write name="rdResponse" property="transid"/></TRANSID>
<CUSMOBILE><bean:write name="rdResponse" property="srcCUSMob"/></CUSMOBILE>
<CUSNAME><bean:write name="rdResponse" property="cusName"/></CUSNAME>
<TRANSTYPE><bean:write name="rdResponse" property="transType"/></TRANSTYPE>
<SERVICE_TYPE><bean:write name="rdResponse" property="serviceType"/></SERVICE_TYPE>
<TRANSAMT><bean:write name="rdResponse" property="transAMT"/></TRANSAMT>
<TRANSDATETIME><bean:write name="rdResponse" property="transDateTime"/></TRANSDATETIME>
<BANK><bean:write name="rdResponse" property="bank"/></BANK>
<CUSTACCNO><bean:write name="rdResponse" property="saccount"/></CUSTACCNO>
<TCUSTACCNO><bean:write name="rdResponse" property="daccount"/></TCUSTACCNO>
<BALANCE><bean:write name="rdResponse" property="balance"/></BALANCE>
<STATUS><bean:write name="rdResponse" property="status"/></STATUS>
<REASON><bean:write name="rdResponse" property="reason"/></REASON>
</SUBK_GATEWAY>