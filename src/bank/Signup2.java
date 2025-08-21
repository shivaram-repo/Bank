package bank;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import javax.swing.*;

public class Signup2 extends JFrame implements ActionListener{
	
	JRadioButton b1,b2,e1,e2;
	JTextField tpan,tad;
	JComboBox combo,c2,c3,c4,c5;
	String formno;
	JButton next;
	
public Signup2(String first){
		super("APPLICATION FORM");
		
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
		
		this.formno = first;
		
		JLabel l1 = new JLabel("PAGE 2:");
		l1.setFont(new Font("Raleway",Font.BOLD,22));
		l1.setBounds(350,30,600,30);
		add(l1);
		
		JLabel l2 = new JLabel("ADDITIONAL DETAILS:");
		l2.setFont(new Font("Raleway",Font.BOLD,22));
		l2.setBounds(300,90,600,30);
		add(l2);
		
		JLabel l3 = new JLabel("RELIGION:");
		l3.setFont(new Font("Raleway",Font.BOLD,18));
		l3.setBounds(100,150,100,30);
		add(l3);
		
		String religion[] = {"Hindu","Muslim","Sikh","Christian","Buddhism","Jainism","Other"};
		combo = new JComboBox(religion);
		combo.setBackground(new Color(222,255,228));
		combo.setFont(new Font("Raleway",Font.BOLD,14));
		combo.setBounds(300,150,320,30);
		add(combo);
		
		JLabel l4 = new JLabel("CATEGORY:");
		l4.setFont(new Font("Raleway",Font.BOLD,18));
		l4.setBounds(100,200,200,30);
		add(l4);

		String category[] = {"General","OBC","SC","ST","Other"};
		c2 = new JComboBox(category);
		c2.setBackground(new Color(222,255,228));
		c2.setFont(new Font("Raleway",Font.BOLD,14));
		c2.setBounds(300,200,320,30);
		add(c2);
		
		JLabel l5 = new JLabel("INCOME:");
		l5.setFont(new Font("Raleway",Font.BOLD,18));
		l5.setBounds(100,250,200,30);
		add(l5);

		String income[] = {"Null","<1,50,000","<2,00,000","<5,00,000","<10,00,000",">10,00,000"};
		c3 = new JComboBox(income);
		c3.setBackground(new Color(222,255,228));
		c3.setFont(new Font("Raleway",Font.BOLD,14));
		c3.setBounds(300,250,320,30);
		add(c3);
		
		JLabel l6 = new JLabel("EDUCATION:");
		l6.setFont(new Font("Raleway",Font.BOLD,18));
		l6.setBounds(100,300,200,30);
		add(l6);

		String edu[] = {"Non-Graduate","Under-Graduate","Post-Graduate","Doctrate","Phd","Other"};
		c4 = new JComboBox(edu);
		c4.setBackground(new Color(222,255,228));
		c4.setFont(new Font("Raleway",Font.BOLD,14));
		c4.setBounds(300,300,320,30);
		add(c4);
		
		JLabel l7 = new JLabel("OCCUPATION:");
		l7.setFont(new Font("Raleway",Font.BOLD,18));
		l7.setBounds(100,350,200,30);
		add(l7);

		String occ[] = {"Salaried","Self-Employed","Business","Student","Retired","Other"};
		c5 = new JComboBox(occ);
		c5.setBackground(new Color(222,255,228));
		c5.setFont(new Font("Raleway",Font.BOLD,14));
		c5.setBounds(300,350,320,30);
		add(c5);
		
		JLabel l8 = new JLabel("PAN NUMBER:");
		l8.setFont(new Font("Raleway",Font.BOLD,18));
		l8.setBounds(100,400,200,30);
		add(l8);
		
		tpan = new JTextField();
		tpan.setFont(new Font("Raleway",Font.BOLD,14));
		tpan.setBounds(300,400,320,30);
		add(tpan);
		
		JLabel l9 = new JLabel("ADHAAR NUMBER:");
		l9.setFont(new Font("Raleway",Font.BOLD,18));
		l9.setBounds(100,450,200,30);
		add(l9);
		
		tad = new JTextField();
		tad.setFont(new Font("Raleway",Font.BOLD,14));
		tad.setBounds(300,450,320,30);
		add(tad);
		
		JLabel l0 = new JLabel("SENIOR CITIZEN:");
		l0.setFont(new Font("Raleway",Font.BOLD,18));
		l0.setBounds(100,500,200,30);
		add(l0);
		
		b1 = new JRadioButton("YES");
		b1.setFont(new Font("Raleway",Font.BOLD,14));
		b1.setBackground(new Color(222,255,228));
		b1.setBounds(300,500,70,30);
		add(b1);
		
		b2 = new JRadioButton("NO");
		b2.setFont(new Font("Raleway",Font.BOLD,14));
		b2.setBackground(new Color(222,255,228));
		b2.setBounds(400,500,70,30);
		add(b2);
		
		ButtonGroup bg = new ButtonGroup();
		bg.add(b1);
		bg.add(b2);

		JLabel l11 = new JLabel("EXISTING ACCOUNT:");
		l11.setFont(new Font("Raleway",Font.BOLD,18));
		l11.setBounds(100,550,200,30);
		add(l11);
		
		e1 = new JRadioButton("YES");
		e1.setFont(new Font("Raleway",Font.BOLD,14));
		e1.setBackground(new Color(222,255,228));
		e1.setBounds(300,550,70,30);
		add(e1);
		
		e2 = new JRadioButton("NO");
		e2.setFont(new Font("Raleway",Font.BOLD,14));
		e2.setBackground(new Color(222,255,228));
		e2.setBounds(400,550,70,30);
		add(e2);
		
		ButtonGroup eg = new ButtonGroup();
		eg.add(e1);
		eg.add(e2);
		
		JLabel l12 = new JLabel("FORM NO:");
		l12.setFont(new Font("Raleway",Font.BOLD,14));
		l12.setBounds(650,10,80,30);
		add(l12);
		
		JLabel l13 = new JLabel(formno);
		l13.setFont(new Font("Raleway",Font.BOLD,14));
		l13.setBounds(730,10,100,30);
		add(l13);
		
		next = new JButton("NEXT");
		next.setFont(new Font("Raleway",Font.BOLD,14));
		next.setBackground(Color.black);
		next.setForeground(Color.white);
		next.setBounds(570,640,100,30);
		next.addActionListener(this);
		add(next);
		
		
		
		setLayout(null);
		setSize(850,750);
		setLocation(450,80);
		getContentPane().setBackground(new Color(222,250,228));
		setVisible(true);
	}
	


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new Signup2("");
		
	}


	@Override
	public void actionPerformed(ActionEvent e) {
		String rel = (String) combo.getSelectedItem();
		String cat = (String) c2.getSelectedItem();
		String inc = (String) c3.getSelectedItem();
		String edu = (String) c4.getSelectedItem();
		String occ = (String) c5.getSelectedItem();
		String pan = tpan.getText();
		String aad = tad.getText();
		String scitizen = "";
		if(b1.isSelected()) {
			scitizen="YES";
			
		}else if(b2.isSelected()) {
			scitizen="NO";
			
		}
		
		String existac = "";
		if(e1.isSelected()) {
			existac="YES";
			
		}else if(e2.isSelected()) {
			existac="NO";
			
		}
		try {
			
			if(tpan.getText().equals("") || tad.getText().equals("") ) {
				JOptionPane.showInternalMessageDialog(null, "Fill all the fields.");
			}
			else {
				
				Conn c1 = new Conn();
				String q = "insert into signup2 values('"+formno+"','"+rel+"','"+cat+"','"+inc+"','"+edu+"','"+occ+"','"+pan+"','"+aad+"','"+scitizen+"','"+existac+"')";
				c1.statement.executeUpdate(q);
				new Signup3(formno);
				setVisible(false);
				
			}
				
			
		}catch(Exception E){
			E.getStackTrace();
		}
		
		
	}

}

