
package travel.management.system;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;


public class DeleteDetails extends JFrame implements ActionListener
{
    String tf1;
    JLabel l1, l2, l3, l4, l5, l6, l7, l8, l9;
    JButton b2;
    
    DeleteDetails(String tf1)
    {
        this.tf1 = tf1;
        setBounds(350, 150, 900, 600);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JPanel p1 = new JPanel();
        p1.setBounds(0, 0, 900, 40); 
        p1.setBackground(new Color(0, 0, 102));
        p1.setLayout(null);
        add(p1);
        
        JLabel j0 = new JLabel("Details ");
        j0.setBounds(380, 0, 700, 40);
        j0.setFont(new Font("Raleway", Font.BOLD, 30));
        j0.setForeground(Color.ORANGE);
        p1.add(j0);
        
        JLabel j1 = new JLabel("UserName :");
        j1.setBounds(20, 50, 150, 40);
        j1.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j1);
        
        l1 = new JLabel();
        l1.setBounds(180, 50, 150, 40);
        l1.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(l1);
        
        JLabel j2 = new JLabel("Id :");
        j2.setBounds(20, 100, 150, 40);
        j2.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j2);
        
        l2 = new JLabel();
        l2.setBounds(180, 100, 150, 40);
        l2.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(l2);
        
        JLabel j3 = new JLabel("Number :");
        j3.setBounds(20, 150, 150, 40);
        j3.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j3);
        
        l3 = new JLabel();
        l3.setBounds(180, 150, 150, 40);
        l3.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(l3);
        
        JLabel j4 = new JLabel("Name :");
        j4.setBounds(20, 200, 150, 40);
        j4.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j4);
        
        l4 = new JLabel();
        l4.setBounds(180, 200, 150, 40);
        l4.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(l4);
        
        JLabel j5 = new JLabel("Gender :");
        j5.setBounds(20, 250, 150, 40);
        j5.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j5);
        
        l5 = new JLabel();
        l5.setBounds(180, 250, 150, 40);
        l5.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(l5);
        
        JLabel j6 = new JLabel("Country :");
        j6.setBounds(450, 50, 150, 40);
        j6.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j6);
        
        l6 = new JLabel();
        l6.setBounds(630, 50, 150, 40);
        l6.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(l6);
        
        JLabel j7 = new JLabel("Address :");
        j7.setBounds(450, 100, 150, 40);
        j7.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j7);
        
        l7 = new JLabel();
        l7.setBounds(630, 100, 250, 40);
        l7.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(l7);
        
        JLabel j8 = new JLabel("PhoneNumber :");
        j8.setBounds(450, 150, 150, 40);
        j8.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j8);
        
        l8 = new JLabel();
        l8.setBounds(630, 150, 150, 40);
        l8.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(l8);
        
        JLabel j9 = new JLabel("Email :");
        j9.setBounds(450, 200, 150, 40);
        j9.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(j9);
        
        l9 = new JLabel();
        l9.setBounds(630, 200, 150, 40);
        l9.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(l9);
        
        b2 = new JButton("Delete");
        b2.setBounds(390, 300, 100, 40);
        b2.setBackground(new Color(133, 193, 200));
        b2.setForeground(Color.black);
        b2.setBorder(new LineBorder(new Color(133, 193, 200)));
        b2.setFont(new Font("Tohma", Font.BOLD, 20));
        b2.addActionListener(this);
        add(b2);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/viewall.jpg"));
        Image i2 = i1.getImage().getScaledInstance(625, 205, Image.SCALE_REPLICATE);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel j10 = new JLabel(i3);
        j10.setBounds(0, 350, 625, 200); 
        add(j10);
        
        ImageIcon i4 = new ImageIcon(ClassLoader.getSystemResource("icons/viewall.jpg"));
        Image i5 = i4.getImage().getScaledInstance(625, 205, Image.SCALE_REPLICATE);
        ImageIcon i6 = new ImageIcon(i5);
        JLabel j11 = new JLabel(i6);
        j11.setBounds(623, 350, 625, 200); 
        add(j11);

        
        setVisible(true);
    }
    
    public void actionPerformed (ActionEvent ae)
    {
        if(ae.getSource() == b2)
        {
           try
           {
               Conn c = new Conn();
               int rowsAffected = 0;
               rowsAffected += c.s.executeUpdate("DELETE FROM account WHERE username = '"+tf1+"'");
               rowsAffected += c.s.executeUpdate("DELETE FROM customer WHERE username = '"+tf1+"'");
               rowsAffected += c.s.executeUpdate("DELETE FROM bookpackage WHERE username = '"+tf1+"'");
               rowsAffected += c.s.executeUpdate("DELETE FROM bookhotel WHERE username = '"+tf1+"'");

               if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(null, "Data deleted successfully!");
                    System.exit(0);
               } else {
                    JOptionPane.showMessageDialog(null, "No data found to delete.");
               }

           }
           catch(Exception e)
           {
                e.printStackTrace();
           }
        }
    }
    public static void main(String []args)
    {
        new DeleteDetails(" ");
    }
}


