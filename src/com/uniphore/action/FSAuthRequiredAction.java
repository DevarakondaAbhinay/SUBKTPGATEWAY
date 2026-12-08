package com.uniphore.action;

import com.subk.dao.BCOProfileDao;
import com.subk.dao.TransactionDao;
import java.util.ResourceBundle;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.hibernate.HibernateException;

import com.uniphore.base64Coder.MasterEncoderDecoder;
import com.uniphore.dao.ConnectionManager;

public class FSAuthRequiredAction {

    public static com.uniphore.log.Log log = new com.uniphore.log.Log();
    Logger logger = log.getLogger(FSAuthRequiredAction.class);
    MasterEncoderDecoder mes = MasterEncoderDecoder.getInstance();

    public synchronized int service(HttpServletRequest request, String BCO_MobileNo, String Channel, String FS_AuthRequired) throws HibernateException, Exception {

        logger.info("@@@@@@@@@@@@@@@@@@@@@@@@@@@@FS_AuthRequired - Action@@@@@@@@@@@@@@@@@@@@@@@@@@@@");
        ResourceBundle rb = ResourceBundle.getBundle("com.uniphore.Resources/uniphoreResource");


        request.setAttribute("BCO_MobileNo", BCO_MobileNo);
        request.setAttribute("Channel", Channel);
        FS_AuthRequired = mes.decoder(FS_AuthRequired);

        System.out.println("FS_AuthRequired:" + FS_AuthRequired);
        logger.info("FS_AuthRequired:" + FS_AuthRequired);

        TransactionDao tDao = new TransactionDao();

        try {
            StringBuilder res = new StringBuilder();
            String qry = "";
            String BCO_Name = "";

            // 1. BCO_Mobile validation

            /*   qry = "select BCO_ID FROM BCO_Profile WHERE (BCO_MobileNo = '" + BCO_MobileNo + "')";
             logger.info(qry);
             rs = st.executeQuery(qry);
             if (!rs.next()) {
             request.setAttribute("status", "fail");
             request.setAttribute("failureCode", rb.getString("FSAuth.invalid_bco_mobileno_code"));
             request.setAttribute("failureReason", rb.getString("FSAuth.invalid_bco_mobileno_reason"));
             return 1;
             }
            
             */

            int bcoId = tDao.getBcoId(BCO_MobileNo);
            if (bcoId == 0) {
                request.setAttribute("status", "fail");
                request.setAttribute("failureCode", rb.getString("FSAuth.invalid_bco_mobileno_code"));
                request.setAttribute("failureReason", rb.getString("FSAuth.invalid_bco_mobileno_reason"));
                return 1;
            }


            // validate FSAuth Req

            if (!FS_AuthRequired.equalsIgnoreCase("1") && !FS_AuthRequired.equalsIgnoreCase("0")) {
                request.setAttribute("status", "fail");
                request.setAttribute("failureCode", rb.getString("FSAuth.invalid_Auth_code"));
                request.setAttribute("failureReason", rb.getString("FSAuth.invalid_Auth_reason"));
                return 1;
            }

            // 2. Get BCO_Name

            /*  qry = "select BCO_Name FROM BCO_Profile WHERE (BCO_MobileNo = '" + BCO_MobileNo + "')";
             logger.info(qry);
             rs = st.executeQuery(qry);
             if (!rs.next()) {
             request.setAttribute("status", "fail");
             request.setAttribute("failureCode", rb.getString("FSAuth.invalid_bco_name_code"));
             request.setAttribute("failureReason", rb.getString("FSAuth.invalid_bco_name_reason"));
             return 1;
             } else {
             BCO_Name = rs.getString("BCO_Name");
             request.setAttribute("BCO_Name", BCO_Name);
             }
             */
            BCO_Name = tDao.getBCOName(BCO_MobileNo);

            request.setAttribute("BCO_Name", BCO_Name);


            System.out.println("BCO_Name : " + BCO_Name);

            // 3. Channel Validation
            if (!Channel.equalsIgnoreCase("IVR") && !Channel.equalsIgnoreCase("GPRS") && !Channel.equalsIgnoreCase("WEB")) {
                request.setAttribute("status", "fail");
                request.setAttribute("failureCode", rb.getString("FSAuth.invalid_channel_code"));
                request.setAttribute("failureReason", rb.getString("FSAuth.invalid_channel_reason"));
                return 1;
            }

//            qry = "UPDATE BCO_Profile SET FS_Auth_Required = '" + FS_AuthRequired + "' WHERE BCO_MobileNo = '" + BCO_MobileNo + "'";
//            logger.info(qry);
//            st.executeUpdate(qry);

            BCOProfileDao profileDao = new BCOProfileDao();
            profileDao.updateFSAuthRequired(BCO_MobileNo, FS_AuthRequired);



            request.setAttribute("status", "success");
        } catch (Exception e) {
            request.setAttribute("status", "fail");
            request.setAttribute("error", "Due to Technical error.");
            System.out.println(e);
        }

        return 0;
    }
}
