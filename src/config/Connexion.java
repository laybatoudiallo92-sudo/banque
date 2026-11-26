package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connexion {
    private  static  String URL="jdbc:mysql://localhost:3306/banque";
    private  static  String usernom= "root";
    private  static  String Password= "";


    public static Connection ouvrir() throws SQLException {
      return  DriverManager.getConnection(URL,usernom,Password);

    }
}
