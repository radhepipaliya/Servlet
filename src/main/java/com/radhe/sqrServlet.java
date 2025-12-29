package com.radhe;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;


public class sqrServlet extends HttpServlet {
	
	public void doGet(HttpServletRequest req,HttpServletResponse res) throws IOException {
		int k =0;
		//		int k = Integer.parseInt(req.getParameter("k")); // taking value by the SendRedirect 
		
//		HttpSession session = req.getSession();
//		int k =(int) session.getAttribute("k");
		
		
		Cookie cookie[] = req.getCookies();
		
		for(Cookie c : cookie) {
			if(c.getName().equals("k")) {
				k=Integer.parseInt(c.getValue());
			}
		}
		int square = k*k;
		
		PrintWriter out = res.getWriter();
		out.println("Square:"+square);
		out.println("Sum:"+k);
	}
}