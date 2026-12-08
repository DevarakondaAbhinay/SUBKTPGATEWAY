package com.subk.ubiekyc.dao;

import java.sql.Connection;
import java.sql.SQLException;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.sql.DataSource;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 *
 * @author subashkumar.s
 */
public class EkycConnectionPool {

    private static EkycConnectionPool instance;
    private DataSource ds;
    private static SessionFactory sessionFactory;
    
//    private EkycConnectionPool() {
//        initConnectonPool();
//    }
    
    public static EkycConnectionPool getInstance() {
        if (instance == null) {
            instance = new EkycConnectionPool();
        }
        return instance;
    }
    
    private void initConnectonPool() {
        Context initCtx = null;
        Context envCtx = null;
        String dsnName = "jdbc/" + "SUBKDB";
        System.out.println("sdsdgfhgdhfgdshgh");
        try {
            initCtx = new InitialContext();
            envCtx = (Context) initCtx.lookup("java:comp/env");
            ds = (DataSource) envCtx.lookup(dsnName);
            if(ds == null)
                System.out.println("ds null");
            else
               System.out.println("connection stablished"); 
            System.out.println("###############");
        } catch (Exception ex) {
            System.out.println("Exception in DBConnectionPool initConnectonPool() method: " + ex);
            ex.printStackTrace();
        }
    }
    
    public Connection getConnection() throws SQLException {
        Context initCtx = null;
        Context envCtx = null;
        String dsnName = "jdbc/" + "SUBKDB";
        System.out.println("sdsdgfhgdhfgdshgh");
        try {
            initCtx = new InitialContext();
            envCtx = (Context) initCtx.lookup("java:comp/env");
            ds = (DataSource) envCtx.lookup(dsnName);
            if(ds == null)
                System.out.println("ds null");
            else
               System.out.println("connection stablished"); 
            System.out.println("###############");
        } catch (Exception ex) {
            System.out.println("Exception in DBConnectionPool initConnectonPool() method: " + ex);
            ex.printStackTrace();
        }
        return ds.getConnection();
    }
    synchronized public static Session getHibernateSession() {
        Connection conn = null;
        try{
            conn = EkycConnectionPool.getInstance().getConnection();
            if (sessionFactory == null) {
                sessionFactory = new Configuration().configure().buildSessionFactory();
            }
            System.out.println("Session obj is creating for conn obj:"+conn.hashCode());
        }catch(Exception ex){
            ex.printStackTrace();
        }
        return sessionFactory.openSession(conn);
    }
}
