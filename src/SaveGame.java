import java.io.Serializable;

public class SaveGame implements Serializable{
    private static final long serialversionUID=1L;

    public int n;
    public int seconds;
    public boolean[][] sid;
    public boolean[][] lučka;
    public boolean[][] obeleženo;

}
