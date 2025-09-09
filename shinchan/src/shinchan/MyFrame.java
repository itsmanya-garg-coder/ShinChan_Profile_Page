package shinchan;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class MyFrame extends JFrame implements ActionListener{
	  
	public JButton parentsBtn1,parentsBtn2,childrenBtn1,childrenBtn2;
	public  JButton sisterBtn,brotherBtn,wifeBtn,husbandBtn,fatherBtn,motherBtn,himaBtn,shinBtn;
	public CardLayout cardLayout;
	
	public JPanel pages(Color frameColor,String titleText,String photo,String name,int age, String feild,String feildName,JButton button1,JButton button2 ) {
		
		JPanel panel= new JPanel();
		panel.setLayout(new BorderLayout());
		
		JPanel header= new  JPanel();
		header.setLayout(new FlowLayout());
		header.setPreferredSize(new Dimension(100,70));
		header.setBackground(new Color(250, 182, 225));
		
		JPanel contain= new JPanel();
		contain.setLayout(new FlowLayout());
		contain.setBackground(frameColor);
		
		JPanel footer = new JPanel();
		footer.setLayout(new FlowLayout());
		footer.setPreferredSize(new Dimension(100,70));
		footer.setBackground(frameColor);
		
		JLabel title = new JLabel();
		title.setText(titleText);
		title.setHorizontalAlignment(JLabel.CENTER);
		title.setVerticalAlignment(JLabel.CENTER);
		title.setFont(new Font("MV BOli",Font.BOLD,40));
		
		JLabel label = new JLabel();
		ImageIcon image= new ImageIcon(photo);
		Image scaledImage =image.getImage().getScaledInstance(150, 150, 100);// scale the image icon
		ImageIcon scaledImg = new ImageIcon(scaledImage);//make instance of scaled image
		
		label.setText("<html>Name: "+ name + "<br>Age: "+age+" years<br>"+feild+" : "+feildName+" </html>");
		label.setIcon(scaledImg);
		label.setHorizontalAlignment(JLabel.CENTER);
		label.setVerticalAlignment(JLabel.CENTER);
		label.setHorizontalTextPosition(JLabel.CENTER);
		label.setVerticalTextPosition(JLabel.BOTTOM); 
		label.setIconTextGap(25);
		label.setFont(new Font("MV BOli",Font.BOLD,20));
		
		contain.add(label);
		header.add(title);
		footer.add(button1);
		footer.add(button2);
		panel.add(header,BorderLayout.NORTH);
		panel.add(contain,BorderLayout.CENTER);
		panel.add(footer,BorderLayout.SOUTH);
		
		return panel;
		
	}
	public JPanel choose(Color frameColor,JButton button1,String name1,String image1 ,JButton button2,String name2,String image2) {
		JPanel panel= new JPanel();
		JPanel header=new JPanel();
		JLabel head= new JLabel();
		
		panel.setLayout(new FlowLayout());
		panel.setBackground(frameColor);
		
		head.setText("Choose One ...");
		head.setFont(new Font("MV BOli",Font.BOLD,40));
		head.setIconTextGap(100);
		header.setBackground(frameColor);
		header.setPreferredSize(new Dimension(300,130));
		
		
		button1.setText(name1);
		ImageIcon scaledImg1 = new ImageIcon(new ImageIcon(image1).getImage().getScaledInstance(160, 150, 100));//make instance of scaled image
		button1.setIcon(scaledImg1);
		button1.setPreferredSize(new Dimension(160,190));
		button1.setHorizontalTextPosition(SwingConstants.CENTER); 
		button1.setVerticalTextPosition(SwingConstants.BOTTOM);   
		button1.setFont(new Font("MV BOli",Font.BOLD,20));
		button1.setBackground(Color.pink);
		
		
		button2.setText(name2);
		ImageIcon scaledImg2 = new ImageIcon(new ImageIcon(image2).getImage().getScaledInstance(160, 150, 100));
		button2.setIcon(scaledImg2);
		button2.setHorizontalTextPosition(SwingConstants.CENTER);
		button2.setVerticalTextPosition(SwingConstants.BOTTOM);   
		button2.setPreferredSize(new Dimension(160,190));
		button2.setFont(new Font("MV BOli",Font.BOLD,20));
		button2.setBackground(Color.pink);
		
		button1.addActionListener(this);
		button2.addActionListener(this);
		
		header.add(head);
		panel.add(header);
		panel.add(button1);
		panel.add(button2);
		
		return panel;
	}
	
	MyFrame(){
		
		cardLayout=new CardLayout();
		
		//frame setup
		this.setTitle("Profile Card");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setSize(350, 480);
		this.setResizable(false);
		this.getContentPane().setBackground(new Color(250, 207, 234));
		this.setLayout(cardLayout);// does not set the layout of frame but of contentPlane
		ImageIcon image = new ImageIcon("ShinchanProfile.png");
		this.setIconImage(image.getImage());
		this.getContentPane().setBackground(new Color(230, 186, 222));
		
		Color frameColor= this.getContentPane().getBackground();
		
		 parentsBtn1 = new JButton("Parents");
		 parentsBtn2 = new JButton("Parents");
	     sisterBtn  = new JButton("Sister");
	     brotherBtn = new JButton("Brother");
	     childrenBtn1 = new JButton("Kids");
	     childrenBtn2 = new JButton("Kids");
	     wifeBtn = new JButton("Wife");
	     husbandBtn = new JButton("Husband");
	     fatherBtn = new JButton("Father");
	     motherBtn = new JButton("Mother");
	     himaBtn= new JButton("Himawari");
	     shinBtn= new JButton("ShinChan");
	     

	     parentsBtn1.setFocusable(false);
	     parentsBtn2.setFocusable(false);
	     sisterBtn.setFocusable(false);
	     brotherBtn.setFocusable(false);
	     childrenBtn1.setFocusable(false);
	     childrenBtn2.setFocusable(false);
	     wifeBtn.setFocusable(false);
	     husbandBtn.setFocusable(false);

	     parentsBtn1.addActionListener(this);
	     parentsBtn2.addActionListener(this);
	     sisterBtn.addActionListener(this);
	     brotherBtn.addActionListener(this);
	     childrenBtn1.addActionListener(this);
	     childrenBtn2.addActionListener(this);
	     wifeBtn.addActionListener(this);
	     husbandBtn.addActionListener(this);
		
		// Page 1: ShinChan
		JPanel shinChan =pages(frameColor,"SHINCHAN","Shinchan.png","ShinChan Nohara",5,"School","Futaba Kindergarten",parentsBtn1,sisterBtn);
		
		// page 2: himawari 
		JPanel himawari =pages(frameColor,"HIMAWARI","himawari.png","Himawari Nohara",1,"School","NA",parentsBtn2,brotherBtn);
		
		// pages 3: hiroshi
		JPanel hiroshi = pages(frameColor,"HIROSHI","hiroshi.png","Hiroshi Nohara",35,"Occupation","Office Worker",childrenBtn1,wifeBtn);
		
		// pages 4: mitsi
		JPanel mitsi = pages(frameColor,"MISAE","Misae.png","Misae Nohara",29,"Occupation","Housewife",childrenBtn2,husbandBtn);
		
		// choice page 1
		JPanel chooseParent= choose(frameColor,fatherBtn,"Father","hiroshi.png",motherBtn,"Mother","Misae.png");
		
		// choice page 2
		JPanel chooseChild= choose(frameColor,shinBtn,"ShinChan","Shinchan.png",himaBtn,"Himawari","himawari.png");
		
		//adding to frame
		this.add(shinChan,"ShinChan");
		this.add(himawari,"Hima");
		this.add(mitsi,"Mitsi");
		this.add(hiroshi,"hiroshi");
		this.add(chooseParent,"chooseParent");
		this.add(chooseChild,"chooseChild");
		
				
		this.setVisible(true);
		this.revalidate();// refresh layout
		this.repaint();// repaint UI
		cardLayout.show(this.getContentPane(), "ShinChan");
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		
		if(e.getSource()==sisterBtn||e.getSource()==himaBtn) {
			cardLayout.show(this.getContentPane(),"Hima");
		}
		else if(e.getSource()==brotherBtn||e.getSource()==shinBtn) {
			cardLayout.show(this.getContentPane(), "ShinChan");
		}
		else if(e.getSource()==motherBtn||e.getSource()==wifeBtn) {
			cardLayout.show(this.getContentPane(), "Mitsi");
		}
		else if(e.getSource()==fatherBtn||e.getSource()==husbandBtn) {
			cardLayout.show(this.getContentPane(), "hiroshi");
		}
		if(e.getSource()==parentsBtn1||e.getSource()==parentsBtn2) {
			cardLayout.show(this.getContentPane(),"chooseParent");
		}
		if(e.getSource()==childrenBtn1||e.getSource()==childrenBtn2) {
			cardLayout.show(this.getContentPane(),"chooseChild");
		}
	}
	
}
