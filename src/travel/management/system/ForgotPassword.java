
package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.LineBorder;
import java.sql.*;



public class ForgotPassword extends JFrame implements ActionListener
{
    JButton b2,b3,b4;
    JTextField tf1,tf2,tf3,tf4,tf5;
    ForgotPassword()
    {
        setBounds(300, 200, 1000, 500);
        setLayout(null);    
        getContentPane().setBackground(Color.WHITE);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/forgotpassword.jpg"));
        Image i2 = i1.getImage().getScaledInstance(250, 250, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l1 = new JLabel(i3);
        l1.setBounds(700, 100, 250, 250);
        add(l1);
        
        JPanel p1 = new JPanel();
        p1.setLayout(null);
        p1.setBounds(20, 30, 630, 400);
        add(p1);
        
        JLabel j1 = new JLabel("Username :");
        j1.setBounds(20, 20, 150, 30);
        j1.setFont(new Font("SAN SERIF", Font.BOLD, 20));
        p1.add(j1);
        
        tf1 = new JTextField();
        tf1.setBounds(220, 20, 250, 30);
        tf1.setBorder(BorderFactory.createEmptyBorder());
        tf1.setBackground(Color.WHITE);
        p1.add(tf1);
        
        b2 = new JButton("Search");
        b2.setBounds(500, 20, 100, 30);
        b2.setBackground(new Color(133, 193, 200));
        b2.setFont(new Font("Times New Roman", Font.HANGING_BASELINE,20));
        b2.setForeground(Color.black);
        b2.setBorder(new LineBorder(new Color(133, 193, 200)));
        b2.addActionListener(this);
        p1.add(b2);
        
        JLabel j2 = new JLabel("Name :");
        j2.setBounds(20, 70, 100, 30);
        j2.setFont(new Font("SAN SERIF", Font.BOLD, 20));
        p1.add(j2);
        
        tf2 = new JTextField();
        tf2.setBounds(220, 70, 250, 30);
        tf2.setBorder(BorderFactory.createEmptyBorder());
        tf2.setBackground(Color.WHITE);
        p1.add(tf2);
        
        JLabel j3 = new JLabel("Security Question :");
        j3.setBounds(20, 120, 250, 30);
        j3.setFont(new Font("SAN SERIF", Font.BOLD, 20));
        p1.add(j3);
        
        tf3 = new JTextField();
        tf3.setBounds(220, 120, 250, 30);
        tf3.setBorder(BorderFactory.createEmptyBorder());
        tf3.setBackground(Color.WHITE);
        p1.add(tf3);
        
        JLabel j4 = new JLabel("Answer :");
        j4.setBounds(20, 170, 150, 30);
        j4.setFont(new Font("SAN SERIF", Font.BOLD, 20));
        p1.add(j4);
        
        tf4 = new JTextField();
        tf4.setBounds(220, 170, 250, 30);
        tf4.setBorder(BorderFactory.createEmptyBorder());
        tf4.setBackground(Color.WHITE);
        p1.add(tf4);
        
        b3 = new JButton("Retrive");
        b3.setBounds(500, 170, 100, 30);
        b3.setBackground(new Color(133, 193, 200));
        b3.setFont(new Font("Times New Roman", Font.HANGING_BASELINE,20));
        b3.setForeground(Color.black);
        b3.setBorder(new LineBorder(new Color(133, 193, 200)));
        b3.addActionListener(this);
        p1.add(b3);
        
        JLabel j5 = new JLabel("Password :");
        j5.setBounds(20, 220, 150, 30);
        j5.setFont(new Font("SAN SERIF", Font.BOLD, 20));
        p1.add(j5);
        
        tf5 = new JTextField();
        tf5.setBounds(220, 220, 250, 30);
        tf5.setBorder(BorderFactory.createEmptyBorder());
        tf5.setBackground(Color.WHITE);
        p1.add(tf5);
        
        b4 = new JButton("Back");
        b4.setBounds(270, 300, 100, 30);
        b4.setBackground(new Color(133, 193, 200));
        b4.setFont(new Font("Times New Roman", Font.HANGING_BASELINE,20));
        b4.setForeground(Color.black);
        b4.setBorder(new LineBorder(new Color(133, 193, 200)));
        b4.addActionListener(this);
        p1.add(b4);
        
        setVisible(true);
    }
    
     public void actionPerformed (ActionEvent ae)
    {
            if(ae.getSource() == b2)
            {
                try
                {
                    String q = "select * from account where username = '"+tf1.getText()+"'";
                    Conn c = new Conn();
                    
                    ResultSet rs = c.s.executeQuery(q);
                    if(rs.next())
                    {   
                           tf2.setText(rs.getString("name"));
                           tf3.setText(rs.getString("security"));
                    }
                    else
                    {
                        JOptionPane.showMessageDialog(null, "Incorrect UserName");
                        setVisible(false);
                        new ForgotPassword();
                    }
                }
                catch(Exception e)
                {
                    e.printStackTrace();
                }
            }
            else if(ae.getSource() == b3)
            {
                try
                {
                    String q = "select * from account where answer = '"+tf4.getText()+"' AND username = '"+tf1.getText()+"'";
                    Conn c = new Conn();
                    
                    ResultSet rs = c.s.executeQuery(q);
                    if(rs.next())
                    {
                        
                                tf5.setText(rs.getString("password"));
                    }
                    else
                    {
                        JOptionPane.showMessageDialog(null, "Incorrect Answer");
                        tf4.setText("");
                    }
                }   
                catch(Exception e)
                {
                    e.printStackTrace();
                }
            }
            else
            {
                setVisible(false);
                new Login();
            }
    }
    
    public static void main(String []args)
    {
        new ForgotPassword();
    }
}
