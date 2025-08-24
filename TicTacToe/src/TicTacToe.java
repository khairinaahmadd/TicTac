import java.awt.event.*;
import java.awt.*;
import javax.swing.*;

public class TicTacToe {
	int boardwidth = 600;
	int boardHeight= 650; //50px for text panel on top
	
	JFrame frame = new JFrame("Tic Tac Toe Game");
	JLabel textLabel = new JLabel();
	JPanel textPanel = new JPanel();
	JPanel boardPanel = new JPanel();

	JButton[][] board = new JButton[3][3];
	String playerX= "X";
	String playerO = "O";
	String currentPlayer = playerX; //first player X

	boolean gameOver = false;
	int turns =0;

	JButton refreButton = new JButton("Refresh");

	TicTacToe(){
		frame.setVisible(true);
		frame.setSize(boardwidth,boardHeight);
        frame.setLocationRelativeTo(null);
		frame.setResizable(false);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setLayout(new BorderLayout()); // petak sj

		textLabel.setBackground(Color.black);
		textLabel.setForeground(Color.pink);
		textLabel.setFont(new Font("Arial", Font.BOLD,50));
		textLabel.setHorizontalAlignment(JLabel.CENTER);
		textLabel.setText("Tic-Tac-Toe");
		textLabel.setOpaque(true);


		textPanel.setLayout(new BorderLayout());
		textPanel.add(textLabel);
		frame.add(textPanel, BorderLayout.NORTH);

		boardPanel.setLayout((new GridLayout(3,3)));
		boardPanel.setBackground(Color.cyan);
		frame.add(boardPanel);

		// Inside your constructor, after creating refreButton:
		refreButton.setFocusable(false);
		refreButton.setBackground(Color.decode("#4CAF50")); // green
		refreButton.setForeground(Color.WHITE);             // white text
		refreButton.setFocusPainted(false);                 // remove blue focus border

		// Create a small panel to hold the refresh button
		JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		leftPanel.setBackground(Color.black); // match top bar background
		leftPanel.add(refreButton);

		// Add refresh button panel to the WEST of the textPanel
		textPanel.add(leftPanel, BorderLayout.WEST);


		
	
		//row and column
		for(int r =0; r<3; r++){
			for(int c=0; c<3; c++){
				JButton tile = new JButton();
				board [r][c] = tile;
				boardPanel.add(tile);

				tile.setBackground(Color.black);
				tile.setForeground(Color.white);
				tile.setFont(new Font("Arial", Font.BOLD, 120));
				tile.setFocusable(false);
				//tile.setText(currentPlayer); //all will be X
				
				tile.addActionListener(new ActionListener() {
					public void actionPerformed (ActionEvent e) {
						if (gameOver) 
						return;
						JButton tile = (JButton)e.getSource(); //bc getSource come from button
						if (tile.getText() == ""){
							tile.setText(currentPlayer); //if until this line only come out the X
							turns++;
							checkWinner();
							if(!gameOver){
								currentPlayer = currentPlayer== playerX? playerO : playerX;
							textLabel.setText(currentPlayer + " 's turn."); //this will giving turn to each the X and O 


							}
							
						}
					


					}
				});


			}
		}

		refreButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent r){
			 for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                board[row][col].setText("");
                board[row][col].setBackground(Color.black);
                board[row][col].setForeground(Color.white);
            }
        }
        currentPlayer = playerX;
        textLabel.setText("Tic-Tac-Toe");
        gameOver = false;
        turns = 0;
			}
		});



	}
	void checkWinner(){
		//horizontal
		for (int r =0; r<3; r++){
			if (board[r][0].getText()=="")
			continue;

			if (board[r][0].getText() == board[r][1].getText() && 
				board[r][1].getText() == board[r][2].getText()){
					for (int i=0;i<3;i++){
						setWinner(board[r][i]);
					}
					gameOver = true;
					return;
				}
				
		}
		//verticle
		for (int c =0;c<3; c++){
			if (board[0][c].getText()=="")
			continue;
			if (board[0][c].getText() == board[1][c].getText() && 
				board[1][c].getText() == board[2][c].getText()){
					for (int i=0;i<3;i++){
						setWinner(board[i][c]);
					}
					gameOver = true;
					return;
				}
		}

		//diagonal
		if (board[0][0].getText() == board[1][1].getText()&&
			board[1][1].getText() == board[2][2].getText() &&
			board[0][0].getText()!=""){
			for (int i=0;i<3;i++){
				setWinner(board[i][i]);
			}
			gameOver=true;
			return;
		}

		//anti-diagonal
		if (board[0][2].getText() == board[1][1].getText()&&
			board[1][1].getText() == board[2][0].getText() &&
			board[0][2].getText()!=""){
			
			setWinner(board[0][2]);
			setWinner(board[1][1]);
			setWinner(board[2][0]);
			
			gameOver=true;
			return;
			}
			if (turns == 9){
				for (int r=0;r<3;r++){
					for(int c=0;c<3;c++){
						setTies(board[r][c]);
					}
				}
				gameOver=true;
			}
	}

	void setWinner(JButton tile){
		tile.setForeground(Color.green);
		tile.setBackground(Color.decode("#FFD700"));
		textLabel.setText(currentPlayer + " is The Winner");

	}

	void setTies(JButton tile){
		tile.setForeground(Color.orange);
		tile.setBackground(Color.black);
		textLabel.setText("Tie!");

	}
}