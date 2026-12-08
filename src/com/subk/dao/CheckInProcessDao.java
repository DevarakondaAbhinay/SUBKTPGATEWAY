package com.subk.dao;

import java.sql.Connection;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;

public class CheckInProcessDao extends DatabaseDao {

    /**
     * @param args
     */
    public static com.uniphore.log.Log log = new com.uniphore.log.Log();
    org.apache.log4j.Logger logger;
    String checkState = "";

    synchronized public boolean check(String cusMobile, long time, int bcoID, String threadProcess) {
        //select top 1 record in transaction details.
        logger = log.getLogger(CheckInProcessDao.class);
        String inprocesThread = threadProcess;
        int inProcessSleep = Integer.parseInt(inprocesThread);
        try {
            SimpleDateFormat transDatetime;
            java.util.Date today = new java.util.Date();
            transDatetime = new SimpleDateFormat("yyyyMMddHHmmss");//hhmmss//yyyyMMddHHmmss
            final String currentTime = transDatetime.format(new java.sql.Timestamp(today.getTime() - (time * 1000)));
            logger.info("check Time" + currentTime);


            String transquery = "SELECT TOP 1 Trans_ID, Trans_DateTime, Trans_Status FROM Transaction_details WHERE (CusMobileNo = '" + cusMobile + "') and BCO_ID = " + bcoID + " and Trans_DateTime >= '" + currentTime + "' ORDER BY Trans_DateTime DESC";
            logger.info("transquery" + transquery);
            Iterator it;
            String Trans_Status = null;
            String Trans_DateTime = null;
            List l = executeRawQuery(transquery);
            logger.info("List" + l);

            if (l != null && !l.isEmpty()) {
                logger.info("List length" + l.size());
                logger.info("true");
                it = l.iterator();
                if (it.hasNext()) {
                    Map result = (Map) it.next();
                    Trans_Status = (String) result.get("Trans_Status");
                    logger.info("Trans_Status " + Trans_Status);
                    Trans_DateTime = (String) result.get("Trans_DateTime").toString();
                    logger.info("Trans_DateTime " + Trans_DateTime);
                }


                Thread.sleep(inProcessSleep * 1000);
                logger.info("inProcessSleep" + inProcessSleep);
                return true;
            }
            logger.info("false");
            return false;
        } catch (Exception errt) {

            logger.error("errt In process check" + errt.getMessage());
            return false;
        }


    }

    public static void main(String[] args) {
        // TODO Auto-generated method stub

        CheckInProcessDao cp = new CheckInProcessDao();

        cp.check("9840988484", 3000, 11111, "60");

    }

    public String getdefaultresult(String merchantrefno) {
        System.out.println("Inside get default result method" + merchantrefno);
        String result = "";
        //    result="0|Transaction Successful OxiTransID - 11111111111111111111"; // for Default Success
        //   result = "1|Transaction UnSuccessful OxiTransID - 11111111111111111111"; //for default Failure


        //if (merchantrefno.contains("9494654321") || merchantrefno.contains("9494654322")) {
        if (merchantrefno.contains("9494654")) {

            result = "0|Transaction Successful OxiTransID - 11111111111111111111"; //for default Success
        } else {
            result = "1|Transaction UnSuccessful OxiTransID - 11111111111111111111"; // for default Failure
        }

        System.out.println("Inside get default result method-->" + result);



        return result;
    }
    // if check variable is true then it means that we are sending dummy response, if false then it will hit to OXIGEN
    ResourceBundle rb = ResourceBundle.getBundle("com.uniphore.Resources//uniphoreResource");
    //public Boolean check = Boolean.valueOf(rb.getString("Oxigen.DummyResponse"));
    public Boolean check = false;
}
