<%@page import="com.uniphore.action.OxigenETopAction"%>
<%@page import="com.uniphore.log.Log"%>
<%@page import="com.uniphore.forms.BCOFloatForm" %>
<%@page import="javax.servlet.http.HttpServletRequest" %>
<%@page import="javax.servlet.http.HttpServletResponse" %>
<%@page import="javax.servlet.http.HttpSession" %>
<%@page import="javax.servlet.http.HttpSession" %>
<%
 Log log = new com.uniphore.log.Log();
 org.apache.log4j.Logger logger;
 logger = log.getLogger(OxigenETopAction.class);
String channel=request.getAttribute("channelForRes").toString();
if(!channel.equalsIgnoreCase("IVR"))
{
%>

<%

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

logger.info("Commission amout is jsp issssss 222222 " +request.getAttribute("TRANSCOMM"));

if(request.getAttribute("TRANSCOMM")!=null)
TRANSCOMM=request.getAttribute("TRANSCOMM").toString();

if(request.getAttribute("SUBKID")!=null)
subkid=(String)request.getAttribute("SUBKID").toString();

if(request.getAttribute("ENROLL")!=null)
enroll=(String)request.getAttribute("ENROLL");

if(request.getAttribute("TRANSCOMM")!=null)
TRANSCOMM=request.getAttribute("TRANSCOMM").toString();


if(request.getAttribute("ENROLL")!=null)
enroll=(String)request.getAttribute("ENROLL");


//String REASON=request.getAttribute("REASON").toString();
if(request.getAttribute("REASON")!=null)
REASON=request.getAttribute("REASON").toString();

String TRANSCOMMMONTH="0";
String TRANSDATETIME="";

if(request.getAttribute("TRANSDATETIME")!=null)
 TRANSDATETIME=request.getAttribute("TRANSDATETIME").toString();


String BANK="";
String STATUS="";
if(request.getAttribute("BANK")!=null)
BANK=request.getAttribute("BANK").toString();

if(request.getAttribute("STATUS")!=null)
 STATUS=request.getAttribute("STATUS").toString();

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
out.println("<SUBKID>"+subkid+"</SUBKID>");
out.println("<ENROLL>"+enroll+"</ENROLL>");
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

String BCOID="",BCOMOBILE="",TRANSID="",CUSMOBILE="",TRANSTYPE="",TRANSAMT="",TRANSCOMM="",subkid="",enroll="",REASON="";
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

String TRANSCOMMMONTH="0";
String TRANSDATETIME=request.getAttribute("TRANSDATETIME").toString();

String BANK="",STATUS="",currentamount="";
if(request.getAttribute("BANK")!=null)
BANK=request.getAttribute("BANK").toString();

if(request.getAttribute("STATUS")!=null)
 STATUS=request.getAttribute("STATUS").toString();

if(request.getAttribute("REASON")!=null)
REASON=request.getAttribute("REASON").toString();

if(request.getAttribute("CURRENTAMT")!=null)
currentamount=request.getAttribute("CURRENTAMT").toString();

Float amt =new Float(TRANSAMT);
Float cfloat =new Float(currentamount);
out.print(BCOID+"~"+BCOMOBILE+"~"+TRANSID+"~"+CUSMOBILE+"~"+TRANSTYPE+"~"+TRANSAMT+"~"+TRANSCOMM+"~"+TRANSDATETIME+"~"+STATUS+"~");
//out.println("<BANK>"+BANK+"</BANK>");

if(STATUS.contains("00")&&!STATUS.contains("200"))
{
out.print((cfloat-amt)+"~");
}
else
{
	out.print((cfloat)+"~");
}
out.print(REASON);




%>
<%} %>
