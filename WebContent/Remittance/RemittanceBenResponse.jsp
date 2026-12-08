<%@taglib uri="/WEB-INF/includes/struts-bean.tld" prefix="bean" %>

<% 
    System.out.println("RemittanceBenResponse.jsp");
    %>
    
<SUBK_GATEWAY>
<BCOMOBILE><bean:write name="RemittanceBenificiary" property="bcoMobile"/></BCOMOBILE>
<CUSMOBILE><bean:write name="RemittanceBenificiary" property="cusMobile"/></CUSMOBILE>
<BEN_MOBILE><bean:write name="RemittanceBenificiary" property="bcoBank"/></BEN_MOBILE>
<BEN_NAME><bean:write name="RemittanceBenificiary" property="benName"/></BEN_NAME>
<BEN_ADDLINE1><bean:write name="RemittanceBenificiary" property="benAddLine1"/></BEN_ADDLINE1>
<BEN_ADDLINE2><bean:write name="RemittanceBenificiary" property="benAddLine2"/></BEN_ADDLINE2>
<BEN_CITY><bean:write name="RemittanceBenificiary" property="benCity"/></BEN_CITY>
<BEN_STATE><bean:write name="RemittanceBenificiary" property="benState"/></BEN_STATE>
<BEN_PINCODE><bean:write name="RemittanceBenificiary" property="benPincode"/></BEN_PINCODE>
<BEN_ACNO><bean:write name="RemittanceBenificiary" property="benAcNumber"/></BEN_ACNO>
<BEN_ACTYPE><bean:write name="RemittanceBenificiary" property="benAcType"/></BEN_ACTYPE>
<BEN_BANK><bean:write name="RemittanceBenificiary" property="benBank"/></BEN_BANK>
<BEN_IFSC_CODE><bean:write name="RemittanceBenificiary" property="benIFSCcode"/></BEN_IFSC_CODE>
<BEN_EMAIL><bean:write name="RemittanceBenificiary" property="benEMail"/></BEN_EMAIL>
<BEN_DETAILS><bean:write name="RemittanceBenificiary" property="benificiaryDetails"/></BEN_DETAILS>
<STATUS><bean:write name="RemittanceBenificiary" property="status"/></STATUS>
<REASON><bean:write name="RemittanceBenificiary" property="reason"/></REASON>
</SUBK_GATEWAY>