import java.io.Serializable;
import java.util.ArrayList;

/**
 * Download list class
 * @author Alireza Abedini
 * @version 1.0
 */
public class DownloadList implements Serializable{
    /**
     * fields
     */
    private ArrayList<Download> downloads;

    /**
     * constructor
     */
    public DownloadList() {
        downloads=GUI.getDownloads();
    }

    /**
     * getter for downloads
     * @return
     */
    public ArrayList<Download> getDownloads() {
        return downloads;
    }
}
