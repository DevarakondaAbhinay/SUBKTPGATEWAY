package com.uniphore.action;


import com.subk.dao.HibernateDAO;
import com.subk.dao.OxigenDao;
import com.subk.dao.TransactionDao;
import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.hibernate.HibernateException;

import com.uniphore.base64Coder.MasterEncoderDecoder;
import com.uniphore.dao.ConnectionManager;
import java.util.HashMap;
import java.util.List;

public class DTHServiceProviderAction {
	
	public static com.uniphore.log.Log log=new com.uniphore.log.Log();
	Logger logger=log.getLogger(DTHServiceProviderAction.class);
	
	MasterEncoderDecoder mes=MasterEncoderDecoder.getInstance();
	
	public synchronized int service(HttpServletRequest request,String transType) throws HibernateException, Exception {
		
		logger.info("@@@@@@@@@@@@@@@@@@@@@@@@@@@@DTH - Action@@@@@@@@@@@@@@@@@@@@@@@@@@@@");
		try{
			
			transType = mes.decoder(transType);
			
			logger.info("Trans type --> "+transType);
			
			if(!transType.equalsIgnoreCase("DTH")){
				request.setAttribute("status", "fail");
				request.setAttribute("error", "Invalid Trans Type");
				logger.info("Resp : Invalid Trans Type");
				return 1;
			}
						
			
                    OxigenDao oxiDao=new OxigenDao();
                    List<HashMap>  list= oxiDao.getOxigenDTHProviders();
                   
			StringBuilder res=new StringBuilder();
                        for(int i=0;i<list.size();i++){
                            HashMap map=list.get(i);
                            res.append(map.get("ID")+"#"+map.get("service_Provider")+"|");
                        }
                        logger.info("Servcie Provider:"+res.toString());
			logger.info("Query Rslt : "+res);
			request.setAttribute("status", "success");
			request.setAttribute("serviceProvider", res.substring(0, res.length()-1));
		}
		catch(Exception e){
			request.setAttribute("status", "fail");
			request.setAttribute("error", "Due to Technical error.");
			logger.info(e+"");
		}
		finally{
			
			
		}
		
		return 1;
	}
	
}
