<%@ page trimDirectiveWhitespaces="true" %>
<%@page import="com.uniphore.base64Coder.MasterEncoderDecoder"%>
<%

//input
    String serviceType = request.getParameter("serviceType");
    String bcoMobile = request.getParameter("bcoMobile");
    String bcoPin = request.getParameter("bcoPin");
    String cusMobileNo = request.getParameter("cusMobileNo");
    String cusPin = request.getParameter("cusPin");
    String dstCUSMob = request.getParameter("dstCUSMob");
    String authType = request.getParameter("authType");
    String isDummy = request.getParameter("isDummy");
    String transAMT = request.getParameter("transAMT");
    String channel = request.getParameter("channel");
    String userID = request.getParameter("userID");
    String passWord = request.getParameter("passWord");
    String authKey = request.getParameter("authKey");
    String staffMobile = request.getParameter("staffMobile");
    String staffPin = request.getParameter("staffPin");
    String regFPFlag = request.getParameter("regFPFlag");
    String subscrID = request.getParameter("subscrID");
    String servicePro = request.getParameter("servicePro");

    MasterEncoderDecoder mes = MasterEncoderDecoder.getInstance();
    //encrypt
    try { 
        if (!serviceType.equals("") || !serviceType.equals(null)) {
            serviceType = mes.encoder(serviceType);
        }
        if (!bcoMobile.equals("") || !bcoMobile.equals(null)) {
            bcoMobile = mes.encoder(bcoMobile);

        }
        if (!bcoPin.equals("") || !bcoPin.equals(null)) {
            bcoPin = mes.encoder(bcoPin);

        }
        if (!cusMobileNo.equals("") || !cusMobileNo.equals(null)) {
            cusMobileNo = mes.encoder(cusMobileNo);

        }
        if (!cusPin.equals("") || !cusPin.equals(null)) {
            cusPin = mes.encoder(cusPin);

        }
        if (!dstCUSMob.equals("") || !dstCUSMob.equals(null)) {
            dstCUSMob = mes.encoder(dstCUSMob);

        }
        if (!authType.equals("") || !authType.equals(null)) {
            authType = mes.encoder(authType);

        }
        if (!isDummy.equals("") || !isDummy.equals(null)) {
            isDummy = mes.encoder(isDummy);

        }
        if (!transAMT.equals("") || !transAMT.equals(null)) {
            transAMT = mes.encoder(transAMT);

        }
        if (!channel.equals("") || !channel.equals(null)) {
            channel = mes.encoder(channel);

        }
        if (!userID.equals("") || !userID.equals(null)) {
            userID = mes.encoder(userID);

        }
        if (!passWord.equals("") || !passWord.equals(null)) {
            passWord = mes.encoder(passWord);

        }
        if (!authKey.equals("") || !authKey.equals(null)) {
            authKey = mes.encoder(authKey);

        }
        if (!staffMobile.equals("") || !staffMobile.equals(null)) {
            staffMobile = mes.encoder(staffMobile);

        }
        if (!staffPin.equals("") || !staffPin.equals(null)) {
            staffPin = mes.encoder(staffPin);

        }
        if (!regFPFlag.equals("") || !regFPFlag.equals(null)) {
            regFPFlag = mes.encoder(regFPFlag);

        }
        if (!subscrID.equals("") || !subscrID.equals(null)) {
            subscrID = mes.encoder(subscrID);

        }
        if (!servicePro.equals("") || !servicePro.equals(null)) {
            servicePro = mes.encoder(servicePro);

        }
    } catch (Exception meserr) {
        // out.print(meserr);  
    }

//output

    String XmlOut = "";

    try {
        XmlOut = serviceType + "~"
                + bcoMobile + "~"
                + bcoPin + "~"
                + cusMobileNo + "~"
                + cusPin + "~"
                + dstCUSMob + "~"
                + authType + "~"
                + isDummy + "~"
                + transAMT + "~"
                + channel + "~"
                + userID + "~"
                + passWord + "~"
                + authKey + "~" 
                + staffMobile + "~" 
                + staffPin + "~" 
                + regFPFlag + "~" 
                + subscrID + "~" 
                + servicePro + "" ;
               
               
/*

        XmlOut = "<IVR>\n"
                + "<serviceType>" + serviceType + "</serviceType>\n"
                + "<bcoMobile>" + bcoMobile + "</bcoMobile>\n"
                + "<bcoPin>" + bcoPin + "</bcoPin>\n"
                + "<cusMobileNo>" + cusMobileNo + "</cusMobileNo>\n"
                + "<cusPin>" + cusPin + "</cusPin>\n"
                + "<dstCUSMob>" + dstCUSMob + "</dstCUSMob>\n"
                + "<authType>" + authType + "</authType>\n"
                + "<isDummy>" + isDummy + "</isDummy>\n"
                + "<transAMT>" + transAMT + "</transAMT>\n"
                + "<channel>" + channel + "</channel>\n"
                + "<userID>" + userID + "</userID>\n"
                + "<passWord>" + passWord + "</passWord>\n"
                + "<authKey>" + authKey + "</authKey>\n"
                + "<staffMobile>" + staffMobile + "</staffMobile>\n"
                + "<staffPin>" + staffPin + "</staffPin>\n"
                + "<regFPFlag>" + regFPFlag + "</regFPFlag>\n"
                + "<subscrID>" + subscrID + "</subscrID>\n"
                + "<servicePro>" + servicePro + "</servicePro>\n"
                + "</IVR>";*/
        XmlOut = XmlOut.trim();
        out.print(XmlOut.trim());


    } catch (Exception err) {
         out.print(err);
        // out.print(err);
    }
%>
