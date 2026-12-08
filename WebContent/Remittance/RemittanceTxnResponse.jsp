<%@taglib uri="/WEB-INF/includes/struts-bean.tld" prefix="bean" %>


<% 
    System.out.println("RemittanceTxnResponse.jsp");
    %>
    
<SUBK_GATEWAY>
<BCOID><bean:write name="RemittanceTxn" property="bcoID"/></BCOID>
<BCOMOBILE><bean:write name="RemittanceTxn" property="bcoMobile"/></BCOMOBILE>
<CUSMOBILE><bean:write name="RemittanceTxn" property="cusMobile"/></CUSMOBILE>
<BEN_MOBILE><bean:write name="RemittanceTxn" property="benMobile"/></BEN_MOBILE>
<TRANSTYPE><bean:write name="RemittanceTxn" property="transType"/></TRANSTYPE>
<SERVICE_TYPE><bean:write name="RemittanceTxn" property="serviceType"/></SERVICE_TYPE>
<TRANSDATETIME><bean:write name="RemittanceTxn" property="datetime"/></TRANSDATETIME>
<BANK><bean:write name="RemittanceTxn" property="bcoBank"/></BANK>
<TRANS_ID><bean:write name="RemittanceTxn" property="transID"/></TRANS_ID>
<TRANS_AMOUNT><bean:write name="RemittanceTxn" property="transAmt"/></TRANS_AMOUNT>
<STATUS><bean:write name="RemittanceTxn" property="status"/></STATUS>
<REASON><bean:write name="RemittanceTxn" property="reason"/></REASON>
</SUBK_GATEWAY>