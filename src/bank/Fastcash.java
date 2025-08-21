package bank;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import java.sql.ResultSet;

import javax.swing.*;

public class Fastcash extends JFrame implements ActionListener{

	JButton b1,b2,b3,b4,b5,b6,b7;
	static String pin;
	
	public Fastcash(String pin){
		
		this.pin = pin;
		
		URL img = getClass().getResource("/bank/atm2.png");
		ImageIcon i1 = new ImageIcon(img);
		Image i2 = i1.getImage().getScaledInstance(1550,830,Image.SCALE_DEFAULT);
		ImageIcon i3 = new ImageIcon(i2);
		JLabel image = new JLabel(i3);
		image.setBounds(0,0,1550,830);
		add(image);
		
		JLabel l1 = new JLabel("PLEASE SELECT WITHDRAWL AMOUNT :");
		l1.setBounds(440,180,700,35);
		l1.setForeground(Color.white);
		l1.setFont(new Font("System",Font.BOLD,18));
		image.add(l1);
		
		b1 = new JButton("₹100");
		b1.setBounds(410,270,150,35);
		b1.setFont(new Font("System",Font.BOLD,16));
		b1.setForeground(Color.black);
		b1.addActionListener(this);
		image.add(b1);
		
		b2 = new JButton("₹500");
		b2.setBounds(700,270,150,35);
		b2.setFont(new Font("System",Font.BOLD,16));
		b2.setForeground(Color.black);
		b2.addActionListener(this);
		image.add(b2);
		
		b3 = new JButton("₹1000");
		b3.setBounds(410,318,150,35);
		b3.setFont(new Font("System",Font.BOLD,16));
		b3.setForeground(Color.black);
		b3.addActionListener(this);
		image.add(b3);
		
		b4 = new JButton("₹2000");
		b4.setBounds(700,318,150,35);
		b4.setFont(new Font("System",Font.BOLD,16));
		b4.setForeground(Color.black);
		b4.addActionListener(this);
		image.add(b4);
		
		b5 = new JButton("₹5000");
		b5.setBounds(410,365,150,35);
		b5.setFont(new Font("System",Font.BOLD,16));
		b5.setForeground(Color.black);
		b5.addActionListener(this);
		image.add(b5);
		
		b6 = new JButton("₹10,000");
		b6.setBounds(700,365,150,35);
		b6.setFont(new Font("System",Font.BOLD,16));
		b6.setForeground(Color.black);
		b6.addActionListener(this);
		image.add(b6);
		
		b7 = new JButton("BACK");
		b7.setBounds(700,412,150,35);
		b7.setFont(new Font("System",Font.BOLD,14));
		b7.setForeground(Color.black);
		b7.addActionListener(this);
		image.add(b7);
		
		
		setLayout(null);
		setLocation(0,0);
		setSize(1550,1080);
		setVisible(true);
		
		
	}
	
	public static void main(String[] args) {

		new Fastcash("");
		
	}

	@Override
	public void actionPerformed(ActionEvent e) {

		if(e.getSource()==b7) { // If the "BACK" button is clicked, return to Main_class
			setVisible(false);
			new Main_class(pin);
			return; // Stop further processing after going back
		}

		String amountString = ""; // Initialize amountString to an empty string

		// Determine the withdrawal amount based on the button clicked
		// Extract the numeric part of the button text
		if (e.getSource() == b1) {
			amountString = b1.getText().substring(1); // Extract "100" from "₹100"
		} else if (e.getSource() == b2) {
			amountString = b2.getText().substring(1); // Extract "500" from "₹500"
		} else if (e.getSource() == b3) {
			amountString = b3.getText().substring(1); // Extract "1000" from "₹1000"
		} else if (e.getSource() == b4) {
			amountString = b4.getText().substring(1); // Extract "2000" from "₹2000"
		} else if (e.getSource() == b5) {
			amountString = b5.getText().substring(1); // Extract "5000" from "₹5000"
		} else if (e.getSource() == b6) {
			amountString = b6.getText().substring(1); // Extract "10,000" from "₹10,000"
		}

        // Remove the comma if it exists (for "10,000")
        amountString = amountString.replace(",", "");


		// Start the withdrawal process with error handling
		try {
			Conn c = new Conn();
			java.util.Date date = new java.util.Date(); 

			int withdrawAmount = 0;

			// Validate and parse the amountString
			if (amountString != null && !amountString.trim().isEmpty()) { // Check for null and empty string
				try {
					withdrawAmount = Integer.parseInt(amountString.trim()); // Trim whitespace and parse
				} catch (NumberFormatException ex) {
					System.err.println("Warning: Invalid withdrawal amount format: " + amountString); // Log the warning
					JOptionPane.showMessageDialog(null, "Invalid amount selected. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
					setVisible(false);
					new Main_class(pin);
					return;
				}
			} else { // Handle the case where the amount string is empty or null (should not happen with buttons, but good practice)
				JOptionPane.showMessageDialog(null, "Please select a withdrawal amount.", "Error", JOptionPane.ERROR_MESSAGE);
				setVisible(false);
				new Main_class(pin);
				return;
			}


			// Get the current balance
			ResultSet rs = c.statement.executeQuery("select type, amount from bank where pin = '"+pin+"'");
			int balance = 0;
			while(rs.next()) {
				String transactionType = rs.getString("type");
				String dbAmountString = rs.getString("amount");

				int dbAmount = 0;
				if (dbAmountString != null && !dbAmountString.trim().isEmpty()) {
					try {
						dbAmount = Integer.parseInt(dbAmountString.trim());
					} catch (NumberFormatException ex) {
						System.err.println("Warning: Invalid amount format in database for PIN: " + pin + ", Type: " + transactionType + ", Amount String: " + dbAmountString);
						// Decide how to handle invalid database amounts, e.g., treat as 0 or log
					}
				}

				if("Deposit".equals(transactionType)) { // Use .equals() for string comparison
					balance += dbAmount;
				}
				else {
					balance -= dbAmount;
				}

			}

			// Check for insufficient balance
			if(balance < withdrawAmount) {
				JOptionPane.showMessageDialog(null, "INSUFFICIENT BALANCE!", "Error", JOptionPane.ERROR_MESSAGE);
				setVisible(false);
				new Main_class(pin);
				return;
			}
			
			// Process the withdrawal
			c.statement.executeUpdate("insert into bank(pin, date, type, amount) values('"+pin+"','"+date+"','Withdrawl','"+withdrawAmount+"')");
			JOptionPane.showMessageDialog(null, "₹"+withdrawAmount+" Debited Successfully", "Success", JOptionPane.INFORMATION_MESSAGE);

		}catch(Exception E) {
			E.printStackTrace(); // Print the stack trace for debugging purposes
			JOptionPane.showMessageDialog(null, "An error occurred during fast cash withdrawal. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
		}
		
		setVisible(false);
		new Main_class(pin);
	}

}
