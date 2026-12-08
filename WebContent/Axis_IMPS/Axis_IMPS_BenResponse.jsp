<%@taglib uri="/WEB-INF/includes/struts-bean.tld" prefix="bean" %>

<% 
    System.out.println("Axis_IMPS_BenDetails.jsp");
    %>
    
<SUBK_GATEWAY>
<BCOMOBILE><bean:write name="Axis_IMPS_BenDetails" property="bcoMobile"/></BCOMOBILE>
<CUSMOBILE><bean:write name="Axis_IMPS_BenDetails" property="cusMobile"/></CUSMOBILE>
<BEN_MOBILE><bean:write name="Axis_IMPS_BenDetails" property="bcoBank"/></BEN_MOBILE>
<BEN_NAME><bean:write name="Axis_IMPS_BenDetails" property="benName"/></BEN_NAME>
<BEN_ACNO><bean:write name="Axis_IMPS_BenDetails" property="benAcNumber"/></BEN_ACNO>
<BEN_BANK><bean:write name="Axis_IMPS_BenDetails" property="benBank"/></BEN_BANK>
<BEN_IFSC_CODE><bean:write name="Axis_IMPS_BenDetails" property="benIFSCcode"/></BEN_IFSC_CODE>
<BEN_DETAILS><bean:write name="Axis_IMPS_BenDetails" property="benificiaryDetails"/></BEN_DETAILS>
<EXTRA><bean:write name="Axis_IMPS_BenDetails" property="extra"/></EXTRA>
<STATUS><bean:write name="Axis_IMPS_BenDetails" property="status"/></STATUS>
<REASON><bean:write name="Axis_IMPS_BenDetails" property="reason"/></REASON>
</SUBK_GATEWAY>