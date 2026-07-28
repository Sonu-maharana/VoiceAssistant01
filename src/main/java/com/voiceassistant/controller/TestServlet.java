package com.voiceassistant.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/test")
public class TestServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {

            Class<?> clazz = Class.forName("com.google.genai.Client");

            resp.getWriter().println("FOUND : " + clazz.getName());

        } catch (Exception e) {

            e.printStackTrace();

            resp.getWriter().println("NOT FOUND");
        }

    }

}