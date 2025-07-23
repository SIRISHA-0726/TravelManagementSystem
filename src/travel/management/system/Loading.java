
package travel.management.system;

import java.awt.Color;
import javax.swing.*;
import java.awt.*;


public class Loading extends JFrame implements Runnable
{
    Thread t;
    JProgressBar p1;
    String tf1;
    
    @Override
    public void run()
    {
        try
        {
            for(int i=0; i<=101; i++)
            {
                int max = p1.getMaximum();
                int value = p1.getValue();
                
                if(value < max)
                {
                    p1.setValue(p1.getValue() + 1);
                }
                else
                {
                    setVisible(false);
                    new Dashboard(tf1);
                }
                Thread.sleep(30);
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
    
    Loading(String tf1)
    {
        this.tf1 = tf1;
        t = new Thread(this);
        setBounds(400,200,750,500);
        getContentPane().setBackground(Color.white);
        setLayout(null);
        
        JLabel j1 = new JLabel("Travel and Torism Application!");
        j1.setForeground(Color.blue);
        j1.setFont(new Font("Raleway", Font.BOLD, 35));
        j1.setBounds(100, 20, 600, 50);
        add(j1);
        
        p1 = new JProgressBar();
        p1.setBounds(150, 100, 400, 40);
        p1.setStringPainted(true);
        add(p1);
        
        JLabel j2 = new JLabel("Loading please wait...");
        j2.setForeground(Color.red);
        j2.setFont(new Font("Raleway", Font.BOLD, 18));
        j2.setBounds(190, 150, 300, 25);
        add(j2);
        
        JLabel j3 = new JLabel("Welcome To The Torism World - " + tf1);
        j3.setForeground(Color.MAGENTA);
        j3.setFont(new Font("Raleway", Font.BOLD, 18));
        j3.setBounds(10, 425, 500, 25);
        add(j3);
        
        
        t.start();
        
        setVisible(true);
    }
    
    public static void main(String []args)
    {
        new Loading("");
    }
}
