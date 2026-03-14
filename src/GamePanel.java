import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GamePanel extends JPanel{


    private Grid grid;
    private int seconds;
    private JLabel timeLabel;
    private Timer timer;
    private int n;


    public GamePanel(int n, int sidRatio){
        this.n=n;
        grid=new Grid(n, sidRatio);
        setLayout(new BorderLayout());

        timeLabel = new JLabel("Time: 0s");
        timeLabel.setHorizontalAlignment(JLabel.CENTER);
        add(timeLabel, BorderLayout.NORTH);

        JPanel gridPanel = new JPanel();
        gridPanel.setLayout(new GridLayout(n, n));

        Cell[][] cells = grid.getCells();
        for (int i=0; i< n; i++){
            for (int j=0; j< n; j++){
                Cell cell = cells[i][j];
                gridPanel.add(cell.getButton());
                cell.getButton().addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        grid.updateOsvetljeno();
                    }
                });
            }
        }
        add(gridPanel, BorderLayout.CENTER);
        startTimer();

    }

    public GamePanel(SaveGame saveGame){
        this.n = saveGame.n;
        this.seconds = saveGame.seconds;

        grid = new Grid(n, 0);
        setLayout(new BorderLayout());

        timeLabel = new JLabel("Time: " + seconds + "s");
        timeLabel.setHorizontalAlignment(JLabel.CENTER);
        add(timeLabel, BorderLayout.NORTH);

        JPanel gridPanel = new JPanel(new GridLayout(n, n));

        Cell[][] cells = grid.getCells();
        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++){
                gridPanel.add(cells[i][j].getButton());
            }
        }

        add(gridPanel, BorderLayout.CENTER);
        grid.loadSaveGame(saveGame);
        startTimer();
    }
    private void startTimer() {
        timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                seconds++;
                timeLabel.setText("Time: " + seconds + " s");
            }
        });
        timer.start();
    }

    public void stopTimer() {
        if (timer != null) timer.stop();
    }

    public int getSeconds(){
        return seconds;
    }

    public Grid getGrid(){
        return grid;
    }

}
