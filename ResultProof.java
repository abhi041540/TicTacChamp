package TikTakTow;

import java.awt.GridLayout;
import java.awt.Panel;

import javax.swing.JButton;

public class ResultProof extends Panel 
{
	JButton b1,b2,b3,b4,b5,b6,b7,b8,b9;
public ResultProof(int a[][])
{
	if(a[0][0]==1)
	{
		b1=new JButton("X");
	}
	else if(a[0][0]==2)
	{
		b1=new JButton("O");
	}
	else
	{
		b1=new JButton("null");
	}
	if(a[0][1]==1)
	{
		b2=new JButton("X");
	}
	else if(a[0][1]==2)
	{
		b2=new JButton("O");
	}
	else
	{
		b2=new JButton("null");
	}
	if(a[0][2]==1)
	{
		b3=new JButton("X");
	}
	else if(a[0][2]==2)
	{
		b3=new JButton("O");
	}
	else
	{
		b3=new JButton("null");
	}
	if(a[1][0]==1)
	{
		b4=new JButton("X");
	}
	else if(a[1][0]==2)
	{
		b4=new JButton("O");
	}
	else
	{
		b4=new JButton("null");
	}
	if(a[1][1]==1)
	{
		b5=new JButton("X");
	}
	else if(a[1][1]==2)
	{
		b5=new JButton("O");
	}
	else
	{
		b5=new JButton("null");
	}
	if(a[1][2]==1)
	{
		b6=new JButton("X");
	}
	else if(a[1][2]==2)
	{
		b6=new JButton("O");
	}
	else
	{
		b6=new JButton("null");
	}
	if(a[2][0]==1)
	{
		b7=new JButton("X");
	}
	else if(a[2][0]==2)
	{
		b7=new JButton("O");
	}
	else
	{
		b7=new JButton("null");
	}
	if(a[2][1]==1)
	{
		b8=new JButton("X");
	}
	else if(a[2][1]==2)
	{
		b8=new JButton("O");
	}
	else
	{
		b8=new JButton("null");
	}
	if(a[2][2]==1)
	{
		b9=new JButton("X");
	}
	else if(a[2][2]==2)
	{
		b9=new JButton("O");
	}
	else
	{
		b9=new JButton("null");
	}
	setLayout(new GridLayout(3,3,10,10));
	if(b1!=null)
     	add(b1);
	if(b2!=null)
	    add(b2);
	if(b3!=null)
		add(b3);
	if(b4!=null)
	    add(b4);
	if(b5!=null)
		add(b5);
	if(b6!=null)
		add(b6);
	if(b7!=null)
		add(b7);
	if(b8!=null)
		add(b8);
	if(b9!=null)
		add(b9);
	
}
}
