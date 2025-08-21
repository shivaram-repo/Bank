package bank;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import java.sql.ResultSet;

import javax.swing.*;

public class Balance extends JFrame implements ActionListener{
	
	JLabel l2;
	JButton b1;
	String pin;
	
	public Balance(String pin) {
		
		this.pin=pin;
		
		URL imageurl = getClass().getResource("/bank/atm2.png");
		ImageIcon i1 = new ImageIcon(imageurl);
		Image i2 = i1.getImage().getScaledInstance(1550, 830,Image.SCALE_DEFAULT);
		ImageIcon i3 = new ImageIcon(i2);
		JLabel image = new JLabel(i3);
		image.setBounds(0,0,1550,830);
		add(image);
		
		JLabel l1 = new JLabel("YOUR CURRENT BALANCE IS ");
		l1.setFont(new Font("System",Font.BOLD,18));
		l1.setBounds(430,180,400,35);
		l1.setForeground(Color.white);
		image.add(l1);
		
		l2 = new JLabel();
		l2.setFont(new Font("System",Font.BOLD,16));
		l2.setBounds(430,210,400,35);
		l2.setForeground(Color.white);
		image.add(l2);
		

		
		b1 = new JButton("BACK");
		b1.setBounds(700,406,125,35);
		b1.setForeground(Color.black);
		b1.addActionListener(this);
		image.add(b1);
		
		int balance = 0; 
		try {
		    Conn c = new Conn(); 
		    ResultSet rs = c.statement.executeQuery("SELECT type, amount FROM bank WHERE pin = '" + pin + "'"); // Selecting only necessary columns

		    while (rs.next()) {
		        String transactionType = rs.getString("type");
		        String amountString = rs.getString("amount");

		        int amount = 0; 

		        if (amountString != null && !amountString.trim().isEmpty()) { 
		            try {
		                amount = Integer.parseInt(amountString);
		            } catch (NumberFormatException e) {
		                System.err.println("Warning: Invalid amount format for PIN: " + pin + ", Type: " + transactionType + ", Amount String: " + amountString); // Log a warning message
		            }
		        }

		        if ("Deposit".equals(transactionType)) { 
		            balance += amount;
		        } else {
		            balance -= amount;
		        }
		    }
		} catch (Exception e) {
		    e.printStackTrace(); 
		}
		
		l2.setText("₹"+balance);
		
		setLayout(null);
		setSize(1550,1080);
		setLocation(0,0);
		setVisible(true);
		
	}
	
	public static void main(String[] args) {

		new Balance("");
		
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		
		setVisible(false);
		new Main_class(pin);
		
	}

}
