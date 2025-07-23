package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.LineBorder;
import java.sql.*;

public class BookHotel extends JFrame implements ActionListener
{
    String tf1;
    JLabel l1, l4, l5, l6, l7;
    JTextField l3, l8;
    Choice c1;
    JComboBox<String> c2, c3;
    JButton checkB, BookB, Back;

    BookHotel(String tf1)
    {
        this.tf1 = tf1;
        setBounds(250, 90, 1100, 700);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JPanel p1 = new JPanel();
        p1.setBounds(0, 0, 1100, 40);
        p1.setBackground(new Color(0, 0, 102));
        p1.setLayout(null);
        add(p1);

        JLabel j0 = new JLabel("BOOK HOTEL");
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

        JLabel j2 = new JLabel("Select Hotel :");
        j2.setBounds(20, 100, 150, 40);
        j2.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j2);

        c1 = new Choice();
        c1.setBounds(180, 100, 200, 40);
        c1.setBackground(Color.white);
        c1.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        add(c1);

        try
        {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from hotel;");
            while(rs.next())
            {
                 c1.add(rs.getString("name"));
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }

        JLabel j3 = new JLabel("Total Persons :");
        j3.setBounds(20, 150, 150, 40);
        j3.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j3);

        l3 = new JTextField("1");
        l3.setBounds(180, 150, 150, 30);
        l3.setFont(new Font("Times New Roman", Font.BOLD, 20));
        l3.setBorder(BorderFactory.createLineBorder(Color.black));
        add(l3);

        JLabel j8 = new JLabel("No. Of Days :");
        j8.setBounds(20, 200, 150, 40);
        j8.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j8);

        l8 = new JTextField("1");
        l8.setBounds(180, 200, 200, 30);
        l8.setFont(new Font("Times New Roman", Font.BOLD, 20));
        l8.setBorder(BorderFactory.createLineBorder(Color.black));
        add(l8);

        JLabel j9 = new JLabel("AC / NON-AC:");
        j9.setBounds(20, 250, 150, 40);
        j9.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j9);

        c2 = new JComboBox<>(new String[] {"Ac" , "Non-ac"});
        c2.setBounds(180, 250, 200, 30);
        c2.setBackground(Color.white);
        c2.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        add(c2);

        JLabel j10 = new JLabel("Food Included :");
        j10.setBounds(20, 300, 150, 40);
        j10.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j10);

        c3 = new JComboBox<>(new String[] {"Yes" , "No"});
        c3.setBounds(180, 300, 200, 30);
        c3.setBackground(Color.white);
        c3.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        add(c3);

        JLabel j4 = new JLabel("Id :");
        j4.setBounds(20, 350, 100, 40);
        j4.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j4);

        l4 = new JLabel();
        l4.setBounds(180, 350, 200, 40);
        l4.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(l4);

        JLabel j5 = new JLabel("IdNumber :");
        j5.setBounds(20, 400, 150, 40);
        j5.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j5);

        l5 = new JLabel();
        l5.setBounds(180, 400, 200, 40);
        l5.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(l5);

        JLabel j6 = new JLabel("PhoneNumber :");
        j6.setBounds(20, 450, 150, 40);
        j6.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j6);

        l6 = new JLabel();
        l6.setBounds(180, 450, 200, 40);
        l6.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(l6);

        JLabel j7 = new JLabel("Total Price :");
        j7.setBounds(20, 500, 150, 40);
        j7.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j7);

        l7 = new JLabel();
        l7.setBounds(180, 500, 200, 40);
        l7.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(l7);

        checkB = new JButton("Check Price");
        checkB.setBounds(80, 580, 150, 40);
        checkB.setBackground(new Color(133, 193, 200));
        checkB.setForeground(Color.black);
        checkB.setBorder(new LineBorder(new Color(133, 193, 200)));
        checkB.setFont(new Font("Times New Roman", Font.BOLD, 20));
        checkB.addActionListener(this);
        add(checkB);

        BookB = new JButton("Book Hotel");
        BookB.setBounds(270, 580, 150, 40);
        BookB.setBackground(new Color(133, 193, 200));
        BookB.setForeground(Color.black);
        BookB.setBorder(new LineBorder(new Color(133, 193, 200)));
        BookB.setFont(new Font("Times New Roman", Font.BOLD, 20));
        BookB.addActionListener(this);
        add(BookB);

        Back = new JButton("Back");
        Back.setBounds(450, 580, 150, 40);
        Back.setBackground(new Color(133, 193, 200));
        Back.setForeground(Color.black);
        Back.setBorder(new LineBorder(new Color(133, 193, 200)));
        Back.setFont(new Font("Times New Roman", Font.BOLD, 20));
        Back.addActionListener(this);
        add(Back);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/book.jpg"));
        Image i2 = i1.getImage().getScaledInstance(550, 350, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel j11 = new JLabel(i3);
        j11.setBounds(510, 60, 550, 350);
        add(j11);

        setVisible(true);

        try
        {
            Conn c = new Conn();
            String Q = "select * from customer where username = '"+tf1+"'";
            ResultSet r = c.s.executeQuery(Q);
            while(r.next())
            {
                l1.setText(r.getString("username"));
                l4.setText(r.getString("id"));
                l5.setText(r.getString("number"));
                l6.setText(r.getString("phone"));
            }
            r.close();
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
            try
            {
                Conn c = new Conn();
                ResultSet rs = c.s.executeQuery("select * from hotel where name = '"+c1.getSelectedItem()+"'");
                if(rs.next())
                {
                    int cost = Integer.parseInt(rs.getString("costperperson"));
                    int food = Integer.parseInt(rs.getString("foodincluded"));
                    int ac = Integer.parseInt(rs.getString("acroom"));

                    int persons = Integer.parseInt(l3.getText());
                    int days = Integer.parseInt(l8.getText());
                    String acChoice = (String) c2.getSelectedItem();
                    String foodChoice = (String) c3.getSelectedItem();

                    int total = cost * persons * days;
                    if(acChoice.equals("Ac"))
                    {
                        total += ac * persons * days;
                    }
                    if(foodChoice.equals("Yes"))
                    {
                        total += food * persons * days;
                    }

                    l7.setText("Rs " + total + " /-");
                }
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
        }
        else if(ae.getSource() == BookB)
        {
             try
                {
                    Conn c = new Conn();
                    String query = "insert into bookhotel values('"+l1.getText()+"', '"+c1.getSelectedItem()+"', '"+l3.getText()+"', '"+l8.getText()+"', '"+c2.getSelectedItem()+"', '"+c3.getSelectedItem()+"', '"+l4.getText()+"', '"+l5.getText()+"', '"+l6.getText()+"', '"+l7.getText()+"')";
                    c.s.executeUpdate(query);

                    JOptionPane.showMessageDialog(null, "Hotel Successfully Booked!");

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
        new BookHotel(" ");
    }
}
