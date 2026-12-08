<%@taglib uri="/WEB-INF/includes/struts-bean.tld"  prefix="bean"%>
<%
String channel=request.getAttribute("channelForRes").toString();
if(!channel.equalsIgnoreCase("IVR"))
{
%>
<SUBK_GATEWAY>
<CUSMOBILE><bean:write name="cust_actionform" property="cusMobileNo"/></CUSMOBILE>
<CUSNAME><bean:write name="cust_actionform" property="cusName"/></CUSNAME >
<AUTHTYPE><bean:write name="cust_actionform" property="authType"/></AUTHTYPE>
<DUMMY><bean:write name="cust_actionform" property="dummy"/></DUMMY>
<BANK><bean:write name="cust_actionform" property="bankAssociated"/></BANK>
<VPP_HAPPENED><bean:write name="cust_actionform" property="vpp_happened"/></VPP_HAPPENED>
<FP_HAPPENED><bean:write name="cust_actionform" property="fp_happened"/></FP_HAPPENED>
<ENABLED_PRODUCTS><bean:write name="cust_actionform" property="enabledProducts"/></ENABLED_PRODUCTS>
<RD_TERMTYPE><bean:write name="cust_actionform" property="rdTermType"/></RD_TERMTYPE>
<RD_TERMAMT><bean:write name="cust_actionform" property="rdTermAmt"/></RD_TERMAMT>
<STATUS><bean:write name="cust_actionform" property="returncode"/></STATUS>
<REASON><bean:write name="cust_actionform" property="reason"/></REASON>
</SUBK_GATEWAY>
<% }
else {
%>
<bean:write name="cust_actionform" property="cusMobileNo"/>~<bean:write name="cust_actionform" property="cusName"/>~<bean:write name="cust_actionform" property="authType"/>~<bean:write name="cust_actionform" property="dummy"/>~<bean:write name="cust_actionform" property="bankAssociated"/>~<bean:write name="cust_actionform" property="vpp_happened"/>~<bean:write name="cust_actionform" property="fp_happened"/>~<bean:write name="cust_actionform" property="returncode"/>~<bean:write name="cust_actionform" property="reason"/>
<%}%>
