<%@taglib uri="/WEB-INF/includes/struts-bean.tld"  prefix="bean"%>
<%
System.out.println("FI response.jsp");
%>
<SUBK_GATEWAY>
 <BCOID><bean:write name="FI_Form" property="bcoID"/></BCOID>
<BCOMOBILE><bean:write name="FI_Form" property="bcoMobile"/></BCOMOBILE> 
<TRANSID><bean:write name="FI_Form" property="transId"/></TRANSID>
<CUSMOBILE><bean:write name="FI_Form" property="srcCUSMob"/></CUSMOBILE>

<CUSNAME><bean:write name="FI_Form" property="cusName"/></CUSNAME>
<TRANSTYPE><bean:write name="FI_Form" property="transType"/></TRANSTYPE>
<SERVICE_TYPE><bean:write name="FI_Form" property="serviceType"/></SERVICE_TYPE>
<TRANSAMT><bean:write name="FI_Form" property="transAMT"/></TRANSAMT>
<TRANSDATETIME><bean:write name="FI_Form" property="transDatetime"/></TRANSDATETIME>
<BANK><bean:write name="FI_Form" property="servicePro"/></BANK>
<CUSTACCNO><bean:write name="FI_Form" property="account_No"/></CUSTACCNO>


<BALANCE><bean:write name="FI_Form" property="balance"/></BALANCE>
<STAN><bean:write name="FI_Form" property="stan"/></STAN>
<RRN><bean:write name="FI_Form" property="rrn"/></RRN>

<STATUS><bean:write name="FI_Form" property="status"/></STATUS>
<REASON><bean:write name="FI_Form" property="reason"/></REASON>

<BCONAME><bean:write name="FI_Form" property="bcoName"/></BCONAME>   



</SUBK_GATEWAY>