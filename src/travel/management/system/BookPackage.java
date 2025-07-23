
package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.LineBorder;
import java.sql.*;

public class BookPackage extends JFrame implements ActionListener
{
    String tf1;
    JLabel l1, l4, l5, l6, l7;
    JTextField l3;
    JComboBox c1;
    JButton checkB, BookB, Back;
 
    BookPackage(String tf1)
    {
        this.tf1 = tf1;
        setBounds(250, 120, 1000, 600);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        
        JPanel p1 = new JPanel();
        p1.setBounds(0, 0, 1100, 40);
        p1.setBackground(new Color(0, 0, 102));
        p1.setLayout(null);
        add(p1);
        
        JLabel j0 = new JLabel("BOOK PACKAGE");
        j0.setBounds(370, 0, 1100, 40);
        j0.setFont(new Font("Raleway", Font.BOLD, 30));
        j0.setForeground(Color.ORANGE);
        p1.add(j0);
        
        JLabel j1 = new JLabel("UserName :");
        j1.setBounds(20, 50, 150, 40);
        j1.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j1);
        
        l1 = new JLabel();
        l1.setBounds(180, 50, 200, 40);
        l1.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(l1);
        
        JLabel j2 = new JLabel("Select Package :");
        j2.setBounds(20, 100, 150, 40);
        j2.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j2);
        
        c1 = new JComboBox(new String[] {"Golden package", "Silver package", "Bronze package"});
        c1.setBounds(180, 100, 200, 40);
        c1.setBackground(Color.white);
        c1.setBorder(BorderFactory.createLineBorder(Color.black));
        c1.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        add(c1);
        
        JLabel j3 = new JLabel("Total Persons :");
        j3.setBounds(20, 150, 150, 40);
        j3.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j3);
        
        l3 = new JTextField("1");
        l3.setBounds(180, 150, 200, 30);
        l3.setFont(new Font("Times New Roman", Font.BOLD, 20));
        l3.setBorder(BorderFactory.createLineBorder(Color.black));
        add(l3);
        
        JLabel j4 = new JLabel("Id :");
        j4.setBounds(20, 200, 100, 40);
        j4.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j4);
        
        l4 = new JLabel();
        l4.setBounds(180, 200, 200, 40);
        l4.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(l4);
        
        JLabel j5 = new JLabel("IdNumber :");
        j5.setBounds(20, 250, 150, 40);
        j5.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j5);
        
        l5 = new JLabel();
        l5.setBounds(180, 250, 200, 40);
        l5.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(l5);
        JLabel j6 = new JLabel("PhoneNumber :");
        j6.setBounds(20, 300, 150, 40);
        j6.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j6);
        
        l6 = new JLabel();
        l6.setBounds(180, 300, 200, 40);
        l6.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(l6);
        
        JLabel j7 = new JLabel("Total Price");
        j7.setBounds(20, 350, 150, 40);
        j7.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j7);
        
        l7 = new JLabel();
        l7.setBounds(180, 350, 200, 40);
        l7.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(l7);
        
        checkB = new JButton("Check Price");
        checkB.setBounds(80, 450, 150, 40);
        checkB.setBackground(new Color(133, 193, 200));
        checkB.setForeground(Color.black);
        checkB.setBorder(new LineBorder(new Color(133, 193, 200)));
        checkB.setFont(new Font("Times New Roman", Font.BOLD, 20));
        checkB.addActionListener(this);
        add(checkB);
        
        BookB = new JButton("Book Package");
        BookB.setBounds(270, 450, 150, 40);
        BookB.setBackground(new Color(133, 193, 200));
        BookB.setForeground(Color.black);
        BookB.setBorder(new LineBorder(new Color(133, 193, 200)));
        BookB.setFont(new Font("Times New Roman", Font.BOLD, 20));
        BookB.addActionListener(this);
        add(BookB);
        
        Back = new JButton("Back");
        Back.setBounds(450, 450, 150, 40);
        Back.setBackground(new Color(133, 193, 200));
        Back.setForeground(Color.black);
        Back.setBorder(new LineBorder(new Color(133, 193, 200)));
        Back.setFont(new Font("Times New Roman", Font.BOLD, 20));
        Back.addActionListener(this);
        add(Back);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/bookpackage.jpg"));
        Image i2 = i1.getImage().getScaledInstance(500, 330, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel j10 = new JLabel(i3);
        j10.setBounds(450, 60, 500, 330);
        add(j10);
        
        setVisible(true);
        
        try
        {
            Conn c = new Conn();
            String Q = "select * from customer where username = '"+tf1+"'";
            ResultSet rs = c.s.executeQuery(Q);
            while(rs.next())
            {
                l1.setText(rs.getString("username"));
                l4.setText(rs.getString("Id"));
                l5.setText(rs.getString("number"));
                l6.setText(rs.getString("Phone"));
            }
            rs.close();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
    
    public void actionPerformed (ActionEvent ae)
    {
        if(ae.getSource() == checkB)
        {
            String pack = (String) c1.getSelectedItem();
            int cost = 0;
            if(pack.equals("Golden package"))
            {
                cost += 19999;
            }
            else if(pack.equals("Silver package"))
            {
                 cost += 15999;
            }
            else
            {
                 cost += 12999;
            }
            int person = Integer.parseInt(l3.getText());
            cost *= person;
            l7.setText("Rs " + cost + " /-");
        }
        else if(ae.getSource() == BookB)
        {
             try
                {
                    Conn c = new Conn();
                    String query = "insert into bookpackage values('"+l1.getText()+"', '"+c1.getSelectedItem()+"', '"+l3.getText()+"', '"+l4.getText()+"', '"+l5.getText()+"', '"+l6.getText()+"', '"+l7.getText()+"')";
                    c.s.executeUpdate(query);
                
                    JOptionPane.showMessageDialog(null, "Package Successfully Booked!");
                
                    setVisible(false);
                }
                catch(Exception e)
                {
                    e.printStackTrace();
                }
        }
        else
        {
            setVisible(false);
            new Dashboard(tf1);
        }
    }
   
    public static void main(String []args)
    {
        new BookPackage("");
    }
}
