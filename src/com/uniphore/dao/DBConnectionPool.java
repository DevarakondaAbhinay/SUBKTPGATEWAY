/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.uniphore.dao;

import com.uniphore.util.ResourceBundleObject;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.sql.DataSource;

/**
 * Class Name : DBCOnnectionPool
 * 
 * This Class is used to implement the Connection pool for database operations
 * Database Connection Pool is nothing but re-usability of existing connection
 * In this whenever we are going to do database operations we simply get the 
 * connection from connection pool other than create the connection and 
 * do the database operations and return the connection to connection pool 
 * other than closing the connection.
 * 
 * The main use of this class is re-usability of connection object
 * 
 * @author Bhaskar
 * 
 * Date : 02 Mar 2012
 * 
 * Date of Modified : 14 Mar 2012
 * 
 */
public class DBConnectionPool {
    // Number of initial connections to make.
    private int initialConnectionCount;	
    // Max Number of connections to make.
    private int maxConnectionCount;	
    // A list of available connections for use.
    private ArrayList availableConnections = new ArrayList();
    // A list of connections being used currently.
    private ArrayList usedConnections = new ArrayList();
    // The URL string used to connect to the database
    private String URL;
    // The Driver used to connect to the database
    private String DRIVER;
    // The Connection used get the connection
    private Connection connection;
    // Singleton Instance of this class per database
    private static DBConnectionPool connectionPool = null;
    // Singleton Instance of HashMap connectionPoolMap
    private static HashMap connectionPoolMap=null;
    
    int connectioncount=1;
    int requestcount=1;
    
    /**
     * Method Name : getInstance
     * @param url
     * @param driver
     * @return connectionPool
     * @throws SQLException 
     * 
     * Getting the instance of DBConnectionPool
     */
    public static DBConnectionPool getInstance(String url, String driver) throws SQLException {
        try {
            System.out.println("inside try of getinstance method");
            // Validating  conneectionPoolMap is created or not
            if(connectionPoolMap==null) {
                // if not, create a conneectionPoolMap
                connectionPoolMap = new HashMap();
                System.out.println("-----inside connectionPoolMap null---- ");
            }
            // Validating conneectionPoolMap is empty or not
            if (connectionPoolMap.isEmpty()) {
                System.out.println("----inside connectionPoolMap is empty---- ");
                // if conneectionPoolMap is empty creating the DBConnectionPool object
                connectionPool = new DBConnectionPool(url,driver);
                // putting the connectionPool object in connectionPoolMap
                connectionPoolMap.put(url, connectionPool);
                // Creating the new Thread
            } else {
                // if conneectionPoolMap is not empty then check connectionPool 
                // object of given url is exist in conneectionPoolMap or not
                if(connectionPoolMap.get(url)==null) {
                    System.out.println("----inside connectionPoolMap is get---- ");
                    // if not exists, creating the DBConnectionPool object
                    System.out.println("DataBase URl: "+url);
                    connectionPool = new DBConnectionPool(url,driver);
                    // putting the connectionPool object in connectionPoolMap
                    connectionPoolMap.put(url, connectionPool);
                    // Creating the new Thread
                } else {
                    // if exists, then return the same connectionPool object
                    connectionPool=(DBConnectionPool)connectionPoolMap.get(url);
                    System.out.println("----inside connectionPoolMap is DBConnectionPool---- "+connectionPool.maxConnectionCount);
                }
            }
        } catch (SQLException sqlException) {
            System.out.println("SQLException in DBConnectionPool getInstance() method: "+sqlException);
        } catch(Exception exception) {
            System.out.println("Exception in DBConnectionPool getInstance() method: "+exception);
        }
        return connectionPool;
    }
    
    /**
     * DBConnectionPool Constructor
     * @param url
     * @param driver
     * @throws SQLException
     * @throws Exception 
     */
    private DBConnectionPool(String url, String driver) throws SQLException, Exception {
        // Creating the ResourceBundle object
        ResourceBundle rb1 = ResourceBundleObject.getInstance();
        // Getting the driver
        DRIVER = rb1.getString(driver);
        // Getting the URL
        URL = rb1.getString(url);
        // Getting the Initial Connections Count
        
        System.out.println("XXXXXXXXXXXXXXXXXXXXX:"+DRIVER);
        System.out.println("XXXXXXXXXXXXXXXXXXXXX:"+URL);
        
        
        initialConnectionCount=Integer.parseInt(rb1.getString("minimumconnections"));
        // Getting the Maximum Connections Count
        maxConnectionCount=Integer.parseInt(rb1.getString("maximumconnections"));
        // validating initial connection count is greater than max connection or not
        if (initialConnectionCount > maxConnectionCount) {
            // if yes then initial connection count should be max connection count    
            initialConnectionCount = maxConnectionCount;
        }
        // Creating the connection upto initial connection count
        for(int connectionCount=0; connectionCount < initialConnectionCount; connectionCount++) {
            // Add a new connection to the available list.
         
                availableConnections.add(createConnection());
            
        }
    }
        
        
        	
    
    /**
     * Method Name : createConnection 
     * @return Connection
     * @throws SQLException 
     * 
     * Used to Create the Connection object
     */
    private Connection createConnection() throws SQLException
    {
       DataSource ds = null;
        Context initCtx = null;
        Context envCtx = null;
        String dsnName = "jdbc/" + "SUBKDB";
      
        try {
            initCtx = new InitialContext();
            envCtx = (Context) initCtx.lookup("java:comp/env");
            ds = (DataSource) envCtx.lookup(dsnName);
            connection = ds.getConnection();  
            System.out.println("............connection count.............." + connectioncount);
            System.out.println("Connection :"+connection.hashCode());
            connectioncount++;
        } catch (Exception ex) {
            System.out.println("Exception in DBConnectionPool createConnection() method: " + ex);
        }
        // returns the connection object
        return connection;
    }
    
    /**
     * Method Name : getConnection
     * @return Connection
     * @throws SQLException 
     * 
     * This method is used to get the available connection from connection pool
     * if not create the new connection and returns the connection object for
     * database operations
     */
    public synchronized Connection getConnection() throws SQLException  {
        // Declaring a connection instance
        Connection newConnection = null;
        try {
            if(availableConnections.isEmpty()) {
                // If out of connections. Create one more.
                newConnection = createConnection();
                // Add this connection to the "Used" list.
                usedConnections.add(newConnection);
            } else {
                if(availableConnections.size() <= maxConnectionCount) {
                    // Get a connection object from available list
                    newConnection = (Connection)availableConnections.get(availableConnections.size()-1);
                    // Remove it from the available list.
                    availableConnections.remove(newConnection);
                    // If connection on available list is closed (e.g.,
                    // connection timed out), then remove it from available list
                    // and repeat the process of obtaining a connection.
                    if(newConnection.isClosed()) {
                        // If out of connections. Create one more.
                        newConnection = createConnection();
                        // Add this connection to the "Used" list.
                        usedConnections.add(newConnection);
                    } else {
                        // Add it to the used list.
                        usedConnections.add(newConnection);
                    }
                } else {
                    // Calling the closeConnections Method to close the excess connections
                    closeConnections(availableConnections);
                    // Get a connection object from available list
                    newConnection = (Connection)availableConnections.get(availableConnections.size()-1);
                    // Remove it from the available list.
                    availableConnections.remove(newConnection);
                    // If connection on available list is closed (e.g.,
                    // connection timed out), then remove it from available list
                    // and repeat the process of obtaining a connection.
                    if(newConnection.isClosed()) {
                        // If out of connections. Create one more.
                        newConnection = createConnection();
                        // Add this connection to the "Used" list.
                        usedConnections.add(newConnection);
                    } else {
                        // Add it to the used list.
                        usedConnections.add(newConnection);
                    }
                }
            }		
        } catch (Exception ex) {
            System.out.println("Exception in DBConnectionPool getConnection() method: "+ex);
        }
        System.out.println("............request count.............."+requestcount);
        requestcount++;
        // Either way, we should have a connection object now.
        return newConnection;
    }

    /**
     * returnConnection
     * @param connection
     * @throws SQLException
     * 
     * This method is used to return the connection to connection pool after
     * completion of database operation 
     */
        public synchronized void returnConnection(Connection connection) throws SQLException {
        try {
            if(connection != null) {
                // Remove from used list.
                usedConnections.remove(connection);
                // Add tothe available list
                availableConnections.add(connection);		
            }
        } catch (Exception ex) {
            System.out.println("Exception in DBConnectionPool returnConnection() method: "+ex);
        }    
    }
    
    /**
     * Method Name : availableConnectionCount
     * @return integer
     * 
     * This method returns no of available connections count
     */
    public int availableConnectionsCount() {
        // returns the available connection count
        return availableConnections.size();
    }
    
    /**
     * Method Name : closeConnections
     * @param availableConnections
     * @throws Exception 
     * 
     * This method is used to close the excess connection 
     * that are available in availableConnections collection
     */
    private synchronized void closeConnections(ArrayList availableConnections) throws Exception {
        try {
            // iterate until avaliable connection should equal to maxConnectionCount
            for(int i=availableConnections.size()-1; i<(availableConnections.size() - maxConnectionCount); i--) {
                // Get a connection object from available list
                connection = (Connection)availableConnections.get(i);
                // Remove it from the available list.
                availableConnections.remove(connection);
                // If connection is not already closed then close the connection
                if (!connection.isClosed()) {
                    // Closing the connection
                    connection.close();
                }
            }
        } catch(SQLException sqle) {
            System.out.println("SQLException in closeConnections method of DBCOnnectionPool : "+sqle);
        } catch (Exception exception) {
            System.out.println("Exception in closeConnections method of DBCOnnectionPool : "+exception);
        }
    }
    
//     private Connection createRBConnection() throws SQLException
//    {
//       DataSource ds1 = null;
//        Context initCtx = null;
//        Context envCtx = null;
//        String dsnName = "jdbc/" + "RBLDB";
//        System.out.println("************Create RB connection");
//        try {
//            initCtx = new InitialContext();
//            envCtx = (Context) initCtx.lookup("java:comp/env");
//            ds1 = (DataSource) envCtx.lookup(dsnName);
//            connection = ds1.getConnection();            
//            System.out.println("............connection count.............." + connectioncount);
//            System.out.println("RB Connection :"+connection.hashCode());
//            connectioncount++;
//        } catch (Exception ex) {
//            System.out.println("Exception in DBConnectionPool createRBConnection() method: " + ex);
//        }
//        // returns the connection object
//        return connection;
//    }
//     
//      private Connection createKBConnection() throws SQLException
//    {
//       DataSource ds2 = null;
//        Context initCtx = null;
//        Context envCtx = null;
//        String dsnName = "jdbc/" + "KBDB";
//        System.out.println("************Create KB connection");
//        try {
//            initCtx = new InitialContext();
//            envCtx = (Context) initCtx.lookup("java:comp/env");
//            ds2 = (DataSource) envCtx.lookup(dsnName);
//            connection = ds2.getConnection();            
//            System.out.println("............connection count.............." + connectioncount);
//            System.out.println("KB Connection :"+connection.hashCode());
//            connectioncount++;
//        } catch (Exception ex) {
//            System.out.println("Exception in DBConnectionPool createKBConnection() method: " + ex);
//        }
//        // returns the connection object
//        return connection;
//    }
//     
//     
//     
//     public synchronized Connection getRBConnection() throws SQLException  {
//        // Declaring a connection instance
//        Connection newConnection = null;
//        try {
//            if(availableConnections.isEmpty()) {
//                // If out of connections. Create one more.
//                newConnection = createRBConnection();
//                // Add this connection to the "Used" list.
//                usedConnections.add(newConnection);
//            } else {
//                if(availableConnections.size() <= maxConnectionCount) {
//                    // Get a connection object from available list
//                    newConnection = (Connection)availableConnections.get(availableConnections.size()-1);
//                    // Remove it from the available list.
//                    availableConnections.remove(newConnection);
//                    // If connection on available list is closed (e.g.,
//                    // connection timed out), then remove it from available list
//                    // and repeat the process of obtaining a connection.
//                    if(newConnection.isClosed()) {
//                        // If out of connections. Create one more.
//                        newConnection = createRBConnection();
//                        // Add this connection to the "Used" list.
//                        usedConnections.add(newConnection);
//                    } else {
//                        // Add it to the used list.
//                        usedConnections.add(newConnection);
//                    }
//                } else {
//                    // Calling the closeConnections Method to close the excess connections
//                    closeConnections(availableConnections);
//                    // Get a connection object from available list
//                    newConnection = (Connection)availableConnections.get(availableConnections.size()-1);
//                    // Remove it from the available list.
//                    availableConnections.remove(newConnection);
//                    // If connection on available list is closed (e.g.,
//                    // connection timed out), then remove it from available list
//                    // and repeat the process of obtaining a connection.
//                    if(newConnection.isClosed()) {
//                        // If out of connections. Create one more.
//                        newConnection = createRBConnection();
//                        // Add this connection to the "Used" list.
//                        usedConnections.add(newConnection);
//                    } else {
//                        // Add it to the used list.
//                        usedConnections.add(newConnection);
//                    }
//                }
//            }		
//        } catch (Exception ex) {
//            System.out.println("Exception in DBConnectionPool getConnection() method: "+ex);
//        }
//        System.out.println("............request count.............."+requestcount);
//        requestcount++;
//        // Either way, we should have a connection object now.
//        return newConnection;
//    }
//     
//     public synchronized Connection getKBConnection() throws SQLException  {
//        // Declaring a connection instance
//        Connection newConnection = null;
//        try {
//            if(availableConnections.isEmpty()) {
//                // If out of connections. Create one more.
//                newConnection = createKBConnection();
//                // Add this connection to the "Used" list.
//                usedConnections.add(newConnection);
//            } else {
//                if(availableConnections.size() <= maxConnectionCount) {
//                    // Get a connection object from available list
//                    newConnection = (Connection)availableConnections.get(availableConnections.size()-1);
//                    // Remove it from the available list.
//                    availableConnections.remove(newConnection);
//                    // If connection on available list is closed (e.g.,
//                    // connection timed out), then remove it from available list
//                    // and repeat the process of obtaining a connection.
//                    if(newConnection.isClosed()) {
//                        // If out of connections. Create one more.
//                        newConnection = createKBConnection();
//                        // Add this connection to the "Used" list.
//                        usedConnections.add(newConnection);
//                    } else {
//                        // Add it to the used list.
//                        usedConnections.add(newConnection);
//                    }
//                } else {
//                    // Calling the closeConnections Method to close the excess connections
//                    closeConnections(availableConnections);
//                    // Get a connection object from available list
//                    newConnection = (Connection)availableConnections.get(availableConnections.size()-1);
//                    // Remove it from the available list.
//                    availableConnections.remove(newConnection);
//                    // If connection on available list is closed (e.g.,
//                    // connection timed out), then remove it from available list
//                    // and repeat the process of obtaining a connection.
//                    if(newConnection.isClosed()) {
//                        // If out of connections. Create one more.
//                        newConnection = createKBConnection();
//                        // Add this connection to the "Used" list.
//                        usedConnections.add(newConnection);
//                    } else {
//                        // Add it to the used list.
//                        usedConnections.add(newConnection);
//                    }
//                }
//            }		
//        } catch (Exception ex) {
//            System.out.println("Exception in DBConnectionPool getConnection() method: "+ex);
//        }
//        System.out.println("............request count.............."+requestcount);
//        requestcount++;
//        // Either way, we should have a connection object now.
//        return newConnection;
//    }
     
}
