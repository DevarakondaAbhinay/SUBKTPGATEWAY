<%@taglib uri="/WEB-INF/includes/struts-bean.tld"  prefix="bean"%>
<%
String channel=request.getAttribute("channelForRes").toString();
if(!channel.equalsIgnoreCase("IVR"))
{
%>
<%String num=request.getParameter("number");
if(num.equalsIgnoreCase("3")||num.equalsIgnoreCase("4")){%>
<SUBK_GATEWAY>
<CUSMOBILE><bean:write name="cust_actionform" property="cusMobileNo"/></CUSMOBILE>
<CUSNAME></CUSNAME >
<AUTHTYPE></AUTHTYPE>
<DUMMY></DUMMY>
<BANK></BANK>
<VPP_HAPPENED><bean:write name="cust_actionform" property="vpp_happened"/></VPP_HAPPENED>
<FP_HAPPENED> <bean:write name="cust_actionform" property="fp_happened"/></FP_HAPPENED>
<STATUS><bean:write name="cust_actionform" property="returncode"/></STATUS>
<REASON><bean:write name="cust_actionform" property="reason"/></REASON>
</SUBK_GATEWAY>
		<%}
else if(num.equalsIgnoreCase("6")||num.equalsIgnoreCase("13")||num.equalsIgnoreCase("15")||num.equalsIgnoreCase("14")||num.equalsIgnoreCase("16"))//||num.equalsIgnoreCase("10")||num.equalsIgnoreCase("11")||num.equalsIgnoreCase("12")||num.equalsIgnoreCase("13")||num.equalsIgnoreCase("10")||num.equalsIgnoreCase("11")||num.equalsIgnoreCase("12")||num.equalsIgnoreCase("13"))
		{%>
<SUBK_GATEWAY>
<CUSMOBILE><bean:write name="cust_actionform" property="cusMobileNo"/></CUSMOBILE>
<CUSNAME><bean:write name="cust_actionform" property="cusName"/></CUSNAME >
<AUTHTYPE><bean:write name="cust_actionform" property="authType"/></AUTHTYPE>
<DUMMY><bean:write name="cust_actionform" property="dummy"/></DUMMY>
<BANK><bean:write name="cust_actionform" property="bankAssociated"/></BANK>
<VPP_HAPPENED><bean:write name="cust_actionform" property="vpp_happened"/></VPP_HAPPENED>
<FP_HAPPENED> <bean:write name="cust_actionform" property="fp_happened"/></FP_HAPPENED>
<STATUS><bean:write name="cust_actionform" property="returncode"/></STATUS>
<REASON><bean:write name="cust_actionform" property="reason"/></REASON>
</SUBK_GATEWAY>
		<%}
else if(num.equalsIgnoreCase("7"))
		{%>
<SUBK_GATEWAY>
<CUSMOBILE><bean:write name="cust_actionform" property="cusMobileNo"/></CUSMOBILE>
<CUSNAME></CUSNAME >
<AUTHTYPE></AUTHTYPE>
<DUMMY></DUMMY>
<BANK></BANK>
<VPP_HAPPENED><bean:write name="cust_actionform" property="vpp_happened"/></VPP_HAPPENED>
<FP_HAPPENED> <bean:write name="cust_actionform" property="fp_happened"/></FP_HAPPENED>
<STATUS><bean:write name="cust_actionform" property="returncode"/></STATUS>
<REASON><bean:write name="cust_actionform" property="reason"/></REASON>
</SUBK_GATEWAY>
<%}else{%>
<SUBK_GATEWAY>
<CUSMOBILE><bean:write name="cust_actionform" property="cusMobileNo"/></CUSMOBILE>
<CUSNAME></CUSNAME >
<AUTHTYPE></AUTHTYPE>
<DUMMY></DUMMY>
<BANK></BANK>
<VPP_HAPPENED><bean:write name="cust_actionform" property="vpp_happened"/></VPP_HAPPENED>
<FP_HAPPENED> <bean:write name="cust_actionform" property="fp_happened"/></FP_HAPPENED>
<STATUS><bean:write name="cust_actionform" property="returncode"/></STATUS>
<REASON><bean:write name="cust_actionform" property="reason"/></REASON>
</SUBK_GATEWAY>
<%}%>
<% }
else {
%>
<%String num=request.getParameter("number");
if(num.equalsIgnoreCase("3")||num.equalsIgnoreCase("4")){%>

<bean:write name="cust_actionform" property="cusMobileNo"/>~~~~~<bean:write name="cust_actionform" property="vpp_happened"/>~<bean:write name="cust_actionform" property="fp_happened"/>~<bean:write name="cust_actionform" property="returncode"/>~<bean:write name="cust_actionform" property="reason"/>

		<%}
else if(num.equalsIgnoreCase("6")||num.equalsIgnoreCase("13")||num.equalsIgnoreCase("15")||num.equalsIgnoreCase("14")||num.equalsIgnoreCase("16"))//||num.equalsIgnoreCase("10")||num.equalsIgnoreCase("11")||num.equalsIgnoreCase("12")||num.equalsIgnoreCase("13")||num.equalsIgnoreCase("10")||num.equalsIgnoreCase("11")||num.equalsIgnoreCase("12")||num.equalsIgnoreCase("13"))
		{%>
<bean:write name="cust_actionform" property="cusMobileNo"/>~<bean:write name="cust_actionform" property="cusName"/>~<bean:write name="cust_actionform" property="authType"/>~<bean:write name="cust_actionform" property="dummy"/>~<bean:write name="cust_actionform" property="bankAssociated"/>~<bean:write name="cust_actionform" property="vpp_happened"/>~<bean:write name="cust_actionform" property="fp_happened"/>~<bean:write name="cust_actionform" property="returncode"/>~<bean:write name="cust_actionform" property="reason"/>

		<%}
else if(num.equalsIgnoreCase("7"))
		{%>

<bean:write name="cust_actionform" property="cusMobileNo"/>~~~~~<bean:write name="cust_actionform" property="vpp_happened"/>~<bean:write name="cust_actionform" property="fp_happened"/>~<bean:write name="cust_actionform" property="returncode"/>~<bean:write name="cust_actionform" property="reason"/>

<%}else{%>

<bean:write name="cust_actionform" property="cusMobileNo"/>~~~~~<bean:write name="cust_actionform" property="vpp_happened"/>~<bean:write name="cust_actionform" property="fp_happened"/>~<bean:write name="cust_actionform" property="returncode"/>~<bean:write name="cust_actionform" property="reason"/>

<%}%>

<%} %>
