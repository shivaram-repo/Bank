package bank;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;

import javax.swing.*;

public class Deposit extends JFrame implements ActionListener{
	String pin;
	JTextField t1;
	JButton b1,b2;
	public Deposit(String pin) {
		this.pin = pin;
		
		URL imageurl = getClass().getResource("/bank/atm2.png");
		ImageIcon i1 = new ImageIcon(imageurl);
		Image i2 = i1.getImage().getScaledInstance(1550, 830,Image.SCALE_DEFAULT);
		ImageIcon i3 = new ImageIcon(i2);
		JLabel image = new JLabel(i3);
		image.setBounds(0,0,1550,830);
		add(image);
		
		JLabel l1 = new JLabel("ENTER AMOUNT YOU WANT TO DEPOSIT :");
		l1.setFont(new Font("System",Font.BOLD,18));
		l1.setBounds(440,180,400,35);
		l1.setForeground(Color.white);
		image.add(l1);
		
		t1 = new JTextField();
		t1.setBounds(460,230,320,25);
		t1.setFont(new Font("Raleway",Font.BOLD,22));
		t1.setForeground(Color.black);
		image.add(t1);
		
		b1 = new JButton("DEPOSIT");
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
		
		new Deposit("");
		
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		
		try {
			
		String amount = t1.getText();
		
		if(e.getSource()==b1) {
			if(t1.getText().equals("")) {
				JOptionPane.showMessageDialog(null, "Please enter the amount you want to deposit:");
			}
			else{
				
				java.util.Date date = new java.util.Date(); 
                
                
				Conn c1= new Conn();
				c1.statement.executeUpdate("insert into bank values('"+pin+"','"+date+"','Deposit','"+amount+"')");
				JOptionPane.showMessageDialog(null,"₹"+amount+" Deposited Successfully");
				setVisible(false);
				new Main_class(pin);
				
			}
		}
		else if(e.getSource()==b2) {
			setVisible(false);
			new Main_class(pin);
		}
		
		
		}catch(Exception E) {
			E.printStackTrace();
		}
		
	}

}
