package bank;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

import javax.swing.*;

public class Mini extends JFrame implements ActionListener{
	
	String pin;
	JButton b;
	
	public Mini(String pin) {
		
		getContentPane().setBackground(Color.black);
		setSize(400,800);
		setLocation(0,0);
		setLayout(null);
		
		JLabel l1 = new JLabel();
		l1.setBounds(20,80,400,600);
		l1.setForeground(Color.white);
		add(l1);
		
		JLabel l2 = new JLabel("ZORO BANK");
		l2.setFont(new Font("System",Font.BOLD,15));
		l2.setBounds(150,20,200,20);
		l2.setForeground(Color.white);
		add(l2);
		
		JLabel l3 = new JLabel();
		l3.setBounds(20,55,300,20);
		l3.setForeground(Color.white);
		add(l3);
		
		JLabel l4 = new JLabel();
		l4.setBounds(20,670,300,20);
		l4.setForeground(Color.white);
		add(l4);
		
		try {
			
			Conn c = new Conn();
			ResultSet rs = c.statement.executeQuery("select * from login where pin = '"+pin+"'");
			while(rs.next()) {
				
				l3.setText("CARD NUMBER :"+rs.getString("card_no").substring(0,4)+"XXXXXXXX"+rs.getString("card_no").substring(12));
				
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		try {

            int balance = 0;
            Conn c = new Conn();
            ResultSet rs = c.statement.executeQuery("select * from bank where pin = '" + pin + "'");
            while (rs.next()) {
                String type = rs.getString("type");
                String amountStr = rs.getString("amount"); 
                int amount = 0;
                if (amountStr != null && !amountStr.trim().isEmpty()) {
                    try {
                        amount = Integer.parseInt(amountStr);
                    } catch (NumberFormatException e) {
                        System.err.println("Warning: Invalid amount format for pin " + pin + " and type " + type + ": " + amountStr);
                       
                    }
                }

                l1.setText(l1.getText() + "<html>" + rs.getString("date") + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" + type + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" + amount + "<br><br><html>");
                if (type.equals("Deposit")) {
                    balance += amount;
                } else {
                    balance -= amount;
                }

            }

            l4.setText("YOUR TOTAL BALANCE AMOUNT IS : " + "₹" + balance);

        } catch (Exception e) {
            e.printStackTrace();
        }
		
		b = new JButton("EXIT");
		b.setBounds(20,700,100,25);
		b.setForeground(Color.black);
		b.setBackground(Color.white);
		b.addActionListener(this);
		add(b);
		
		
		
		setVisible(true);
		
		
	}
	
	public static void main(String[] args) {

		new Mini("");
		
	}

	@Override
	public void actionPerformed(ActionEvent e) { 
		
		setVisible(false);
		
	}

}
