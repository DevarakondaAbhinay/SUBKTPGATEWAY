<%@taglib uri="/WEB-INF/includes/struts-bean.tld" prefix="bean" %>
<%
String channel=request.getAttribute("channelForRes").toString();
if(!channel.equalsIgnoreCase("IVR"))
{
%>
<SUBK_GATEWAY>
<BCOID><bean:write name="bcologinfrom" property="bcoID"/></BCOID>  
<BCOMOBILE><bean:write name="bcologinfrom" property="bcoMobile"/></BCOMOBILE>
<BCONAME><bean:write name="bcologinfrom" property="bcoName"/></BCONAME>
<BCOSTATE><bean:write name="bcologinfrom" property="bcoState"/></BCOSTATE>
<BCODISTRICT><bean:write name="bcologinfrom" property="serviceType"/></BCODISTRICT>
<BCOLOCATION><bean:write name="bcologinfrom" property="bcoLocation"/></BCOLOCATION>
<BANK><bean:write name="bcologinfrom" property="bcoMobile"/></BANK>
<STATUS><bean:write name="bcologinfrom" property="bcoReason"/></STATUS>
<REASON><bean:write name="bcologinfrom" property="bcoDesp"/></REASON>
</SUBK_GATEWAY>
<%
}else{
%>
<bean:write name="bcologinfrom" property="bcoID"/>~<bean:write name="bcologinfrom" property="bcoMobile"/>~<bean:write name="bcologinfrom" property="bcoName"/>~<bean:write name="bcologinfrom" property="bcoState"/>~<bean:write name="bcologinfrom" property="serviceType"/>~<bean:write name="bcologinfrom" property="bcoLocation"/>~<bean:write name="bcologinfrom" property="bcoMobile"/>~<bean:write name="bcologinfrom" property="bcoReason"/>~<bean:write name="bcologinfrom" property="bcoDesp"/>
<%	
}
%>

