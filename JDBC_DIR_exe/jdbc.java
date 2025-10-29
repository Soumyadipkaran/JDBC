import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;


public class jdbc {
    public static void main(String[] args) {
        try{
            //Load the driver class
            Class.forName("com.mysql.cj.jdbc.Driver");
            //Get connection from DB
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/testdb", "root","root");
            //Create statement
            Statement statement = con.createStatement();


            String query = "select * from jdbc";

            ResultSet result = statement.executeQuery(query);
            System.out.println("<-----Result----->");

            while(result.next()){
                System.out.println(
                        result.getInt("num") + " | " +
                                result.getString("course") + " | "+
                                result.getInt("students")
                );
            }

        }catch (Exception e){
            e.printStackTrace();
        }
    }
}