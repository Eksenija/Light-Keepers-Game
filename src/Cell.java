import javax.swing.*;
import java.awt.event.*;
import java.awt.Color;
import java.util.Objects;


public class Cell  {

    private static ImageIcon lampIcon =
            new ImageIcon(Objects.requireNonNull(Cell.class.getResource("/lučka.png")));
    private static ImageIcon xIcon =
            new ImageIcon(Objects.requireNonNull(Cell.class.getResource("/X.png")));

    private boolean sid;
    private boolean lučka;
    private boolean osvetljeno;
    private boolean obeleženo;
    private boolean konflikt;

    public static Color barvaSid = Color.BLACK;
    public static Color barvaLučka = Color.YELLOW;
    public static Color barvaKonflikt = Color.RED;
    public static Color barvaPolje = Color.WHITE;

    private JButton button;

    public Cell(boolean sid, Grid grid){
        this.sid=sid;
        this.lučka=false;
        this.osvetljeno=false;
        this.konflikt=false;
        this.obeleženo=false;

        button=new JButton();
        button.setOpaque(true);
        button.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        button.setFocusPainted(false);
        spremeniBarvo();

        if (sid) {
            button.setEnabled(false);
        }else{
            button.setEnabled(true);
            button.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    if (SwingUtilities.isLeftMouseButton(e)){
                        dodadiLučka();
                    } else if (SwingUtilities.isRightMouseButton(e)) {
                        dodadiObeleženo();
                    }
                    grid.updateOsvetljeno();
                }
            });
        }
    }

    public JButton getButton(){
        return button;
    }

    public boolean jeSid() {
        return sid;
    }

    public boolean imaLučka(){
        return lučka;
    }

    public boolean jeOsvetjeno(){
        return osvetljeno;
    }

    public boolean jeObeleženo(){
        return obeleženo;
    }

    public boolean imaKonflikt(){
        return konflikt;
    }

    public void setOsvetljeno(boolean osvetljeno){
        this.osvetljeno=osvetljeno;
        spremeniBarvo();
    }

    public void setKonflikt(boolean konflikt){
        this.konflikt = konflikt;
        spremeniBarvo();
    }

    public void setLučka(boolean lučka) {
        this.lučka = lučka;
        if (lučka) {
            obeleženo = false;
        }
        spremeniBarvo();
    }

    public void setObeleženo(boolean obeleženo) {
        this.obeleženo = obeleženo;
        if (obeleženo) {
            lučka = false;
        }
        spremeniBarvo();
    }

    public void setSid(boolean sid){
        this.sid = sid;
        if (sid){
            sid=false;
        }
        spremeniBarvo();
    }

    public void dodadiLučka(){
        if (!sid) {
            lučka = !lučka;
            if (lučka){
                obeleženo=false;
            }
            spremeniBarvo();
        }
    }

    public void dodadiObeleženo(){
        if (!sid ){
            obeleženo = !obeleženo;
            if (obeleženo){
                lučka=false;
            }
            spremeniBarvo();
        }
    }

    public void spremeniBarvo(){

        button.setIcon(null);

        if (sid){
            button.setBackground(barvaSid);
        } else if (konflikt) {
            button.setBackground(barvaKonflikt);
            button.setIcon(lampIcon);
        } else if (lučka) {
            button.setBackground(barvaLučka);
            button.setIcon(lampIcon);
        } else if (osvetljeno){
            button.setBackground(barvaLučka);
        } else {
            button.setBackground(barvaPolje);
        }

        if (obeleženo) {
            button.setIcon(xIcon);
        }
    }
}
