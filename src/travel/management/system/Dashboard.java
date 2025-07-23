
package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Dashboard extends JFrame implements ActionListener
{
     String tf1;
     JButton b1, b2, b3 , b4, b5, b6, b7, b8, b9, b10, b11, b12, b13, b14, b15;
     
    Dashboard(String tf1)
    {
        this.tf1 = tf1;
        //setBounds(0, 0, 1600, 1000);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(null);
        
        JPanel p1 = new JPanel();
        p1.setBounds(0, 0, 1600, 70);
        p1.setBackground(new Color(0, 0, 102));
        p1.setLayout(null);
        add(p1);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/dashboard.png"));
        Image i2 = i1.getImage().getScaledInstance(80, 80, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel j1 = new JLabel(i3);
        j1.setBounds(10, 0, 80, 80);
        p1.add(j1);
        
        JLabel j2 = new JLabel("DashBoard");
        j2.setBounds(100, 10, 200, 50);
        j2.setForeground(Color.orange);
        j2.setFont(new Font("SAN SERIF", Font.BOLD, 30));
        p1.add(j2);
        
        JPanel p2 = new JPanel();
        p2.setBounds(0, 70, 350, 900);
        p2.setBackground(new Color(0, 0, 102));
        p2.setLayout(null);
        add(p2);
        
        b1 = new JButton("Add Personal Details");
        b1.setBounds(0, 0, 450, 50);
        b1.setBackground(new Color(0, 0, 102));
        b1.setForeground(Color.white);
        b1.setFont(new Font("Tahoma", Font.PLAIN, 25));
        b1.setMargin(new Insets(0, 0, 0, 200));
        b1.addActionListener(this);
        p2.add(b1);
        
        b2 = new JButton("Update Personal Details");
        b2.setBounds(0, 50, 450, 50);
        b2.setBackground(new Color(0, 0, 102));
        b2.setForeground(Color.white);
        b2.setFont(new Font("Tahoma", Font.PLAIN, 25));
        b2.addActionListener(this);
        b2.setMargin(new Insets(0, 0, 0, 150));
        p2.add(b2);
        
        b3 = new JButton("View Details");
        b3.setBounds(0, 100, 450, 50);
        b3.setBackground(new Color(0, 0, 102));
        b3.setForeground(Color.white);
        b3.setFont(new Font("Tahoma", Font.PLAIN, 25));
        b3.setMargin(new Insets(0, 0, 0, 270));
        b3.addActionListener(this);
        p2.add(b3);
        
        b4 = new JButton("Delete Personal Details");
        b4.setBounds(0, 150, 450, 50);
        b4.setBackground(new Color(0, 0, 102));
        b4.setForeground(Color.white);
        b4.setFont(new Font("Tahoma", Font.PLAIN, 25));
        b4.setMargin(new Insets(0, 0, 0, 150));
        b4.addActionListener(this);
        p2.add(b4);
        
        b5 = new JButton("Check Package");
        b5.setBounds(0, 200, 450, 50);
        b5.setBackground(new Color(0, 0, 102));
        b5.setForeground(Color.white);
        b5.setFont(new Font("Tahoma", Font.PLAIN, 25));
        b5.setMargin(new Insets(0, 0, 0, 250));
        b5.addActionListener(this);
        p2.add(b5);
        
        b6 = new JButton("Book Package");
        b6.setBounds(0, 250, 450, 50);
        b6.setBackground(new Color(0, 0, 102));
        b6.setForeground(Color.white);
        b6.setFont(new Font("Tahoma", Font.PLAIN, 25));
        b6.setMargin(new Insets(0, 0, 0, 260));
        b6.addActionListener(this);
        p2.add(b6);
        
        b7 = new JButton("View Packages");
        b7.setBounds(0, 300, 450, 50);
        b7.setBackground(new Color(0, 0, 102));
        b7.setForeground(Color.white);
        b7.setFont(new Font("Tahoma", Font.PLAIN, 25));
        b7.setMargin(new Insets(0, 0, 0, 250));
        b7.addActionListener(this);
        p2.add(b7);
        
        b8= new JButton("Book Hotels");
        b8.setBounds(0, 350, 450, 50);
        b8.setBackground(new Color(0, 0, 102));
        b8.setForeground(Color.white);
        b8.setFont(new Font("Tahoma", Font.PLAIN, 25));
        b8.setMargin(new Insets(0, 0, 0, 270));
        b8.addActionListener(this);
        p2.add(b8);
        
        b9 = new JButton("View Hotels");
        b9.setBounds(0, 400, 450, 50);
        b9.setBackground(new Color(0, 0, 102));
        b9.setForeground(Color.white);
        b9.setFont(new Font("Tahoma", Font.PLAIN, 25));
        b9.setMargin(new Insets(0, 0, 0, 260));
        b9.addActionListener(this);
        p2.add(b9);
        
        b10 = new JButton("View Booked Hotels");
        b10.setBounds(0, 450, 450, 50);
        b10.setBackground(new Color(0, 0, 102));
        b10.setForeground(Color.white);
        b10.setFont(new Font("Tahoma", Font.PLAIN, 25));
        b10.setMargin(new Insets(0, 0, 0, 180));
        b10.addActionListener(this);
        p2.add(b10);
        
        b11 = new JButton("Destinations");
        b11.setBounds(0, 500, 450, 50);
        b11.setBackground(new Color(0, 0, 102));
        b11.setForeground(Color.white);
        b11.setFont(new Font("Tahoma", Font.PLAIN, 25));
        b11.setMargin(new Insets(0, 0, 0, 260));
        b11.addActionListener(this);
        p2.add(b11);
        
        b12 = new JButton("Payments");
        b12.setBounds(0, 550, 450, 50);
        b12.setBackground(new Color(0, 0, 102));
        b12.setForeground(Color.white);
        b12.setFont(new Font("Tahoma", Font.PLAIN, 25));
        b12.setMargin(new Insets(0, 0, 0, 280));
        b12.addActionListener(this);
        p2.add(b12);
        
        b13 = new JButton("Calculator");
        b13.setBounds(0, 600, 450, 50);
        b13.setBackground(new Color(0, 0, 102));
        b13.setForeground(Color.white);
        b13.setFont(new Font("Tahoma", Font.PLAIN, 25));
        b13.setMargin(new Insets(0, 0, 0, 280));
        b13.addActionListener(this);
        p2.add(b13);
        
        b14 = new JButton("Notepad");
        b14.setBounds(0, 650, 450, 50);
        b14.setBackground(new Color(0, 0, 102));
        b14.setForeground(Color.white);
        b14.setFont(new Font("Tahoma", Font.PLAIN, 25));
        b14.setMargin(new Insets(0, 0, 0, 280));
        b14.addActionListener(this);
        p2.add(b14);
        
        b15 = new JButton("About");
        b15.setBounds(0, 700, 450, 50);
        b15.setBackground(new Color(0, 0, 102));
        b15.setForeground(Color.white);
        b15.setFont(new Font("Tahoma", Font.PLAIN, 25));
        b15.setMargin(new Insets (0, 0, 0, 290));
        b15.addActionListener(this);
        p2.add(b15);
        
        ImageIcon i4 = new ImageIcon(ClassLoader.getSystemResource("icons/home.jpg"));
        Image i5 = i4.getImage().getScaledInstance(1600, 1000, Image.SCALE_DEFAULT);
        ImageIcon i6 = new ImageIcon(i5);
        JLabel j3 = new JLabel(i6);
        j3.setBounds(0, 0, 1600, 1000);
        add(j3);
        
        JLabel j4 = new JLabel("Travel and Torism Management System");
        j4.setBounds(500, 70, 900, 60);
        j4.setForeground(Color.white);
        j4.setFont(new Font("Times New Roman", Font.BOLD, 50));
        j3.add(j4);
        
        setVisible(true);
        
        if (tf1 == null || tf1.trim().isEmpty()) {
    JOptionPane.showMessageDialog(null, "Username is not set properly.");
}

    }
    
    
     public void actionPerformed (ActionEvent ae)
    {
        if(ae.getSource() == b1)
        {
            new AddCustomer(tf1);
        }
        else if(ae.getSource() == b2)
        {
            new UpdateCustomer(tf1);
        }
        else if(ae.getSource() == b3)
        {
            new ViewCustomer(tf1);
        }
        else if(ae.getSource() == b5)
        {
            new CheckPackage();
        }
        else if(ae.getSource() == b6)
        {
            new BookPackage(tf1);
        }
        else if(ae.getSource() == b7)
        {
            new ViewPackage(tf1);
        }
        else if(ae.getSource() == b9)
        {
            new CheckHotels();
        }
        else if(ae.getSource() == b11)
        {
            new Destinations();
        }
        else if(ae.getSource() == b10)
        {
            new ViewBookedHotel(tf1);

        }
        else if(ae.getSource() == b12)
        {
            new Payment();
            setVisible(false);
        }
       else if (ae.getSource() == b13) 
       {
            openApplication("calc.exe", "Calculator");
       } 
       else if (ae.getSource() == b14) 
       {
            openApplication("notepad.exe", "Notepad");
       }
       else if (ae.getSource() == b8) 
       {
            new BookHotel(tf1);
       }
       else if (ae.getSource() == b4) 
       {
            new DeleteDetails(tf1);
       }
       else if (ae.getSource() == b15) 
       {
           new About();
       }
}

// Helper method to open applications
    private void openApplication(String app, String appName) 
    {
        try 
        {
            if (System.getProperty("os.name").toLowerCase().contains("win")) 
            {
                Runtime.getRuntime().exec(app);
            } 
            else 
            {
                JOptionPane.showMessageDialog(null, appName + " is not supported on this OS.");
            }
        } 
        catch (Exception e) 
        {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error opening " + appName + ": " + e.getMessage());
        }
    }

    
     
     
    public static void main(String []args)
    {
        new Dashboard("");
    }
}
