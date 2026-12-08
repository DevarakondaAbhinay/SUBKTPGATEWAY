<%@taglib uri="/WEB-INF/includes/struts-html.tld"  prefix="html"%>
<%@taglib uri="/WEB-INF/includes/struts-bean.tld" prefix="bean" %>
<%@page  isELIgnored="false" %>

<body onload="calfun()">

 
<html:form action="Deposit">
    <html:hidden property="serviceType" value="${transfrom.serviceType}" />
<html:hidden property="bcoMobile" value="${transfrom.bcoMobile}"/>
<html:hidden property="bcoPin" value="${transfrom.bcoPin}"/>
<html:hidden property="srcCUSMob" value="${transfrom.srcCUSMob}"/>
<html:hidden property="srcCUSPIN" value="${transfrom.srcCUSPIN}"/>
<html:hidden property="dstCUSMob" value="${transfrom.dstCUSMob}"/>
<html:hidden property="authType" value="${transfrom.authType}"/>
<html:hidden property="isDummy" value="${transfrom.isDummy}"/>
<html:hidden property="transAMT" value="${transfrom.transAMT}"/>
<html:hidden property="channel" value="${transfrom.channel}"/>

<html:hidden property="channelForRes" value="WEB"/>
<html:submit property="submit" />

</html:form>



</body>



<script >
    function calfun(){
        document.getElementById("submit").submit();    
    }
</script>


<%--
<html:submit value="go"></html:submit>
  document.forms[0].submit();    
   <%
        String servicType=<bean:write name="transfrom" property="serviceType" />
        %>
--%>