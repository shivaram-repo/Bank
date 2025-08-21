package bank;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import java.util.Random;
import javax.swing.*;

public class Signup extends JFrame implements ActionListener{
	JButton next;
	JRadioButton r1,r2,r3,m1,m2;
	JTextField tname,tfname,date,temail,tadd,tcity,tpin,tstate;
	Random run = new Random();
	long f4 = (run.nextLong() % 9000L) + 1000L;
	String first = " " + Math.abs(f4);

	Signup(){
		super("APPLICATION FORM");
		URL imageUrl = getClass().getResource("/bank/bank.png");
		if (imageUrl != null) {
		    ImageIcon i1= new ImageIcon(imageUrl);
		    Image i2 = i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
		    ImageIcon i3= new ImageIcon(i2);
		    JLabel image = new JLabel(i3);
		    image.setBounds(25,10,100,100);
		    add(image);
		} else {
		    System.err.println("Error: bank.png not found at path 'bank/bank.png'");
		}
		
		JLabel l1 = new JLabel("APPLICATION FORM NO."+first);
		l1.setBounds(160,20,600,40);
		l1.setFont(new Font("Raleway",Font.BOLD,38));
		add(l1);
		
		JLabel l2 = new JLabel("PAGE 1");
		l2.setFont(new Font("Raleway",Font.BOLD,22));
		l2.setBounds(330,80,600,30);
		add(l2);
		
		JLabel l3 = new JLabel("PERSONAL DETAILS:");
		l3.setFont(new Font("Raleway",Font.BOLD,22));
		l3.setBounds(290,130,600,30);
		add(l3);
		
		JLabel name = new JLabel("NAME:");
		name.setFont(new Font("Raleway",Font.BOLD,20));
		name.setBounds(100,200,100,30);
		add(name);
		
		tname = new JTextField();
		tname.setFont(new Font("Raleway",Font.BOLD,14));
		tname.setBounds(320,200,400,30);
		add(tname);
		
		JLabel tname = new JLabel("FATHER'S NAME:");
		tname.setFont(new Font("Raleway",Font.BOLD,20));
		tname.setBounds(100,250,200,30);
		add(tname);
		
		tfname = new JTextField();
		tfname.setFont(new Font("Raleway",Font.BOLD,14));
		tfname.setBounds(320,250,400,30);
		add(tfname);
		
		JLabel dob = new JLabel("DOB (DD/MM/YYYY):");
		dob.setFont(new Font("Raleway",Font.BOLD,20));
		dob.setBounds(100,300,200,30);
		add(dob); 
		
		date = new JTextField();
		date.setFont(new Font("Raleway",Font.BOLD,14));
		date.setBounds(320,300,400,30);
		add(date);
		
		JLabel g = new JLabel("GENDER:");
		g.setFont(new Font("Raleway",Font.BOLD,20));
		g.setBounds(100,350,200,30);
		add(g); 
		
		r1 = new JRadioButton("MALE");
		r1.setFont(new Font("Raleway",Font.BOLD,14));
		r1.setBackground(new Color(222,255,228));
		r1.setBounds(320,350,70,30);
		add(r1);
		
		r2 = new JRadioButton("FEMALE");
		r2.setFont(new Font("Raleway",Font.BOLD,14));
		r2.setBackground(new Color(222,255,228));
		r2.setBounds(420,350,90,30);
		add(r2);
		
		r3 = new JRadioButton("OTHER");
		r3.setFont(new Font("Raleway",Font.BOLD,14));
		r3.setBackground(new Color(222,255,228));
		r3.setBounds(520,350,90,30);
		add(r3);
		
		ButtonGroup bg = new ButtonGroup();
		bg.add(r1);
		bg.add(r2);
		bg.add(r3);
		
		JLabel email = new JLabel("EMAIL ADDRESS:");
		email.setFont(new Font("Raleway",Font.BOLD,20));
		email.setBounds(100,400,400,30);
		add(email);
		
		temail = new JTextField();
		temail.setFont(new Font("Raleway",Font.BOLD,14));
		temail.setBounds(320,400,400,30);
		add(temail);
		
		JLabel mast = new JLabel("MARRIAGE STATUS:");
		mast.setFont(new Font("Raleway",Font.BOLD,20));
		mast.setBounds(100,450,400,30);
		add(mast);
		
		m1 = new JRadioButton("MARRIED");
		m1.setFont(new Font("Raleway",Font.BOLD,14));
		m1.setBackground(new Color(222,255,228));
		m1.setBounds(320,450,100,30);
		add(m1);
		
		m2 = new JRadioButton("NOT MARRIED");
		m2.setFont(new Font("Raleway",Font.BOLD,14));
		m2.setBackground(new Color(222,255,228));
		m2.setBounds(420,450,130,30);
		add(m2);
		
		ButtonGroup mm = new ButtonGroup();
		mm.add(m2);
		mm.add(m1);
		
		JLabel aadd = new JLabel("ADDRESS:");
		aadd.setFont(new Font("Raleway",Font.BOLD,20));
		aadd.setBounds(100,500,400,30);
		add(aadd);
		
		tadd = new JTextField();
		tadd.setFont(new Font("Raleway",Font.BOLD,14));
		tadd.setBounds(320,500,400,30);
		add(tadd);
		
		JLabel city = new JLabel("CITY:");
		city.setFont(new Font("Raleway",Font.BOLD,20));
		city.setBounds(100,550,400,30);
		add(city);
		
		tcity = new JTextField();
		tcity.setFont(new Font("Raleway",Font.BOLD,14));
		tcity.setBounds(320,550,400,30);
		add(tcity);
		
		JLabel pin = new JLabel("PINCODE:");
		pin.setFont(new Font("Raleway",Font.BOLD,20));
		pin.setBounds(100,600,400,30);
		add(pin);
		
		tpin = new JTextField();
		tpin.setFont(new Font("Raleway",Font.BOLD,14));
		tpin.setBounds(320,600,400,30);
		add(tpin);
		
		JLabel state = new JLabel("STATE:");
		state.setFont(new Font("Raleway",Font.BOLD,20));
		state.setBounds(100,650,400,30);
		add(state);
		
		tstate = new JTextField();
		tstate.setFont(new Font("Raleway",Font.BOLD,14));
		tstate.setBounds(320,650,400,30);
		add(tstate);
		
		next = new JButton("NEXT");
		next.setFont(new Font("Raleway",Font.BOLD,14));
		next.setBackground(Color.black);
		next.setForeground(Color.white);
		next.setBounds(620,700,80,30);
		next.addActionListener(this);
		add(next);
		
		
		
		getContentPane().setBackground(new Color(222,255,228));
		setLayout(null);
		setSize(850,800);
		setLocation(360,40);
		setVisible(true);
		
	}
	public static void main(String arg[]) {
		new Signup();
		
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		String formno = first;
		String name = tname.getText();
		String faname = tfname.getText();
		String dob = date.getText();
		String gender =null;
		if(r1.isSelected()) {
			gender = "MALE";
		}
		else if(r2.isSelected()) {
			gender ="FEMALE";
	}
		else {
			gender="OTHER";
		}
		String email = temail.getText();
		String marry =null;
		if(m1.isSelected()) {
			marry = "MARRIED";
		}
		else if(m2.isSelected()) {
			marry ="NOT MARRIED";
	}
		String address = tadd.getText();
		String city = tcity.getText();
		String pincode = tpin.getText();
		String state = tstate.getText();
		
		try {
			
			if(tname.getText().equals("")) {
				JOptionPane.showMessageDialog(null,"fill all the fields");
			}else {
				Conn con1 = new Conn();
				String q = "insert into signup values('"+formno+"','"+name+"','"+faname+"','"+dob+"','"+gender+"','"+email+"','"+marry+"','"+address+"','"+city+"','"+pincode+"','"+state+"')";
				con1.statement.executeUpdate(q);
				new Signup2(formno);
				setVisible(false);
			}
			
		}catch(Exception E) {
			E.printStackTrace();
		}
		
	
}
}
