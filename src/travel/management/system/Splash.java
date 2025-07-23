
package travel.management.system;

import javax.swing.*;
import java.awt.*;


public class Splash extends JFrame implements Runnable 
{
    Thread thread;
    Splash()
    {
        setVisible(true);
        setLocationRelativeTo(null); // Center the splash screen
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);// Dispose on close
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/splash.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1200, 600, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        add(image);
        
        thread = new Thread(this);
        thread.start(); 
    }
    
    public void run()
    {
        try
        {
           Thread.sleep(1000);
           setVisible(false);
           new Welcomeframe();
        }
        catch(InterruptedException e){}
    }
    
    public static void main(String []args)
    {
        
        SwingUtilities.invokeLater(() -> 
        {
            Splash frame = new Splash();

            int x=1;
            for(int i =1 ;i<=500 ; x+=9,i+=7)
            {
                frame.setBounds(750 - (x + i) / 2, 400 - (i / 2), x + i, i);
            }
            try
            {
                Thread.sleep(50);
            }
            catch(InterruptedException e){}
       });
   
    }
}
