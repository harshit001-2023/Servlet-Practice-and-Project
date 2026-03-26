package com.welcome.helloworld;

//HelloServlet.java
import java.io.PrintWriter;
import java.io.IOException;

import jakarta.servlet.Servlet;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.ServletException;

public class HelloServlet implements Servlet {

	private ServletConfig config;
	
	static{
		System.out.println("HelloServlet is loaded-SB is executed");	
	}
	
	public HelloServlet(){
		System.out.println("HelloServlet class is instantiated-NPC is executed");	
	}
	
	
	public void init(ServletConfig config) throws ServletException { 
		this.config = config;
		System.out.println("init(SC) is executed");
	}
	
	public void service(ServletRequest req, ServletResponse resp) 
	                               throws ServletException,IOException { 
				
	    //printing on server console
		System.out.println("service(SReq, SResp) is executed");
				       
	    //printing on client browser
		PrintWriter out = resp.getWriter();
		out.println("Hi, Welcome to Naresh i Technologies");
	}
	
	public void destroy(){ 
		System.out.println("destory() is executed");	
	}
	
	public ServletConfig getServletConfig(){ 
		System.out.println("getServletConfig() is executed");
		return config; 
	}
	
	public String getServletInfo() { 
		System.out.println("getServletInfo() is executed");
		return "Hello Servlet";
	}
}