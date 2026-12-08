<%@taglib uri="/WEB-INF/includes/struts-bean.tld" prefix="bean" %>

<%
String channel=request.getAttribute("channelForRes").toString();
if(!channel.equalsIgnoreCase("IVR"))
{
%>

<SUBK_GATEWAY>
<BCOID><bean:write name="bcologinfrom" property="bcoID"/></BCOID>  
<BCOMOBILE><bean:write name="bcologinfrom" property="bcoMobile"/></BCOMOBILE>
<BCONAME><bean:write name="bcologinfrom" property="bcoName"/></BCONAME>
<BCOSTATE><bean:write name="bcologinfrom" property="bcoState"/></BCOSTATE>
<BCOMANDAL><bean:write name="bcologinfrom" property="bcoMandal"/></BCOMANDAL>
<PINCODE><bean:write name="bcologinfrom" property="pincode"/></PINCODE>

<BCODISTRICT><bean:write name="bcologinfrom" property="bcoDistrict"/></BCODISTRICT>
<BCOLOCATION><bean:write name="bcologinfrom" property="bcoLocation"/></BCOLOCATION>
<BANK><bean:write name="bcologinfrom" property="bcoBank"/></BANK>
<FS_AUTH_REQUIRED><bean:write name="bcologinfrom" property="fsAuthRequired"/></FS_AUTH_REQUIRED>
<STATUS><bean:write name="bcologinfrom" property="bcoReason"/></STATUS>
<CURRENTFLOAT><bean:write name="bcologinfrom" property="currentFloat"/></CURRENTFLOAT>
<BCOCOMMISSION>0</BCOCOMMISSION>
<REASON><bean:write name="bcologinfrom" property="bcoDesp"/></REASON>
<BIO_AUTHENTICATION><bean:write name="bcologinfrom" property="fpAuthication"/></BIO_AUTHENTICATION>
<AES_KEY><bean:write name="bcologinfrom" property="encryptedKey"/></AES_KEY>
<AGENT_LAST_LOGIN><bean:write name="bcologinfrom" property="agentLastLogin"/></AGENT_LAST_LOGIN>
<IS_FIRSTTIME_LOGIN><bean:write name="bcologinfrom" property="isFirstTimeLogin"/></IS_FIRSTTIME_LOGIN>
<IS_AGGREMENT_ACCEPTED><bean:write name="bcologinfrom" property="isAggrementAccepted"/></IS_AGGREMENT_ACCEPTED>
<AUTHPIN_EXPIRY_NEARBYDAYS><bean:write name="bcologinfrom" property="authPinExpiryNearByDays"/></AUTHPIN_EXPIRY_NEARBYDAYS>
<AADHAAR_NO><bean:write name="bcologinfrom" property="aadhaarNo"/></AADHAAR_NO>
<FLOAT_STATUS><bean:write name="bcologinfrom" property="floatStatus"/></FLOAT_STATUS>
<IMEI_NUMBER><bean:write name="bcologinfrom" property="imeiNumber"/></IMEI_NUMBER>
<ANDROID_ID><bean:write name="bcologinfrom" property="androidId"/></ANDROID_ID>
<VALIDATE_IMEI_ANDROIDID><bean:write name="bcologinfrom" property="validateIMEIandAndroidId"/></VALIDATE_IMEI_ANDROIDID>
<IS_ONETIMEFEE_PAID><bean:write name="bcologinfrom" property="isOneTimeFeePaid"/></IS_ONETIMEFEE_PAID>
<IS_VACCINATION_COMPLETED><bean:write name="bcologinfrom" property="isVaccinationCompleted"/></IS_VACCINATION_COMPLETED>
<IS_FP_CAPTURED><bean:write name="bcologinfrom" property="isFPCaptured"/></IS_FP_CAPTURED>
</SUBK_GATEWAY>
<%
}else{
%>
<bean:write name="bcologinfrom" property="bcoID"/>~<bean:write name="bcologinfrom" property="bcoMobile"/>~<bean:write name="bcologinfrom" property="bcoName"/>~~<bean:write name="bcologinfrom" property="bcoState"/>~<bean:write name="bcologinfrom" property="bcoDistrict"/>~~<bean:write name="bcologinfrom" property="bcoLocation"/>~<bean:write name="bcologinfrom" property="bcoBank"/>~<bean:write name="bcologinfrom" property="bcoReason"/>~<bean:write name="bcologinfrom" property="currentFloat"/>~0~<bean:write name="bcologinfrom" property="bcoDesp"/>
<%
}
%>
