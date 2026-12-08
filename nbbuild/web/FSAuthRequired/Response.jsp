<SUBK_GATEWAY>
<%	String status=request.getAttribute("status").toString();
	if(status.contains("success")){
%> <BCOMOBILE><%=request.getAttribute("BCO_MobileNo") %></BCOMOBILE>
<BCONAME><%=request.getAttribute("BCO_Name") %></BCONAME>
<STATUS>00</STATUS>
<REASON>SUCCESS</REASON>
<%}else{%><BCOMOBILE><%=request.getAttribute("BCO_MobileNo") %></BCOMOBILE>
<BCONAME></BCONAME>
<STATUS><%=request.getAttribute("failureCode")%></STATUS>
<REASON><%=request.getAttribute("failureReason")%></REASON><%}%>
</SUBK_GATEWAY>
