package TikTakTow;

import java.awt.Button;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.Panel;
import java.awt.Toolkit;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JSplitPane;


public class WinnerWindow extends JFrame
{
	Button jb;
	JSplitPane sp;
	
public WinnerWindow(int b[][],String str)
{
	setSize(800,700);
	setVisible(true);
	jb=new Button(str);
	setLayout(new FlowLayout());
	sp=new JSplitPane();
	sp.setEnabled(false);
	sp.setOrientation(JSplitPane.VERTICAL_SPLIT);
	sp.setLeftComponent(jb);
	Panel p= new ResultProof(b);
	sp.setRightComponent(p);
	p.setPreferredSize(new Dimension(500,500));
     this.getContentPane().add(sp);
	addWindowListener(new WindowAdapter() {
		@Override
		public void windowClosing(WindowEvent we)
		{
			System.exit(0);
		}
	});
	
}
@Override
public void paint(Graphics g)
{
	g.drawImage(TikTakConstants.WINNING_WINDOW_BACKGROUND,0,0,getWidth(),getHeight(), this);
}

}
