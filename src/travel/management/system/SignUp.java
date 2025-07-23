
package travel.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.LineBorder;


public class SignUp extends JFrame implements ActionListener
{
    JButton b2,b3;
    JTextField tf1,tf2,tf3,tf5;
    Choice c;
    SignUp()
    {
        setBounds(300, 200, 950, 500);
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/signup.png"));
        Image i2 = i1.getImage().getScaledInstance(250, 250, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(620, 80, 250, 250);
        add(image);
     
        JPanel p1 = new JPanel();
        p1.setBackground(Color.CYAN);
        p1.setBounds(0, 0, 550, 500);
        p1.setLayout(null);
        add(p1);
        
        JLabel j1 = new JLabel("UserName : ");
        j1.setBounds(40, 30, 150, 30);
        j1.setFont(new Font("SAN SERIF", Font.BOLD,20));
        p1.add(j1);
                
        tf1 = new JTextField();
        tf1.setBounds(190, 30, 250, 30);
        tf1.setBorder(BorderFactory.createEmptyBorder());
        tf1.setBackground(Color.WHITE);
        p1.add(tf1);
        
        JLabel j2 = new JLabel("Name : ");
        j2.setBounds(70, 100, 100, 30);
        j2.setFont(new Font("SAN SERIF", Font.BOLD,20));
        p1.add(j2);
                
        tf2 = new JTextField();
        tf2.setBounds(190, 100, 250, 30);
        tf2.setBorder(BorderFactory.createEmptyBorder());
        tf2.setBackground(Color.WHITE);
        p1.add(tf2);
        
        JLabel j3 = new JLabel("Password : ");
        j3.setBounds(40, 170, 150, 30);
        j3.setFont(new Font("SAN SERIF", Font.BOLD,20));
        p1.add(j3);
                
        tf3 = new JTextField();
        tf3.setBounds(190, 170, 250, 30);
        tf3.setBorder(BorderFactory.createEmptyBorder());
        tf3.setBackground(Color.WHITE);
        p1.add(tf3);
        
        JLabel j4 = new JLabel("Security");
        j4.setBounds(40, 230, 100, 30);
        j4.setFont(new Font("SAN SERIF", Font.BOLD,20));
        p1.add(j4);
        
        JLabel j6 = new JLabel("Question :");
        j6.setBounds(55, 255, 120, 30);
        j6.setFont(new Font("SAN SERIF", Font.BOLD,20));
        p1.add(j6);
                
        c = new Choice();
        c.add("What is your Lucky Number?");
        c.add("What is your Fav Movie?");
        c.add("What is your Lucky thing?");
        c.add("What is your Fav Name?");
        c.add("What is your Birthday Month?");
        c.setFont(new Font("SAN SERIF", Font.PLAIN,15));
        c.setBounds(190, 247, 300, 30);
        p1.add(c);
        
        JLabel j5 = new JLabel("Answer : ");
        j5.setBounds(70, 310, 150, 30);
        j5.setFont(new Font("SAN SERIF", Font.BOLD,20));
        p1.add(j5);
                
        tf5 = new JTextField();
        tf5.setBounds(190, 310, 150, 30);
        tf5.setBorder(BorderFactory.createEmptyBorder());
        tf5.setBackground(Color.WHITE);
        p1.add(tf5);
        
        b2 = new JButton("Create");
        b2.setBounds(100, 380, 150, 40);
        b2.setBackground(new Color(133, 193, 200));
        b2.setFont(new Font("Times New Roman", Font.HANGING_BASELINE,20));
        b2.setForeground(Color.black);
        b2.setBorder(new LineBorder(new Color(133, 193, 200)));
        b2.addActionListener(this);
        p1.add(b2);
        
        b3 = new JButton("Back");
        b3.setBounds(300, 380, 150, 40);
        b3.setBackground(new Color(133, 193, 200));
        b3.setFont(new Font("Times New Roman", Font.HANGING_BASELINE,20));
        b3.setForeground(Color.black);
        b3.setBorder(new LineBorder(new Color(133, 193, 200)));
        b3.addActionListener(this);
        p1.add(b3);
        
        setVisible(true);
        
    }
    
    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource() == b2)
        {
            boolean allFieldsFilled = true;
            if (tf1.getText().isEmpty() || tf2.getText().isEmpty() || tf3.getText().isEmpty() || c.getSelectedItem() == null || c.getSelectedItem().toString().isEmpty() || tf5.getText().isEmpty()) 
            {
                allFieldsFilled = false;
            } 
            else 
            {
                tf1.setBackground(Color.WHITE);
            }

            if (!allFieldsFilled) 
            {
                JOptionPane.showMessageDialog(null, "Please fill all the values", "Missing Values", JOptionPane.ERROR_MESSAGE);
                return; // Exit the method early if any field is empty
            }
            
            try
            {
                String un = tf1.getText();
                String n = tf2.getText();
                String p = tf3.getText();
                String q = c.getSelectedItem();
                String a = tf5.getText();
            
                String query = "insert into account values('"+un+"','"+n+"','"+p+"','"+q+"','"+a+"')";
                Conn c = new Conn();
                c.s.executeUpdate(query);
                
                JOptionPane.showMessageDialog(null, "Account Created Successfully!"); 
                
                setVisible(false);
                new Login();
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
        }
        else if(ae.getSource() == b3 )
        {
            setVisible(false);
            new Login();
        }
    }
    
    public static void main(String [] args)
    {
        SwingUtilities.invokeLater(SignUp::new);
    }
}
