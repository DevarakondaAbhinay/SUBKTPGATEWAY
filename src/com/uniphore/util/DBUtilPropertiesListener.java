/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uniphore.util;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

/**
 *
 * @author Saiampolu
 */
public class DBUtilPropertiesListener implements ServletContextListener  {
    
    ResourceBundle rb = ResourceBundle.getBundle("com.uniphore.Resources/uniphoreResource");
    private final String dbFilePath = rb.getString("dbFilePath");
    
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        Properties properties = new Properties();
        try {
            // Load the properties file from the classpath or a custom location
//            properties.load(fileInputStream);
            InputStream input = sce.getServletContext().getResourceAsStream(dbFilePath);
            properties.load(input);
            // Set system properties for username and password
            System.setProperty("jdbc.username", properties.getProperty("jdbc.username"));
            System.setProperty("jdbc.password", properties.getProperty("jdbc.password"));
        } catch (IOException e) {
           System.out.println("ERROR : "+e);
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        // No cleanup needed
    }
        

}
