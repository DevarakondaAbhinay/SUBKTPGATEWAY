package com.uniphore.action;

import javax.servlet.http.HttpServletRequest;

public class TestAction {

	public int testService(HttpServletRequest request){
		
		request.setAttribute("Name", "Murugesh");
		request.setAttribute("DOB", "621986");
		
		return 1;
	}
}
