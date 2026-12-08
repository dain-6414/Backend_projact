package review.servlet.controller;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import review.servlet.model.UsersDAO;
import review.servlet.model.UsersDTO;


@WebServlet("/register.do")
public class RegisterController extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    	request.setCharacterEncoding("utf-8");
    	
    	String idVar=request.getParameter("id");
    	String pwVar=request.getParameter("pw");
    	String nameVar=request.getParameter("name");
    	
    	UsersDTO dto=new UsersDTO();
    	dto.setId(idVar);
    	dto.setPassword(pwVar);
    	dto.setName(nameVar);
  
    	UsersDAO dao=new UsersDAO();
    	dao.register(dto);
    	
    	RequestDispatcher dispatcher=request.getRequestDispatcher("index.jsp");
    	dispatcher.forward(request, response);
    	
    
    }



}
