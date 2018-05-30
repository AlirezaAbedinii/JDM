import java.io.Serializable;
import java.util.ArrayList;

public class DownloadList implements Serializable{
    private ArrayList<Download> downloads;

    public DownloadList() {
        downloads=GUI.getDownloads();
    }

    public ArrayList<Download> getDownloads() {
        return downloads;
    }
}
