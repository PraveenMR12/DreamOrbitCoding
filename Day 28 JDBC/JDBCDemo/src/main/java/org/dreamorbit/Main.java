package org.dreamorbit;

import java.sql.*;

public class Main {
    public static void main(String[] args){
        Connection con = null;
        try {
            con = JDBCUtil();

//            insertIntoTable(con);
            updateEmployee(con);
//            deleteEmployee(con);
            selectEmployee(con);
        } catch (SQLException e) {
            System.out.println("Handling SQLException");
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            System.out.println("Handling ClassNotFoundException");
        }



    }

    private static Connection JDBCUtil() throws SQLException, ClassNotFoundException {

//        Statement statement = con.createStatement();
//        int res = statement.executeUpdate("Insert into Employee values (1, 'Praveen', 'M')");

        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_demo","root", "2001");
        
        return con;
    }

    private static void insertIntoTable(Connection con) throws SQLException {
        String query = "Insert into Employee values (?, ?, ?)";
        int id = 3;
        String name = "A";
        String gender = "F";
        PreparedStatement statement = con.prepareStatement(query);
        statement.setInt(1,id);
        statement.setString(2,name);
        statement.setString(3,gender);
        int res = statement.executeUpdate();
        if(res == 1){
            System.out.println("Query Successful");
        }else{
            System.out.println("Query not successful");
        }
    }

    private static void updateEmployee(Connection con) throws SQLException {
        String query = "update Employee set gender = ? where id = ?";
        int id = 3;
        String gender = "M";

        PreparedStatement statement = con.prepareStatement(query);
        statement.setString(1,gender);
        statement.setInt(2,id);

        int res = statement.executeUpdate();
        if(res == 1){
            System.out.println("Query Successful");
        }else{
            System.out.println("Query not successful");
        }
    }

    private static void deleteEmployee(Connection con) throws SQLException {
        String query = "delete from Employee where id = ?";
        int id = 3;

        PreparedStatement statement = con.prepareStatement(query);
        statement.setInt(1,id);

        int res = statement.executeUpdate();
        if(res == 1){
            System.out.println("Query Successful");
        }else{
            System.out.println("Query not successful");
        }
    }

    private static void selectEmployee(Connection con) throws SQLException {
        String query = "select * from Employee";
        int id = 3;
        String gender = "M";

        PreparedStatement statement = con.prepareStatement(query);
//        statement.setString(1,gender);
//        statement.setInt(2,id);

        ResultSet res = statement.executeQuery();
        while (res.next()){
            System.out.println("Id = "+res.getInt(1)+", Name = "+res.getString(2)+", Gender = "+res.getString(3));
        }
    }


}