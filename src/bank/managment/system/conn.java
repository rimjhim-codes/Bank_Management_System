//
//package bank.managment.system;
//
//import java.sql.*;
//
//public class conn {
//    Connection c;
//    Statement s;
//    public conn(){
//        try{
//
//
//            c=DriverManager.getConnection("jdbc:mysql:///bankManagmentSystem","root","#####");
//             s=c.createStatement();
////
//        }
//        catch(Exception e){
//            System.out.println(e);
//        }
//
//    }
//}

package bank.managment.system;

import java.sql.*;

public class conn {
    Connection c;
    Statement s;

    public conn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            c = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/bankmanagementsystem",
                    "root",
                    System.getenv("DB_PASSWORD")
            );

            s = c.createStatement();

            System.out.println("MySQL connected successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

