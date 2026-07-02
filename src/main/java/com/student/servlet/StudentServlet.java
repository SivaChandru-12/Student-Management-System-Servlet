package com.student.servlet;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.student.bean.Student;
import com.student.service.StudentService;

public class StudentServlet extends HttpServlet{
                   /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
				   StudentService service=new StudentService();
                   protected void doPost(HttpServletRequest request,HttpServletResponse response)
                   throws ServletException,IOException
                   {
                	   String action=request.getParameter("action");
                	   if(action.equals("add"))
                	   {
                		   Student student =new Student();
                		   student.setStudentId(Integer.parseInt(request.getParameter("studentId")));
                		   student.setStudentName(request.getParameter("studentName"));
                		   String dept = request.getParameter("department");
                		    System.out.println("Department from JSP = " + dept);

                		    student.setDepartment(dept);
                		   student.setMarks(Integer.parseInt(request.getParameter("Marks")));
                		   
                		   boolean result =service.insertStudent(student);
                		   if(result) {
                			   response.sendRedirect("success.jsp");
                			   
                			   
                		   }
                		  
                		   else
                		   {
                			   response.sendRedirect("error.jsp");
                		   }
                		   
                	   }
                	   else if(action.equals("find"))
            		   {
            		       int studentId = Integer.parseInt(request.getParameter("studentId"));

            		       Student student = service.findStudent(studentId);

            		       if(student != null)
            		       {
            		           request.setAttribute("student", student);

            		           request.getRequestDispatcher("viewStudent.jsp")
            		                  .forward(request, response);
            		       }
            		       else
            		       {
            		           response.sendRedirect("error.jsp");
            		       }
            		   }
                	   else if(action.equals("update"))
                	   {
                	       Student student = new Student();

                	       student.setStudentId(
                	           Integer.parseInt(request.getParameter("studentId")));

                	       student.setMarks(
                	           Integer.parseInt(request.getParameter("marks")));

                	       boolean result = service.updateStudent(student);

                	       if(result)
                	       {
                	           response.sendRedirect("success.jsp");
                	       }
                	       else
                	       {
                	           response.sendRedirect("error.jsp");
                	       }
                	   }
                   }
	
}
