import java.util.Random;

public class Grid {

    private Cell[][] cells;
    private int n;

    public SaveGame saveGame(int seconds){
        SaveGame save = new SaveGame();
        save.n = n;
        save.seconds = seconds;

        save.sid = new boolean[n][n];
        save.lučka = new boolean[n][n];
        save.obeleženo = new boolean[n][n];

        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++){
                Cell cell = cells[i][j];
                save.sid[i][j]=cell.jeSid();
                save.lučka[i][j]=cell.imaLučka();
                save.obeleženo[i][j]=cell.jeObeleženo();
            }
        }
        return save;
    }

    public void loadSaveGame(SaveGame save){
        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++){
                Cell cell = cells[i][j];
                cell.setSid(save.sid[i][j]);
                cell.setLučka(save.lučka[i][j]);
                cell.setObeleženo(save.obeleženo[i][j]);
            }
        }
        updateOsvetljeno();
    }

    public Grid(int n, int sidRatio) {
        this.n = n;
        cells = new Cell[n][n];
        Random random = new Random();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                boolean sid = random.nextInt(100) < sidRatio;
                cells[i][j] = new Cell(sid, this);

            }
        }
    }

    public Cell[][] getCells() {
        return cells;
    }

    public void updateOsvetljeno(){
        for (int i=0; i < n; i++){
            for (int j=0; j < n; j++){
                cells[i][j].setOsvetljeno(false);
                cells[i][j].setKonflikt(false);
            }
        }
        for (int i=0; i<n; i++){
            for (int j=0; j<n; j++){
                if (cells[i][j].imaLučka()){
                    osvetljiOd(i, j);
                }
            }
        }
        preveriKonflikt();
    }

    public void osvetljiOd(int x, int y){
        for (int i=x-1; i>=0 && !cells[i][y].jeSid(); i--){
            cells[i][y].setOsvetljeno(true);
        }
        for (int i=x+1; i<n && !cells[i][y].jeSid(); i++){
            cells[i][y].setOsvetljeno(true);
        }
        for (int j=y-1; j>=0 && !cells[x][j].jeSid(); j--){
            cells[x][j].setOsvetljeno(true);
        }
        for (int j=y+1; j<n && !cells[x][j].jeSid(); j++){
            cells[x][j].setOsvetljeno(true);
        }
        cells[x][y].setOsvetljeno(true);
    }

    private void preveriKonflikt(){
        for (int i=0; i<n; i++){
            for (int j=0; j<n; j++){
                if (cells[i][j].imaLučka()){
                    preveriKonfliktOd(i, j);
                }
            }
        }
    }

    private void preveriKonfliktOd(int x, int y){
        for (int i =x-1; i>=0 && !cells[i][y].jeSid(); i--){
            if (cells[i][y].imaLučka()){
                cells[x][y].setKonflikt(true);
                cells[i][y].setKonflikt(true);
            }
        }
        for (int i = x+1; i<n && !cells[i][y].jeSid(); i++){
            if (cells[i][y].imaLučka()){
                cells[x][y].setKonflikt(true);
                cells[i][y].setKonflikt(true);
            }
        }
        for (int j=y-1; j>=0 && !cells[x][j].jeSid(); j--){
            if (cells[x][j].imaLučka()){
                cells[x][y].setKonflikt(true);
                cells[x][j].setKonflikt(true);
            }
        }
        for (int j=y+1; j<n && !cells[x][j].jeSid(); j++){
            if (cells[x][j].imaLučka()){
                cells[x][y].setKonflikt(true);
                cells[x][j].setKonflikt(true);
            }
        }
    }

    public boolean jeRešeno(){
        for (int i=0; i<n; i++){
            for (int j=0; j<n; j++){
                Cell cell=cells[i][j];
                if (!cell.jeSid() && !cell.jeOsvetjeno()){
                    return false;
                }
                if (cells[i][j].imaKonflikt()){
                    return false;
                }
            }
        }
        return true;
    }

    public int številoLučke(){
        int counter = 0;
        for (int i = 0; i<n; i++){
            for (int j = 0; j<n; j++){
                if (cells[i][j].imaLučka()){
                    counter++;
                }
            }
        }
        return counter;
    }
}
