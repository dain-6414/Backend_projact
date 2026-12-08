package review.servlet.controller2;

import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import review.servlet.common.Controller;
import review.servlet.model.UsersDAO;
import review.servlet.model.UsersDTO;

public class LoginController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) {
		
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
    		return "Index";
    	} else {
    		return "Login";
     	}		

	}

}
