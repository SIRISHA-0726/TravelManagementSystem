
package travel.management.system;

import javax.swing.*;
import java.awt.*;

public class CheckPackage extends JFrame 
{
    CheckPackage()
    {
        setBounds(350, 150, 900, 600);
        
        String[] package1 = {"GOLDEN PACKAGE :", "Menu of Golden package: ", "*3 Nights & 4 Days*", " -Spa and wellness centre", " -Restaurant with Room service", " -Swimming Pool", " -Air conditioning", " -ThaiMassage", "           MovieNights", "           DJ&Dances", "           LiveMusic+FreeFood", "           Sightseeing Tour-5Places", "GoldenPackage Special Menu", "Summer&Winter Time", " *FLAT 15% off* ", "Price From 19,999/-", "package1.jpg"};
        String[] package2 = {"SILVER PACKAGE :", "Menu of Silver package: ", "*2 Nights & 3 Days*", " -Spa centre"," -Restaurant with Room service", " -Swimming Pool", " -Air conditioning", " -Massage", "           DanceNights", "           PoolDance", "           Music+OneMeal", "           Sightseeing Tour-3Places", "SilverPackage Special Menu", "Winter Time", " *FLAT 10% off* ", "Price From 15,999/-", "package2.jpg"};
        String[] package3 = {"BRONZE PACKAGE :", "Menu of Bronze package: ", "*1 Nights & 2 Days*", " -Wellness centre", " -Restaurant without Room service", " -Swimming Pool", " -No Air conditioning", " -Massage", "           DjNights", "           SingingFest","           Music+OneMeal", "           Sightseeing Tour-2Places", "BronzePackage Special Menu", "Summer&Winter Time", " *FLAT 5% off* ", "Price From 12,999/-", "package3.jpg"};
        
        JTabbedPane t1 = new JTabbedPane();
        
        JPanel p1 = createPackage(package1);
        t1.addTab("PACKAGE-1", null, p1);
        add(t1);
        
        JPanel p2 = createPackage(package2);
        t1.addTab("PACKAGE-2", null, p2);
        add(t1);
        
        JPanel p3 = createPackage(package3);
        t1.addTab("PACKAGE-3", null, p3);
        add(t1);
        
        setVisible(true);
    }
    
    public JPanel createPackage(String []pack)
    {
        JPanel p1 = new JPanel();
        p1.setBackground(Color.white);
        p1.setLayout(null);
        
        JLabel l1 = new JLabel(pack[0]);
        l1.setBounds(30, 10, 350, 50);
        l1.setForeground(new Color(123, 200, 123));
        l1.setFont(new Font("Times New Roman", Font.BOLD, 33));
        p1.add(l1);
        
        JLabel l2 = new JLabel(pack[1]);
        l2.setBounds(35, 70, 450, 30);
        l2.setFont(new Font("Times New Roman", Font.BOLD, 25));
        p1.add(l2);
        
        JLabel l3 = new JLabel(pack[2]);
        l3.setBounds(60, 105, 350, 30);
        l3.setForeground(Color.red);
        l3.setFont(new Font("Tohma", Font.BOLD, 25));
        p1.add(l3);
        
        JLabel l4 = new JLabel(pack[3]);
        l4.setBounds(40, 140, 350, 20);
        l4.setForeground(Color.orange);
        l4.setFont(new Font("Tohma", Font.PLAIN, 16));
        p1.add(l4);
        
        JLabel l5 = new JLabel(pack[4]);
        l5.setBounds(40, 165, 350, 20);
        l5.setForeground(Color.orange);
        l5.setFont(new Font("Tohma", Font.PLAIN, 16));
        p1.add(l5);
        
        JLabel l6 = new JLabel(pack[5]);
        l6.setBounds(40, 190, 350, 20);
        l6.setForeground(Color.orange);
        l6.setFont(new Font("Tohma", Font.PLAIN, 16));
        p1.add(l6);
        
        JLabel l7= new JLabel(pack[6]);
        l7.setBounds(40, 215, 350, 20);
        l7.setForeground(Color.orange);
        l7.setFont(new Font("Tohma", Font.PLAIN, 16));
        p1.add(l7);
        
        JLabel l8 = new JLabel(pack[7]);
        l8.setBounds(40, 240, 350, 20);
        l8.setForeground(Color.orange);
        l8.setFont(new Font("Tohma", Font.PLAIN, 16));
        p1.add(l8);
        
        JLabel l9 = new JLabel(pack[8]);
        l9.setBounds(40, 310, 350, 20);
        l9.setForeground(Color.MAGENTA);
        l9.setFont(new Font("Tohma", Font.PLAIN, 16));
        p1.add(l9);
        
        JLabel l10 = new JLabel(pack[9]);
        l10.setBounds(40, 335, 350, 20);
        l10.setForeground(Color.MAGENTA);
        l10.setFont(new Font("Tohma", Font.PLAIN, 16));
        p1.add(l10);
        
        JLabel l11 = new JLabel(pack[10]);
        l11.setBounds(40, 360, 350, 20);
        l11.setForeground(Color.MAGENTA);
        l11.setFont(new Font("Tohma", Font.PLAIN, 16));
        p1.add(l11);
        
        JLabel l12 = new JLabel(pack[11]);
        l12.setBounds(40, 385, 350, 20);
        l12.setForeground(Color.MAGENTA);
        l12.setFont(new Font("Tohma", Font.PLAIN, 16));
        p1.add(l12);
        
        JLabel l13 = new JLabel(pack[12]);
        l13.setBounds(40, 275, 350, 30);
        l13.setFont(new Font("Tohma", Font.BOLD, 25));
        p1.add(l13);
        
        JLabel l14 = new JLabel(pack[13]);
        l14.setBounds(60, 470, 350, 30);
        l14.setForeground(Color.CYAN);
        l14.setFont(new Font("Tohma", Font.BOLD, 30));
        p1.add(l14);
        
        JLabel l15 = new JLabel(pack[14]);
        l15.setBounds(90, 420, 350, 30);
        l15.setForeground(Color.red);
        l15.setFont(new Font("Tohma", Font.BOLD, 30));
        p1.add(l15);
        
        JLabel l16 = new JLabel(pack[15]);
        l16.setBounds(495, 475, 350, 30);  
        l16.setForeground(new Color(233, 133, 133));
        l16.setFont(new Font("Tohma", Font.BOLD, 30));
        p1.add(l16);
        
        String imagePath = "icons/" + pack[16];
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource(imagePath));
        Image i2 = i1.getImage().getScaledInstance(455, 375, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel j10 = new JLabel(i3);
        j10.setBounds(420, 20, 455, 375);
       
        p1.add(j10);
        
        
        return p1;
    }
    
    public static void main(String []args)
    {
        new CheckPackage();
    }
}
