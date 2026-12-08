<%@taglib uri="/WEB-INF/includes/struts-bean.tld" prefix="bean" %>
<%
    System.out.println("FS_Transaction.jsp");
    %>

<SUBK_GATEWAY>
<FS_ID><bean:write name="FStransaction" property="fsID"/></FS_ID>
<FS_MOBILE><bean:write name="FStransaction" property="fsMobile"/></FS_MOBILE>
<FS_NAME><bean:write name="FStransaction" property="fsName"/></FS_NAME>
<BCOID><bean:write name="FStransaction" property="bcoID"/></BCOID>
<BCONAME><bean:write name="FStransaction" property="bcoName"/></BCONAME>
<BCOMOBILE><bean:write name="FStransaction" property="bcoMobile"/></BCOMOBILE>
<TRANSID><bean:write name="FStransaction" property="transID"/></TRANSID>
<AMOUNT><bean:write name="FStransaction" property="transAmt"/></AMOUNT>
<SERVICE_TYPE><bean:write name="FStransaction" property="servcieType"/></SERVICE_TYPE>
<TRANS_TYPE><bean:write name="FStransaction" property="transType"/></TRANS_TYPE>
<FS_PREV_FLOAT><bean:write name="FStransaction" property="fsPrevFloat"/></FS_PREV_FLOAT>
<FS_CURRENT_FLOAT><bean:write name="FStransaction" property="fsCurrentFloat"/></FS_CURRENT_FLOAT>
<BCO_PREV_FLOAT><bean:write name="FStransaction" property="bcoPrevFloat"/></BCO_PREV_FLOAT>
<BCO_CURRENT_FLOAT><bean:write name="FStransaction" property="bcoCurrentFloat"/></BCO_CURRENT_FLOAT>
<BCO_ALLOWED_FLOAT><bean:write name="FStransaction" property="bcoAllowedFloat"/></BCO_ALLOWED_FLOAT>
<TRANSDATETIME><bean:write name="FStransaction" property="transDateTime"/></TRANSDATETIME>
<SERVICES_LIST><bean:write name="FStransaction" property="servicesList"/></SERVICES_LIST>
<TRANS_DETAILS><bean:write name="FStransaction" property="transDetails"/></TRANS_DETAILS>
<BCO_IDS><bean:write name="FStransaction" property="bcoIDs"/></BCO_IDS>
<DESIGNATION><bean:write name="FStransaction" property="designation"/></DESIGNATION>
<STATUS><bean:write name="FStransaction" property="status"/></STATUS>
<REASON><bean:write name="FStransaction" property="reason"/></REASON>
</SUBK_GATEWAY>


