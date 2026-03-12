import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class Sudoku {

    class Tile extends JButton{
        int r;
        int c;
        Tile(int r,int c){
            this.r = r;
            this.c = c;
        }
    }
    int boardWidth = 600;
    int boardHeight = 650;

    String[] puzzle = {
            "--74916-5",
            "2---6-3-9",
            "---7-1---",
            "-586----4",
            "--3----9-",
            "--62--187",
            "9-4-7--2-",
            "67-83----",
            "81--45---"
    };

    String[] solution = {
            "387491625",
            "241568379",
            "569327418",
            "758619234",
            "123784596",
            "496253187",
            "934176852",
            "675832941",
            "812945763"
    };

    JFrame frame = new JFrame("sudoku");
    JLabel textlabel = new JLabel();
    JPanel textpanel = new JPanel();
    JPanel boardpanel = new JPanel();
    JPanel buttonpanel = new JPanel();

    public Sudoku(){

//        frame.setVisible(true);
        frame.setSize(boardWidth,boardHeight);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        textlabel.setFont(new Font("Arial",Font.BOLD,30));
        textlabel.setHorizontalAlignment(JLabel.CENTER);
        textlabel.setText("Sudoku : 0");

        textpanel.add(textlabel);
        frame.add(textpanel,BorderLayout.NORTH);
        boardpanel.setLayout(new GridLayout(9,9));
        setUpTiles();
        frame.add(boardpanel,BorderLayout.CENTER);
        buttonpanel.setLayout(new GridLayout(1,9));
        setUpButtons();
        frame.add(buttonpanel,BorderLayout.SOUTH);
        frame.setVisible(true);

    }

    void setUpTiles(){
        for(int r = 0;r<9;r++){
            for(int c = 0;c<9;c++){
                Tile tile = new Tile(r,c);
                char tileChar = puzzle[r].charAt(c);
                if(tileChar != '-'){
                    tile.setFont(new Font("Arial" , Font.BOLD,20));
                    tile.setText(String.valueOf(tileChar));
                    tile.setBackground(Color.lightGray);
                }else{
                    tile.setFont(new Font("Arial",Font.PLAIN,20));
                    tile.setBackground(Color.WHITE);
                }
                if((r==2 && c==2) || (r==5 && c==2) || (r==2 && c==5) || (r==5 && c ==5)){
                    tile.setBorder(BorderFactory.createMatteBorder(1,1,4,4,Color.BLACK));
                }
                else if(r == 2 ||r ==5){
                    tile.setBorder(BorderFactory.createMatteBorder(1,1,4,1,Color.BLACK));
                }
                else if(c==2 || c==5){
                    tile.setBorder(BorderFactory.createMatteBorder(1,1,1,4,Color.BLACK));
                }else{
                    tile.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                }
                tile.setFocusable(false);
                boardpanel.add(tile);
            }
        }
    }

    void setUpButtons(){
        for(int i = 1;i<10;i++){
            JButton button = new JButton();
            button.setFont(new Font("Arial",Font.BOLD,20));
            button.setText(String.valueOf(i));
            button.setFocusable(false);
            button.setBackground(Color.white);
            buttonpanel.add(button);
        }
    }

}
