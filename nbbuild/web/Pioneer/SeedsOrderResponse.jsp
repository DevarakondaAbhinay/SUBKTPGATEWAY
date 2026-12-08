<%@taglib uri="/WEB-INF/includes/struts-bean.tld"  prefix="bean"%>

<SUBK_GATEWAY>
<BCOID><bean:write name="SeedsOrderForm" property="bcoID"/></BCOID>
<BCOMOBILE><bean:write name="SeedsOrderForm" property="bcoMobile"/></BCOMOBILE>
<TRANSID><bean:write name="SeedsOrderForm" property="transID"/></TRANSID>
<FARMER_MOBILE><bean:write name="SeedsOrderForm" property="farmerMobile"/></FARMER_MOBILE>
<TRANSTYPE><bean:write name="SeedsOrderForm" property="transType"/></TRANSTYPE>
<SERVICE_TYPE><bean:write name="SeedsOrderForm" property="transType"/></SERVICE_TYPE>
<TRANSAMT><bean:write name="SeedsOrderForm" property="totalAmt"/></TRANSAMT>
<TRANSDATETIME><bean:write name="SeedsOrderForm" property="transDatetime"/></TRANSDATETIME>
<BANK><bean:write name="SeedsOrderForm" property="serviceProvider"/></BANK>
<ORDERSTATUS><bean:write name="SeedsOrderForm" property="orderStatus"/></ORDERSTATUS>
<STATUS><bean:write name="SeedsOrderForm" property="status"/></STATUS>
<REASON><bean:write name="SeedsOrderForm" property="reason"/></REASON>
<BCONAME><bean:write name="SeedsOrderForm" property="bcoName"/></BCONAME>
<PRODUCT_TYPE><bean:write name="SeedsOrderForm" property="productType"/></PRODUCT_TYPE>
<HYBRID_TYPE><bean:write name="SeedsOrderForm" property="hybridType"/></HYBRID_TYPE>
<FARMER_NAME><bean:write name="SeedsOrderForm" property="farmerName"/></FARMER_NAME>
<DISCOUNT_AMOUNT><bean:write name="SeedsOrderForm" property="discountAmount"/></DISCOUNT_AMOUNT>
<ORDER_QUANTITY><bean:write name="SeedsOrderForm" property="orderQuantity"/></ORDER_QUANTITY>

</SUBK_GATEWAY>

