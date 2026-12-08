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

<html:form action="baltransfrom"  method="get">
<bean:message key="trans.serviceType"/><html:text property="service" ></html:text><br/>
<bean:message key="trans.bcoMobile"/><html:text property="bcoMobile" ></html:text><br/>
<bean:message key="trans.bcoPin"/><html:text property="bcoPin" ></html:text><br/>
<bean:message key="trans.srcCUSMob"/><html:text property="srcCUSMob" ></html:text><br/>
<bean:message key="trans.cusPin"/><html:text property="srcCUSPIN" ></html:text><br/>
<bean:message key="trans.cusAuth"/><html:text property="authType" ></html:text><br/>
<bean:message key="trans.dstcusMobile"/><html:text property="dstCUSMob" ></html:text><br/>
<bean:message key="trans.transAMT"/><html:text property="transAMT" ></html:text><br/>
<bean:message key="trans.isDummy"/><html:text property="isDummy" ></html:text><br/>
<bean:message key="trans.channelType"/><html:text property="channel" ></html:text><br/>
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