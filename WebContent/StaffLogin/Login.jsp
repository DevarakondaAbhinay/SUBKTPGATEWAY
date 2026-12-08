<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<%@ taglib uri="/WEB-INF/includes/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/includes/struts-bean.tld" prefix="bean" %>
<title>SUBK-TP-Gateway</title>

</head>
<body>
 <div style="color:red">
            <html:errors />
        </div>

<html:form action="bcoLogin"  method="get">
<bean:message key="login.serviceType"/><html:text property="serviceType" ></html:text><br/>
<bean:message key="login.bcoMobile"/><html:text property="bcoMobile" ></html:text><br/>
<bean:message key="login.bcoPin"/><html:text property="bcoPin" ></html:text><br/>
<html:hidden property="bcoDistrict"/><br/>
<html:hidden property="bcoID"/><br/>
<html:hidden property="bcoLocation"/><br/>
<html:hidden property="bcoName"/><br/>
<html:hidden property="bcoState"/><br/>
<html:hidden property="bcoBank"/><br/>
<html:hidden property="bcoReason"/><br/>
<html:hidden property="bcoStatus"/><br/>
<html:submit property="logSubmit" >SUBMIT</html:submit>
</html:form>
</body>
</html>