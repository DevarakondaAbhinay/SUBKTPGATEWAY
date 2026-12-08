<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<%@ taglib uri="/WEB-INF/includes/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/includes/struts-bean.tld" prefix="bean" %>
<title>Insert title here</title>

</head>
<body>
 <div style="color:red">
            <html:errors />
        </div>

<html:form action="allRegistration" onsubmit="return validateRegistrationfrom(this)">


<bean:message key="registration.serviceType"/><html:text property="serviceType" ></html:text><br/>
<bean:message key="registration.bcoMobile"/><html:text property="bcoMobile" ></html:text><br/>
<bean:message key="registration.bcoPin"/><html:text property="bcoPin" ></html:text><br/>
<bean:message key="registration.staffMobile"/><html:text property="staffMobile" ></html:text><br/>
<bean:message key="registration.staffPin"/><html:text property="staffPin" ></html:text><br/>
<html:submit property="regSubmit"> SUBMIT</html:submit>
</html:form>
</body>
</html>