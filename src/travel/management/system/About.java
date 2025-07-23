package travel.management.system;

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;
import java.awt.TextArea;
import java.awt.event.ActionEvent;
import javax.swing.border.LineBorder;
import java.awt.event.*;

public class About extends JFrame implements ActionListener
{
    JButton back;
    About() {
        setBounds(250, 90, 1000, 600);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        
        JLabel j0 = new JLabel("ABOUT");
        j0.setBounds(450, 20, 200, 40); // Adjusted bounds for better centering
        j0.setFont(new Font("Raleway", Font.BOLD, 30));
        j0.setForeground(Color.ORANGE);
        add(j0);
        
        TextArea ta = new TextArea(
            """
            Welcome to the Travel Management System. 
            
            The Travel Management System is a comprehensive Java-based project designed to streamline and automate various travel-related processes, benefiting both travel agencies and their customers. Developed with a focus on ease of use and efficiency, this system offers a range of features aimed at simplifying travel management.
            This application is designed to manage travel bookings efficiently and effectively.
            You can book hotels, Special Packages and holiday packages with ease.
            
            Features:
            1. Book Hotels
            2. Book Destinations
            3. Book Holiday Packages
            4. View and Manage Bookings
            5. Customer Support
            
            Key Features:
            Access to Travel Information: Users can easily explore details about different travel destinations.
            Tour Tracking: The system allows users to keep track of their tours and related details.
            Agency Information: Provides access to information about travel agencies and their services.
            Online Booking: Users can book tickets and accommodations online, saving time and effort.
            Real-time Updates: Offers real-time information on travel arrangements.
            User-friendly Interface: Designed to be intuitive and easy to navigate.
            
            Advantages:
            Accuracy: Ensures precise travel-related data.
            Process Simplification: Reduces manual work and extensive documentation.
            Notifications: Sends booking confirmations and other notifications to users.
            Secure Transactions: Supports secure payment methods, including credit card payments.
            
            Technologies Used:
            Java: Core language for application development.
            Swing and AWT: For creating user interface components.
            MySQL: Used as the database management system.
            JDBC: For database connectivity.
            NetBeans: Integrated development environment used for development.
            
            Developed by: Nampally Sirisha. 
            Contact: 7416829732 
            Version: 1.0
            
            This project not only simplifies travel management tasks but also enhances the overall user experience by providing a reliable and efficient platform for managing travel activities.
            
           """, 
            10, 40, TextArea.SCROLLBARS_VERTICAL_ONLY);
        
        ta.setFont(new Font("Times New Roman", Font.PLAIN, 19));
        ta.setBounds(50, 60, 900, 500); // Adjusted bounds to fit the frame
        add(ta);
        
        back = new JButton("Back");
        back.setBounds(30, 20, 90, 35);
        back.setBackground(new Color(133, 193, 100));
        back.setForeground(Color.black);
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
            setVisible(false);
        }
    }
     
    public static void main(String[] args) {
        new About();
    }
}
