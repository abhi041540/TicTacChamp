package TikTakTow;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.ScrollPane;
import java.awt.Toolkit;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JFrame;
import javax.swing.JSplitPane;

public class MainFrame extends JFrame {
	String p1,p2;
	JSplitPane sp;
	Dimension ds;
	JFrame jf;
	public MainFrame(String st,String st1,String st2)
	{
		super(st);
		p1=st1;
		jf=this;
		p2=st2;
		setSize(Toolkit.getDefaultToolkit().getScreenSize());
		setVisible(true);
		setLayout(new FlowLayout());
		getContentPane().setBackground(Color.magenta);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
//		addWindowFocusListener(new WindowAdapter() {
//			public void windowClosing(WindowEvent we)
//			{
//
//
//			}
//		});
		sp=new JSplitPane();
		add(sp);
		ds=new Dimension(500,500);
		sp.setEnabled(false);
		sp.setOrientation(JSplitPane.VERTICAL_SPLIT);
    	GamePanel gp=new GamePanel(this,p1,p2);
    	UserPanel up=new UserPanel(this,p1,p2,gp);
        sp.setLeftComponent(up);
    	sp.setRightComponent(gp);
    	gp.setPreferredSize(ds);
    	gp.setPreferredSize(ds);
	}
	@Override
	public void paint(Graphics g)
	{
		g.drawImage(TikTakConstants.MANE_FRAME_BACKGROUND,0,0, getWidth(),getHeight(),this);
	}
}
