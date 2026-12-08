<%@taglib uri="/WEB-INF/includes/struts-html.tld"  prefix="html"%>
<%@taglib uri="/WEB-INF/includes/struts-bean.tld" prefix="bean" %>
<html:form action="Deposit">
  
   
<bean:message key="Deposit.serviceType"/><html:text property="serviceType" value="005"></html:text>
<bean:message key="Deposit.bcoMobile"/><html:text property="bcoMobile" value="8885588706"></html:text>
<bean:message key="Deposit.bcoPin"/><html:text property="bcoPin" value="1234"></html:text>
<bean:message key="Deposit.srcCUSMob"/><html:text property="srcCUSMob" value="9840988484"></html:text>
<bean:message key="Deposit.srcCUSPIN"/><html:text property="srcCUSPIN" value="1234"></html:text>
<bean:message key="Deposit.dstCUSMob"/><html:text property="dstCUSMob" value="1111003861"></html:text>
<bean:message key="Deposit.authType"/><html:text property="authType" value="VB"></html:text>
<bean:message key="Deposit.isDummy"/><html:text property="isDummy" value="2"></html:text>
<bean:message key="Deposit.transAMT"/><html:text property="transAMT" value="0"></html:text>
<bean:message key="Deposit.channel"/><html:text property="channel" value="IVR"></html:text>
<html:submit value="go"></html:submit>
</html:form>