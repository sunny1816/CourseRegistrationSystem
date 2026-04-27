package com.college.dao;
import java.sql.*;

public class RegistrationDAO {
    public void registerCourse(int studentId,int courseId){
        try{
            Connection con=DBConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(
                "insert into registrations(student_id,course_id) values(?,?)"
            );
            ps.setInt(1,studentId);
            ps.setInt(2,courseId);
            ps.executeUpdate();
        }catch(Exception e){e.printStackTrace();}
    }
}