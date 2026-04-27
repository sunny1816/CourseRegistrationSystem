package com.college.dao;
import java.sql.*;

public class CourseDAO {
    public void addCourse(String name){
        try{
            Connection con=DBConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(
                "insert into courses(course_name) values(?)"
            );
            ps.setString(1,name);
            ps.executeUpdate();
        }catch(Exception e){e.printStackTrace();}
    }
}