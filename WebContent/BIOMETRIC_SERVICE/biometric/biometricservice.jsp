
<%@page import="java.net.ConnectException"%>
<%@page import="com.uniphore.log.Log"%>
<%@page import="org.apache.log4j.Logger"%>
<%@page import="java.util.ResourceBundle"%>
<%@page import="java.net.HttpURLConnection"%>
<%@page import="java.io.OutputStream"%>
<%@page import="java.net.URL"%>
<%@page import="java.io.InputStream"%>

<%!    //public static com.uniphore.log.Log log;
    org.apache.log4j.Logger logger;
%>


<%
    try {
        logger = logger.getLogger("biometricservice");
        logger.info("----- Reached biometricservice.jsp in SUBKTPGATEWAY for RB  -----");
        System.out.println("Reached biometricservice.jsp in SUBKTPGATEWAY for RB");

        InputStream ins = request.getInputStream();

        if (ins.available() <= 0) {
            logger.info("All parameters are not recieved");
            out.println("<BIOMETRIC_REQ><STATUS>07</STATUS><REASON>All parameters not passed</REASON></BIOMETRIC_REQ>");
            return;
        }
        
        StringBuilder sb = new StringBuilder();
        int c = 0;
        while ((c = ins.read()) != -1) {
            sb.append((char) c);
        }
        if (sb.length() == 0) {
            logger.info("All parameters are not recieved");
            out.println("<BIOMETRIC_REQ><STATUS>08</STATUS><REASON>All parameters not passed</REASON></BIOMETRIC_REQ>");
            return;
        }
        URL url = new URL(ResourceBundle.getBundle("com.uniphore.Resources\\uniphoreResource").getString("RB_BIOMETRIC_URL"));
        logger.info("URL is loaded " + url);
        //System.out.println("URL is loaded " + url);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        logger.info("connection opened");
        //System.out.println("connection opened");
        conn.setDoOutput(true);
        conn.setDoInput(true);
        conn.setRequestMethod("POST");
        conn.setUseCaches(false);
        conn.setRequestProperty("Content-type", "text/xml");
        OutputStream out1 = conn.getOutputStream();
        logger.info("OutStream created ");

        logger.info("Request received for BIOMETRIC " + sb.toString());
        //System.out.println("Request received for BIOMETRIC " + sb.toString());

        // Request sent to biometric
        out1.write(sb.toString().getBytes());
        conn.connect();
        logger.info("Request sent successfully");
        ins = conn.getInputStream();

        if (ins.available() < 0) {
            logger.info("All parameters are not recieved from biometric ");
            out.println("<BIOMETRIC_REQ><STATUS>07</STATUS><REASON>All parameters not passed</REASON></BIOMETRIC_REQ>");
            return;

        }

        sb.delete(0, sb.length());

        c = 0;
        while ((c = ins.read()) != -1) {
            sb.append((char) c);
        }
        logger.info("Response received from BIOMETRIC " + sb.toString());
        out.println(sb.toString().trim());
    } catch (ConnectException cx) {
        logger.error("Connection Exception occured at biometricservice.jsp in SUBKTPGATEWAY " + cx);
        out.println("<BIOMETRIC_REQ><STATUS>06</STATUS><REASON>" + cx.getMessage() + "</REASON></BIOMETRIC_REQ>");
    } catch (Exception ex) {
        logger.error("Exception occured at biometricservice.jsp in SUBKTPGATEWAY " + ex);
        out.println("<BIOMETRIC_REQ><STATUS>06</STATUS><REASON>" + ex.getMessage() + "</REASON></BIOMETRIC_REQ>");
    }finally{
        logger.info("-- Finished--");
        System.out.println("-- Finished--");
    }

%>
