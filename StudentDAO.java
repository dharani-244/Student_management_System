import java.sql.*;
class StudentDAO{
    public void insertStudent(Student s){
        String sql="INSER INTO student VALUES(?,?,?,?)";
        try{
            Connection con=DBConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(sql);

            ps.setInt(1,s.getstudentid());
            ps.setString(2,s.getstudentname());
            ps.setInt(3,s.getAge());
            ps.setString(4,s.getdepartment());

            ps.executeUpdate();

        }catch(Exception e){
            System.out.println("error !!!");
        }

    }
      public void displayStudents(){
        String sql="SELECT * from student";

        try{
            Connection con=DBConnection.getConnection();
            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery(sql);

            System.err.println("\n Student details");
             while(rs.next()){
                 System.out.println(("ID :"+rs.getInt("student_id")));
                 System.out.println("student name :"+rs.getString("student_name"));
                 System.out.println("Age :"+rs.getInt("age"));
                 System.out.println("Department :"+rs.getString("department"));

                 System.out.println("-----------");
             }

        }catch(Exception e){
            System.out.println("Error !!!!");

        }
        

            
        }
}