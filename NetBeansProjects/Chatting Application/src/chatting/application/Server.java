package chatting.application;
import javax.swing.*;
import java.awt.*;
public class Server extends JFrame {
    Server(){
        setSize(450,700);
        setLocation(200, 50);   
        getContentPane().setBackground(Color.WHITE);
        setVisible(true);
    }
    public static void main(String[] args){
        new Server();
    }
    
}
