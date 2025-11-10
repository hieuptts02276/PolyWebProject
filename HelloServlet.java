package com.poly.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/poly/hello.php")
public class HelloServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	@Override
	public void doGet(HttpServletRequest reg, HttpServletResponse resp) throws ServletException, IOException{
		resp.setContentType("text/html; charset=UTF-8");
		try (PrintWriter out = resp.getWriter()) {
			out.println("<!doctype html><html><head><meta charset='utf-8'><title>Hello</title></head><body>");
            out.println("<h1>Hello from HelloServlet</h1>");
            out.println("<p>Request URI: " + reg.getRequestURI() + "</p>");
            out.println("</body></html>");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	@Override
	public void doPost(HttpServletRequest reg, HttpServletResponse resp) throws ServletException, IOException{
		doGet(reg, resp);
	}
}
