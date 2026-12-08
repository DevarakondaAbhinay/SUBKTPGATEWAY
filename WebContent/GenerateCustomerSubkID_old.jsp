<%@page import="com.uniphore.base64Coder.Base64Coder"%>
<%@page import="com.subk.util.GenerateSubkID"%>
<%@page import="java.util.HashMap"%>
<%@page import="com.subk.util.ParseInputStream"%>
<%@page import="java.io.InputStream"%>
<%
    
    
    InputStream is= request.getInputStream();
    ParseInputStream pis=new ParseInputStream();
    HashMap hm= pis.parseByDom(is);
    String bcoMobileno= hm.get("BCO_MOBILE").toString();
   
    
    //String bcoMobileno= request.getParameter("bcoMobile");
    
    try{
        bcoMobileno=Base64Coder.decodeString(bcoMobileno);
        System.out.println("BCO mobileno:"+bcoMobileno);
     String subkID= GenerateSubkID.getCustomerSubkID(bcoMobileno);
     System.out.println("Customer Subk ID:"+subkID);
     String resp="<SUBK_GATEWAY>"
             +"<BCO_MOBILE>"+(bcoMobileno)+"</BCO_MOBILE>"
             + "<CUST_SUBKID>"+(subkID)+"</CUST_SUBKID>"
             + "<STATUS>"+("00")+"</STATUS>"
             + "<REASON>"+("SUCCESS")+"</REASON>"
            + "</SUBK_GATEWAY>";
     System.out.println("Resp for customer SubkID:"+resp);
     out.println(resp);
     
    }catch(Exception e){
        System.out.println("Exception:"+e);
        System.out.println("Exception:"+e.getMessage());
        String resp="<SUBK_GATEWAY>"
                +"<BCO_MOBILE>"+(bcoMobileno)+"</BCO_MOBILE>"
             + "<CUST_SUBKID></CUST_SUBKID>"
             + "<STATUS>"+("S1")+"</STATUS>"
           //  + "<REASON>"+("Unable to get SubkID. "+e.getMessage())+"</REASON>"
                  + "<REASON>"+(e.getMessage()+".Please contact customercare")+"</REASON>"
                 + "</SUBK_GATEWAY>";
    
     System.out.println("Resp for customer SubkID:"+resp);
     out.println(resp);
    
    }
    
    
    
    
    
    %>