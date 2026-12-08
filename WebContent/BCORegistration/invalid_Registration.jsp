
<%@taglib uri="/WEB-INF/includes/struts-bean.tld" prefix="bean" %>

<% 



String channel=request.getAttribute("channelForRes").toString();
if(!channel.equalsIgnoreCase("IVR"))
{
%>
<%String number=request.getParameter("number"); 
System.out.println(number);
if(number.equalsIgnoreCase("1"))
		{%>
		
		
<SUBK_GATEWAY>
<BCOID><bean:write name="BCORegistration_Actionform" property="bcoID"/></BCOID>
<BCOMOBILE><bean:write name="BCORegistration_Actionform" property="bcoMobile"/></BCOMOBILE>
<STATUS><bean:write name="BCORegistration_Actionform" property="returncode"/></STATUS>
<REASON><bean:write name="BCORegistration_Actionform" property="reason"/></REASON>
</SUBK_GATEWAY>
		
		 <% 
	
		}
else if(number.equalsIgnoreCase("2"))
		{%>
		
		
		<SUBK_GATEWAY>
<BCOID></BCOID>
<BCOMOBILE><bean:write name="BCORegistration_Actionform" property="bcoMobile"/></BCOMOBILE>
<STATUS><bean:write name="BCORegistration_Actionform" property="returncode"/></STATUS>
<REASON><bean:write name="BCORegistration_Actionform" property="reason"/></REASON>
</SUBK_GATEWAY>
		
		 <% 
	
		}
else if(number.equalsIgnoreCase("7"))
		{%>
		
		
		<SUBK_GATEWAY>
<BCOID></BCOID>
<BCOMOBILE><bean:write name="BCORegistration_Actionform" property="bcoMobile"/></BCOMOBILE>
<STATUS><bean:write name="BCORegistration_Actionform" property="returncode"/></STATUS>
<REASON><bean:write name="BCORegistration_Actionform" property="reason"/></REASON>
</SUBK_GATEWAY>
		
		 <% 
	
		}
else 
		{%>
		
		
		<SUBK_GATEWAY>
<BCOID><bean:write name="BCORegistration_Actionform" property="bcoMobile"/></BCOID>
<BCOMOBILE><bean:write name="BCORegistration_Actionform" property="bcoMobile"/></BCOMOBILE>
<STATUS><bean:write name="BCORegistration_Actionform" property="returncode"/></STATUS>
<REASON><bean:write name="BCORegistration_Actionform" property="reason"/></REASON>
</SUBK_GATEWAY>
		
		 <% }%>
<%
}  else {
%>
<% String number=request.getParameter("number");
System.out.println(number);
if(number.equalsIgnoreCase("1"))
		{%>
		
		

<bean:write name="BCORegistration_Actionform" property="bcoID"/>~<bean:write name="BCORegistration_Actionform" property="bcoMobile"/>~<bean:write name="BCORegistration_Actionform" property="returncode"/>~<bean:write name="BCORegistration_Actionform" property="reason"/>~

		
		 <% 
	
		}
else if(number.equalsIgnoreCase("2"))
		{%>
		
		
		
~<bean:write name="BCORegistration_Actionform" property="bcoMobile"/>~<bean:write name="BCORegistration_Actionform" property="returncode"/>~<bean:write name="BCORegistration_Actionform" property="reason"/>~

		
		 <% 
	
		}
else if(number.equalsIgnoreCase("7"))
		{%>
		
		
		
~<bean:write name="BCORegistration_Actionform" property="bcoMobile"/>~<bean:write name="BCORegistration_Actionform" property="returncode"/>~<bean:write name="BCORegistration_Actionform" property="reason"/>~

		
		 <% 
	
		}
else 
		{%>
		
		
	
<bean:write name="BCORegistration_Actionform" property="bcoMobile"/>~<bean:write name="BCORegistration_Actionform" property="bcoMobile"/>~<bean:write name="BCORegistration_Actionform" property="returncode"/>~<bean:write name="BCORegistration_Actionform" property="reason"/>~

		
		 <% }%>
		 
		  <%}
%>
