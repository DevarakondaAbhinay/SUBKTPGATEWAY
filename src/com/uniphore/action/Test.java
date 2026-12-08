package com.uniphore.action;

import java.sql.Connection;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.sql.DataSource;

import org.apache.struts.action.Action;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;

import com.uniphore.forms.SubkConfForm;
import com.uniphore.forms.Subscription_Form;
import com.uniphore.gateway.BcoAuth;

public class Test extends Action {
	String application_name="SUBKDB";
	String DSN_Subk="jdbc/SUBKDB";
	public org.apache.struts.action.ActionForward execute(org.apache.struts.action.ActionMapping mapping, org.apache.struts.action.ActionForm form, javax.servlet.http.HttpServletRequest request, javax.servlet.http.HttpServletResponse response) throws Exception {
		Context envContext;

		InitialContext context = new InitialContext();
		envContext=(Context) context.lookup("java:comp/env");
		DataSource ds_subk = (DataSource) envContext.lookup(DSN_Subk);
		 Connection connection = ds_subk.getConnection();
		
		Session session_subk = new Configuration().configure().buildSessionFactory().openSession(connection);
		Subscription_Form subf=new Subscription_Form();
		String mobile="RB";
		
		SubkConfForm subk =new SubkConfForm();
	
	try{

		subk  = (SubkConfForm)session_subk.load(SubkConfForm.class,mobile);
		
	System.out.println(subk.getIsoService());
	}
	
	
	
	catch(Exception e)
	{
		System.err.println(e);
	}
		return mapping.findForward("a"); 
	
		
		
	};
	
	
	
	
	

}
