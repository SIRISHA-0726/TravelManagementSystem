
package travel.management.system;

import javax.swing.*;
import java.awt.*;
import javax.swing.border.LineBorder;
import java.awt.event.*;

public class Payment extends JFrame implements ActionListener
{
    JButton pay, back;
    Payment()
    {
        setBounds(250, 90, 1000, 600);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/paytm.jpeg"));
        Image i2 = i1.getImage().getScaledInstance(1000, 600, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel j1 = new JLabel(i3);
        j1.setBounds(0, 0, 1000, 600);
        add(j1);
        
        pay = new JButton("Pay");
        pay.setBounds(750, 40, 100, 40);
        pay.setBackground(new Color(133, 193, 100));
        pay.setForeground(Color.YELLOW);
        pay.setBorder(new LineBorder(Color.BLACK));
        pay.setFont(new Font("Tohma", Font.BOLD, 20));
        pay.addActionListener(this);
        j1.add(pay);
        
        back = new JButton("Back");
        back.setBounds(100, 40, 100, 40);
        back.setBackground(new Color(133, 193, 100));
        back.setForeground(Color.YELLOW);
        back.setBorder(new LineBorder(Color.BLACK));
        back.setFont(new Font("Tohma", Font.BOLD, 20));
        back.addActionListener(this);
        j1.add(back);
        
        setVisible(true);
    }
    
    public void actionPerformed (ActionEvent ae)
    {
        if(ae.getSource() == pay)
        {
            setVisible(false);
            new Paytm();
        }
        else
        {
            setVisible(false);
            new Dashboard("");
        }
    }
    
    
    
    public static void main(String []args)
    {
        new Payment();
    }
}
