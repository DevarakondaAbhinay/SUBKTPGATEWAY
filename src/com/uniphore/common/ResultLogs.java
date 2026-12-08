package com.uniphore.common;

public class ResultLogs {
	public static com.uniphore.log.Log log=new com.uniphore.log.Log();
	org.apache.log4j.Logger logger;
	String messgae;
	public ResultLogs() {
		logger=log.getLogger(this);
	}
	
	  public void outputLogs(String returncode,String reason)
	  { 
	
		  
		  logger.info("Return code :"+returncode);
		  logger.info("Desp : "+reason);
		  
		  
	  }

}
