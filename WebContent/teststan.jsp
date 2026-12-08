

<%@page import="com.subk.dao.UBILoanRecoveryDao"%>
<%@page import="com.subk.core.RB_BC_LoginProcessor"%>
<%
    try {
       
      UBILoanRecoveryDao rDao=new UBILoanRecoveryDao();
      rDao.doTransaction();
        
    } catch (Exception e) {
        e.printStackTrace();
    }

%>
