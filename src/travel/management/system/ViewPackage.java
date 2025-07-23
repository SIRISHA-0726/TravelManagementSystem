
package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import javax.swing.border.LineBorder;

public class ViewPackage extends JFrame implements ActionListener
{
    String tf1;
    JLabel l1, l2, l3, l4, l5, l6, l7;
    JButton b2;
    
    ViewPackage(String tf1)
    {
        this.tf1 = tf1;
        setBounds(310, 150, 900, 600);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JPanel p1 = new JPanel();
        p1.setBounds(0, 0, 900, 40); 
        p1.setBackground(new Color(0, 0, 102));
        p1.setLayout(null);
        add(p1);
        
        JLabel j0 = new JLabel("View Package");
        j0.setBounds(310, 0, 700, 40);
        j0.setFont(new Font("Raleway", Font.BOLD, 30));
        j0.setForeground(Color.ORANGE);
        p1.add(j0);
        
        JLabel j1 = new JLabel("UserName :");
        j1.setBounds(15, 45, 150, 40);
        j1.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j1);
        
        l1 = new JLabel();
        l1.setBounds(180, 45, 150, 40);
        l1.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(l1);
        
        JLabel j4 = new JLabel("Package Booked :");
        j4.setBounds(15, 90, 200, 40);
        j4.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j4);
        
        l4 = new JLabel();
        l4.setBounds(180, 90, 150, 40);
        l4.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(l4);
        
        JLabel j5 = new JLabel("No. Of Persons :");
        j5.setBounds(15, 135, 150, 40);
        j5.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j5);
        
        l5 = new JLabel();
        l5.setBounds(180, 135, 150, 40);
        l5.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(l5);
        
        JLabel j2 = new JLabel("Id :");
        j2.setBounds(15, 180, 150, 40);
        j2.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j2);
        
        l2 = new JLabel();
        l2.setBounds(180, 180, 150, 40);
        l2.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(l2);
        
        JLabel j3 = new JLabel("IDNumber :");
        j3.setBounds(15, 225, 150, 40);
        j3.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j3);
        
        l3 = new JLabel();
        l3.setBounds(180, 225, 150, 40);
        l3.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(l3);
        JLabel j6 = new JLabel("Phone Number :");
        j6.setBounds(15, 270, 150, 40);
        j6.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j6);
        
        l6 = new JLabel();
        l6.setBounds(180, 270, 150, 40);
        l6.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(l6);
        
        JLabel j7 = new JLabel("Price :");
        j7.setBounds(15, 315, 150, 40);
        j7.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j7);
        
        l7 = new JLabel();
        l7.setBounds(180, 315, 250, 40);
        l7.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(l7);
        
       
        b2 = new JButton("Back");
        b2.setBounds(350, 450, 100, 40);
        b2.setBackground(new Color(133, 193, 200));
        b2.setForeground(Color.black);
        b2.setBorder(new LineBorder(new Color(133, 193, 200)));
        b2.setFont(new Font("Tohma", Font.BOLD, 20));
        b2.addActionListener(this);
        add(b2);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/bookpackage.jpg"));
        Image i2 = i1.getImage().getScaledInstance(450, 350, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel j10 = new JLabel(i3);
        j10.setBounds(450, 40, 450, 350); 
        add(j10);
   
        try
        {
            Conn c = new Conn();
            String Q = "select * from bookpackage where username = '"+tf1+"'";
            ResultSet rs = c.s.executeQuery(Q);
            while(rs.next())
            {
                l1.setText(rs.getString("username"));
                l2.setText(rs.getString("id"));
                l3.setText(rs.getString("number"));
                l4.setText(rs.getString("package"));
                l5.setText(rs.getString("persons"));
                l6.setText(rs.getString("phone"));
                l7.setText(rs.getString("price"));
             
            }
            rs.close();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        setVisible(true);
    }
    
    public void actionPerformed (ActionEvent ae)
    {
        if(ae.getSource() == b2)
        {
            new Dashboard(tf1);
        }
    }
    public static void main(String []args)
    {
        new ViewPackage("sirisha");
    }
}
