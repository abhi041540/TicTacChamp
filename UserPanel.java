package TikTakTow;

import java.awt.Frame;
import java.awt.Panel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import TikTakTow.GamePanel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import javax.swing.JPanel;
import javax.swing.JTextField;


public class UserPanel extends Panel{
	JLabel l1,l2,l3;
	JTextField t1,t2,t3,t4;
	JButton b;
	String s1,s2;
	Frame f;Panel ip; GamePanel gp;
	public UserPanel(Frame f,String st1,String st2,GamePanel p)
	{
		this.f=f;
		gp=p;
		s1=st1;
		s2=st2;
		b = new JButton(TikTakConstants.BUTTON_PLAY);
		l1 = new JLabel(st1);
		l2 = new JLabel(st2);
		t1 = new JTextField(1);
		t2 = new JTextField(1);
		t3 = new JTextField(1);
		t4 = new JTextField(1);
		l3 = new JLabel("EACH BLOCK ADDRESS INFORMATION(ROW,COLUMN)=");
	    ip=new InstructionPanel(this);
		add(l1);add(t1);add(t2);add(l2);add(t3);add(t4);add(b);add(l3);add(ip);
		b.addActionListener(new ActionListener(){
			@Override
			public void actionPerformed(ActionEvent ae)
			{
				String r1,r2,c1,c2;
				r1=t1.getText();
				r2=t3.getText();
				c1=t2.getText();
				c2=t4.getText();
				if(r1.length()>1 || r2.length()>1 || c2.length()>1 || c1.length()>1 )
				{   
					JOptionPane.showMessageDialog(f, "enter proper address one character in a text block OR THE CHARACTER MUST BE NUMARIC");
					   t1.setText("");
				       t2.setText("");
				       t3.setText("");
				       t4.setText("");
				 
				}
				else if(r1.length()==0 || r2.length()==0 || c2.length()==0 || c1.length()==0 )
				{   
					JOptionPane.showMessageDialog(f, "enter proper address one character in a text block OR THE CHARACTER MUST BE NUMARIC");
					   t1.setText("");
				       t2.setText("");
				       t3.setText("");
				       t4.setText("");
				}  
				else if(Character.isLetter(r1.charAt(0)) || Character.isLetter(r2.charAt(0)) || Character.isLetter(c1.charAt(0)) || Character.isLetter(c2.charAt(0)))
				{
					JOptionPane.showMessageDialog(f, "enter proper address one character in a text block OR THE CHARACTER MUST BE NUMARIC");
					   t1.setText("");
				       t2.setText("");
				       t3.setText("");
				       t4.setText("");
				}
				else if(((r1.charAt(0)<40) || (r1.charAt(0)>50)) || ((r2.charAt(0)<40) || (r2.charAt(0)>50)) || ((c1.charAt(0)<40) || (c1.charAt(0)>50)) || ((c2.charAt(0)<40) || (c2.charAt(0)>50)))
				{
					JOptionPane.showMessageDialog(f, "enter proper address one character in a text block OR THE CHARACTER MUST BE NUMARIC");
					   t1.setText("");
				       t2.setText("");
				       t3.setText("");
				       t4.setText("");
				}
				else if((r1.charAt(0)==r2.charAt(0)) && (c1.charAt(0)==c2.charAt(0)))
				{
					JOptionPane.showMessageDialog(f, "BOTH PLAYERS GIVE THE SAME BLOCK ADDRESS");
					   t1.setText("");
				       t2.setText("");
				       t3.setText("");
				       t4.setText("");
				}
				else
				{
				       gp.performed(r1.charAt(0), c1.charAt(0), r2.charAt(0), c2.charAt(0));
				       t1.setText("");
				       t2.setText("");
				       t3.setText("");
				       t4.setText("");
				}
			}
			
		});
		
		
	}

}
