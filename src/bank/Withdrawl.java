package bank;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import java.sql.ResultSet;

import javax.swing.*;

public class Withdrawl extends JFrame implements ActionListener{
	
	String pin;
	JTextField t1;
	JButton b1,b2;
	
	public Withdrawl(String pin) {
		
		this.pin = pin;
		
		URL imageurl = getClass().getResource("/bank/atm2.png");
		ImageIcon i1 = new ImageIcon(imageurl);
		Image i2 = i1.getImage().getScaledInstance(1550, 830,Image.SCALE_DEFAULT);
		ImageIcon i3 = new ImageIcon(i2);
		JLabel image = new JLabel(i3);
		image.setBounds(0,0,1550,830);
		add(image);
		
		JLabel l1 = new JLabel("MAXIMUM WITHDRAWL IS ₹ 10,000 ");
		l1.setFont(new Font("System",Font.BOLD,16));
		l1.setBounds(480,180,400,35);
		l1.setForeground(Color.white);
		image.add(l1);
		
		JLabel l2 = new JLabel("PLEASE ENTER YOUR AMOUNT :");
		l2.setFont(new Font("System",Font.BOLD,16));
		l2.setBounds(480,210,400,35);
		l2.setForeground(Color.white);
		image.add(l2);
		
		t1 = new JTextField();
		t1.setBounds(480,250,280,25);
		t1.setFont(new Font("Raleway",Font.BOLD,22));
		t1.setForeground(Color.black);
		image.add(t1);
		
		b1 = new JButton("WITHDRAW");
		b1.setBounds(700,365,125,35);
		b1.setForeground(Color.black);
		b1.addActionListener(this);
		image.add(b1);
		
		b2 = new JButton("BACK");
		b2.setBounds(700,410,125,35);
		b2.setForeground(Color.black);
		b2.addActionListener(this);
		image.add(b2);
		
		
		
		setLayout(null);
		setSize(1550,1080);
		setLocation(0,0);
		setVisible(true);
	}
	public static void main(String[] args) {
			
		new Withdrawl("");
		
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource()==b1) { // If the "WITHDRAW" button is clicked
			String amountString = t1.getText(); // Get the input as a string (using t1 as per your code)

			// Perform input validation before parsing
			if (amountString == null || amountString.trim().isEmpty()) { // Validate against null and empty strings
				JOptionPane.showMessageDialog(null, "Please enter the amount you want to withdraw.", "Error", JOptionPane.ERROR_MESSAGE);
				return; // Stop further processing
			}

			try {
				int withdrawAmount = Integer.parseInt(amountString.trim()); // Trim whitespace and parse the amount

				if (withdrawAmount <= 0) { // Validate that the withdrawal amount is positive
					JOptionPane.showMessageDialog(null, "Withdrawal amount must be greater than zero.", "Error", JOptionPane.ERROR_MESSAGE);
					return;
				}

				// Check for sufficient balance (if you have this logic in your database)
				Conn c = new Conn();
				ResultSet rs = c.statement.executeQuery("SELECT type, amount FROM bank WHERE pin = '" + pin + "'");
				int balance = 0;
				while (rs.next()) {
					String transactionType = rs.getString("type");
					String dbAmountString = rs.getString("amount");

					int dbAmount = 0;
					if (dbAmountString != null && !dbAmountString.trim().isEmpty()) {
						try {
							dbAmount = Integer.parseInt(dbAmountString);
						} catch (NumberFormatException ex) {
							// Log this warning or handle it as appropriate, e.g., using a default value of 0 for invalid amounts
							System.err.println("Warning: Invalid amount format in database for PIN: " + pin + ", Type: " + transactionType + ", Amount String: " + dbAmountString);
						}
					}

					if ("Deposit".equals(transactionType)) {
						balance += dbAmount;
					} else {
						balance -= dbAmount;
					}
				}

				if (balance < withdrawAmount) {
					JOptionPane.showMessageDialog(null, "INSUFFICIENT BALANCE", "Error", JOptionPane.ERROR_MESSAGE);
					return;
				}

				// If sufficient balance, proceed with the withdrawal
				java.util.Date date = new java.util.Date(); // Use java.util.Date
				String query = "INSERT INTO bank(pin, date, type, amount) VALUES('" + pin + "', '" + date + "', 'Withdrawl', '" + withdrawAmount + "')";
				c.statement.executeUpdate(query);

				JOptionPane.showMessageDialog(null, "₹" + withdrawAmount + " Debited Successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
				setVisible(false);
				new Main_class(pin); // Assuming Main_class is your main menu
			} catch (NumberFormatException ex) { // Catch NumberFormatException explicitly
				JOptionPane.showMessageDialog(null, "Invalid amount entered. Please enter a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
			} catch (Exception ex) { // Catch other general exceptions
				ex.printStackTrace();
				JOptionPane.showMessageDialog(null, "An error occurred during withdrawal. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
			}
		
	
	
	}
		else if(e.getSource()==b2){
			setVisible(false);
			new Main_class(pin);
		}
	}

}
