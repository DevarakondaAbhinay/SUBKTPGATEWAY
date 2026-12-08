/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.subk.kb.dao;

import com.uniphore.util.Log;
import java.sql.Connection;
import java.sql.SQLException;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 *
 * @author Saiampolu
 */
public class ConnectionKBManager {
    
    private static SessionFactory sessionFactory = null;
    /**
     * creating an instance for DBConnectionPool
     */
    private static KBDBConnectionPool connectionPool = null;
    
    private static SessionFactory sessionFactory1 = null;
    private static KBDBConnectionPool connectionPool1 = null;
//	/**
//	 * @param args
//	 */
//	synchronized public static java.sql.Connection getDBConnection(String applicationName)
//	{
//		java.sql.Connection conn = null;
//	    DataSource ds = null;
//	    Context initCtx =null;
//	    Context envCtx=null;
//	    String dsnName = "jdbc/" + applicationName;
//	    System.out.println("dsnName ::"+dsnName);
//            System.out.println("sai");
//		try {
//			initCtx = new InitialContext();
//		} catch (NamingException e1) {
//			// TODO Auto-generated catch block
//			e1.printStackTrace();
//		}
//	  
//		try {
//			envCtx = (Context) initCtx.lookup("java:comp/env");
//		} catch (NamingException e1) {
//			// TODO Auto-generated catch block
//			e1.printStackTrace();
//		}
//	     try {
//			ds = (DataSource)envCtx.lookup(dsnName);
//		} catch (NamingException e1) {
//			// TODO Auto-generated catch block
//			e1.printStackTrace();
//		}
//	    
//	    try {
//			conn = ds.getConnection();
//			//System.out.println("conn In ::"+conn);
//		} catch (Exception e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//			System.out.println("ERROR::"+e);
//		}
//
//	    return  conn;
//	}

    /**
     * @param args
     */
    public synchronized static Connection getDBConnection(String applicationName) throws Exception {
        Connection connection = null;
        try {
            // getting the DBConnectionPool Object
                connectionPool = KBDBConnectionPool.getInstance("kbUrl", "DRIVER");
            
            // getting the connectio object from BDConnectionPool
            connection = connectionPool.getConnection();
            if (connection == null) {
                Log.error("SQLException in ConnectionManager getDBConnection connection is null");
                throw new SQLException("Connection Pool return connection object null");
            }
        } catch (SQLException sqlException) {
            Log.error("SQLException in ConnectionManager getDBConnection : " + sqlException);
            throw new SQLException(sqlException.getMessage(), sqlException.getSQLState(),
                    sqlException.getErrorCode());
        } catch (Exception exception) {
            Log.error("Exception in ConnectionManager getDBConnection : " + exception);
            throw new Exception(exception.toString());
        }
        return connection;
    }

    //// close connection
//    synchronized public static void closeConnection(java.sql.Connection conn) {
//        try {
//            Log.write("Inside Close Connection");
//
//            if ((conn == null)
//                    || (conn.isClosed())) {
//                return;
//            }
//            conn.close();
//        } catch (Exception ex) {
//            Log.error(
//                    "Exception raised in closeConnection" + ex.getMessage());
//            ex.printStackTrace();
//        }
//    }
    //// close connection
    public synchronized static void closeConnection(Connection conn) {
        try {
            Log.write("Inside Close Connection:"+conn.hashCode());
            if ((conn == null) || (conn.isClosed())) {
                Log.info("=no connection=");
            } else {
                connectionPool.returnConnection(conn);
            }
        } catch (Exception ex) {
            Log.error("Exception raised in closeConnection" + ex.getMessage());
            //System.out.println(ex.toString());
        }
    }

    ////
    synchronized public static Session getHibernateSession(String applicationName)
            throws Exception {
        Connection conn = getDBConnection(applicationName);
        if (sessionFactory == null) {
            sessionFactory =
                    new Configuration().configure().buildSessionFactory();
        }
        System.out.println("Session obj is creating for conn obj:"+conn.hashCode());
        return sessionFactory.openSession(conn);
    }

    //close hibernate
    //check session
    synchronized public static Session getCheckHBSession(Session session_DBsubk, String application_name)
            throws Exception {
        System.out.println("00");
        if (session_DBsubk == null) {
            System.out.println("00");
            session_DBsubk = ConnectionKBManager.getHibernateSession(application_name);
            System.out.println("111");
        }
        return session_DBsubk;
    }

    synchronized public static void closeHibernateSession(Session sess) {
        try {
            if (sess != null) {
                if (sess.isOpen()) {
                    // sess.flush();
                    java.sql.Connection conn = sess.close();
                    System.out.println("Session is closing for conn obj:"+conn.hashCode());
                    if (conn != null) {
                        closeConnection(conn);
                    }
                }
                sess = null;
            }
        } catch (HibernateException hex) {
            Log.error("Error Occured in Close Connection " + hex.getMessage());
            System.out.println(hex.toString());

        } catch (Exception ex) {
            Log.error("Error Occured in Close Connection " + ex.getMessage());
        } finally {
            //return;
            //localObject1 = returnAddress;
            if (sess != null) {
                if (sess.isOpen()) {
                    java.sql.Connection conn = sess.close();
                    if (conn != null) {
                        closeConnection(conn);
                    }
                }
                sess = null;
            }
        }
    }
    
//    synchronized public static Connection getRBConnection(String applicationName) throws Exception{
//        Connection connection = null;
//       
//        
//        try {
//            // getting the DBConnectionPool Object
////                connectionPool = DBConnectionPool.getInstance("rblUrl", "DRIVER");
//         connectionPool = DBConnectionPool.getInstance("rblUrl","DRIVER");
//            
//            // getting the connectio object from BDConnectionPool
//            connection = connectionPool.getRBConnection();
//            if (connection == null) {
//                Log.error("SQLException in ConnectionManager getDBConnection connection is null");
//                throw new SQLException("Connection Pool return connection object null");
//            }
//        } catch (SQLException sqlException) {
//            Log.error("SQLException in ConnectionManager getDBConnection : " + sqlException);
//            throw new SQLException(sqlException.getMessage(), sqlException.getSQLState(),
//                    sqlException.getErrorCode());
//        } catch (Exception exception) {
//            Log.error("Exception in ConnectionManager getDBConnection : " + exception);
//            throw new Exception(exception.toString());
//        }
//        return connection;
//    }
//    
//    synchronized public static Connection getKBConnection(String applicationName) throws Exception{
//        Connection connection = null;
//       
//        
//        try {
//            // getting the DBConnectionPool Object
////                connectionPool = DBConnectionPool.getInstance("rblUrl", "DRIVER");
//         connectionPool = DBConnectionPool.getInstance("kbUrl","DRIVER");
//            
//            // getting the connectio object from BDConnectionPool
//            connection = connectionPool.getKBConnection();
//            if (connection == null) {
//                Log.error("SQLException in ConnectionManager getDBConnection connection is null");
//                throw new SQLException("Connection Pool return connection object null");
//            }
//        } catch (SQLException sqlException) {
//            Log.error("SQLException in ConnectionManager getDBConnection : " + sqlException);
//            throw new SQLException(sqlException.getMessage(), sqlException.getSQLState(),
//                    sqlException.getErrorCode());
//        } catch (Exception exception) {
//            Log.error("Exception in ConnectionManager getDBConnection : " + exception);
//            throw new Exception(exception.toString());
//        }
//        return connection;
//    }
//    
//     synchronized public static Session getRBHibernateSession(String applicationName)
//            throws Exception {
//        Connection conn = getRBConnection(applicationName);
//        if (sessionFactory == null) {
//            sessionFactory =
//                    new Configuration().configure().buildSessionFactory();
//        }
//        System.out.println("Session obj is creating for conn RBL obj:"+conn.hashCode());
//        return sessionFactory.openSession(conn);
//    }
//     
//     synchronized public static Session getKBHibernateSession(String applicationName)
//            throws Exception {
//        Connection conn = getKBConnection(applicationName);
//        if (sessionFactory == null) {
//            sessionFactory =
//                    new Configuration().configure().buildSessionFactory();
//        }
//        System.out.println("Session obj is creating for conn RBL obj:"+conn.hashCode());
//        return sessionFactory.openSession(conn);
//    }
}
