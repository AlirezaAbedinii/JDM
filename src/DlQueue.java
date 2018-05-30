import java.io.Serializable;
import java.util.ArrayList;

public class DlQueue implements Serializable {
    private ArrayList<Download> queue;

    public DlQueue() {
        queue=new ArrayList<>();
        for (Download dl:DownloadQueue.getDownloadsQueue()){
            queue.add(dl);
        }
    }

    public ArrayList<Download> getQueue() {
        return queue;
    }
}
