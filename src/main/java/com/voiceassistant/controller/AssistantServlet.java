package com.voiceassistant.controller;

import java.io.IOException;

import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.voiceassistant.service.AssistantService;

@WebServlet("/AssistantServlet")
public class AssistantServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final AssistantService assistantService = new AssistantService();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String command = request.getParameter("command");

        String result = assistantService.process(command);

        response.setContentType("text/plain");
        response.setCharacterEncoding("UTF-8");

        PrintWriter out = response.getWriter();
        out.print(result);
        out.flush();
    }
}