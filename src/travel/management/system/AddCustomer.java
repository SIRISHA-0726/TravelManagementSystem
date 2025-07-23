
package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.LineBorder;
import java.sql.*;


public class AddCustomer extends JFrame implements ActionListener
{
    JLabel l1,l2;
    JComboBox c1;
    JTextField t1, t2, t3, t4, t5;
    JRadioButton Rmale,Rfemale;
    JButton b1,b2;
    String tf1;
    
    AddCustomer(String tf1)
    {
        this.tf1 = tf1;
        setBounds(250, 150, 950, 600);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        
        JPanel p1 = new JPanel();
        p1.setBounds(0, 0, 950, 40);
        p1.setBackground(new Color(0, 0, 102));
        p1.setLayout(null);
        add(p1);
        
        JLabel j0 = new JLabel("Add Personal Details");
        j0.setBounds(290, 0, 700, 40);
        j0.setFont(new Font("Raleway", Font.BOLD, 30));
        j0.setForeground(Color.orange);
        p1.add(j0);
        
        JLabel j1 = new JLabel("UserName :");
        j1.setBounds(40, 50, 150, 40);
        j1.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j1);
        
        l1 = new JLabel();
        l1.setBounds(170, 50, 200, 40);
        l1.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(l1);

        JLabel j2 = new JLabel("Id :");
        j2.setBounds(40, 100, 100, 40);
        j2.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j2); 
        
        c1 = new JComboBox(new String[] {"Passport", "Aadhar Card", "Pan Card", "Ration Card"});
        c1.setBounds(170, 101, 150, 30);
        c1.setBackground(Color.white);
        c1.setBorder(BorderFactory.createLineBorder(Color.black));
        c1.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        add(c1);
        
        JLabel j3 = new JLabel("IdNumber :");
        j3.setBounds(40, 150, 120, 40);
        j3.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j3);
        
        t1 = new JTextField();
        t1.setBounds(170, 150, 150, 30);
        t1.setBorder(BorderFactory.createLineBorder(Color.black));
        add(t1);
        
        JLabel j4 = new JLabel("Name :");
        j4.setBounds(40, 200, 100, 40);
        j4.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j4);
        
        l2 = new JLabel();
        l2.setBounds(170, 200, 200, 40);
        l2.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(l2);
        
        JLabel j5 = new JLabel("Gender :");
        j5.setBounds(40, 250, 100, 40);
        j5.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j5);
        
        Rmale = new JRadioButton("Male");
        Rmale.setBounds(170, 250, 90, 40);
        Rmale.setBackground(Color.WHITE);
        add(Rmale);
        
        Rfemale = new JRadioButton("Female");
        Rfemale.setBounds(260, 250, 90, 40);
        Rfemale.setBackground(Color.WHITE);
        add(Rfemale);
        
        ButtonGroup bg = new ButtonGroup();
        bg.add(Rmale);
        bg.add(Rfemale);
        
        JLabel j6 = new JLabel("Country :");
        j6.setBounds(40, 300, 100, 40);
        j6.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j6);
        
        t2 = new JTextField();
        t2.setBounds(170, 300, 150, 30);
        t2.setBorder(BorderFactory.createLineBorder(Color.black));
        add(t2);
        
        JLabel j7 = new JLabel("Address :");
        j7.setBounds(40, 350, 100, 40);
        j7.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j7);
        
        t3 = new JTextField();
        t3.setBounds(170, 350, 250, 30);
        t3.setBorder(BorderFactory.createLineBorder(Color.black));
        add(t3);
        
        JLabel j8 = new JLabel("PhoneNo. :");
        j8.setBounds(40, 400, 100, 40);
        j8.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j8);
        
        t4 = new JTextField();
        t4.setBounds(170, 400, 150, 30);
        t4.setBorder(BorderFactory.createLineBorder(Color.black));
        add(t4);
        
        JLabel j9 = new JLabel("Email :");
        j9.setBounds(40, 450, 100, 40);
        j9.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j9);
        
        t5 = new JTextField();
        t5.setBounds(170, 450, 150, 30);
        t5.setBorder(BorderFactory.createLineBorder(Color.black));
        add(t5);
        
        b1 = new JButton("Add");
        b1.setBounds(50, 500, 90, 40);
        b1.setBackground(new Color(133, 193, 200));
        b1.setForeground(Color.black);
        b1.setBorder(new LineBorder(new Color(133, 193, 200)));
        b1.setFont(new Font("Times New Roman", Font.BOLD, 20));
        b1.addActionListener(this);
        add(b1);
        
        b2 = new JButton("Back");
        b2.setBounds(200, 500, 90, 40);
        b2.setBackground(new Color(133, 193, 200));
        b2.setForeground(Color.black);
        b2.setBorder(new LineBorder(new Color(133, 193, 200)));
        b2.setFont(new Font("Times New Roman", Font.BOLD, 20));
        b2.addActionListener(this);
        add(b2);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/newcustomer.jpg"));
        Image i2 = i1.getImage().getScaledInstance(450, 640, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel j10 = new JLabel(i3);
        j10.setBounds(450, 20, 450, 550);
        add(j10);
        
        try
        {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from account where username = '"+tf1+"'");
            while(rs.next())
            {
                l1.setText(rs.getString("username"));
                l2.setText(rs.getString("name"));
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
        if(ae.getSource() == b1)
        {
            
            String un = l1.getText();
            String n = l2.getText();
            String id = (String) c1.getSelectedItem();
            String num = t1.getText();
            String gender = null;
            if(Rmale.isSelected())
            {
                gender = "Male";
            }
            else
            {
                gender = "Female";
            }
            String country = t2.getText();
            String address = t3.getText();
            String phno = t4.getText();
            String mail = t5.getText();
            
            if(un.isEmpty() || n.isEmpty() || id.isEmpty() || num.isEmpty()  || (Rfemale.isSelected() && Rmale.isSelected()) || country.isEmpty() || address.isEmpty() || phno.isEmpty() || mail.isEmpty())
            {
                JOptionPane.showMessageDialog(null, "Please enter all values.");
            }
            else
            {
                try
                {
                    Conn c = new Conn();
                    String query = "insert into customer values('"+un+"', '"+id+"', '"+num+"', '"+gender+"', '"+n+"', '"+country+"', '"+address+"', '"+phno+"', '"+mail+"')";
                    c.s.executeUpdate(query);
                
                    JOptionPane.showMessageDialog(null, "Customer Details are Added Successfully!");
                
                    setVisible(false);
                    new Dashboard(un);
                }
                catch(Exception e)
                {
                    e.printStackTrace();
                }
            }
        }
        else
        {
            setVisible(false);
        }
    }
    
    public static void main(String []args)
    {
        new AddCustomer("");
    }
}
