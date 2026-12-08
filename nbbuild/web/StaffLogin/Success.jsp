<%@taglib uri="/WEB-INF/includes/struts-bean.tld" prefix="bean" %>

<%
String channel=request.getAttribute("channelForRes").toString();
if(!channel.equalsIgnoreCase("IVR"))
{
%>

<%
try

{
%>

<SUBK_GATEWAY>
<STAFFID><bean:write name="staffloginfrom" property="staffID"/></STAFFID>  
<STAFFMOBILE><bean:write name="staffloginfrom" property="staffMobile"/></STAFFMOBILE>
<STAFFNAME><bean:write name="staffloginfrom" property="staffName"/></STAFFNAME>
<BANK><bean:write name="staffloginfrom" property="staffBank"/></BANK>
<ACCESS><bean:write name="staffloginfrom" property="staffAccess"/></ACCESS>
<STATUS><bean:write name="staffloginfrom" property="staffReason"/></STATUS>
<REASON><bean:write name="staffloginfrom" property="staffDesp"/></REASON>
</SUBK_GATEWAY>

<%
}
catch(Exception err)
{
	out.println("<ERROR>"+err+"<ERROR>");
}

%>
<%}
else {
%>

<bean:write name="staffloginfrom" property="staffID"/>~ <bean:write name="staffloginfrom" property="staffMobile"/>~<bean:write name="staffloginfrom" property="staffName"/>~<bean:write name="staffloginfrom" property="staffBank"/>~<bean:write name="staffloginfrom" property="staffAccess"/>~<bean:write name="staffloginfrom" property="staffReason"/>~<bean:write name="staffloginfrom" property="staffDesp"/>

<%} %>