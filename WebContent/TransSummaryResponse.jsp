<%-- 
    Document   : TransSummaryResponse
    Created on : 12 Apr, 2017, 6:00:42 PM
    Author     : Suresh
--%>
<%@taglib uri="/WEB-INF/includes/struts-bean.tld"  prefix="bean"%>
<%
System.out.println("TransSummary response.jsp");
%>
<TP_GATEWAY>
	<BCO_MOBILE><bean:write name="Trans_Summary_Form" property="bcoMobile"/></BCO_MOBILE>
	<TRANSDATE><bean:write name="Trans_Summary_Form" property="transDate"/></TRANSDATE>
	<STATUS><bean:write name="Trans_Summary_Form" property="status"/></STATUS>
	<REASON><bean:write name="Trans_Summary_Form" property="reason"/></REASON>
	<SERVICE_TYPE><bean:write name="Trans_Summary_Form" property="serviceType"/></SERVICE_TYPE>
	<TRANSCOUNT><bean:write name="Trans_Summary_Form" property="transCount"/></TRANSCOUNT>
	<SUCCESSCOUNT><bean:write name="Trans_Summary_Form" property="successCount"/></SUCCESSCOUNT>
	<FAILCOUNT><bean:write name="Trans_Summary_Form" property="failCount"/></FAILCOUNT>
	<SUCCESSAMOUNT><bean:write name="Trans_Summary_Form" property="successAmount"/></SUCCESSAMOUNT>
	<FAILAMOUNT><bean:write name="Trans_Summary_Form" property="failAmount"/></FAILAMOUNT>
	<TOTALAMOUNT><bean:write name="Trans_Summary_Form" property="totalAmount"/></TOTALAMOUNT>
</TP_GATEWAY>

