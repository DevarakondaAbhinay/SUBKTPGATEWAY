<%@taglib uri="/WEB-INF/includes/struts-bean.tld"  prefix="bean"%>
<%
System.out.println("RUPAY response.jsp");
%>
<SUBK_GATEWAY>
<BCOID><bean:write name="RUPAY_Form" property="bcoID"/></BCOID>    
<BCOMOBILE><bean:write name="RUPAY_Form" property="bcoMobile"/></BCOMOBILE>     
<TRANSID><bean:write name="RUPAY_Form" property="transId"/></TRANSID>    
<TRANSTYPE><bean:write name="RUPAY_Form" property="transType"/></TRANSTYPE>
<SERVICE_TYPE><bean:write name="RUPAY_Form" property="serviceType"/></SERVICE_TYPE>    
<CUSNAME><bean:write name="RUPAY_Form" property="cusName"/></CUSNAME>
<TRANSAMT><bean:write name="RUPAY_Form" property="transAMT"/></TRANSAMT>
<TRANSDATETIME><bean:write name="RUPAY_Form" property="transDatetime"/></TRANSDATETIME>
<BANK><bean:write name="RUPAY_Form" property="servicePro"/></BANK>
<BALANCE><bean:write name="RUPAY_Form" property="balance"/></BALANCE>
<STAN><bean:write name="RUPAY_Form" property="stan"/></STAN>
<RRN><bean:write name="RUPAY_Form" property="rrn"/></RRN>
<STATUS><bean:write name="RUPAY_Form" property="status"/></STATUS>
<REASON><bean:write name="RUPAY_Form" property="reason"/></REASON>
<BCONAME><bean:write name="RUPAY_Form" property="bcoName"/></BCONAME>   
<TERMINALLOC><bean:write name="RUPAY_Form" property="terminalLoc"/></TERMINALLOC>  
<TERMINALID><bean:write name="RUPAY_Form" property="terminalId"/></TERMINALID>  
<TPKKEY><bean:write name="RUPAY_Form" property="tpkKey"/></TPKKEY>  
<CARDNO><bean:write name="RUPAY_Form" property="custCardNo"/></CARDNO>  
</SUBK_GATEWAY>