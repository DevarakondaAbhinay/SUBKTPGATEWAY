/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.subk.util;

import java.io.IOException;
import java.util.ResourceBundle;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author Saiampolu
 */
public class HeadersFilter implements Filter{
    
    ResourceBundle rb1 = ResourceBundle.getBundle("com.uniphore.Resources/uniphoreResource");
    String domain = rb1.getString("domain");
    
     @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Initialization logic, if needed
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        

        // Define the CSP policy
        String cspHeader = "script-src 'self'";

        // Add the Content-Security-Policy header to the response
        httpResponse.setHeader("Content-Security-Policy", cspHeader);
         httpResponse.setHeader("Access-Control-Allow-Origin", domain);
        // Continue the filter chain to process the request and response
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
        // Cleanup logic, if needed
    }
}
