/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.subk.kb.dao;

import com.subk.dao.DatabaseDao;
import com.uniphore.log.Log;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import org.apache.log4j.Logger;
import org.hibernate.Session;

/**
 *
 * @author Saiampolu
 */
public abstract class DatabaseKBDao {
    
    
    private Session session;
    private final String APPLICATION_NAME = "KBDB";
//    private boolean isInitiated = false;
    private Log log = new Log();
    protected Logger logger;
    private Connection connection1 = null;
    protected Statement statement1 = null;
    private ResultSet resultSet1 = null;
    private PreparedStatement preStatement = null;
    private CallableStatement calStatement = null;
    public static final String BANK_SUBK = "SUBK";
    protected String reason;

    public String getReason() {
        return reason;
    }

    public DatabaseKBDao() {
        init();
    }

    private void init() {
        try {
           if(connection1 != null){
                statement1.close();
                connection1.close();
                session.close();
            }
            logger = log.getLogger(DatabaseKBDao.class);
            session = ConnectionKBManager.getHibernateSession(APPLICATION_NAME);
            connection1 = session.connection();
            statement1 = connection1.createStatement();
            logger.info("DB Session Created Successfully.");
        } catch (Exception e) {
            logger.info("Unable to create DB session. " + e.getMessage());
        }
    }
    
    
    

    protected Session getSession() {
        return session;
    }

    protected void flushSession() {
        session.flush();
    }

    protected long insertQueryReturnsIdentity(String insertQuery) throws Exception {
        logger.info("query:" + insertQuery);
        long returnID = statement1.executeUpdate(insertQuery);

        if (returnID == 0) {
            return returnID;
        }
        ResultSet rs = statement1.executeQuery("select @@IDENTITY");
//        logger.info("RS:" + rs);
        while (rs.next()) {
            returnID = rs.getLong(1);
            logger.info("Identity:" + returnID);
        }
        logger.info("Return Value:" + returnID);
        return returnID;
    }

    protected boolean execute(String sqlquery) throws Exception {
        boolean output = false;
        try {
            output = statement1.execute(sqlquery);
        } catch (SQLException sqlException) {
            logger.info("SQLException in DBUtil execute " + sqlException);
//            System.out.println("SQLException in DBUtil execute " + sqlException);
        } catch (Exception exception) {
            logger.info("Exception in DBUtil execute " + exception);
//            System.out.println("Exception in DBUtil execute " + exception);
        }
        return output;
    }

    protected List executeRawQuery(String Qry) {
        List lst = new ArrayList<Hashtable>();
        ResultSet Rst = null;
        Connection con = null;
        Statement stmt = null;
        try {
            logger.info("Inside executeRaw Query " + Qry);
            con = session.connection();
            stmt = con.createStatement();
            Rst = stmt.executeQuery(Qry);

            ResultSetMetaData mdata = Rst.getMetaData();
            while (Rst.next()) {
                HashMap ht = new HashMap();
                for (int i = 1; i <= mdata.getColumnCount(); i++) {
                    Object key = mdata.getColumnName(i);
                    Object val = Rst.getObject(mdata.getColumnName(i));
//                    System.out.println("V=" + val);
                    ht.put(key, val);
                }
                lst.add(ht);
            }
        } catch (Exception e) {
            logger.info("Exception:" + e.getMessage());
        }
//        logger.info("Before Leaving Raw Query" + Rst);
        logger.info("Result:"+lst);
        return lst;
    }

    protected int executeUpdate(String sqlquery) {

        int output = 0;
        try {
            output = statement1.executeUpdate(sqlquery);
        } catch (SQLException sqlException) {
            logger.info("SQLException in DB executeUpdate " + sqlException);
//            System.out.println("SQLException in DBUtil executeUpdate " + sqlException);
        } catch (Exception exception) {
            logger.info("Exception in DB execeteUpdate " + exception);
//            System.out.println("Exception in DBUtil execeteUpdate " + exception);
        }
        return output;
    }

    protected ResultSet executeQuery(String sqlquery) {
        try {
            return statement1.executeQuery(sqlquery);
        } catch (SQLException sqlException) {
            logger.info("SQLException in DB executeUpdate " + sqlException);
//            System.out.println("SQLException in DBUtil executeUpdate " + sqlException);
        } catch (Exception exception) {
            logger.info("Exception in DB execeteUpdate " + exception);
//            System.out.println("Exception in DBUtil execeteUpdate " + exception);
        }
        return null;
    }

    protected PreparedStatement getPrepareStatement(String queryString) {
        try {
            return connection1.prepareStatement(queryString);
        } catch (SQLException ex) {
            logger.info("Exception occured in prepare statement." + ex.getMessage());
            return null;
        }
    }

    protected CallableStatement getCallableStatement(String queryString) {
        try {
            return connection1.prepareCall(queryString);
        } catch (SQLException ex) {
            logger.info("Exception occured in callable statement." + ex.getMessage());
            return null;
        }

    }

    /**
     * Method : executeProcReturnReturnSet is used to execute a procedure which
     * is returns the result set
     *
     * @param procedureName
     * @param query
     * @return Collection (ArrayList)
     * @throws Exception
     * @throws SQLException
     */
    protected ArrayList executeProcReturnReturnSet(String procedureName) {
        /**
         * creating the ArrayList object to hold the data of a ResultSet
         */
        ArrayList outputlist = new ArrayList();
        /**
         * creating the Hash table reference to hold the individual row of a
         * ResultSet
         */
        HashMap hashmap = null;

        try {
            calStatement = connection1.prepareCall("{call pro_NonWalletBCOsMappedToFS()}");
            resultSet1 = calStatement.executeQuery();
            ResultSetMetaData _rsmd = resultSet1.getMetaData();
            int columnCount = _rsmd.getColumnCount();
            while (resultSet1.next()) {
                hashmap = new HashMap();
                for (int headcount = 1; headcount <= columnCount; headcount++) {
                    hashmap.put(_rsmd.getColumnName(headcount), resultSet1.getString(headcount));
                }
                outputlist.add(hashmap);
            }
        } catch (SQLException sqlException) {
            System.out.println("SQLException in DBUtil executeProcReturnReturnSet " + sqlException);
            return null;
        } catch (Exception exception) {
            System.out.println("Exception in DBUtil executeProcReturnReturnSet " + exception);
            return null;
        }
        return outputlist;
    }

    /**
     * Method : executeProcReturnReturnSet is used to execute a procedure which
     * is returns the result set
     *
     * @param procedureName
     * @param query
     * @return Collection (ArrayList)
     * @throws Exception
     * @throws SQLException
     */
    protected ArrayList executeProcReturnReturnSet(String procedureName,
            String query) {

        ArrayList outputlist = new ArrayList();

        HashMap hashmap = null;
        try {

            calStatement = connection1.prepareCall("{call pro_NonWalletBCOsMappedToFS(?)}");
            calStatement.setString(1, query);
            resultSet1 = calStatement.executeQuery();
            ResultSetMetaData _rsmd = resultSet1.getMetaData();
            int columnCount = _rsmd.getColumnCount();
            while (resultSet1.next()) {
                hashmap = new HashMap();
                for (int headcount = 1; headcount <= columnCount; headcount++) {
                    hashmap.put(_rsmd.getColumnName(headcount), resultSet1.getString(headcount));
                }
                outputlist.add(hashmap);
            }
        } catch (SQLException sqlException) {
            System.out.println("SQLException in DBUtil executeProcReturnReturnSet " + sqlException);
            return null;
        } catch (Exception exception) {
            System.out.println("Exception in DBUtil executeProcReturnReturnSet " + exception);
            return null;
        }

        return outputlist;
    }

    /**
     * Method : executeProcReturnReturnSet is used to execute a procedure which
     * is returns the result set
     *
     * @param procedureName
     * @param query
     * @return Collection (ArrayList)
     * @throws Exception
     * @throws SQLException
     */
    protected ArrayList executeProcReturnReturnSet(String procedureName,
            ArrayList inparms) {
        ArrayList outputlist = new ArrayList();
        HashMap hashmap = null;
        StringBuilder spCall = new StringBuilder();
        try {
            int noofArguments = inparms.size();
            spCall.append("{ call ").append(procedureName).append("(");
            for (int i = 1; i <= noofArguments; i++) {
                spCall.append("?");
                if (i < (noofArguments)) {
                    spCall.append(", ");
                }
            }
            spCall.append(") }");
            calStatement = connection1.prepareCall(spCall.toString());
            if (inparms.size() > 0) {
                for (int i = 0; i < inparms.size(); i++) {
                    setInParam(calStatement, i + 1, inparms.get(i));
                }
            }
            resultSet1 = calStatement.executeQuery();
            ResultSetMetaData _rsmd = resultSet1.getMetaData();
            int columnCount = _rsmd.getColumnCount();
            while (resultSet1.next()) {
                hashmap = new HashMap();
                for (int headcount = 1; headcount <= columnCount; headcount++) {
                    hashmap.put(_rsmd.getColumnName(headcount), resultSet1.getString(headcount));
                }
                outputlist.add(hashmap);
            }
        } catch (SQLException sqlException) {
            System.out.println("SQLException in DBUtil executeProcReturnReturnSet " + sqlException);
            return null;
        } catch (Exception exception) {
            System.out.println("Exception in DBUtil executeProcReturnReturnSet " + exception);
            return null;
        }
        return outputlist;
    }

    /**
     * Method : executeProcReturnsOutParams is used the execute a procedure
     * which may returns the out parameters
     *
     * @param procedureName
     * @param inparms
     * @param outparms
     * @return Collection (ArrayList)
     * @throws Exception
     */
    protected ArrayList executeProcReturnsOutParams(String procedureName,
            ArrayList inparms,
            int outparmsCount) {
        System.out.println("procedure name is: " + procedureName);
        StringBuilder spCall = new StringBuilder();
        ArrayList out = new ArrayList();
        try {
//            System.out.println("input Parm size is: " + inparms.size());
            int noofArguments = inparms.size() + outparmsCount;
//            System.out.println("no of args are: " + noofArguments);
            spCall.append("{ call ").append(procedureName).append("(");
            for (int i = 1; i <= noofArguments; i++) {
                spCall.append("?");
                if (i < (noofArguments)) {
                    spCall.append(", ");
                }
            }
            spCall.append(") }");
//            System.out.println("connection is");
            calStatement = connection1.prepareCall(spCall.toString());
            if (inparms.size() > 0) {
                for (int i = 0; i < inparms.size(); i++) {
//                    System.out.println("Paramaeter" + i + " iss" + inparms.get(i));
                    setInParam(calStatement, i + 1, inparms.get(i));
                }
            }
            if (outparmsCount > 0) {
                for (int i = inparms.size() + 1, j = 0; i <= noofArguments; i++, j++) {
                    calStatement.registerOutParameter(i, java.sql.Types.VARCHAR);
                }
            }
            calStatement.execute();
            if (outparmsCount > 0) {
                for (int i = inparms.size() + 1; i <= noofArguments; i++) {
                    out.add(calStatement.getString(i));
//                    System.out.println("******************chenna***" + calStatement.getString(i));
//                    System.out.println("******************chenna***" + i);
                }
            }
        } catch (SQLException sqlException) {
            logger.info("SQLException in DBUtil executeProcReturnsOutParams " + sqlException.getMessage());
        }
        return out;
    }

    /**
     * Method : executeProcedureWithInParams is used the execute a procedure
     * with input Parameter
     *
     * @param procedureName
     * @param inparms
     * @throws Exception
     */
    protected void executeProcedureWithInParams(String procedureName,
            ArrayList inparms) {
        StringBuilder spCall = new StringBuilder();
        try {
            int noofArguments = inparms.size();
            spCall.append("{ call ").append(procedureName).append("(");
            for (int i = 1; i <= noofArguments; i++) {
                spCall.append("?");
                if (i < (noofArguments)) {
                    spCall.append(", ");
                }
            }
            spCall.append(") }");
            calStatement = connection1.prepareCall(spCall.toString());
            if (inparms.size() > 0) {
                for (int i = 0; i < inparms.size(); i++) {
                    setInParam(calStatement, i + 1, inparms.get(i));
                }
            }
            calStatement.execute();

        } catch (SQLException sqlException) {
           logger.info("SQLException in DBUtil executeProcedureWithInParams " + sqlException.getMessage());
        }
    }

    /**
     * Method : SetInParm is used to set the in parameters to callable statement
     * this method is used in executeProcReturnsOutParams
     *
     * @param cs
     * @param pos
     * @param o
     * @throws SQLException
     */
    protected void setInParam(CallableStatement cs, int pos, Object o) throws SQLException {
        /**
         * Setting the in parameters based the type
         */
        if (o == null) {
            cs.setNull(pos, java.sql.Types.NULL);
        } else if (o instanceof String) {
            cs.setString(pos, (String) o);
        } else if (o instanceof Short) {
            cs.setShort(pos, ((Short) o).shortValue());
        } else if (o instanceof Integer) {
            cs.setInt(pos, ((Integer) o).intValue());
        } else if (o instanceof Double) {
            cs.setDouble(pos, ((Double) o).doubleValue());
        } else if (o instanceof Float) {
            cs.setFloat(pos, ((Float) o).floatValue());
        } else if (o instanceof Long) {
            cs.setLong(pos, ((Long) o).longValue());
        } else if (o instanceof java.sql.Date) {
            cs.setDate(pos, (java.sql.Date) o);
        } else if (o instanceof java.util.Date) {
            cs.setDate(pos, new java.sql.Date(((java.util.Date) o).getTime()));
        } else if (o instanceof byte[]) {
            cs.setBytes(pos, (byte[]) o);
        } else {
            cs.setObject(pos, o);
        }
    }

    /**
     * Method : setOutParm is used to register the out parameters to callable
     * statement this method is used in executeProcReturnsOutParams
     *
     * @param cs
     * @param pos
     * @param o
     * @throws SQLException
     */
    protected void setOutParam(CallableStatement cs, int pos, Object o) throws SQLException {
        /**
         * Registering the out parameters based the type
         */
        if (o == null) {
            cs.registerOutParameter(pos, java.sql.Types.NULL);
        } else if (o instanceof String) {
            cs.registerOutParameter(pos, java.sql.Types.VARCHAR);
        } else if (o instanceof Short) {
            cs.registerOutParameter(pos, java.sql.Types.INTEGER);
        } else if (o instanceof Integer) {
            cs.registerOutParameter(pos, java.sql.Types.SMALLINT);
        } else if (o instanceof Double) {
            cs.registerOutParameter(pos, java.sql.Types.DECIMAL);
        } else if (o instanceof Float) {
            cs.registerOutParameter(pos, java.sql.Types.FLOAT);
        } else if (o instanceof Long) {
            cs.registerOutParameter(pos, java.sql.Types.BIGINT);
        } else if (o instanceof java.sql.Date) {
            cs.registerOutParameter(pos, java.sql.Types.DATE);
        } else if (o instanceof java.util.Date) {
            cs.registerOutParameter(pos, java.sql.Types.DATE);
        } else if (o instanceof byte[]) {
            cs.registerOutParameter(pos, java.sql.Types.BIT);
        } else {
            cs.registerOutParameter(pos, java.sql.Types.JAVA_OBJECT);
        }
    }

    public Connection getConnection1() {
        try {
            if (connection1 == null || connection1.isClosed()) {
                init();
            }
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
        }
        return connection1;
    }

    public Statement getStatement1() {
        try {
            if (statement1 == null || statement1.isClosed()) {
                init();
            }
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
        }
        return statement1;
    }

    public void closeDBConnections() {
        try {
            ConnectionKBManager.closeHibernateSession(session);
            logger.info("Session closed successfully.");
        } catch (Exception e) {
            logger.info("Unable to close the connection." + e.getMessage());
        }
    }
}
