
package Server;

import Models.TransactionType;
import Repositories.AccountRepository;
import Repositories.TransactionRepository;
import Repositories.UserRepository;
import Services.AccountService;
import Services.TransactionService;
import Services.UserService;
import Util.SQLConnection;
import java.sql.*;
import javax.swing.JOptionPane;

public class DB_Connection {

    public String url = "jdbc:mysql://localhost:3306/srm_app";
    public String usuario = "root";
    public String contrasenaMYSQL = "Sebjos1320";
    static Connection conexion;
    
    SQLConnection sqlConnection = new SQLConnection();
    Connection conn = sqlConnection.getConnection();

    AccountRepository repo = new AccountRepository(conn);
    AccountService aService = new AccountService(repo);
    TransactionRepository trepo = new TransactionRepository(conn);
    TransactionService tservice = new TransactionService(trepo, aService);
    UserRepository uRepo = new UserRepository(conn);
    UserService uService = new UserService(uRepo);
    
    public void probarConexion(){
        try{
            conexion = DriverManager.getConnection(url, usuario, contrasenaMYSQL);
            if (DB_Connection.conexion != null) {
                System.out.println("Conectado correctamente con la base de datos");
            }
            conexion.close();
        } catch (SQLException ex) {
            System.out.println("Error al conectar con la base de datos");
        } 
    }
    
    public boolean nuevoUsuario (String nombre, int edad, String direccion, String contrasena){
        try{
            conexion = DriverManager.getConnection(url, usuario, contrasenaMYSQL);
            String sql = "INSERT INTO usuarios(nombre, edad, direccion, contrasena) VALUES (?, ?, ?, ?)";
            PreparedStatement statement = DB_Connection.conexion.prepareStatement(sql);
            statement.setString(1, nombre);
            statement.setInt(2, edad);
            statement.setString(3, direccion);
            statement.setString(4, contrasena);
            int rowsInserted = statement.executeUpdate();
            if (rowsInserted > 0) {
                System.out.println("Se inserto una nueva persona con el usuario: " + nombre);
            }
            conexion.close();
            return true;
        } catch (SQLException ex) {
            System.out.println("Error al ingresar el nuevo usuario");
        } 
        return false;
    }
    
    public boolean login(String user, String password){
        if (uService.login(user, password)) {
            return true;
        } else {
            return false;
        }
    }
    
    public boolean userExists(String user) {
        try {
            if (uRepo.getUserByUser(user) == null) {
                return false;
            } else {
                return true;
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error conecting to the data base.");
            return false;
        } 
    }
    
    public boolean newAccount(String accountName, long user_id){
        if (aService.addAccount(accountName, user_id)){
            return true;
        }
        return false;
    }
    
    public boolean newTransfer(TransactionType type, String description, Long origin, Long destiny, float amount){
        if (tservice.addTransaction(type, description, origin, destiny, amount) != null){
            return true;
        }
        return false;
    }
    
    public boolean newWithdraw(TransactionType type, String description, Long origin, Long destiny, float amount){
        if (tservice.addTransaction(type, description, origin, destiny, amount) != null){
            return true;
        }
        return false;
    }
    
    public boolean newDeposit(TransactionType type, String description, Long origin, Long destiny, float amount){
        if (tservice.addTransaction(type, description, origin, destiny, amount) != null){
            return true;
        }
        return false;
    }
    


}
