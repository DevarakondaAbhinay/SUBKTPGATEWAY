/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.uniphore.log.Log;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna-IT
 */
public class RRN_Formation {

    Log log = new Log();
    Logger logger;
    
    

    public String formRRN(String stan, String serviceProvider) {
        logger = log.getLogger(RRN_Formation.class);
        logger.info("RRN formation");
        logger.info("Requested Stan:" + stan);
        logger.info("Requested bank:" + serviceProvider);
        String rrn = "";

        String prefix = "";

        if (!serviceProvider.equalsIgnoreCase("KB")) {
            SimpleDateFormat sdf1 = new SimpleDateFormat("MMdd");
            prefix = sdf1.format(new Date());
        } else {
            SimpleDateFormat sdf = new SimpleDateFormat("yDDDHH");
            prefix = sdf.format(new java.sql.Timestamp(new Date().getTime()));
            System.out.println("Prefix:" + prefix);
            prefix = prefix.substring(1);
            System.out.println("Prefix2:" + prefix);
        }


        DecimalFormat df = new DecimalFormat("000000");
        stan = df.format(Long.valueOf(stan));
        rrn = prefix + stan;
        logger.info("Formed RRN:" + rrn);


        return rrn;
    }

    public String formRRN2(String stan) {
        logger = log.getLogger(RRN_Formation.class);
        logger.info("RRN formation2");
        logger.info("Requested Stan:" + stan);

        String rrn = "";
        String prefix = "";
        SimpleDateFormat sdf = new SimpleDateFormat("yDDDHH");
        prefix = sdf.format(new java.sql.Timestamp(new Date().getTime()));
        logger.info("Prefix:" + prefix);
        prefix = prefix.substring(3);
        logger.info("Prefix2:" + prefix);

        DecimalFormat df = new DecimalFormat("000000");
        stan = df.format(Long.valueOf(stan));
        rrn = prefix + stan;
        logger.info("Formed RRN:" + rrn);

        return rrn;
    }

    public static void main(String ar[]) {

        new RRN_Formation().formRRN2("120021");
    

    }
}
