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
<BCODISTRICT><bean:write name="bcologinfrom" property="bcoDistrict"/></BCODISTRICT>
<BCOLOCATION><bean:write name="bcologinfrom" property="bcoLocation"/></BCOLOCATION>
<BANK><bean:write name="bcologinfrom" property="bcoBank"/></BANK>
<FS_AUTH_REQUIRED><bean:write name="bcologinfrom" property="fsAuthRequired"/></FS_AUTH_REQUIRED>
<STATUS><bean:write name="bcologinfrom" property="bcoReason"/></STATUS>
<CURRENTFLOAT><bean:write name="bcologinfrom" property="currentFloat"/></CURRENTFLOAT>
<BCOCOMMISSION>0</BCOCOMMISSION>
<REASON><bean:write name="bcologinfrom" property="bcoDesp"/></REASON>
</SUBK_GATEWAY>

<%
}else{
%>
<bean:write name="bcologinfrom" property="bcoID"/>~<bean:write name="bcologinfrom" property="bcoMobile"/>~~<bean:write name="bcologinfrom" property="bcoName"/>~<bean:write name="bcologinfrom" property="bcoState"/>~<bean:write name="bcologinfrom" property="bcoDistrict"/>~<bean:write name="bcologinfrom" property="bcoLocation"/>~<bean:write name="bcologinfrom" property="bcoBank"/>~<bean:write name="bcologinfrom" property="bcoReason"/>~<bean:write name="bcologinfrom" property="currentFloat"/>~0~<bean:write name="bcologinfrom" property="bcoDesp"/>
<%	
}
%>
