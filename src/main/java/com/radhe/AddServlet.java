package com.radhe;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class AddServlet extends HttpServlet {

    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        int i = Integer.parseInt(req.getParameter("num1"));
        int j = Integer.parseInt(req.getParameter("num2"));

        int k = i + j;
        
        
        Cookie cookie = new Cookie("k",k+"");
        res.addCookie(cookie);
        
        // Send the value by the Session
//        HttpSession session = req.getSession(); 
//        session.setAttribute("k", k);
        
     
        
//          send value to next servlet
//        req.setAttribute("k", k);
        
//        res.sendRedirect("sqr?k="+k); // URL rewriting

//        RequestDispatcher rd = req.getRequestDispatcher("sqr");
//        rd.forward(req, res);
        
        res.sendRedirect("sqr");
    }
}