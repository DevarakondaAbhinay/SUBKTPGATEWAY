<%@ page language="java"%>
<%-- set document type to Javascript (addresses a bug in Netscape according to a web resource --%>
<%@ page contentType="application/x-javascript"%>
<%@taglib uri="/WEB-INF/includes/struts-html.tld" prefix="html"%>

<html:javascript dynamicJavascript="false" staticJavascript="true" />

HOME = 36 END = 35 DEL = 46 BKSPACE = 8 LEFT = 37 RIGHT = 39 UP = 38
DOWN = 40 TAB = 9 HYPHEN = 189 function allowNumber() {

if((event.keyCode >= 48 && event.keyCode <=57) || event.keyCode == HOME
|| event.keyCode == END || event.keyCode == DEL || event.keyCode ==
BKSPACE || event.keyCode == LEFT || event.keyCode == RIGHT ||
event.keyCode == UP || event.keyCode == DOWN || event.keyCode == TAB)
return true; return false; } function allowPhone() { if((event.keyCode
>= 48 && event.keyCode <=57) || event.keyCode == HOME || event.keyCode
== END || event.keyCode == DEL || event.keyCode == BKSPACE ||
event.keyCode == LEFT || event.keyCode == RIGHT || event.keyCode == UP
|| event.keyCode == DOWN || event.keyCode == TAB || event.keyCode ==
HYPHEN) return true; return false; } function openSLOV(fld, module,
lovid, fldCode, fldName) { var args = new Array(); args['module'] =
module; args['lovid'] = lovid; retVal =
self.showModalDialog("common/lov.jsp",args,"resizable:no;status:no;dialogWidth:455px;dialogHeight:300px;
scroll:no"); if(retVal == null) return; var frm = fld.form;

eval('frm.'+fldCode+'.value=retVal[\'CODE\']');
eval('frm.elements[\''+fldName+'\'].value=retVal[\'NAME\']'); }
