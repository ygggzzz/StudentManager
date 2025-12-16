package dao;

import model.Score;
import util.DBUtil;

import java.sql.*;
import java.util.*;

public class ScoreDao {

    public void add(Score s) throws Exception {
        String sql = "INSERT INTO score(student_id, course, score) VALUES(?,?,?)";
        Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, s.getStudentId());
        ps.setString(2, s.getCourse());
        ps.setDouble(3, s.getScore());
        ps.executeUpdate();
    }

    public List<Score> listByStudent(String studentId) throws Exception {
        List<Score> list = new ArrayList<>();
        String sql = "SELECT * FROM score WHERE student_id=?";
        Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, studentId);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Score s = new Score();
            s.setId(rs.getInt("id"));
            s.setStudentId(studentId);
            s.setCourse(rs.getString("course"));
            s.setScore(rs.getDouble("score"));
            list.add(s);
        }
        return list;
    }

    public double avgScore(String studentId) throws Exception {
        String sql = "SELECT AVG(score) FROM score WHERE student_id=?";
        Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, studentId);
        ResultSet rs = ps.executeQuery();
        return rs.next() ? rs.getDouble(1) : 0;
    }
}
