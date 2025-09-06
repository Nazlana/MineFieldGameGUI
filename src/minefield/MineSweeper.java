package minefield;

import java.awt.GridLayout;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.Iterator;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class MineSweeper implements MouseListener {
	JFrame frame;
	Btn[][] board= new Btn[10][10];
	int openButton;
public MineSweeper() {
	openButton=0; 
	frame = new JFrame("MineSweeper");
	frame.setSize(800,800);
	frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	frame.setLayout(new GridLayout(10,10)); //grid görüntüde tutar. array kodda 
	
	for (int row=0 ; row < board.length; row++) {
		for (int column=0; column <board[0].length; column++) {
			Btn b= new Btn(row, column);
			frame.add(b);
			b.addMouseListener(this);
			board[row][column]=b;
		}
		
	}
	generatedMine();
	updateCount();
	printMine();
	
	frame.setVisible(true);
}
public void generatedMine() {
	int i=0;
	while(i<10) {
		int randomRow= (int) (Math.random() * board.length);
		int randomColumn = (int) (Math.random() * board[0].length);
		while(board[randomRow][randomColumn].isMine()) { // varsa tekrar mayın üret
			randomRow= (int) (Math.random() * board.length);
			randomColumn = (int) (Math.random() * board[0].length);
		}
		
		board[randomRow][randomColumn].setMine(true);
		i++;
	}
	
}

public void print() {
	for (int row=0 ; row < board.length; row++) {
		for (int column=0; column <board[0].length; column++) {
			if (board[row][column].isMine()) {
				board[row][column].setText(" ");
				ImageIcon mineIcon = new ImageIcon(getClass().getResource("/mine.jpg"));
				board[row][column].setIcon(mineIcon);
				
				}else {
					board[row][column].setText(board[row][column].getCount()+"");
					board[row][column].setEnabled(false); 
				}
		}
	
}
}
public void printMine() {
	for (int row=0 ; row < board.length; row++) {
		for (int column=0; column <board[0].length; column++) {
			if (board[row][column].isMine()) {
				board[row][column].setText(" ");
				ImageIcon mineIcon = new ImageIcon(getClass().getResource("/mine.jpg"));
				board[row][column].setIcon(mineIcon);
				
				} 
		}
	}	
}

public void updateCount() { //çevrede ne kadar mayın varsa onun sayısı gözükecek
	for (int row=0 ; row < board.length; row++) {
		for (int col=0; col <board[0].length; col++) {
			
			if (board[row][col].isMine()) {
				counting(row, col);
				
			}
			}
	}
}

public void counting(int row, int col) {
	for (int i = row - 1 ; i <= row + 1 ; i++) {  // sağı,solu
		for (int j = col - 1; j <= col + 1; j++) {  //yukarı,aşağı
			try { 
				int value = board[i][j].getCount();  
				board[i][j].setCount(++value);
			}catch (Exception e) { //köşelerin yanonda, üstünde,altında hücre yok. try catch olmazsa hata alınır.catch içi boş== bu durumla karşılaştın hiçbir şey yapma
				
			}	
		}
		
	}
}

public void open(int row, int col) {
	if (row<0 || row>= board.length || col<0 || col>=board[0].length || board[row][col].getText().length()>0 || board[row][col].isEnabled()==false) {
		return ; 
		
	} else if (board[row][col].getCount() !=0) {
		board[row][col].setText(board[row][col].getCount() + " ");
		board[row][col].setEnabled(false);
		openButton++;
	}else {
		openButton++; 
		board[row][col].setEnabled(false);
		open(row-1, col);
		open(row+1, col);
		open(row, col-1);
		open(row, col+1);
	}
	
}

@Override
public void mouseClicked(MouseEvent e) {
	Btn b= (Btn) e.getComponent();
	if (e.getButton()==1) { //left click
		System.out.println("Left Click");
		if (b.isMine()) { // if mine exist
			JOptionPane.showMessageDialog(frame, "Game Over!!");
			print();
			
		}else { 
			open(b.getRow(), b.getColumn());
			if (openButton==(board.length * board[0].length)-10) { // oyunu kazandığında(açık buton sayısı 90 iken) 
				JOptionPane.showMessageDialog(frame, "Congrats!!");
				print(); 
			}
		}
		
		
	}else if (e.getButton()==3) { //right click
		System.out.println("Right click");
		if(!b.isFlag()) {
			ImageIcon flagIcon= new ImageIcon(getClass().getResource("/flag.jpg"));
			b.setIcon(flagIcon); 
			b.setFlag(true);
		}else {
			b.setIcon(null);
			b.setFlag(false);
		}
		
	}
	
}
@Override
public void mousePressed(MouseEvent e) {
	// TODO Auto-generated method stub
	
}
@Override
public void mouseReleased(MouseEvent e) {
	// TODO Auto-generated method stub
	
}
@Override
public void mouseEntered(MouseEvent e) {
	// TODO Auto-generated method stub
	
}
@Override
public void mouseExited(MouseEvent e) {
	// TODO Auto-generated method stub
	
}
}

	




