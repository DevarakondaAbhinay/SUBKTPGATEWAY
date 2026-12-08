<%@taglib uri="/WEB-INF/includes/struts-bean.tld" prefix="bean" %>


<% 
    System.out.println("Axis_IMPS_TxnResponse.jsp");
    %>
    
<SUBK_GATEWAY>
<BCOID><bean:write name="Axis_IMPS_Txn" property="bcoID"/></BCOID>
<BCOMOBILE><bean:write name="Axis_IMPS_Txn" property="bcoMobile"/></BCOMOBILE>
<CUSMOBILE><bean:write name="Axis_IMPS_Txn" property="cusMobile"/></CUSMOBILE>
<BEN_MOBILE><bean:write name="Axis_IMPS_Txn" property="benMobile"/></BEN_MOBILE>
<TRANSTYPE><bean:write name="Axis_IMPS_Txn" property="transType"/></TRANSTYPE>
<SERVICE_TYPE><bean:write name="Axis_IMPS_Txn" property="serviceType"/></SERVICE_TYPE>
<TRANSDATETIME><bean:write name="Axis_IMPS_Txn" property="datetime"/></TRANSDATETIME>
<BANK><bean:write name="Axis_IMPS_Txn" property="bcoBank"/></BANK>
<TRANS_ID><bean:write name="Axis_IMPS_Txn" property="transID"/></TRANS_ID>
<TRANS_AMOUNT><bean:write name="Axis_IMPS_Txn" property="transAmt"/></TRANS_AMOUNT>
<STATUS><bean:write name="Axis_IMPS_Txn" property="status"/></STATUS>
<REASON><bean:write name="Axis_IMPS_Txn" property="reason"/></REASON>
</SUBK_GATEWAY>