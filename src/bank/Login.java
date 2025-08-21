package bank;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import java.sql.ResultSet;

import javax.swing.*;

public class Login extends JFrame implements ActionListener{

	JLabel label1,l2,l3;
	JTextField t1;
	JPasswordField p1;
	JButton b1,b2,b3;
	
	Login(){
		super("Bank Managment System");
		
		setLayout(null);
		setSize(850,480);
		setLocation(450,200);
		
		 URL imageUrl = getClass().getResource("/bank/bank.png");
		if (imageUrl != null) {
		    ImageIcon i1= new ImageIcon(imageUrl);
		    Image i2 = i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
		    ImageIcon i3= new ImageIcon(i2);
		    JLabel image = new JLabel(i3);
		    image.setBounds(350,10,100,100);
		    add(image);
		} else {
		    System.err.println("Error: bank.png not found at path 'bank/bank.png'");
		}
		
		
		 URL imageUrl1 = getClass().getResource("/bank/card.png");
		if (imageUrl1 != null) {
		    ImageIcon i1= new ImageIcon(imageUrl1);
		    Image i2 = i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
		    ImageIcon i3= new ImageIcon(i2);
		    JLabel image = new JLabel(i3);
		    image.setBounds(630,350,100,100);
		    add(image);
		} else {
		    System.err.println("Error: bank.png not found at path 'bank/bank.png'");
		}
		
		label1 = new JLabel("WELCOME TO ATM");
		label1.setForeground(Color.white);
		label1.setFont(new Font("AvantGarde",Font.BOLD,28));
		label1.setBounds(230,125,450,40);
		add(label1);
		
		l2 = new JLabel("CARD N0 :");
		l2.setFont(new Font("Ralway",Font.BOLD,28));
		l2.setForeground(Color.white);
		l2.setBounds(150,190,375,30);
		add(l2);
		t1 = new JTextField(15);
		t1.setBounds(325,190,230,30);
		t1.setFont(new Font("Arial",Font.BOLD,14));
		add(t1);
		
		l3=new JLabel("PIN :");
		l3.setFont(new Font("Ralway",Font.BOLD,28));
		l3.setForeground(Color.white);
		l3.setBounds(150,250,375,30);
		add(l3);
		p1 = new JPasswordField(15);
		p1.setBounds(325,250,230,30);
		p1.setFont(new Font("Arial",Font.BOLD,14));
		add(p1);
		
		b1 = new JButton("SIGN IN");
		b1.setFont(new Font("Arial",Font.BOLD,14));
		b1.setForeground(Color.black);
		b1.setBounds(300,300,100,30);
		b1.addActionListener(this);
		add(b1);
		
		b2 = new JButton("CLEAR");
		b2.setFont(new Font("Arial",Font.BOLD,14));
		b2.setForeground(Color.black);
		b2.setBounds(430,300,100,30);
		b2.addActionListener(this);
		add(b2);
		
		b3 = new JButton("SIGN UP");
		b3.setFont(new Font("Arial",Font.BOLD,14));
		b3.setForeground(Color.black);
		b3.setBounds(300,350,230,30);
		b3.addActionListener(this);
		add(b3);
		
		
		 URL imageUrl3 = getClass().getResource("/bank/backbg.png");
		if (imageUrl3 != null) {
		    ImageIcon i1= new ImageIcon(imageUrl3);
		    Image i2 = i1.getImage().getScaledInstance(850,480,Image.SCALE_DEFAULT);
		    ImageIcon i3= new ImageIcon(i2);
		    JLabel image = new JLabel(i3);
		    image.setBounds(0,0,850,480);
		    add(image);
		} else {
		    System.err.println("Error: bank.png not found at path 'bank/bank.png'");
		}
		setUndecorated(true);
		setVisible(true);
	}
	
	public static void main(String arg[]) {
		new Login();
		
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		try {
			if(e.getSource()==b1) {
				
				Conn c = new Conn();
				String cardno = t1.getText();
				char pin1[] = p1.getPassword();
				String pin = new String(pin1);
				
				String q = "select * from login where card_no = '"+cardno+"'  and  pin = '"+pin+"'";
				ResultSet rs = c.statement.executeQuery(q);
				if(rs.next()) {
					setVisible(false);
					new Main_class(pin);
				}
				else {
					JOptionPane.showMessageDialog(null,"Incorrect Card Number or Pin!");
				}
				
			}
			
			else if(e.getSource()==b2) {
				t1.setText("");
				p1.setText("");
			}
			
			else if(e.getSource()==b3) {
				
				new Signup();
				setVisible(false);
				
			}
			
		}catch(Exception E) {
			E.printStackTrace(); 
		}
	}
	
}




