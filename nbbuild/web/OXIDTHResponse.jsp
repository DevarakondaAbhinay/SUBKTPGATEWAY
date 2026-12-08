<%@page import="com.uniphore.forms.BCOFloatForm" %>
<%@page import="javax.servlet.http.HttpServletRequest" %>
<%@page import="javax.servlet.http.HttpServletResponse" %>
<%@page import="javax.servlet.http.HttpSession" %>
<%@page import="javax.servlet.http.HttpSession" %>
<%
String channel=request.getAttribute("channelForRes").toString();
if(!channel.equalsIgnoreCase("IVR"))
{
%>
<%
/*
                request.setAttribute("BCOID", BCO_ID);
		request.setAttribute("BCOMOBILE",bcoMobile);
		request.setAttribute("TRANSID",Trans_ID);
		request.setAttribute("CUSMOBILE",srcCUSMob);
 		request.setAttribute("TRANSTYPE",serviceType);
                request.setAttribute("TRANSAMT",transAMT);
		request.setAttribute("TRANSDATETIME",transDateTime);
		request.setAttribute("BANK",Aso_Bank);
		request.setAttribute("STATUS",status);
		request.setAttribute("REASON",reason);
		request.setAttribute("CURRENTAMT",currentAMT);
		request.setAttribute("TRANSCOMM",aComm);
*/

String BCOID="",BCOMOBILE="",TRANSID="",CUSMOBILE="",TRANSTYPE="",TRANSAMT="",TRANSCOMM="",subkid="",enroll="",REASON="", WALLETID="";
if(request.getAttribute("WALLETID")!=null)
WALLETID=request.getAttribute("WALLETID").toString();

if(request.getAttribute("BCOID")!=null)
BCOID=request.getAttribute("BCOID").toString();

if(request.getAttribute("BCOMOBILE")!=null)
BCOMOBILE=request.getAttribute("BCOMOBILE").toString();

if(request.getAttribute("TRANSID")!=null)
 TRANSID=request.getAttribute("TRANSID").toString();

if(request.getAttribute("CUSMOBILE")!=null)
CUSMOBILE=request.getAttribute("CUSMOBILE").toString();

if(request.getAttribute("TRANSTYPE")!=null)
TRANSTYPE=request.getAttribute("TRANSTYPE").toString();

if(request.getAttribute("TRANSAMT")!=null)
TRANSAMT=request.getAttribute("TRANSAMT").toString();


//String TRANSCOMM=request.getAttribute("TRANSCOMM").toString();
if(request.getAttribute("TRANSCOMM")!=null)
TRANSCOMM=request.getAttribute("TRANSCOMM").toString();

String TRANSCOMMMONTH="0";

String TRANSDATETIME="";
if(request.getAttribute("TRANSDATETIME")!=null)
 TRANSDATETIME=request.getAttribute("TRANSDATETIME").toString();

if(request.getAttribute("SUBKID")!=null)
subkid=(String)request.getAttribute("SUBKID").toString();

if(request.getAttribute("ENROLL")!=null)
enroll=(String)request.getAttribute("ENROLL");

if(request.getAttribute("TRANSCOMM")!=null)
TRANSCOMM=request.getAttribute("TRANSCOMM").toString();

String BANK="";
String STATUS="";

if(request.getAttribute("BANK")!=null)
BANK=request.getAttribute("BANK").toString();

if(request.getAttribute("STATUS")!=null)
 STATUS=request.getAttribute("STATUS").toString();

if(request.getAttribute("REASON")!=null)
REASON=request.getAttribute("REASON").toString();

String currentamount="";

if(request.getAttribute("CURRENTAMT")!=null)
currentamount=request.getAttribute("CURRENTAMT").toString();

Float amt =new Float(TRANSAMT);
Float cfloat =new Float(currentamount);
out.println("<SUBK_GATEWAY>");
out.println("<BCOID>"+BCOID+"</BCOID>");
out.println("<BCOMOBILE>"+BCOMOBILE+"</BCOMOBILE>");
out.println("<TRANSID>"+TRANSID+"</TRANSID>");
out.println("<CUSMOBILE>"+CUSMOBILE+"</CUSMOBILE>");
out.println("<TRANSTYPE>"+TRANSTYPE+"</TRANSTYPE>");
out.println("<TRANSAMT>"+TRANSAMT+"</TRANSAMT>");
out.println("<TRANSCOM>"+TRANSCOMM+"</TRANSCOM>");
out.println("<TRANSDATETIME>"+TRANSDATETIME+"</TRANSDATETIME>");
out.println("<ENROLL>"+enroll+"</ENROLL>");
out.println("<SUBKID>"+subkid+"</SUBKID>");
//out.println("<BANK>"+BANK+"</BANK>");
out.println("<STATUS>"+STATUS+"</STATUS>");
if(STATUS.contains("00")&&!STATUS.contains("200"))
{
out.println("<CURRENTFLOAT>"+(cfloat-amt)+"</CURRENTFLOAT>");
}
else
{
	out.println("<CURRENTFLOAT>"+(cfloat)+"</CURRENTFLOAT>");
}
out.println("<REASON>"+REASON+"</REASON>");
out.println("</SUBK_GATEWAY>");



%>
<% 
} else {
%>
<%
/*
request.setAttribute("BCOID", BCO_ID);
		request.setAttribute("BCOMOBILE",bcoMobile);
		request.setAttribute("TRANSID",Trans_ID);
		request.setAttribute("CUSMOBILE",srcCUSMob);
		request.setAttribute("TRANSTYPE",serviceType);
		request.setAttribute("TRANSAMT",transAMT);
		request.setAttribute("TRANSDATETIME",transDateTime);
		request.setAttribute("BANK",Aso_Bank);
		request.setAttribute("STATUS",status);
		request.setAttribute("REASON",reason);
		request.setAttribute("CURRENTAMT",currentAMT);
		request.setAttribute("TRANSCOMM",aComm);
*/
String BCOID=request.getAttribute("BCOID").toString();
String BCOMOBILE=request.getAttribute("BCOMOBILE").toString();
String TRANSID=request.getAttribute("TRANSID").toString();
String CUSMOBILE=request.getAttribute("CUSMOBILE").toString();
String TRANSTYPE=request.getAttribute("TRANSTYPE").toString();
String TRANSAMT=request.getAttribute("TRANSAMT").toString();
String TRANSCOMM=request.getAttribute("TRANSCOMM").toString();
String TRANSCOMMMONTH="0";
String TRANSDATETIME=request.getAttribute("TRANSDATETIME").toString();
String BANK=request.getAttribute("BANK").toString();

String STATUS=request.getAttribute("STATUS").toString();
String REASON=request.getAttribute("REASON").toString();

String currentamount=request.getAttribute("CURRENTAMT").toString();
Float amt =new Float(TRANSAMT);
Float cfloat =new Float(currentamount);

out.println(BCOID+"~"+BCOMOBILE+"~"+TRANSID+"~"+CUSMOBILE+"~"+TRANSTYPE+"~"+TRANSAMT+"~"+TRANSCOMM+"~"+TRANSDATETIME+"~"+STATUS+"~");
//out.println("<BANK>"+BANK+"</BANK>");
if(STATUS.contains("00")&&!STATUS.contains("200"))
{
out.println((cfloat-amt)+"~");
}
else
{
	out.println((cfloat)+"~");
}
out.println(REASON+"~");




%>
<%} %>
