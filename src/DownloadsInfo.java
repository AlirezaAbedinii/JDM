import java.io.Serializable;

public class DownloadsInfo implements Serializable {
    private String nameInfo;
    private int sizeInfo;
    private int downloadedAmountInfo;
    private int downloadSpeedInfo;
    private String link;
    private String dateOfStart;
    private static String fileAddInfo;

    public DownloadsInfo(Download in) {
        this.nameInfo = in.getName();
        this.sizeInfo = in.getSize();
        this.downloadedAmountInfo = in.getDownloadedAmount();
        this.downloadSpeedInfo = in.getDownloadSpeed();
        this.link = in.getLink();
        this.dateOfStart = in.getDateOfStart();
        fileAddInfo=Download.getFileAdd();
    }

    public String getNameInfo() {
        return nameInfo;
    }

    public int getSizeInfo() {
        return sizeInfo;
    }

    public int getDownloadedAmountInfo() {
        return downloadedAmountInfo;
    }

    public int getDownloadSpeedInfo() {
        return downloadSpeedInfo;
    }

    public String getLink() {
        return link;
    }

    public String getDateOfStart() {
        return dateOfStart;
    }

    public static String getFileAddInfo() {
        return fileAddInfo;
    }


}
