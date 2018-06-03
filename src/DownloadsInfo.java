import java.io.Serializable;

/**
 * save the downloads information
 * @author Alireza Abedini
 * @version 1.0
 */
public class DownloadsInfo implements Serializable {
    /**
     * fields of the class
     */
    private String nameInfo;
    private int sizeInfo;
    private int downloadedAmountInfo;
    private int downloadSpeedInfo;
    private String link;
    private String dateOfStart;
    private static String fileAddInfo;

    /**
     * constructor
     * @param in
     */
    public DownloadsInfo(Download in) {
        this.nameInfo = in.getName();
        this.sizeInfo = in.getSize();
        this.downloadedAmountInfo = in.getDownloadedAmount();
        this.downloadSpeedInfo = in.getDownloadSpeed();
        this.link = in.getLink();
        this.dateOfStart = in.getDateOfStart();
        fileAddInfo=Download.getFileAdd();
    }

    /**
     * getter for name
     * @return name
     */
    public String getNameInfo() {
        return nameInfo;
    }

    /**
     * getter for size
     * @return size
     */
    public int getSizeInfo() {
        return sizeInfo;
    }

    /**
     * getter for downloaded amount
     * @return
     */
    public int getDownloadedAmountInfo() {
        return downloadedAmountInfo;
    }

    /**
     * getter for download speed
     * @return speed
     */
    public int getDownloadSpeedInfo() {
        return downloadSpeedInfo;
    }

    /**
     * getter for link
     * @return link
     */
    public String getLink() {
        return link;
    }

    /**
     * get date of start
     * @return date
     */
    public String getDateOfStart() {
        return dateOfStart;
    }

    /**
     * getter for file address
     * @return address
     */
    public static String getFileAddInfo() {
        return fileAddInfo;
    }


}
