
package travel.management.system;

import javax.swing.*;
import java.awt.*;

public class Destinations extends JFrame implements Runnable
{
    Thread t1;
    JLabel[] label = new JLabel[10];
    JLabel caps;
    Destinations()
    {
        setBounds(350, 100, 950, 670);
        
        caps = new JLabel();
        caps.setBounds(50, 100, 1000, 70);
        caps.setFont(new Font("Times new roman", Font.BOLD, 30));
        caps.setForeground(Color.white);
        add(caps);
        
        ImageIcon[] image = new ImageIcon[10];
        
        Image[] jimage = new Image[10];
        
        ImageIcon[] kimage = new ImageIcon[10];
        
        for(int i=0 ; i < 10 ; i++)
        {
            java.net.URL imgURL = ClassLoader.getSystemResource("icons/dest" + (i + 1) + ".jpg");
                image[i] = new ImageIcon(imgURL);
                jimage[i] = image[i].getImage().getScaledInstance(950, 670, Image.SCALE_DEFAULT);
                kimage[i] = new ImageIcon(jimage[i]);
                label[i] = new JLabel(kimage[i]);
                label[i].setBounds(0, 0, 950, 670);
                label[i].setVisible(false); // Initially, set all labels to invisible
                add(label[i]);
            
        add(label[i]);
        }
        
        t1 = new Thread(this);
        t1.start();
        
        setVisible(true);
    }
    
    public void run()
    {
        String[] text = new String[] {"Paris, France","Tokyo, Japan","New York City, USA","Rome, Italy","Sydney, Australia","Barcelona, Spain","Dubai, UAE","Cape Town, South Africa","Rio de Janeiro, Brazil","Bangkok, Thailand"};        try
        {
            for(int i=0 ; i < 10 ; i++)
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
        new Destinations();
    }
}
