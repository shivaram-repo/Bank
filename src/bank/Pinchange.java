package bank;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;

import javax.swing.*;

public class Pinchange extends JFrame implements ActionListener{
	
	JButton b1,b2;
	JPasswordField p1,p2;
	String pin;
	
	public Pinchange(String pin) {
		this.pin = pin;
		
		URL img = getClass().getResource("/bank/atm2.png");
		ImageIcon i1 = new ImageIcon(img);
		Image i2 = i1.getImage().getScaledInstance(1550,830,Image.SCALE_DEFAULT);
		ImageIcon i3 = new ImageIcon(i2);
		JLabel image = new JLabel(i3);
		image.setBounds(0,0,1550,830);
		add(image);
		
		JLabel l1 = new JLabel("CHANGE YOUR PIN :");
		l1.setBounds(430,180,400,35);
		l1.setForeground(Color.white);
		l1.setFont(new Font("System",Font.BOLD,18));
		image.add(l1);
		
		JLabel l2 = new JLabel("NEW PIN :");
		l2.setBounds(430,215,150,35);
		l2.setForeground(Color.white);
		l2.setFont(new Font("System",Font.BOLD,16));
		image.add(l2);
		
		p1 = new JPasswordField();
		p1.setBounds(600,220,180,25);
		p1.setFont(new Font("Raleway",Font.BOLD,14));
		p1.setForeground(Color.black);
		image.add(p1);
		
		JLabel l3 = new JLabel("RE-ENTER NEW PIN :");
		l3.setBounds(430,245,400,35);
		l3.setForeground(Color.white);
		l3.setFont(new Font("System",Font.BOLD,16));
		image.add(l3);
		
		p2 = new JPasswordField();
		p2.setBounds(600,250,180,25);
		p2.setFont(new Font("Raleway",Font.BOLD,14));
		p2.setForeground(Color.black);
		image.add(p2);
		
		
		
		b1 = new JButton("CHANGE ");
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
		setLocation(0,0);
		setSize(1550,1080);
		setVisible(true);
		
	}
	
	public static void main(String[] args) {

		new Pinchange("");
		
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		
		try {
			
			String pin1 = p1.getText();
			String pin2 = p2.getText();
			
			if(!pin1.equals(pin2)) {
				JOptionPane.showMessageDialog(null, "ENTERED PIN DOES NOT MATCH!");
			}
			if(e.getSource()==b1){
				
				if(p1.getText().equals("")) {
					JOptionPane.showMessageDialog(null, "ENTER NEW PIN!");
					return;
				}
				if(p2.getText().equals("")) {
					JOptionPane.showMessageDialog(null, "RE-ENTER NEW PIN!");
					return;
				}
				
				Conn c = new Conn();
				String q1 = "update bank set pin = '"+pin1+"' where pin = '"+pin+"'";
				String q2 = "update login set pin = '"+pin1+"' where pin = '"+pin+"'";
				String q3 = "update signup3 set pin = '"+pin1+"' where pin = '"+pin+"'";
				
				c.statement.executeUpdate(q1);
				c.statement.executeUpdate(q2);
				c.statement.executeUpdate(q3);
				
				JOptionPane.showMessageDialog(null, "PIN CHANGED SUCCESSFULLY");
				
				setVisible(false);
				new Main_class(pin);
				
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
