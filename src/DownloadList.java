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
    private ArrayList<DownloadsInfo> downloads;

    /**
     * constructor
     */
    public DownloadList() {
        downloads=GUI.getDownloadsInfos();
    }

    /**
     * getter for downloads
     * @return
     */
    public ArrayList<DownloadsInfo> getDownloads() {
        return downloads;
    }
}
