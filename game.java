import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.*;


public class game implements ActionListener {
    Random random = new Random();
    JFrame frame = new JFrame();
    JPanel titlePanel = new JPanel();
    JPanel buttonPanel = new JPanel();
    JLabel textfield = new JLabel();
    JButton buttons[] = new JButton[9];
    boolean player1;
    boolean player2;



    game(){
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800,800);
        frame.getContentPane().setBackground(new Color(50,50,50));
        frame.setLayout(new BorderLayout());
        frame.setVisible(true);

        textfield.setBackground(new Color(25,25,25));
        textfield.setForeground(new Color(25,255,0));
        textfield.setFont(new Font("Arial",Font.BOLD,75));
        textfield.setHorizontalAlignment(JLabel.CENTER);
        textfield.setText("Tic-Tac-Toe");
        textfield.setOpaque(true);

        titlePanel.setLayout(new BorderLayout());
        titlePanel.setBounds(0,0,800,100);

        buttonPanel.setLayout(new GridLayout(3,3));
        buttonPanel.setBackground(new Color(150,150,150));

        for(int i= 0; i < 9; i++){
            buttons[i] = new JButton();
            buttonPanel.add(buttons[i]);
            buttons[i].setFont(new Font("MV Boli", Font.BOLD,120));
            buttons[i].addActionListener(this);
        }

        titlePanel.add(textfield);

        frame.add(titlePanel, BorderLayout.NORTH);
        frame.add(buttonPanel);

        firstturn();

    }


        @Override
    public void actionPerformed(ActionEvent e) {
        // TODO Auto-generated method stub
        for(int i = 0; i < 9; i++){
            if(e.getSource()==buttons[i]){
                if(player1){
                    if(buttons[i].getText().equals("")) {
                    buttons[i].setForeground(new Color(60,70,0));
                    buttons[i].setText("X");
                    player1 = false;
                    textfield.setText("O Turn");
                    check();
                    }
                }
            } else {
                if(buttons[i].getText().equals("")) {
                    if(player2){
                        if (buttons[i].getText().equals("")) {
                        buttons[i].setForeground(new Color(60,70,0));
                        buttons[i].setText("O");
                        player2 = false;
                        textfield.setText("X Turn");
                        check();
                        }
                    }   
                }
            }
        }
        
    }


    public void firstturn() {
        if(random.nextInt(2)==0) {
            player1 = true;
            textfield.setText("X turn");
        } else {
            player2 = true;
            textfield.setText("O turn");
        }
    }

    public void check() {

    }

    public void xWinner(int a, int b, int c) {

    }

    public void oWinner(int a, int b, int c) {

    }
}
