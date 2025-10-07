package com.example.web;

import com.example.options.BlackScholesPricer;
import com.example.options.Option;
import com.example.options.OptionType;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class PricingServlet extends HttpServlet {
  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    String type = req.getParameter("type");
    String s = req.getParameter("spot");
    String k = req.getParameter("strike");
    String r = req.getParameter("rate");
    String v = req.getParameter("vol");
    String t = req.getParameter("t");

    try {
      OptionType optionType = "put".equalsIgnoreCase(type) ? OptionType.PUT : OptionType.CALL;
      double spot = Double.parseDouble(s);
      double strike = Double.parseDouble(k);
      double rate = Double.parseDouble(r);
      double vol = Double.parseDouble(v);
      double time = Double.parseDouble(t);

      Option option = new Option(optionType, spot, strike, rate, vol, time);
      double price = BlackScholesPricer.price(option);

      resp.setContentType("application/json");
      PrintWriter out = resp.getWriter();
      out.printf("{\"price\": %.8f}\n", price);
      out.flush();
    } catch (Exception ex) {
      resp.setStatus(400);
      resp.setContentType("application/json");
      PrintWriter out = resp.getWriter();
      out.printf("{\"error\": \"%s\"}\n", ex.getMessage());
      out.flush();
    }
  }
}
