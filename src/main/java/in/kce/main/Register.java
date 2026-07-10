package in.kce.main;
import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/Register")
public class Register extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//1.Read from data using request reference.
		//2.Process form data.
		//3.Generate response using response.
		String name = request.getParameter("name");
		String gender = request.getParameter("gender");
		String skills[] = request.getParameterValues("skill");//multiple values.
		//int age = Integer.parseInt(request.getParameter("name"));
       //String email = request.getParameter("email");
       //String department = request.getParameter("department");
       //String address = request.getParameter("address");//text area.
       response.setContentType("text/html");
       //Sending response from server to client.
       //IO through streams.
       //sending data - create output stream.
       //receiving data - create input stream.
       PrintWriter out = response.getWriter();
       out.write("<html><body><b>Welcome to Servlet</b>");
       out.write("<br>Submutted Data</br>");
       out.write("Student Name: "+name);
       out.write("Student Gender:"+gender);
       out.write("<br>Skills:");
       for(String s : skills) {
    	   out.write(s+"<br>");
       }
       out.write("</body></html>");
	}

	

}
