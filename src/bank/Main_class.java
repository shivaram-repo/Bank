package bank;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;

public class Main_class extends JFrame implements ActionListener{
		
	JButton b1,b2,b3,b4,b5,b6,b7;
	static String pin;
	
	public Main_class(String pin) {
		
		this.pin = pin;
		
		URL img = getClass().getResource("/bank/atm2.png");
		ImageIcon i1 = new ImageIcon(img);
		Image i2 = i1.getImage().getScaledInstance(1550,830,Image.SCALE_DEFAULT);
		ImageIcon i3 = new ImageIcon(i2);
		JLabel image = new JLabel(i3);
		image.setBounds(0,0,1550,830);
		add(image);
		
		JLabel l1 = new JLabel("PLEASE SELECT YOUR TRANSACTION :");
		l1.setBounds(430,180,700,35);
		l1.setForeground(Color.white);
		l1.setFont(new Font("System",Font.BOLD,20));
		image.add(l1);
		
		b1 = new JButton("DEPOSIT");
		b1.setBounds(410,270,150,35);
		b1.setFont(new Font("System",Font.BOLD,12));
		b1.setForeground(Color.black);
		b1.addActionListener(this);
		image.add(b1);
		
		b2 = new JButton("CASH WITHDRAW");
		b2.setBounds(700,270,150,35);
		b2.setFont(new Font("System",Font.BOLD,12));
		b2.setForeground(Color.black);
		b2.addActionListener(this);
		image.add(b2);
		
		b3 = new JButton("FAST CASH");
		b3.setBounds(410,318,150,35);
		b3.setFont(new Font("System",Font.BOLD,12));
		b3.setForeground(Color.black);
		b3.addActionListener(this);
		image.add(b3);
		
		b4 = new JButton("MINI STATEMENT");
		b4.setBounds(700,318,150,35);
		b4.setFont(new Font("System",Font.BOLD,12));
		b4.setForeground(Color.black);
		b4.addActionListener(this);
		image.add(b4);
		
		b5 = new JButton("PIN CHANGE");
		b5.setBounds(410,365,150,35);
		b5.setFont(new Font("System",Font.BOLD,12));
		b5.setForeground(Color.black);
		b5.addActionListener(this);
		image.add(b5);
		
		b6 = new JButton("BALANCE ENQUIRY");
		b6.setBounds(700,365,150,35);
		b6.setFont(new Font("System",Font.BOLD,12));
		b6.setForeground(Color.black);
		b6.addActionListener(this);
		image.add(b6);
		
		b7 = new JButton("EXIT");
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
		
		new Main_class(pin);
		
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		
		if(e.getSource()==b1) {
			
			new Deposit(pin);
			setVisible(false);
			
		}
		else if(e.getSource()==b7) {
			System.exit(0);
		}
		else if(e.getSource()==b2) {
			new Withdrawl(pin);
			setVisible(false);
		}
		else if(e.getSource()==b6) {
			new Balance(pin);
			setVisible(false);
		}
		else if(e.getSource()==b3) {
			new Fastcash(pin);
			setVisible(false);
		}
		else if(e.getSource()==b5) {
			new Pinchange(pin);
			setVisible(false);
		}
		else if(e.getSource()==b4) {
			new Mini(pin);
			
		}
	}

}