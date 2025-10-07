package com.example.web;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class PositionsServlet extends HttpServlet {
  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    // Simple placeholder returning empty positions
    resp.setContentType("application/json");
    PrintWriter out = resp.getWriter();
    out.print("{\"positions\":[]}");
    out.flush();
  }
}
