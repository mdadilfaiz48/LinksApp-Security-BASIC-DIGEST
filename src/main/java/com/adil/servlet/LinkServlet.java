package com.adil.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.util.Locale;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class LinkServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
		// getPrint writer
		PrintWriter out = res.getWriter();
		// set Content type
		res.setContentType("text/html");
		// read addition request param value(p1)
		String pval = req.getParameter("p1");
		// get All available locale
		Locale locales[] = Locale.getAvailableLocales();
		// Differentiate logic for multiple hyperlink
		if (pval.equalsIgnoreCase("link1")) {
			out.println("<h1>All langaues are</h1>");
			for (Locale l : locales) {
				out.println(l.getDisplayLanguage() + ",");

			} // for
		} // if
		else if (pval.equalsIgnoreCase("link2")) {
			out.println("<h1>All langaues are</h1>");
			for (Locale l : locales) {
				out.println(l.getDisplayCountry() + ",");
			} // for
		} // else if
		else {
			out.println("<h1>Local date and time:" + LocalDateTime.now() + "</h1>");
		} // else

		// add home hyperlink
		out.println("<br><a href='links.html'>Home</a>");
		out.println("<br><b>authentecation mode::"+req.getAuthType()+"</b>");
		out.println("<br><b>user name ::"+req.getRemoteUser()+"</b>");
		// close stream
		out.close();
	}

	public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
		doGet(req, res);
	}
}
