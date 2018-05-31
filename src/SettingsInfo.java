import java.io.Serializable;
import java.util.ArrayList;

/**
 * Settings information
 * @author Alireza Abedini
 * @version 1.0
 */
public class SettingsInfo implements Serializable {
    /**
     * fields
     */
    private String fileAddress;
    private int limit;
    private String lookAndFeel;
    private ArrayList<String> filtered=new ArrayList<>();

    /**
     * constructor
     */
    public SettingsInfo() {
        this.fileAddress = Download.getFileAdd();
        this.limit = EventHandler.getLimit();
        this.lookAndFeel = EventHandler.getLookAndFeelString();
        this.filtered=EventHandler.getFilteredStrings();
    }

    /**
     * getter for file address
     * @return
     */
    public String getFileAddress() {
        return fileAddress;
    }

    /**
     * getter for limit
     * @return
     */
    public int getLimit() {
        return limit;
    }

    /**
     * getter for look and feel
     * @return
     */
    public String getLookAndFeel() {
        return lookAndFeel;
    }

    /**
     * getter for the arrayList
     * @return
     */
    public ArrayList<String> getFiltered() {
        return filtered;
    }
}
