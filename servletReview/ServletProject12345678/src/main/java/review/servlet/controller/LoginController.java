package review.servlet.controller;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import review.servlet.model.UsersDAO;
import review.servlet.model.UsersDTO;


@WebServlet("/login.do")
public class LoginController extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    	String idVar=request.getParameter("id");
    	String pwVar=request.getParameter("pw");
    	
    	UsersDTO dto=new UsersDTO();
    	dto.setId(idVar);
    	dto.setPassword(pwVar);

    	UsersDAO dao=new UsersDAO();
    	UsersDTO result=dao.login(dto);
    	
    	if(result != null) {
    		ServletContext application=request.getServletContext();
    		application.setAttribute("loginCheck", "ok");    		
    		
    	} else {
     	}
    	
    	//response.sendRedirect("login.jsp");
    	
    	RequestDispatcher dispatcher=request.getRequestDispatcher("login.jsp");
    	dispatcher.forward(request, response);
    	
    
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
