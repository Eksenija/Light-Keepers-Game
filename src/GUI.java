import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;


public class GUI {

    private GamePanel panel;
    private JFrame frame;

    public GUI() {

        int n =
                Integer.parseInt(JOptionPane.showInputDialog("Enter the size (n * n): "));
        int sidRatio =
                Integer.parseInt(JOptionPane.showInputDialog("Enter the % of walls: "));

        frame = new JFrame("Lightkeeper's puzzle");
        frame.setSize(800, 800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        JMenuBar menuBar = new JMenuBar();

        JMenu newGameMenu = new JMenu("New game");
        menuBar.add(newGameMenu);
        JMenuItem newGameMenu1 = new JMenuItem("Restart game");
        newGameMenu.add(newGameMenu1);
        newGameMenu1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                restartGame();
            }
        });


        JMenu checkWinMenu = new JMenu("Check win");
        menuBar.add(checkWinMenu);
        JMenuItem checkWinMenu1 = new JMenuItem("Check win");
        checkWinMenu.add(checkWinMenu1);
        checkWinMenu1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                preveriWin();
            }
        });


        JMenu guiMenu = new JMenu("Gui");
        menuBar.add(guiMenu);
        JMenuItem guiMenu1 = new JMenuItem("Change color");
        guiMenu.add(guiMenu1);
        guiMenu1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String[] options = {"Wall", "Lightbulb", "Empty", "Conflict"};
                String izbir = (String) JOptionPane.showInputDialog(
                        frame, "Choose element to change color:",
                        "Change color", JOptionPane.QUESTION_MESSAGE,
                        null, options, options[0]);

                if (izbir != null){
                    Color novaBarva = JColorChooser.showDialog(
                            frame, "Pick a color", Color.WHITE);
                    if (novaBarva != null){
                        switch (izbir){
                            case "Wall": Cell.barvaSid = novaBarva; break;
                            case "Lightbulb": Cell.barvaLučka = novaBarva; break;
                            case "Empty": Cell.barvaPolje = novaBarva; break;
                            case "Conflict": Cell.barvaKonflikt = novaBarva; break;
                        }
                        panel.getGrid().updateOsvetljeno();
                    }
                }
            }
        });


        JMenu saveMenu = new JMenu("Save/Load");
        menuBar.add(saveMenu);
        JMenuItem saveMenu1 = new JMenuItem("Save game");
        saveMenu.add(saveMenu1);
        saveMenu1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveGame();
            }
        });
        JMenuItem saveMenu2 = new JMenuItem("Load game");
        saveMenu.add(saveMenu2);
        saveMenu2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadGame();
            }
        });

        frame.setJMenuBar(menuBar);
        panel = new GamePanel(n, sidRatio);
        frame.add(panel);
        frame.setVisible(true);

    }

    private void restartGame() {
        panel.stopTimer();

        int n =
                Integer.parseInt(JOptionPane.showInputDialog("Enter the size (n * n): "));
        int sidRatio =
                Integer.parseInt(JOptionPane.showInputDialog("Enter the % of walls: "));

        frame.getContentPane().removeAll();
        panel = new GamePanel(n, sidRatio);
        frame.add(panel);
        frame.revalidate();
        frame.repaint();
    }

    private void preveriWin() {
        if (panel.getGrid().jeRešeno()) {
            panel.stopTimer();
            int luč = panel.getGrid().številoLučke();
            JOptionPane.showMessageDialog(frame,
                    "Win!\nNumber of lightbulbs: " + luč + "\nTime: " + panel.getSeconds());
            onemogočiIger();
        } else {
            JOptionPane.showMessageDialog(frame, "Game not solved yet!");
        }
    }

    private void onemogočiIger() {
        Cell[][] cells = panel.getGrid().getCells();
        for (int i = 0; i < cells.length; i++) {
            for (int j = 0; j < cells[i].length; j++) {
                cells[i][j].getButton().setEnabled(false);
            }
        }
    }

    private void saveGame() {
        try (ObjectOutputStream out =
                     new ObjectOutputStream(new FileOutputStream("save.dat"))) {
            SaveGame save = panel.getGrid().saveGame(panel.getSeconds());
            out.writeObject(save);

            JOptionPane.showMessageDialog(frame, "Game saved!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadGame() {
        try (ObjectInputStream in =
                     new ObjectInputStream(new FileInputStream("save.dat"))) {
            SaveGame save = (SaveGame) in.readObject();

            frame.getContentPane().removeAll();
            panel = new GamePanel(save);
            frame.add(panel);

            frame.revalidate();
            frame.repaint();

            JOptionPane.showMessageDialog(frame, "Game loaded");
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
