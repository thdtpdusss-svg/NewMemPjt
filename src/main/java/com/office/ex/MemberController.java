package com.office.ex;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("*.mem")
public class MemberController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public MemberController() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String requestURI = request.getRequestURI();
		String contextPath = request.getContextPath();
		String command = requestURI.substring(contextPath.length());
		String nextPage = "";
		
		switch (command) {
		case "/signup_form.mem": //회원가입양식
			nextPage = "signup_form.jsp";
			
			break;
			
		case "/signup_confirm.mem": //회원가입 확인
			nextPage = "signup_ok.jsp";
			
			MemberService memberService = new MemberService();
			
			int resultForSignup = memberService.signupConfirm(request, response);
			if (resultForSignup <= 0)
				nextPage = "signup_ng.jsp";
			
			break;
			
		case "/signin_form.mem": //로그인 양식
			nextPage = "signin_form.jsp";
			
			break;
			
		case "/signin_confirm.mem": //로그인 확인
			nextPage = "signin_ok.jsp";
			
			MemberService signinService = new MemberService();
			
			int resultForSignin = signinService.signinConfirm(request, response);
			if (resultForSignin <= 0)
				nextPage = "signin_ng.jsp";
			
			break;
		}
		
		RequestDispatcher dispatcher = request.getRequestDispatcher(nextPage);
		dispatcher.forward(request, response);
		
		
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		doGet(request, response);
	}

}
