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
<STATUS>09</STATUS>
<REASON>Invalid channel type</REASON>
</SUBK_GATEWAY>
<%
}else{
%>
~~~~~~~09~Invalid channel type
</SUBK_GATEWAY>
<%	
}
%>
