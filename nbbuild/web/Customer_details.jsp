<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@taglib uri="/WEB-INF/includes/struts-bean.tld"  prefix="bean"%>
    <%@taglib uri="/WEB-INF/includes/struts-html.tld"  prefix="html"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">

</head>
<body>

<html:form action="/customer_details">
<html:text name="cust_actionform" property="service"></html:text>
<html:text name="cust_actionform" property="cusMobileNo"></html:text>
<html:text name="cust_actionform" property="bcoMobile"></html:text>
<html:text name="cust_actionform" property="bcoPin"></html:text>


<html:submit property="submit"> </html:submit>

</html:form>

</body>
</html>