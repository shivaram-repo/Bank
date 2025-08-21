package bank;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import java.util.Random;

import javax.swing.*;

public class Signup3 extends JFrame implements ActionListener{

	JRadioButton r1,r2,r3,r4;
	JCheckBox c1,c2,c3,c4,c5,c6,c7;
	JButton s,c;
	String formno;
	
	public Signup3(String formno) {
		
		super("APPLICATION FORM:");
		this.formno = formno;
		URL imageUrl = getClass().getResource("/bank/bank.png");
		if (imageUrl != null) {
		    ImageIcon i1= new ImageIcon(imageUrl);
		    Image i2 = i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
		    ImageIcon i3= new ImageIcon(i2);
		    JLabel image = new JLabel(i3);
		    image.setBounds(50,20,100,100);
		    add(image);
		} else {
		    System.err.println("Error: bank.png not found at path 'bank/bank.png'");
		}
		
		JLabel l1 = new JLabel("PAGE 3:");
		l1.setFont(new Font("Raleway",Font.BOLD,22));
		l1.setBounds(350,30,600,30);
		add(l1);
		
		JLabel l2 = new JLabel("ACCOUNT DETAILS");
		l2.setFont(new Font("Raleway",Font.BOLD,22));
		l2.setBounds(300,90,600,30);
		add(l2);
		
		JLabel l3 = new JLabel("ACCOUNT TYPE:");
		l3.setFont(new Font("Raleway",Font.BOLD,18));
		l3.setBounds(100,150,200,30);
		add(l3);
		
		r1 = new JRadioButton("SAVING ACCOUNT");
		r1.setFont(new Font("Raleway",Font.BOLD,14));
		r1.setBackground(new Color(222,250,228));
		r1.setBounds(120,190,200,30);
		add(r1);
		
		r2 = new JRadioButton("FIXED DEOPSIT ACCOUNT");
		r2.setFont(new Font("Raleway",Font.BOLD,14));
		r2.setBackground(new Color(222,250,228));
		r2.setBounds(330,190,300,30);
		add(r2);
		
		r3 = new JRadioButton("CURRENT ACCOUNT");
		r3.setFont(new Font("Raleway",Font.BOLD,14));
		r3.setBackground(new Color(222,250,228));
		r3.setBounds(120,230,200,30);
		add(r3);
		
		r4 = new JRadioButton("RECCURING DEPOSIT ACCOUNT");
		r4.setFont(new Font("Raleway",Font.BOLD,14));
		r4.setBackground(new Color(222,250,228));
		r4.setBounds(330,230,300,30);
		add(r4);
		
		ButtonGroup bg = new ButtonGroup();
		bg.add(r1);
		bg.add(r2);
		bg.add(r3);
		bg.add(r4);
		
		JLabel l4 = new JLabel("CARD NUMBER:");
		l4.setFont(new Font("Raleway",Font.BOLD,18));
		l4.setBounds(100,280,200,30);
		add(l4);
		
		JLabel l5 = new JLabel("(your 16-digit card number)");
		l5.setFont(new Font("Raleway",Font.BOLD,12));
		l5.setBounds(100,300,200,30);
		add(l5);
		
		JLabel l6 = new JLabel("XXXX-XXXX-XXXX-5731");
		l6.setFont(new Font("Raleway",Font.BOLD,18));
		l6.setBounds(330,280,250,30);
		add(l6);
		
		JLabel l7 = new JLabel("(it would appear on ctm card/cheque book statements)");
		l7.setFont(new Font("Raleway",Font.BOLD,12));
		l7.setBounds(330,300,350,30);
		add(l7);
		
		JLabel l8 = new JLabel("PIN:");
		l8.setFont(new Font("Raleway",Font.BOLD,18));
		l8.setBounds(100,340,200,30);
		add(l8);
		
		JLabel l9 = new JLabel("XXXX");
		l9.setFont(new Font("Raleway",Font.BOLD,18));
		l9.setBounds(330,340,200,30);
		add(l9);
		
		JLabel l0 = new JLabel("(4-digit password)");
		l0.setFont(new Font("Raleway",Font.BOLD,12));
		l0.setBounds(100,360,200,30);
		add(l0);
		
		JLabel l11 = new JLabel("SERVICES REQUIRED:");
		l11.setFont(new Font("Raleway",Font.BOLD,18));
		l11.setBounds(100,400,200,30);
		add(l11);
		
		c1 = new JCheckBox("ATM CARD");
		c1.setBackground(new Color(222,250,228));
		c1.setFont(new Font("Raleway",Font.BOLD,16));
		c1.setBounds(120,440,200,30);
		add(c1);
		
		c2 = new JCheckBox("Internet Banking");
		c2.setBackground(new Color(222,250,228));
		c2.setFont(new Font("Raleway",Font.BOLD,16));
		c2.setBounds(330,440,200,30);
		add(c2);
		
		c3 = new JCheckBox("Mobile Banking");
		c3.setBackground(new Color(222,250,228));
		c3.setFont(new Font("Raleway",Font.BOLD,16));
		c3.setBounds(120,480,200,30);
		add(c3);
		
		c4 = new JCheckBox("E-mail Alerts");
		c4.setBackground(new Color(222,250,228));
		c4.setFont(new Font("Raleway",Font.BOLD,16));
		c4.setBounds(330,480,200,30);
		add(c4);
		
		c5 = new JCheckBox("Cheque Book");
		c5.setBackground(new Color(222,250,228));
		c5.setFont(new Font("Raleway",Font.BOLD,16));
		c5.setBounds(120,520,200,30);
		add(c5);
		
		c6 = new JCheckBox("E-Statement");
		c6.setBackground(new Color(222,250,228));
		c6.setFont(new Font("Raleway",Font.BOLD,16));
		c6.setBounds(330,520,200,30);
		add(c6);
		
		c7 = new JCheckBox("I here by declares that the above entered details are correct to the best of my interest.",true);
		c7.setBackground(new Color(222,250,228));
		c7.setFont(new Font("Raleway",Font.BOLD,12));
		c7.setBounds(100,600,800,20);
		add(c7);
		
		JLabel l12 = new JLabel("FORM No:");
		l12.setFont(new Font("Raleway",Font.BOLD,14));
		l12.setBounds(650,10,80,30);
		add(l12);
		
		JLabel l13 = new JLabel(formno);
		l13.setFont(new Font("Raleway",Font.BOLD,14));
		l13.setBounds(730,10,100,30);
		add(l13);
		
		s = new JButton("SUBMIT");
		s.setFont(new Font("Raleway",Font.BOLD,14));
		s.setBackground(Color.black);
		s.setForeground(Color.white);
		s.setBounds(420,700,100,30);
		s.addActionListener(this);
		add(s);
		
		c = new JButton("CANCEL");
		c.setFont(new Font("Raleway",Font.BOLD,14));
		c.setBackground(Color.black);
		c.setForeground(Color.white);
		c.setBounds(250,700,100,30);
		c.addActionListener(this);
		add(c);
	
		
		getContentPane().setBackground(new Color(222,250,228));
		setLayout(null);
		setSize(850,800);
		setLocation(400,20);
		setVisible(true);
		
		
	}
	public static void main(String[] args) {
		new Signup3("");
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		String act = "";
		if(r1.isSelected()) {
			act = "Saving Account";
		}
		else if(r2.isSelected()) {
			act = "Fixed Deposit Account";
		}
		else if(r3.isSelected()) {
			act = "Current Account";
		}
		else if(r4.isSelected()) {
			act = "Reccuring Deposit Account";
		}
		
		Random ran = new Random();
		long first7 = (ran.nextLong() % 90000000L)+ 1409963000000000L ;
		String cardno = ""+Math.abs(first7);
		long first3 = (ran.nextLong() % 9000L)+ 1000L;
		String pin = ""+Math.abs(first3);
		String serv = "";
		 
		if(c1.isSelected()) {
			serv += "ATM CARD ";
		}
		else if(c2.isSelected()) {
			serv +="Internet Banking";
		}
		else if(c3.isSelected()) {
			serv +="Mobile Banking";
		}
		else if(c4.isSelected()) {
			serv +="E-mail Alerts";
		}
		else if(c5.isSelected()) {
			serv +="Cheque Book";
		}
		else if(c6.isSelected()) {
			serv +="E-Statement";
		}
		
		try {
			
			if(e.getSource()==s) {
				if(act.equals("")) {
					JOptionPane.showMessageDialog(null,"Fill all the fields.");
				}
				else {
					Conn c1 = new Conn();
					String q1="insert into signup3 values('"+formno+"','"+act+"','"+cardno+"','"+pin+"','"+serv+"')";
					String q2="insert into login values('"+formno+"','"+cardno+"','"+pin+"')";
					c1.statement.executeUpdate(q1);
					c1.statement.executeUpdate(q2);
					JOptionPane.showMessageDialog(null,"Card Number :"+cardno+"\n Pin :"+pin+"");
					new Deposit(pin);
					setVisible(false);
					
				}
			}
			else if(e.getSource()==c) {
				
				System.exit(0);
				
			}
			
		}catch(Exception E) {
			E.printStackTrace();
		}
		
	}

}









