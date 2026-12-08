/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.subk.util;

import com.uniphore.log.Log;
import com.uniphore.util.ResourceBundleObject;
import java.util.ResourceBundle;
import org.apache.log4j.Logger;

/**
 *
 * @author Saiampolu
 */
public class ValidateLocationBCAgent {
    
    Logger logger = new Log().getLogger(ValidateLocationBCAgent.class);
    
    
    public boolean validateArea(String originLat, String originLon, String endLat, String endLon, long allowedRange){
       
        if(originLat != null && originLon != null && endLat != null && endLon != null){
            double distance = distance(Double.parseDouble(originLat), Double.parseDouble(originLon), Double.parseDouble(endLat), Double.parseDouble(endLon));
            logger.info("Location Range : "+distance+" KM");
            System.out.println(distance);
            return distance <= allowedRange;
        }
        return false;
    }
    
    public double distance(double lat1, double lon1, double lat2, double lon2) {
        double theta = lon1 - lon2;
        double dist = Math.sin(deg2rad(lat1)) * Math.sin(deg2rad(lat2)) + Math.cos(deg2rad(lat1)) * Math.cos(deg2rad(lat2)) * Math.cos(deg2rad(theta));
        dist = Math.acos(dist);
        dist = rad2deg(dist);
        dist = dist * 60 * 1.1515;
        dist = dist * 1.609344;
        return (dist);
    }
    
    public double deg2rad(double deg) {
        return (deg * Math.PI / 180.0);
    }

    public double rad2deg(double rad) {
        return (rad * 180.0 / Math.PI);
    }
    
    public static void main(String[] args){
        ValidateLocationBCAgent vl = new ValidateLocationBCAgent();
       vl.validateArea("16.3730482", "74.5787315", "16.5408405", "74.3305426",20);
    }
}
