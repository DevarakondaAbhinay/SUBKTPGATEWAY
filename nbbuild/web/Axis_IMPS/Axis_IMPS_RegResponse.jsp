<%@taglib uri="/WEB-INF/includes/struts-bean.tld" prefix="bean" %>

<%
    System.out.println("Axis_IMPS_RegResponse.jsp");
%>

<SUBK_GATEWAY>
    <BCOID><bean:write name="Axis_IMPS_Registration" property="bcoID"/></BCOID>
    <BCOMOBILE><bean:write name="Axis_IMPS_Registration" property="bcoMobile"/></BCOMOBILE>
    <CUSMOBILE><bean:write name="Axis_IMPS_Registration" property="cusMobile"/></CUSMOBILE>
    <CUSNAME><bean:write name="Axis_IMPS_Registration" property="cusName"/></CUSNAME>
    <CUSID><bean:write name="Axis_IMPS_Registration" property="cusID"/></CUSID>
    <TRANSTYPE><bean:write name="Axis_IMPS_Registration" property="transType"/></TRANSTYPE>
    <SERVICE_TYPE><bean:write name="Axis_IMPS_Registration" property="serviceType"/></SERVICE_TYPE>
    <TRANSDATETIME><bean:write name="Axis_IMPS_Registration" property="datetime"/></TRANSDATETIME>
    <BANK><bean:write name="Axis_IMPS_Registration" property="bcoBank"/></BANK>
    <STATUS><bean:write name="Axis_IMPS_Registration" property="status"/></STATUS>
    <REASON><bean:write name="Axis_IMPS_Registration" property="reason"/></REASON>
</SUBK_GATEWAY>