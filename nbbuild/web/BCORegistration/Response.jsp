
<%	String status=request.getAttribute("status").toString();

if(status.equalsIgnoreCase("Invalid_mobilenos")){
	String error=request.getAttribute("error").toString();
	%> <SUBK_GATEWAY>
	   <BCOMOBILE><%=request.getAttribute("bcoMobile") %></BCOMOBILE>
	   <BCONAME></BCONAME>
	   <STATUS>01</STATUS>
	   <REASON><%=error%></REASON>
	   </SUBK_GATEWAY>

	<%}


else if(status.equalsIgnoreCase("Invalid_Pin")){
	String error=request.getAttribute("error").toString();
	%> <SUBK_GATEWAY>
	   <BCOMOBILE><%=request.getAttribute("bcoMobile") %></BCOMOBILE>
	   <BCONAME></BCONAME>
	   <STATUS>02</STATUS>
	   <REASON><%=error%></REASON>
	   </SUBK_GATEWAY>

	<%}

else if(status.equalsIgnoreCase("Invaild BCO")){
	String error=request.getAttribute("error").toString();
	%> <SUBK_GATEWAY>
	   <BCOMOBILE><%=request.getAttribute("bcoMobile") %></BCOMOBILE>
	   <BCONAME></BCONAME>
	   <STATUS>02</STATUS>
	   <REASON><%=error%></REASON>
	   </SUBK_GATEWAY>

	<%}

else if(status.equalsIgnoreCase("success")){
%> <SUBK_GATEWAY>
   <BCOMOBILE><%=request.getAttribute("bcoMobile") %></BCOMOBILE>
   <BCONAME><%=request.getAttribute("bcoName") %></BCONAME>
   <STATUS>00</STATUS>
   <REASON><%=status%></REASON>
   </SUBK_GATEWAY>

<%}else if(status.equalsIgnoreCase("InputFail")){
	String error=request.getAttribute("error").toString();

%>
<SUBK_GATEWAY>
   <BCOMOBILE></BCOMOBILE>
   <BCONAME></BCONAME>
   <STATUS>03</STATUS>
   <REASON><%=error%></REASON>
   </SUBK_GATEWAY>
   <%}
   
   else if(status.equalsIgnoreCase("FPfail")){
	String error=request.getAttribute("error").toString();

%>
<SUBK_GATEWAY>
   <BCOMOBILE><%=request.getAttribute("bcoMobile")%></BCOMOBILE>
   <BCONAME></BCONAME>
   <STATUS>04</STATUS>
   <REASON><%=error%></REASON>
   </SUBK_GATEWAY>
   <%}
   
      else if(status.equalsIgnoreCase("fail")){
	String error=request.getAttribute("error").toString();

%>
<SUBK_GATEWAY>
   <BCOMOBILE></BCOMOBILE>
   <BCONAME></BCONAME>
   <STATUS>05</STATUS>
   <REASON><%=error%></REASON>
   </SUBK_GATEWAY>
   <%} %>