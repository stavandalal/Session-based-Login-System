package com.stavan;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


public class Dashboard extends HttpServlet {

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		
		HttpSession session = request.getSession(false);
		
		if(session == null || session.getAttribute("name")== null) {
			out.println("<h3>Error while login!</h3>");
			RequestDispatcher rd  = request.getRequestDispatcher("index.html");
			rd.include(request, response);
		}
;		
		String user =  (String) session.getAttribute("name");
		
		out.println("<h2>Loggin Successful!</h2>");
		out.println("<h2>Welcome User : "+user+"</h2>");
		
		
		
		
	}

}
