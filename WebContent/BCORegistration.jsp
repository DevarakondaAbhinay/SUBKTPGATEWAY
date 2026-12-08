<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@taglib uri="/WEB-INF/includes/struts-html.tld"  prefix="html"%>
    <%@taglib uri="/WEB-INF/includes/struts-bean.tld"  prefix="bean"%>
    <%@taglib uri="/WEB-INF/includes/struts-logic.tld" prefix="logic" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title></title>
</head>
<body>
<html:form action="/BCORegistration">
<html:text name="BCORegistration_Actionform" property="staffMobile"></html:text>
<html:text name="BCORegistration_Actionform" property="staffPin"></html:text>
<html:text name="BCORegistration_Actionform" property="service"></html:text>
<html:text name="BCORegistration_Actionform" property="bcoMobile"></html:text>
<html:text name="BCORegistration_Actionform" property="bcoPin"></html:text>
<html:submit property="submit"></html:submit>

</html:form>
</body>
</html>