/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import java.sql.Connection;
import java.sql.SQLException;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.sql.DataSource;

/**
 *
 * @author Suresh
 */
public class UBITempConnectionPool {
    private static UBITempConnectionPool instance;
    private DataSource ds;
    
    private UBITempConnectionPool() {
        initConnectonPool();
    }
    
    public static UBITempConnectionPool getInstance() {
        if (instance == null) {
            instance = new UBITempConnectionPool();
        }
        return instance;
    }
    
    private void initConnectonPool() {

        Context initCtx = null;
        Context envCtx = null;
        String dsnName = "jdbc/" + "SUBKWEBDB";

        try {
            initCtx = new InitialContext();
            envCtx = (Context) initCtx.lookup("java:comp/env");
            ds = (DataSource) envCtx.lookup(dsnName);
        } catch (Exception ex) {
            System.out.println("Exception in DBConnectionPool createConnection() method: " + ex);
            ex.printStackTrace();
        }
    }
    
    public Connection getConnection() throws SQLException {
        return ds.getConnection();
    }
}
