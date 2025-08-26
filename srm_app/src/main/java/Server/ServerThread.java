
package Server;

import Models.TransactionType;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import javax.swing.JTextArea;

public class ServerThread extends Thread{
    
    private JTextArea bitacora;
    private int puerto;
    private DB_Connection initialConection;
    
    public JTextArea getBitacora() {
        return bitacora;
    }

    public void setBitacora(JTextArea bitacora) {
        this.bitacora = bitacora;
    }

    public int getPuerto() {
        return puerto;
    }

    public void setPuerto(int puerto) {
        this.puerto = puerto;
    }


    public ServerThread(JTextArea bitacora, int puerto) {
        this.bitacora = bitacora;
        this.puerto = puerto;
        this.initialConection = new DB_Connection();
    }

    @Override
    public void run() {
        ServerSocket vSocketServidor;
        this.bitacora.append("Starting server...");
        try {
            vSocketServidor = new ServerSocket(this.puerto);
            this.bitacora.append("\nServer online!!!");
            this.bitacora.append("\n");
            while (true) {
                Socket vNuevoSocketCliente;
                vNuevoSocketCliente = vSocketServidor.accept();
                DataInputStream vInputStream = new DataInputStream(vNuevoSocketCliente.getInputStream());
                String accion = vInputStream.readUTF();

                //Login request
                if (accion.equals("Login")) { 
                    String usuario = vInputStream.readUTF();
                    String contrasena = vInputStream.readUTF();
                    this.bitacora.append("\nNew user login request by: " + usuario);
                    DataOutputStream vOutputStream;
                    Boolean estado = initialConection.login(usuario, contrasena);
                    if (estado == true) {
                        vOutputStream = new DataOutputStream(vNuevoSocketCliente.getOutputStream());
                        vOutputStream.writeUTF(Boolean.toString(true));
                        this.bitacora.append("\nCorrect login process");
                    } else {
                        vOutputStream = new DataOutputStream(vNuevoSocketCliente.getOutputStream());
                        vOutputStream.writeUTF(Boolean.toString(false));
                        this.bitacora.append("\nError during login");
                    }
                    vOutputStream.close();
                    vInputStream.close();
                    vNuevoSocketCliente.close();
                    this.bitacora.append("\nThe connection has been closed");
                    this.bitacora.append("\n");

                //New User request       
                } else if (accion.equals("NewUser")) {  
                    String user = vInputStream.readUTF();
                    this.bitacora.append("\nNew user request by: " + user);
                    DataOutputStream vOutputStream;
                    Boolean estado = initialConection.userExists(user);
                    if (estado == false) {
                        vOutputStream = new DataOutputStream(vNuevoSocketCliente.getOutputStream());
                        vOutputStream.writeUTF(Boolean.toString(false));
                        this.bitacora.append("\nUser created");
                    } else {
                        vOutputStream = new DataOutputStream(vNuevoSocketCliente.getOutputStream());
                        vOutputStream.writeUTF(Boolean.toString(true));
                        this.bitacora.append("\nError creating the user");
                    }
                    vOutputStream.close();
                    vInputStream.close();
                    vNuevoSocketCliente.close();
                    this.bitacora.append("\nThe connection has been closed");
                    this.bitacora.append("\n");
                    
                //New account request     
                } else if (accion.equals("NewAccount")) { 
                    String user = vInputStream.readUTF();  
                    String accountName = vInputStream.readUTF();
                    long user_id = Long.parseLong(vInputStream.readUTF());
                    this.bitacora.append("\nNew account request by: " + user);
                    DataOutputStream vOutputStream;
                    Boolean estado = initialConection.newAccount(accountName, user_id);
                    if (estado == true) {
                        vOutputStream = new DataOutputStream(vNuevoSocketCliente.getOutputStream());
                        vOutputStream.writeUTF(Boolean.toString(true));
                        this.bitacora.append("\nAccount created");
                    } else {
                        vOutputStream = new DataOutputStream(vNuevoSocketCliente.getOutputStream());
                        vOutputStream.writeUTF(Boolean.toString(false));
                        this.bitacora.append("\nError creating account");
                    }
                    vOutputStream.close();
                    vInputStream.close();
                    vNuevoSocketCliente.close();
                    this.bitacora.append("\nThe connection has been closed");
                    this.bitacora.append("\n");
                    
                //Transfer request    
                } else if (accion.equals("NewTransfer")) { 
                    String user = vInputStream.readUTF();  
                    long account1_id = Long.parseLong(vInputStream.readUTF());
                    long account2_id = Long.parseLong(vInputStream.readUTF());
                    float input = Float.parseFloat(vInputStream.readUTF());
                    this.bitacora.append("\nNew transfer request by: " + user);
                    DataOutputStream vOutputStream;
                    Boolean estado = initialConection.newTransfer(TransactionType.TRANSFER, "Transfer", account1_id, account2_id, input);
                    if (estado == true) {
                        vOutputStream = new DataOutputStream(vNuevoSocketCliente.getOutputStream());
                        vOutputStream.writeUTF(Boolean.toString(true));
                        this.bitacora.append("\nTransfer completed");
                    } else {
                        vOutputStream = new DataOutputStream(vNuevoSocketCliente.getOutputStream());
                        vOutputStream.writeUTF(Boolean.toString(false));
                        this.bitacora.append("\nError during the transfer");
                    }
                    vOutputStream.close();
                    vInputStream.close();
                    vNuevoSocketCliente.close();
                    this.bitacora.append("\nThe connection has been closed");
                    this.bitacora.append("\n");
                    
                //Withdraw request    
                } else if (accion.equals("NewWithdraw")) { 
                    String user = vInputStream.readUTF();  
                    long account1_id = Long.parseLong(vInputStream.readUTF());
                    long account2_id = Long.parseLong(vInputStream.readUTF());
                    float input = Float.parseFloat(vInputStream.readUTF());
                    this.bitacora.append("\nNew withdraw request by: " + user);
                    DataOutputStream vOutputStream;
                    Boolean estado = initialConection.newWithdraw(TransactionType.WITHDRAW, "Withdraw", account1_id, account2_id, input);
                    if (estado == true) {
                        vOutputStream = new DataOutputStream(vNuevoSocketCliente.getOutputStream());
                        vOutputStream.writeUTF(Boolean.toString(true));
                        this.bitacora.append("\nWithdraw completed");
                    } else {
                        vOutputStream = new DataOutputStream(vNuevoSocketCliente.getOutputStream());
                        vOutputStream.writeUTF(Boolean.toString(false));
                        this.bitacora.append("\nError during the withdraw");
                    }
                    vOutputStream.close();
                    vInputStream.close();
                    vNuevoSocketCliente.close();
                    this.bitacora.append("\nThe connection has been closed");
                    this.bitacora.append("\n");
                    
                //Deposit request    
                } else if (accion.equals("NewDeposit")) { 
                    String user = vInputStream.readUTF();  
                    long account1_id = Long.parseLong(vInputStream.readUTF());
                    long account2_id = Long.parseLong(vInputStream.readUTF());
                    float input = Float.parseFloat(vInputStream.readUTF());
                    this.bitacora.append("\nNew deposit request by: " + user);
                    DataOutputStream vOutputStream;
                    Boolean estado = initialConection.newDeposit(TransactionType.DEPOSIT, "Deposit", account1_id, account2_id, input);
                    if (estado == true) {
                        vOutputStream = new DataOutputStream(vNuevoSocketCliente.getOutputStream());
                        vOutputStream.writeUTF(Boolean.toString(true));
                        this.bitacora.append("\nDeposit completed");
                    } else {
                        vOutputStream = new DataOutputStream(vNuevoSocketCliente.getOutputStream());
                        vOutputStream.writeUTF(Boolean.toString(false));
                        this.bitacora.append("\nError during the deposit");
                    }
                    vOutputStream.close();
                    vInputStream.close();
                    vNuevoSocketCliente.close();
                    this.bitacora.append("\nThe connection has been closed");
                    this.bitacora.append("\n");
                    
                //Informatio request    
                } else if (accion.equals("Information")) { 
                    String user = vInputStream.readUTF();
                    int transactionNumber = Integer.parseInt(vInputStream.readUTF());  
                    this.bitacora.append("\nNew information request by: " + user);
                    DataOutputStream vOutputStream;
                    if (transactionNumber != 0) {
                        vOutputStream = new DataOutputStream(vNuevoSocketCliente.getOutputStream());
                        vOutputStream.writeUTF(Boolean.toString(true));
                        this.bitacora.append("\nInformation completed");
                    } else {
                        vOutputStream = new DataOutputStream(vNuevoSocketCliente.getOutputStream());
                        vOutputStream.writeUTF(Boolean.toString(false));
                        this.bitacora.append("\nError while charging the information");
                    }
                    vOutputStream.close();
                    vInputStream.close();
                    vNuevoSocketCliente.close();
                    this.bitacora.append("\nThe connection has been closed");
                    this.bitacora.append("\n");
                }
                
            }
        } catch (Exception e) {
            this.bitacora.append("\nError ocurred during the conection");
        }
    }
}
