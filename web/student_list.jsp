<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8"%>
<%@ page import="java.util.*,model.Student" %>
<table border="1">
  <tr><th>学号</th><th>姓名</th><th>性别</th><th>专业</th></tr>
  <%
    List<Student> list = (List<Student>)request.getAttribute("list");
    for(Student s:list){
  %>
  <tr>
    <td><%=s.getStudentId()%></td>
    <td><%=s.getName()%></td>
    <td><%=s.getGender()%></td>
    <td><%=s.getMajor()%></td>
  </tr>
  <% } %>
</table>