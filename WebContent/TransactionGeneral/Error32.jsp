<%@taglib uri="/WEB-INF/includes/struts-bean.tld" prefix="bean" %>

<%
String channel=request.getAttribute("channelForRes").toString();
if(!channel.equalsIgnoreCase("IVR"))
{
%>
<SUBK_GATEWAY>
<CUSMOBILE></CUSMOBILE>  
<CUSNAME></CUSNAME>
<FLAG></FLAG>
<BANK></BANK>
<STATUS>32</STATUS>
<REASON>Input should be YES/NO</REASON>
</SUBK_GATEWAY>
<%
}else{
%>
~~~~32~Input should be YES/NO
<%	
}
%>

