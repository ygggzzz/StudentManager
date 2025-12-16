package dao;
import util.DBUtil;
import model.Student;
import java.sql.*;
import java.util.*;


public class StudentDao {
    public void addStudent(Student s) throws Exception {
        String sql = "INSERT INTO student(student_id,name,gender,major) VALUES(?,?,?,?)";
        Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, s.getStudentId());
        ps.setString(2, s.getName());
        ps.setString(3, s.getGender());
        ps.setString(4, s.getMajor());
        ps.executeUpdate();
    }


    public List<Student> listAll() throws Exception {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM student";
        Connection conn = DBUtil.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);
        while (rs.next()) {
            list.add(new Student(
                    rs.getString("student_id"),
                    rs.getString("name"),
                    rs.getString("gender"),
                    rs.getString("major")
            ));
        }
        return list;
    }

    public void update(Student s) throws Exception {
        String sql = "UPDATE student SET name=?, gender=?, major=? WHERE student_id=?";
        Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, s.getName());
        ps.setString(2, s.getGender());
        ps.setString(3, s.getMajor());
        ps.setString(4, s.getStudentId());
        ps.executeUpdate();
    }

}