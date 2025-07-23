
package travel.management.system;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.event.*;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener
{
    JButton b1,b2,b3;
    JTextField tf1,tf2;
    Login()
    {
        setSize(900, 500);
        setLocation(300, 200);
        setLayout(null);
        
        JPanel p1 = new JPanel();
        p1.setBackground(Color.CYAN);
        p1.setBounds(0, 0, 400, 500);
        p1.setLayout(null);
        add(p1);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/login.png"));
        Image i2 = i1.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(100, 120, 200, 200);
        p1.add(image);
        
        JPanel p2 = new JPanel();
        p2.setBackground(Color.WHITE);
        p2.setBounds(400, 0, 500, 500);
        p2.setLayout(null);
        add(p2);
        
        JLabel j1 = new JLabel("UserName : ");
        j1.setBounds(60, 20, 200, 30);
        j1.setFont(new Font("SAN SERIF", Font.PLAIN,20));
        p2.add(j1);
                
        tf1 = new JTextField();
        tf1.setBounds(60, 60, 300, 30);
        tf1.setBorder(BorderFactory.createEmptyBorder());
        tf1.setBackground(new Color(123, 193, 130));
        p2.add(tf1);
        
        JLabel j2 = new JLabel("Password : ");
        j2.setBounds(60, 110, 200, 30);
        j2.setFont(new Font("SAN SERIF", Font.PLAIN,20));
        p2.add(j2);
                
        tf2 = new JTextField();
        tf2.setBounds(60, 150, 300, 30);
        tf2.setBorder(BorderFactory.createEmptyBorder());
        tf2.setBackground(new Color(123, 193, 130));
        p2.add(tf2);
        
        b1 = new JButton("Login");
        b1.setBounds(60, 220, 100, 30);
        b1.setBackground(new Color(133, 193, 233));
        b1.setBorder(new LineBorder(new Color(133, 193, 233)));
        b1.addActionListener(this);
        p2.add(b1);
        
        b2 = new JButton("SignUp");
        b2.setBounds(250, 220, 100, 30);
        b2.setBackground(new Color(133, 193, 233));
        b2.setBorder(new LineBorder(new Color(133, 193, 233)));
        b2.addActionListener(this);
        p2.add(b2);
        
        b3 = new JButton("ForgotPassword");
        b3.setBounds(130, 280, 150, 30);
        b3.setBackground(new Color(133, 193, 233));
        b3.setBorder(new LineBorder(new Color(133, 193, 233)));
        b3.addActionListener(this);
        p2.add(b3);
        
        JLabel j3 = new JLabel("Trouble in Login... ");
        j3.setBounds(140, 310, 250, 30);
        j3.setFont(new Font("SAN SERIF", Font.PLAIN,15));
        j3.setForeground(Color.red);
        p2.add(j3);
        
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource() == b1)
        {
            try
                {
                    String username = tf1.getText();
                    String q = "select * from account where username = '"+username+"' and  password= '"+tf2.getText()+"'";
                    Conn c = new Conn();
                    
                    ResultSet rs = c.s.executeQuery(q);
                    if(rs.next())
                    {
                        setVisible(false);
                        new Loading(username);
                    }
                    else
                    {
                        JOptionPane.showMessageDialog(null, "Incorrect UserName and Password");
                        int response = JOptionPane.showConfirmDialog(null, "Do you want to create an Account?");
                        if (response == JOptionPane.YES_OPTION) 
                        {
                            JOptionPane.showMessageDialog(null, "Click on SignUp button to create an account.");
                        }
                        else if (response == JOptionPane.NO_OPTION) 
                        {
                            JOptionPane.showMessageDialog(null, "You chose not to create an account.");
                            setVisible(false);
                        }
                    }
                }
                catch(Exception e)
                {
                    e.printStackTrace();
                }
        }
        else if(ae.getSource() == b2)
        {
            setVisible(false);
            new SignUp();
        }
        else
        {
            setVisible(false);
            new ForgotPassword();
        }
    }
    
    public static void main(String args[])
    {
        new Login();
    }
}
