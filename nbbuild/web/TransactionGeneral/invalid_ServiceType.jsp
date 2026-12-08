<%@taglib uri="/WEB-INF/includes/struts-bean.tld" prefix="bean" %>


<%
String channel=request.getAttribute("channelForRes").toString();
if(!channel.equalsIgnoreCase("IVR"))
{
%>
<SUBK_GATEWAY>
<BCOID></BCOID>  
<BCOMOBILE></BCOMOBILE>
<BCONAME></BCONAME>
<BCOSTATE></BCOSTATE>
<BCODISTRICT></BCODISTRICT>
<BCOLOCATION></BCOLOCATION>
<BANK></BANK>
<STATUS>10</STATUS>
<REASON>Invalid Sevice Type</REASON>
</SUBK_GATEWAY>
<%
}else{
%>
~~~~~~~10~Invalid Sevice Type
<%	
}
%>