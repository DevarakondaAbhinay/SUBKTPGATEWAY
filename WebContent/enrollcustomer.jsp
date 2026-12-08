<%-- 
    Document   : enrollcustomer
    Created on : Jun 11, 2012, 11:39:05 AM
    Author     : Ramana
--%>

<%@page import="java.util.Hashtable"%>
<%@page import="com.uniphore.util.DBHelper"%>
<%@page import="com.uniphore.util.getCustAccNo"%>
<%@page import="java.util.HashMap"%>
<%@page import="com.uniphore.util.XMLParser"%>
<%@page import="java.io.ByteArrayInputStream"%>
<%@page import="java.io.OutputStream"%>
<%@page import="java.net.HttpURLConnection"%>
<%@page import="java.io.InputStream"%>
<%@page import="java.net.HttpURLConnection"%>
<%@page import="java.net.URL"%>
<%@page import="java.util.ResourceBundle"%>
<%@page import="org.apache.struts.util.MessageResources"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>



<%
    DBHelper dbhelper = new DBHelper();
    Hashtable ht = new Hashtable();
    ResourceBundle rb = ResourceBundle.getBundle("com.uniphore.Resources/uniphoreResource");
    String biometricURL = rb.getString("Biometric_url");
    try {

        InputStream in = request.getInputStream();
        StringBuilder sb = new StringBuilder();
        int c;
        while (((c = in.read()) != -1)) {

            sb.append((char) c);
        }

        System.out.println("@@ " + sb.toString());
        String hittingData = sb.toString();

        // Code added for getting account number
        String res = new getCustAccNo().getDetails(sb.toString());

        if (res == null) {
            ht.clear();
            ht.put("REASON", "Error on Fetching Mapping Server Data");
            ht.put("STATUS", "1");
            out.println(dbhelper.xmlresp(ht));
        } else if (res.equalsIgnoreCase("MappingServerError")) {
            ht.clear();
            ht.put("REASON", "MappingServerError");
            ht.put("STATUS", "1");
            out.println(dbhelper.xmlresp(ht));
        } else if (res.equalsIgnoreCase("Mapping url not found")) {
            ht.clear();
            ht.put("REASON", "Mapping url not found");
            ht.put("STATUS", "1");
            out.println(dbhelper.xmlresp(ht));
        } else {

            System.out.println("### Res " + res);
            // end of code

            URL url = new URL(biometricURL);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setDoOutput(true);
            conn.setDoInput(true);
            conn.setRequestMethod("POST");
            conn.setUseCaches(false);
            conn.setRequestProperty("Content-type", "text/xml");
            conn.getOutputStream().write(res.getBytes());
            System.out.println("before hit to " + biometricURL);
            conn.connect();
            InputStream is = conn.getInputStream();
            System.out.println(is.available());

            StringBuilder sb1 = new StringBuilder();
            while (((c = is.read()) != -1)) {

                sb1.append((char) c);
            }

            System.out.println("response form biometric services" + sb1.toString());
            out.write(sb1.toString());

        }

    } catch (Exception e) {
        ht.clear();
        ht.put("REASON", "Error in enrolling customer");
        ht.put("STATUS", "1");
        out.println(dbhelper.xmlresp(ht));
    }

%>
