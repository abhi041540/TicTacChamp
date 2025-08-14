package TikTakTow;

import java.awt.Button;
import java.awt.GridLayout;
import java.awt.Panel;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JTextField;

public class InstructionPanel extends Panel implements ActionListener
{
	Button b1,b2,b3,b4,b5,b6,b7,b8,b9;
	UserPanel p;
	JTextField t1,t2,t3,t4;
	public InstructionPanel(UserPanel pp)
	{
		p=pp;
		setLayout(new GridLayout(3,3,5,5));
		b1=new Button("0,0");
		b2=new Button("0,1");
		b3=new Button("0,2");
		b4=new Button("1,0");
		b5=new Button("1,1");
		b6=new Button("1,2");
		b7=new Button("2,0");
		b8=new Button("2,1");
		b9=new Button("2,2");
		add(b1);add(b2);add(b3);add(b4);add(b5);add(b6);add(b7);add(b8);add(b9);
		b1.addActionListener(this);
		b2.addActionListener(this);
		b3.addActionListener(this);
		b4.addActionListener(this);
		b5.addActionListener(this);
		b6.addActionListener(this);
		b7.addActionListener(this);
		b8.addActionListener(this);
		b9.addActionListener(this);
		
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		String bt;
		t1=p.t1;t2=p.t2;t3=p.t3;t4=p.t4;
		//System.out.println(t1.getText()+","+t2.getText()+","+t3.getText()+","+t4.getText());
		if((t1.getText().isEmpty() || t2.getText().isEmpty()) && (!t3.getText().isEmpty() && !t4.getText().isEmpty()))
		{
			bt=e.getActionCommand();
			p.t1.setText(bt.substring(0, 1));
			p.t2.setText(bt.substring(2));	
		}
		else if((t3.getText().isEmpty() || t4.getText().isEmpty()) && (!t1.getText().isEmpty() && !t2.getText().isEmpty()))
		{
			bt=e.getActionCommand();
			t3.setText(bt.substring(0, 1));
			t4.setText(bt.substring(2));	
		}
		else if((t1.getText().isEmpty() && t2.getText().isEmpty()) && (t3.getText().isEmpty() && t4.getText().isEmpty()))
		{
			bt=e.getActionCommand();
			p.t1.setText(bt.substring(0, 1));
			p.t2.setText(bt.substring(2));	
		}
		else if((t1.getText().isEmpty() || t2.getText().isEmpty()) && (t3.getText().isEmpty() || t4.getText().isEmpty()))
		{
			bt=e.getActionCommand();
			p.t1.setText(bt.substring(0, 1));
			p.t2.setText(bt.substring(2));	
		}
		else if((!t1.getText().isEmpty() && !t2.getText().isEmpty()) && (!t3.getText().isEmpty() && !t4.getText().isEmpty()))
		{
			bt=e.getActionCommand();
			t3.setText(bt.substring(0, 1));
			t4.setText(bt.substring(2));	
		}
		
		
	}

}
