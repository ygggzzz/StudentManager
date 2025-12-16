package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import dao.StudentDao;
import model.Student;

public class StudentAddServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String studentId = request.getParameter("studentId");
        String name = request.getParameter("name");
        String gender = request.getParameter("gender");
        String major = request.getParameter("major");

        Student student = new Student(studentId, name, gender, major);

        try {
            StudentDao dao = new StudentDao();
            dao.addStudent(student);
            response.sendRedirect("studentList");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
