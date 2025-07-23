
package travel.management.system;

import javax.swing.*;
import java.awt.*;

public class Welcomeframe extends JFrame
{


    Welcomeframe()
    {
        setBounds(550, 100, 510, 650);
        getContentPane().setBackground(Color.white);
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/welcome.jpeg"));
        Image i2 = i1.getImage().getScaledInstance(510, 650, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel j10 = new JLabel(i3);
        j10.setBounds(0, 0, 510, 650);
        add(j10);
        
        setVisible(true);
        
         try
        {
           Thread.sleep(1500);
           setVisible(false);
           JOptionPane.showMessageDialog(null, "Login page is Loading...");
           new Login();
        }
        catch(Exception e){}
    }
    
    public static void main(String []args)
    {
        new Welcomeframe();
    }
}
