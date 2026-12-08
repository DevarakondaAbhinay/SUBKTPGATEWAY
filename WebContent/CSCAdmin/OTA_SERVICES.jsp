

<%@page import="com.uniphore.util.TripleDES"%>
<%@page import="java.util.ResourceBundle"%>
<%@page import="java.io.ByteArrayInputStream"%>
<%@page import="com.subk.encryption.Encrypter2"%>
<%@page import="com.uniphore.forms.BCOLoginForm"%>
<%@page import="com.subk.dao.BCOProfileDao"%>
<%@page import="com.subk.encryption.Base64CoderForAES"%>
<%@page import="com.uniphore.base64Coder.Base64Coder"%>
<%@page import="com.subk.util.ParseInputStream"%>
<%@page import="java.util.HashMap"%>
<%@page import="java.io.InputStream"%>
<%@page import="java.util.Vector"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    System.out.println("#### Request for bco services in OTA_SERVICES.jsp ###");
    InputStream iStream = request.getInputStream();
    String bcMobile="0";
    ResourceBundle rb = ResourceBundle.getBundle("com.uniphore.Resources/uniphoreResource");
    String key = rb.getString("tripleDESKey");
    TripleDES tres = new TripleDES(key);
//    //AEPS Decryption Related code to be here
//            byte[] data = null;
//            HashMap encryptedMap = new ParseInputStream().parseByDom(request.getInputStream());
//            //logger.info("Encrypted Input Content:" + encryptedMap);
//            if (encryptedMap.get("BCO_MOBILE") != null) {
//                bcMobile=Base64CoderForAES.decodeString(encryptedMap.get("BCO_MOBILE").toString());
//            }
//            if (encryptedMap.get("DATA") != null) {
//                data=Base64CoderForAES.decode(encryptedMap.get("DATA").toString());
//            }
//            BCOProfileDao bDao = new BCOProfileDao();
//            BCOLoginForm loginForm=bDao.getBcoProfile(bcMobile);
//            //String requestInput=RSA_Algorithm.decrypt(data, loginForm.getRsaPrivateKey().getBytes());
//            Encrypter2 encrypter2=new Encrypter2();
//           
//            byte[] requestInput=encrypter2.decryptUsingSessionKey(Base64CoderForAES.decode(loginForm.getEncryptedKey()), data);
//            InputStream iStream = new ByteArrayInputStream(requestInput); 
//    String parsedString = readXML(iStream);
//    java.util.Scanner s = new java.util.Scanner(iStream);
//        s.useDelimiter("\\A");
//
//    String streamString = s.hasNext() ? s.next() : "";
//    System.out.println("INPUT S="+streamString);
    HashMap map = new ParseInputStream().parseByDom(iStream);
     bcMobile= tres.decrypt((String) map.get("BCOMOBILE"));
    String services = tres.decrypt((String) map.get("SERVICES"));
    String uuid = tres.decrypt((String) map.get("UUID"));
    String os = tres.decrypt((String) map.get("OS"));
    String fp = tres.decrypt((String) map.get("BIO_DATA"));

    String skey=tres.decrypt((String) map.get("SKEY"));
    String hmac=tres.decrypt((String) map.get("HMAC"));
    String expdate=tres.decrypt((String) map.get("EXPDATE"));
    String posmode=tres.decrypt((String) map.get("POS_MODE"));
                    
    String dpId=tres.decrypt((String) map.get("DPID"));
    String rdSid=tres.decrypt((String) map.get("RDSID"));
    String rdSver=tres.decrypt((String) map.get("RDSVER"));
    String dc=tres.decrypt((String) map.get("DC"));
    String mi=tres.decrypt((String) map.get("MI"));
    String mc=tres.decrypt((String) map.get("MC"));

    String Latitude=tres.decrypt((String) map.get("Latitude"));
    String Longitude=tres.decrypt((String) map.get("Longitude"));
    
    String imei=tres.decrypt((String) map.get("IMEI_NUMBER"));
    String androidId=tres.decrypt((String) map.get("ANDROID_ID"));
    String deviceModel=tres.decrypt((String) map.get("DEVICE_MODEL"));
    String track2=tres.decrypt((String) map.get("TRACK2"));
//    
//    String[] splitted_String = splitString(parsedString, '!');
//    String mobile_num_string = splitted_String[0];
//    System.out.println("Bco Mobile:" + bcMobile);
//    System.out.println("Bco skey" + skey);
//    System.out.println("Bco expdate" + expdate);
//    System.out.println("Bco dpId" + dpId);
//    System.out.println("Bco rdSver" + rdSver);
    
    
    request.setAttribute("BCOMOBILE", bcMobile);
//    mobileOs = splitted_String[3];
    request.setAttribute("OS", os);
//    fingerprint = splitted_String[4];
    request.setAttribute("BIO_DATA", fp);
    
    request.setAttribute("SKEY", skey);
    request.setAttribute("HMAC", hmac);
//    if(expdate!=null && !expdate.equals(""))
//        expdate=expdate);
    request.setAttribute("EXPDATE", expdate);
//    if(posmode!=null && !posmode.equals(""))
//        posmode=tres.decrypt(posmode);
    request.setAttribute("POS_MODE", posmode);
    request.setAttribute("accessToken",session.getAttribute("accessToken"));
    
//    if(dpId!=null && !dpId.equals(""))
//        dpId=tres.decrypt(dpId);
//    if(rdSid!=null && !rdSid.equals(""))
//        rdSid=tres.decrypt(rdSid);
//    if(rdSver!=null && !rdSver.equals(""))
//        rdSver=tres.decrypt(rdSver);
//    if(dc!=null && !dc.equals(""))
//        dc=tres.decrypt(dc);
//    if(mi!=null && !mi.equals(""))
//        mi=tres.decrypt(mi);
//    if(mc!=null && !mc.equals(""))
//        mc=tres.decrypt(mc);
    
//    if(Latitude!=null && !Latitude.equals(""))
//        Latitude=tres.decrypt(Latitude);
//    if(Longitude!=null && !Longitude.equals(""))
//        Longitude=tres.decrypt(Longitude);
//    if(imei!=null && !imei.equals(""))
//        imei=tres.decrypt(imei);
//    if(androidId!=null && !androidId.equals(""))
//        androidId=tres.decrypt(androidId);
//    if(deviceModel!=null && !deviceModel.equals(""))
//        deviceModel=tres.decrypt(deviceModel);
//    track2= tres.decrypt(track2);
    request.setAttribute("DPID", dpId);
    request.setAttribute("RDSID", rdSid);
    request.setAttribute("RDSVER", rdSver);
    request.setAttribute("DC", dc);
    request.setAttribute("MI", mi);
    request.setAttribute("MC", mc);
    request.setAttribute("Latitude", Latitude);
    request.setAttribute("Longitude", Longitude);
    request.setAttribute("IMEI", imei);
    request.setAttribute("AndroidId", androidId);
    request.setAttribute("DeviceModel", deviceModel);
    request.setAttribute("TRACK2", track2);
//    serviceString = splitted_String[1];
//    services = tres.decrypt(services);
    String[] both = splitString(services, '#');
    Vector serv_List = new Vector();
    for (int i = 0; i < both.length; i++) {
//        String[] splitted = splitString(both[i], '!');
        String[] splitted = both[i].split("!");
        for (int j = 1; j < splitted.length; j++) {
            serv_List.addElement(splitted[j]);
        }
    }
    request.setAttribute("REQ_SERV", serv_List);
    System.out.println("Req ServList" + serv_List);
//    String uuid_string = splitted_String[2];
    request.setAttribute("UUID", uuid);
    
    request.setAttribute("REDIRECT", bcMobile);
    
    RequestDispatcher rd = getServletContext().getRequestDispatcher("/BcoServices.do");
    rd.forward(request, response);


%>

<%! public static String[] splitString(String str, char separatorChar) {
        if (str == null) {
            return null;
        }
        int len = str.length();
        if (len == 0) {
            return null;
        }
        Vector list = new Vector();
        int i = 0;
        int start = 0;
        boolean match = false;
        while (i < len) {
            if (str.charAt(i) == separatorChar) {
                if (match) {
                    list.addElement(str.substring(start, i).trim());
                    match = false;
                }
                start = ++i;
                continue;
            }
            match = true;
            i++;
        }
        if (match) {
            list.addElement(str.substring(start, i).trim());
        }
        String[] arr = new String[list.size()];
        list.copyInto(arr);
        return arr;
    }
%>


