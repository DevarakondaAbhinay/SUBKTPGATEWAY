
<%	String status=request.getAttribute("status").toString();

if(status.equalsIgnoreCase("Invalid_mobilenos")){
	String error=request.getAttribute("error").toString();
	%> <SUBK_GATEWAY>
	   <STAFFMOBILE><%=request.getAttribute("staffMobile") %></STAFFMOBILE>
	   <STAFFNAME></STAFFNAME>
	   <STATUS>01</STATUS>
	   <REASON><%=error%></REASON>
	   </SUBK_GATEWAY>

	<%}


else if(status.equalsIgnoreCase("Invalid_Pin")){
	String error=request.getAttribute("error").toString();
	%> <SUBK_GATEWAY>
	   <STAFFMOBILE><%=request.getAttribute("staffMobile") %></STAFFMOBILE>
	   <STAFFNAME></STAFFNAME>
	   <STATUS>02</STATUS>
	   <REASON><%=error%></REASON>
	   </SUBK_GATEWAY>

	<%}


else if(status.equalsIgnoreCase("success")){
%> <SUBK_GATEWAY>
   <STAFFMOBILE><%=request.getAttribute("staffMobile") %></STAFFMOBILE>
   <STAFFNAME><%=request.getAttribute("staffName") %></STAFFNAME>
   <STATUS>00</STATUS>
   <REASON><%=status%></REASON>
   </SUBK_GATEWAY>

<%}else if(status.equalsIgnoreCase("InputFail")){
	String error=request.getAttribute("error").toString();

%>
<SUBK_GATEWAY>
   <STAFFMOBILE></STAFFMOBILE>
   <STAFFNAME></STAFFNAME>
   <STATUS>03</STATUS>
   <REASON><%=error%></REASON>
   </SUBK_GATEWAY>
   <%}
   
   else if(status.equalsIgnoreCase("FPfail")){
	String error=request.getAttribute("error").toString();

%>
<SUBK_GATEWAY>
   <STAFFMOBILE><%=request.getAttribute("staffMobile")%></STAFFMOBILE>
   <STAFFNAME></STAFFNAME>
   <STATUS>04</STATUS>
   <REASON><%=error%></REASON>
   </SUBK_GATEWAY>
   <%}
   
      else if(status.equalsIgnoreCase("fail")){
	String error=request.getAttribute("error").toString();

%>
<SUBK_GATEWAY>
   <STAFFMOBILE></STAFFMOBILE>
   <STAFFNAME></STAFFNAME>
   <STATUS>05</STATUS>
   <REASON><%=error%></REASON>
   </SUBK_GATEWAY>
   <%} %>