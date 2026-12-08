<SUBK_GATEWAY>
<%	String status=request.getAttribute("status").toString();
	if(status.contains("success")){
%> <CUSMOBILE><%=request.getAttribute("Cus_MobileNo") %></CUSMOBILE>
<CUSNAME><%=request.getAttribute("cusName") %></CUSNAME>
<STATUS>00</STATUS>
<REASON>SUCCESS</REASON>
<%}else{%><CUSMOBILE><%=request.getAttribute("Cus_MobileNo") %></CUSMOBILE>
<CUSNAME></CUSNAME>
<STATUS><%=request.getAttribute("failureCode")%></STATUS>
<REASON><%=request.getAttribute("failureReason")%></REASON><%}%></SUBK_GATEWAY>
