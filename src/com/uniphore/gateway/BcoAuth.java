package com.uniphore.gateway;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Iterator;
import java.util.List;

import javax.naming.NamingException;

import org.apache.commons.collections.buffer.SynchronizedBuffer;
import org.apache.struts.action.ActionForm;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.classic.Session;
import org.hibernate.Transaction.*;

import com.sun.swing.internal.plaf.synth.resources.synth;
import com.uniphore.dao.*;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.dao.ConnectionManager;
import com.uniphore.util.FormEntity;
import com.uniphore.util.Log;

import org.hibernate.*;

public class BcoAuth extends LoginDAO  
{
	public Connection conn=null;
	private boolean _isSelfConn = false;
	private boolean _isSelfSess = false;
	public Session session=null;
	 public BcoAuth(String App_name) throws IllegalStateException, Exception
	{
		try {

			conn=super.getConnection(App_name);
			session=(Session) super.getHibernateSession(App_name);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			//Transaction transaction = null;
			try {
				//System.out.println("Step 1");
				       
			}
				       catch (IllegalStateException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						} catch (Exception e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						} 
				      	
			
			
			
		
	}
	
	
  
	@Override
	public FormEntity load(Object paramObject) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean remove(FormEntity paramFormEntity) throws Exception {
		// TODO Auto-generated method stub
		return false;
	}
public Session getSession(String App_name)

{
	if(session==null)
		try {
			session=(Session) super.getHibernateSession(App_name);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
return session;	
}
	@Override
	public boolean store(ActionForm paramFormEntity) throws Exception {
		
		session.save(paramFormEntity);
		return false;
	}
	public void releaseConnection()
	  {
	    try
	    {
	      if (this._isSelfConn) {
	        ConnectionManager.closeConnection(this.conn);
	      }
	      this.conn = null;
	    } catch (Exception ex) {
	      Log.error(super.getClass().getName() + " : " + ex.getMessage());
	      ex.printStackTrace();
	    }
	  }

	  public void releaseHibernateSession(Session session) {
	    try {
	      if (this._isSelfSess)
	        ConnectionManager.closeHibernateSession(session);
	      this.session = null;
	    } catch (Exception apex) {
	      Log.error("Error Occured in releaseHibernateSession" + apex.getMessage());
	      
	    } 
	  }



	
	

}
