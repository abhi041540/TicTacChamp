package TikTakTow;

import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Panel;

import javax.swing.JButton;
import javax.swing.JOptionPane;

public class GamePanel extends Panel 
{
	JButton b1,b2,b3,b4,b5,b6,b7,b8,b9;
	int a[][]=new int[3][3],ri1,ci1,ri2,ci2,pl1=0,pl2=0;
	MainFrame mf;String p1n,p2n;Font fon;
 public GamePanel(MainFrame f,String p1n,String p2n)
 {
	 mf=f;
	 fon=new Font("Arial",Font.BOLD,20);
	this.p1n=p1n;this.p2n=p2n;
	setLayout(new GridLayout(3,3,10,10)); 
	for(int i=0;i<=2;i++)
	{
		for(int j=0;j<=2;j++)
		{
			a[i][j]=0;
		}
	}
	b1=new JButton("null");
	b2=new JButton("null");
	b3=new JButton("null");
	b4=new JButton("null");
	b5=new JButton("null");
	b6=new JButton("null");
	b7=new JButton("null");
	b8=new JButton("null");
	b9=new JButton("null");
	add(b1);add(b2);add(b3);add(b4);add(b5);add(b6);add(b7);add(b8);add(b9);
	b1.setFont(fon);
	b2.setFont(fon);
	b3.setFont(fon);
	b4.setFont(fon);
	b5.setFont(fon);
	b6.setFont(fon);
	b7.setFont(fon);
	b8.setFont(fon);
	b9.setFont(fon);
	
 }
 
public void performed(char r1,char c1,char r2,char c2)
 {
	 int n1=0,n2=0;
	 pl1=0;pl2=0;
	 ri1=Character.getNumericValue(r1);
	 ci1=Character.getNumericValue(c1);
	 ri2=Character.getNumericValue(r2);
	 ci2=Character.getNumericValue(c2);
	 if(a[ri1][ci1]==0)
	 {
		 a[ri1][ci1]=1;
	 }
	 else
	 {
		 n1=1;
		 JOptionPane.showMessageDialog(mf, p1n+" Has ENTERED THE FILLED BLOCK ADDRESS");
	 }
	 if(a[ri2][ci2]==0)
	 {
		 a[ri2][ci2]=2;
	 }
	 else
	 {
		 n2=1;
		 JOptionPane.showMessageDialog(mf, p2n+" HAS ENTERED THE FILLED BLOCK ADDRESS");
	 }
	 if(n1==0) 
	 {
		 int ad=(ri1*3)+(ci1+1);
		switch(ad)
		{
		case(1):
			b1.setText("X");
		break;
		 case(2):
			b2.setText("X");
		break;
		case(3):
			b3.setText("X");
		break;
		case(4):
			b4.setText("X");
		break;
		case(5):
			b5.setText("X");
		break;
		case(6):
			b6.setText("X");
		break;
		case(7):
			b7.setText("X");
		break;
		case(8):
			b8.setText("X");
		break;
		case(9):
			b9.setText("X");
		break;
		}
		
	 }
	 if(n2==0)
	 {
		 int ad=(ri2*3)+(ci2+1);
			switch(ad)
			{
			case(1):
				b1.setText("O");
			break;
			 case(2):
				b2.setText("O");
			break;
			case(3):
				b3.setText("O");
			break;
			case(4):
				b4.setText("O");
			break;
			case(5):
				b5.setText("O");
			break;
			case(6):
				b6.setText("O");
			break;
			case(7):
				b7.setText("O");
			break;
			case(8):
				b8.setText("O");
			break;
			case(9):
				b9.setText("O");
			break;
			}
	 }
	 
	 if(n1==0)
	 {
		 int h=0,v=0,d1=0,d2=0;
		 for(int i=0;i<=2;i++)
		 {
			 if(a[i][ci1]==1)
			 {
				 h+=1;
			 }
			 if(a[ri1][i]==1)
			 {
				 v+=1;
			 }
		 }
		 if((v!=3) && (h!=3))
		 {
			int rb=ri1,cb=ci1,m=0;
			for(;m!=1;)
			{
				rb=rb-1;
				cb=cb+1;
				if((rb>2||rb<0) || (cb>2||cb<0))
				{
					m=1;
					break;
				}
			}
			rb=rb+1;cb=cb-1;m=0;
			for(;m!=1;)
			{
				if(a[rb][cb]==1)
				{
					d1+=1;
				}
				rb=rb+1;cb=cb-1;
				if((rb>2||rb<0) || (cb>2||cb<0))
				{
					m=1;
					break;
				}
			}
			if(d1!=3)
			{
				rb=ri1;cb=ci1;m=0;
				for(;m!=1;)
				{
					rb=rb-1;
					cb=cb-1;
					if((rb>2||rb<0) || (cb>2||cb<0))
					{
						m=1;
						break;
					}
				}
				rb=rb+1;cb=cb+1;m=0;
				for(;m!=1;) 
				{
					if(a[rb][cb]==1)
					{
						d2+=1;
					}
					rb=rb+1;
					cb=cb+1;
					if((rb>2||rb<0) || (cb>2||cb<0))
					{
						m=1;
						break;
					}
				}
				if(d2==3)
				{
					pl1=1;
				}
				
				
			}
			else
			{
				pl1=1;
			}
		 }
		 else
		 {
			 pl1=1;
		 }
	 }
	 if(n2==0)
	 {
		 int h=0,v=0,d1=0,d2=0;
		 for(int i=0;i<=2;i++)
		 {
			 if(a[i][ci2]==2)
			 {
				 h+=1;
			 }
			 if(a[ri2][i]==2)
			 {
				 v+=1;
			 }
		 }
		 if((v!=3) && (h!=3))
		 {
			int rb=ri2,cb=ci2,m=0;
			for(;m!=1;)
			{
				rb=rb-1;
				cb=cb+1;
				if((rb>2||rb<0) || (cb>2||cb<0))
				{
					m=1;
					break;
				}
			}
			rb=rb+1;cb=cb-1;m=0;
			for(;m!=1;)
			{
				if(a[rb][cb]==2)
				{
					d1+=1;
				}
				rb=rb+1;cb=cb-1;
				if((rb>2||rb<0) || (cb>2||cb<0))
				{
					m=1;
					break;
				}
			}
			if(d1!=3)
			{
				rb=ri2;cb=ci2;m=0;
				for(;m!=1;)
				{
					rb=rb-1;
					cb=cb-1;
					if((rb>2||rb<0) || (cb>2||cb<0))
					{
						m=1;
						break;
					}
				}
				rb=rb+1;cb=cb+1;m=0;
				for(;m!=1;) 
				{
					if(a[rb][cb]==2)
					{
						d2+=1;
					}
					rb=rb+1;
					cb=cb+1;
					if((rb>2||rb<0) || (cb>2||cb<0))
					{
						m=1;
						break;
					}
				}
				if(d2==3)
				{
					pl2=1;
				}
				
				
			}
			else
			{
				pl2=1;
				
			}
		 }
		 else
		 {
			 pl2=1;
		 }
	 }
	 int i1=0;
	  for(int i=0;i<=2;i++)
	  {
		  for(int j=0;j<=2;j++)
		  {
			  if(a[i][j]!=0)
			  {
				  i1++;
			  }
			  
		  }
	  }
	 if(pl1==1 && pl2!=1)
	 {
		 new WinnerWindow(a,"CONGRATULATIONS TO' "+p1n+" 'FOR WINNING THIS ROUND"); 
		 mf.setVisible(false);
	 	 }
	 else if(pl1!=1 && pl2==1)
	 {
		 new WinnerWindow(a,"CONGRATULATIONS TO' "+p2n+" 'FOR WINNING THIS ROUND");
		 mf.setVisible(false);
	 }
	 else if(pl1==1 && pl2==1)
	 {
		 new WinnerWindow(a,"THE GAME BETWEEN' "+p1n+" 'AND' "+p2n+" 'ENDED IN A DRAW");
		 mf.setVisible(false);
	 }
	 
	  else if(i1==8)
	 {
		 new WinnerWindow(a,"THE GAME BETWEEN' "+p1n+" 'AND' "+p2n+" 'ENDED IN A DRAW");
		 mf.setVisible(false);
	 }
	 }
 }

