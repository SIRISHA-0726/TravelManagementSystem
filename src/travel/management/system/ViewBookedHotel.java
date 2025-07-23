/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package travel.management.system;


import java.awt.*;


import java.awt.Font;
import java.awt.Image;
import java.sql.*;	
import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.border.LineBorder;


public class ViewBookedHotel extends JFrame implements ActionListener
{
    String tf1;
    JLabel l1, l2, l3, l4, l5, l6, l7, l8, l9, l10;
    JButton b2;
    
    ViewBookedHotel(String tf1)
    {
        this.tf1 = tf1;
        setBounds(400, 100, 910, 600);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JPanel p1 = new JPanel();
        p1.setBounds(0, 0, 900, 40); 
        p1.setBackground(new Color(0, 0, 102));
        p1.setLayout(null);
        add(p1);
        
        JLabel j0 = new JLabel("View Booked Hotel");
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
        
        JLabel j4 = new JLabel("Hotel Booked :");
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
        
        JLabel j8 = new JLabel("No. Of Days :");
        j8.setBounds(15, 180, 150, 40);
        j8.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j8);
        
        l8 = new JLabel();
        l8.setBounds(180, 180, 150, 40);
        l8.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(l8);
        
        JLabel j9 = new JLabel("Ac/Non Ac :");
        j9.setBounds(15, 220, 150, 40);
        j9.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j9);
        
        l9 = new JLabel();
        l9.setBounds(180, 220, 150, 40);
        l9.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(l9);
        
        JLabel j10 = new JLabel("Food Included :");
        j10.setBounds(15, 260, 150, 40);
        j10.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j10);
        
        l10 = new JLabel();
        l10.setBounds(180, 260, 150, 40);
        l10.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(l10);
        
        JLabel j2 = new JLabel("Id :");
        j2.setBounds(15, 300, 150, 40);
        j2.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j2);
        
        l2 = new JLabel();
        l2.setBounds(180, 300, 150, 40);
        l2.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(l2);
        
        JLabel j3 = new JLabel("IDNumber :");
        j3.setBounds(15, 340, 150, 40);
        j3.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j3);
        
        l3 = new JLabel();
        l3.setBounds(180, 340, 150, 40);
        l3.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(l3);
        
        JLabel j6 = new JLabel("Phone Number :");
        j6.setBounds(15, 380, 150, 40);
        j6.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j6);
        
        l6 = new JLabel();
        l6.setBounds(180, 380, 150, 40);
        l6.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(l6);
        
        JLabel j7 = new JLabel("Price :");
        j7.setBounds(15, 420, 150, 40);
        j7.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j7);
        
        l7 = new JLabel();
        l7.setBounds(180, 420, 250, 40);
        l7.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(l7);
        
       
        b2 = new JButton("Back");
        b2.setBounds(350, 500, 100, 40);
        b2.setBackground(new Color(133, 193, 200));
        b2.setForeground(Color.black);
        b2.setBorder(new LineBorder(new Color(133, 193, 200)));
        b2.setFont(new Font("Tohma", Font.BOLD, 20));
        b2.addActionListener(this);
        add(b2);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/bookedDetails.jpg"));
        Image i2 = i1.getImage().getScaledInstance(450, 350, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel j14 = new JLabel(i3);
        j14.setBounds(450, 60, 450, 350); 
        add(j14);
   
        try
        {
            Conn c = new Conn();
            String Q = "select * from bookhotel where username = '"+tf1+"'";
            ResultSet rs = c.s.executeQuery(Q);
            while(rs.next())
            {
                l1.setText(rs.getString("username"));
                l2.setText(rs.getString("id"));
                l3.setText(rs.getString("number"));
                l4.setText(rs.getString("name"));
                l8.setText(rs.getString("days"));
                l9.setText(rs.getString("ac"));
                l10.setText(rs.getString("food"));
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
        new ViewBookedHotel(" ");
    }
}
