package com.office.ex;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class MemberService {

	public int signupConfirm(HttpServletRequest request, HttpServletResponse response) {

		String memId = request.getParameter("memId");
		String memPw = request.getParameter("memPw");
		String memMail = request.getParameter("memMail");
		
		MemberDao memberDao = new MemberDao();
		memberDao.insertNewMember(memId,memPw,memMail);
		int result = memberDao.insertNewMember(memId, memPw, memMail);
		
		if(result > 0) {
			System.out.println("SIGNUP SUCCESS!!");
		}else {
			System.out.println("SIGNUP FAIL!!");
		}
		
		return result;
	}

	public int signinConfirm(HttpServletRequest request, HttpServletResponse response) {
		
		String memId = request.getParameter("memId");
		String memPw = request.getParameter("memPw");
		
		MemberDao memberDao = new MemberDao();
		int result = memberDao.selectMember(memId, memPw);
		
		return result;
	}

}
