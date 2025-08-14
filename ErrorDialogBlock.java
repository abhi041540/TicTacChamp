package TikTakTow;

import java.awt.Button;
import java.awt.Dialog;
import java.awt.Frame;
import java.awt.Label;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class ErrorDialogBlock extends Dialog
{
    Label jl;
    Button jb;
	public ErrorDialogBlock(Frame f,String st)
	{
		super(f);
		setSize(400,200);
		setModal(true);
		setVisible(true);
		setLocationRelativeTo(this);
		jl = new Label(st);
		jb=new Button(TikTakConstants.BUTTON_CONTINUE);
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e)
			{
				System.exit(0);
			}
		});
		jb.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent ae)
			{
				dispose();
				f.setVisible(true);
			}
		});
		add(jl);add(jb);
		
	}
}
