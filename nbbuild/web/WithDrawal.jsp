<%@taglib uri="/WEB-INF/includes/struts-html.tld"  prefix="html"%>
<%@taglib uri="/WEB-INF/includes/struts-bean.tld" prefix="bean" %>
<html:form action="WithDrawal">
<bean:message key="WithDrawal.serviceType"/><html:text property="serviceType" value="002"></html:text>
<bean:message key="WithDrawal.bcoMobile"/><html:text property="bcoMobile" value="8885588706"></html:text>
<bean:message key="WithDrawal.bcoPin"/><html:text property="bcoPin" value="1234"></html:text>
<bean:message key="WithDrawal.srcCUSMob"/><html:text property="srcCUSMob" value="9840988484"></html:text>
<bean:message key="WithDrawal.srcCUSPIN"/><html:text property="srcCUSPIN" value="1234"></html:text>
<bean:message key="WithDrawal.dstCUSMob"/><html:text property="dstCUSMob" value="1111003861"></html:text>
<bean:message key="WithDrawal.authType"/><html:text property="authType" value="VB"></html:text>
<bean:message key="WithDrawal.isDummy"/><html:text property="isDummy" value="2"></html:text>
<bean:message key="WithDrawal.transAMT"/><html:text property="transAMT" value="20"></html:text>
<bean:message key="WithDrawal.channel"/><html:text property="channel" value="IVR"></html:text>
<html:submit value="go"></html:submit>
</html:form>