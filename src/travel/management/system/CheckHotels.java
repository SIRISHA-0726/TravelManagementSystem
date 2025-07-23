
package travel.management.system;

import javax.swing.*;
import java.awt.*;

public class CheckHotels extends JFrame implements Runnable
{
    Thread t1;
    JLabel[] label = new JLabel[10];
    JLabel caps;
    CheckHotels()
    {
        setBounds(350, 100, 950, 670);
        
        caps = new JLabel();
        caps.setBounds(50, 500, 1000, 70);
        caps.setFont(new Font("Times new roman", Font.BOLD, 30));
        caps.setForeground(Color.white);
        add(caps);
        
        ImageIcon[] image = new ImageIcon[10];
        
        Image[] jimage = new Image[10];
        
        ImageIcon[] kimage = new ImageIcon[10];
        
        for(int i=0 ; i<=9 ; i++)
        {
            image[i] = new ImageIcon(ClassLoader.getSystemResource("icons/hotel" + (i+1) +".jpg"));
            jimage[i] = image[i].getImage().getScaledInstance(950, 670, Image.SCALE_DEFAULT);
            kimage[i] = new ImageIcon(jimage[i]);
            label[i] = new JLabel(kimage[i]);
            label[i].setBounds(0, 0, 950, 670);
            add(label[i]);
        }
        
        t1 = new Thread(this);
        t1.start();
        
        setVisible(true);
    }
    
    public void run()
    {
        String[] text = new String[] {"The Ritz-Carlton", "Hilton Garden Inn","Marriott Marquis","Hyatt Regency","Four Seasons Hotel","InterContinental","St. Regis Hotel","Shangri-La Hotel","Waldorf Astoria","Fairmont Hotel"};
        try
        {
            for(int i=0 ; i<=9 ; i++)
            {
                label[i].setVisible(true);
                caps.setText(text[i]);
                Thread.sleep(2000);
                label[i].setVisible(false);
                caps.setText(null);
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
    
    public static void main(String []args)
    {
        new CheckHotels();
    }
}
