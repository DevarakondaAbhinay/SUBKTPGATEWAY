<SUBK_GATEWAY>
<%	String status=request.getAttribute("status").toString();
	if(status.contains("success")){
%> <SP><%=request.getAttribute("serviceProvider") %></SP>
<%}else{%><SP><%=request.getAttribute("error") %></SP><%}%></SUBK_GATEWAY>
