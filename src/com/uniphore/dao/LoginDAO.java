package com.uniphore.dao;


import com.uniphore.util.FormEntity;
import com.uniphore.util.Log;
import java.sql.Connection;
import java.sql.SQLException;
import javax.naming.NamingException;
import org.apache.struts.action.ActionForm;
import org.hibernate.Session;

public abstract class LoginDAO {
	private boolean _isSelfConn = false;
	private boolean _isSelfSess = false;
	private Connection _conn = null;
	private Session _session = null;
	

	  public abstract boolean store(ActionForm paramFormEntity) throws Exception;

	  public abstract boolean remove(FormEntity paramFormEntity) throws Exception;

	  public abstract FormEntity load(Object paramObject) throws Exception;
	
	 public Connection getConnection(String applicationName) throws SQLException, NamingException, Exception 
	 {
		 if (this._conn != null) return this._conn;

	    this._isSelfConn = true;
	    return ConnectionManager.getDBConnection(applicationName);
	  }
	 public Session getHibernateSession(String applicationName) throws Exception {
		    if (this._session != null) return this._session;

		    this._isSelfSess = true;
		    return ConnectionManager.getHibernateSession(applicationName);
		  }
	 public void setConnection(Connection conn)
	  {
	    this._isSelfConn = false;
	    this._conn = conn;
	  }

	  public void setHibernateSession(Session session) {
	    this._isSelfSess = false;
	    this._session = session;
	  }
	  public void releaseConnection(Connection conn)
	  {
	    try
	    {
	      if (this._isSelfConn) {
	        ConnectionManager.closeConnection(conn);
	      }
	      this._conn = null;
	    } catch (Exception ex) {
	      Log.error(super.getClass().getName() + " : " + ex.getMessage());
	      ex.printStackTrace();
	    }
	  }

	  public void releaseHibernateSession(Session session) {
	    try {
	      if (this._isSelfSess)
	        ConnectionManager.closeHibernateSession(session);
	      this._session = null;
	    } catch (Exception apex) {
	      Log.error("Error Occured in releaseHibernateSession" + apex.getMessage());
	      
	    } 
	  }
}
