package com.uniphore.log;

import java.io.IOException;
import java.util.Properties;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;

public class Log {

    public Log() {
       
        /*
        Properties props = new Properties();
        try {
           props.load(getClass().getResourceAsStream("/log4j2.properties"));
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        PropertyConfigurator.configure(props);//PropertyConfigurator.configure("log4j.properties");
        
        */

    }

    public Logger getLogger(Object obj) {
        Logger logger = Logger.getLogger(Object.class);
        return logger;
    }
    
}


//https://stackoverflow.com/questions/70391544/propertyconfigurator-configure-log4j-1-2-4-replacement-in-log4j-2-16
//https://stackoverflow.com/questions/70360469/logger-getlogger-logmanager-resetconfiguration-and-propertyconfigurator-con
//https://stackoverflow.com/questions/70388741/migrating-log4j-1-2-x-to-log4j-2-16-0