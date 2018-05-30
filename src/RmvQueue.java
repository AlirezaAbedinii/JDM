import java.io.Serializable;
import java.util.ArrayList;

public class RmvQueue implements Serializable {
    private ArrayList<Download> removed;

    public RmvQueue() {
        removed=new ArrayList<>();
        for (Download dl:RemovedDownloads.getRemovedDownloads()){
            removed.add(dl);
        }
    }

    public ArrayList<Download> getRemoved() {
        return removed;
    }
}
