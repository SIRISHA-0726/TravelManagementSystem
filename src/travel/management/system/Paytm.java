package travel.management.system;

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.event.*;
import java.net.URI;

public class Paytm extends JFrame implements ActionListener
{
    JButton back;
    Paytm()
    {
        setBounds(250, 90, 1000, 600);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        
        JLabel label = new JLabel("Click the button to open Paytm in your browser");
        label.setBounds(250, 200, 600, 40);
        label.setFont(new Font("Tahoma", Font.BOLD, 20));
        add(label);

        JButton openBrowser = new JButton("Open Paytm Page");
        openBrowser.setBounds(400, 300, 200, 50);
        openBrowser.setBackground(new Color(133, 193, 233));
        openBrowser.setForeground(Color.BLACK);
        openBrowser.setBorder(new LineBorder(Color.BLACK));
        openBrowser.setFont(new Font("Tahoma", Font.BOLD, 20));
        openBrowser.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    URI uri = new URI("https://paytm.com/rent-payment");
                    java.awt.Desktop.getDesktop().browse(uri);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });
        add(openBrowser);

        back = new JButton("Back");
        back.setBounds(20, 20, 100, 40);
        back.setBackground(new Color(133, 193, 100));
        back.setForeground(Color.YELLOW);
        back.setBorder(new LineBorder(Color.BLACK));
        back.setFont(new Font("Tahoma", Font.BOLD, 20));
        back.addActionListener(this);
        add(back);

        setVisible(true);
    }

    public void actionPerformed (ActionEvent ae)
    {
        if(ae.getSource() == back)
        {
            new Payment();
            dispose(); // Close the current Paytm window
        }
    }

    public static void main(String []args)
    {
        new Paytm();
    }
}
