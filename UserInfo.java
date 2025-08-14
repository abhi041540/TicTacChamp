package TikTakTow;

import java.awt.Button;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.Label;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JOptionPane;



public class UserInfo extends Frame implements ActionListener{
	Label l1,l2;
	TextField t1,t2;
	Button b;
	public UserInfo(String str)
	{
		super(str);
		Frame f1=this;
		setSize(800,500);
		setLayout(new FlowLayout());
		setVisible(true);
		setLocationRelativeTo(this);
		//setBackground(Color.yellow);
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent we)
			{
				System.exit(0);
			}
		});
		l1=new Label(TikTakConstants.PLAYER_1_LABEL);
		l2=new Label(TikTakConstants.PLAYER_2_LABEL);
		t1=new TextField(20);
		t2=new TextField(20);
		b=new Button(TikTakConstants.BUTTON_NEXT);
		add(l1);add(t1);add(l2);add(t2);add(b);
		b.addActionListener(this);
		addKeyListener(new KeyAdapter() 
		{
			@Override
			public void keyTyped(KeyEvent ke)
			{
				if(ke.getKeyChar()=='\n')
				{
					String s1,s2;
					s1=t1.getText();
					s2=t2.getText();
					if(s2.length()==0 || s1.length()==0)
					{
						t1.setText(null);
						t2.setText(null);
						JOptionPane.showMessageDialog(f1,"PLLEASE Enter VALID player Information" );
						
					}
					else 
					{
						new MainFrame(TikTakConstants.GAME_STARTED,s1,s2);
						dispose();
					}
				}
			}
		});
		revalidate();
		
	}
	@Override
	public void paint(Graphics g)
	{
		g.drawImage(TikTakConstants.USER_WINDOW_BACKGROUND,0,0,getWidth(),getHeight(), this);
	}

	public static void main(String[] args)
	{
		new UserInfo("ENTER USER DATA TO START THE GAME");

	}

	@Override
	public void actionPerformed(ActionEvent e) {
		String s1,s2;
		s1=t1.getText();
		s2=t2.getText();
		if(s2.length()!=0 && s1.length()!=0)
		{
			new MainFrame(TikTakConstants.GAME_STARTED,s1,s2);
			dispose();
		}
		else {
			t1.setText(null);
			t2.setText(null);
			JOptionPane.showMessageDialog(this, "Enter player Information Properly");
		}
		
	}

}
