<%@taglib uri="/WEB-INF/includes/struts-bean.tld" prefix="bean" %>



<SUBK_GATEWAY>
<MANAGER_MOBILE><bean:write name="fsRegistration" property="managerMobile"/></MANAGER_MOBILE>  
<MANAGER_PIN><bean:write name="fsRegistration" property="managerPin"/></MANAGER_PIN>
<STAFF_MOBILE><bean:write name="fsRegistration" property="staffMobile"/></STAFF_MOBILE>
<STAFF_PIN><bean:write name="fsRegistration" property="staffPin"/></STAFF_PIN>
<STATUS><bean:write name="fsRegistration" property="status"/></STATUS>
<REASON><bean:write name="fsRegistration" property="reason"/></REASON>
</SUBK_GATEWAY>

