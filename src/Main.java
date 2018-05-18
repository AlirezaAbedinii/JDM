import java.awt.*;

/**
 * Main Class
 * @author Alireza Abedini
 * @version  2018-05-18
 */
public class Main {
    /**
     * main
     * @param args nu used
     * @throws AWTException exception
     */
    public static void main(String[] args) throws AWTException {
        DownloadQueue dlQ=new DownloadQueue();
        GUI gui=new GUI();
        Download dl1=new Download("File1.exe",2000,2,289,"ceit.com",Download.getFileAdd());
        Download dl2=new Download("File2.exe",2000,2,865,"ceit.com",Download.getFileAdd());
        Download dl3=new Download("file3.txt",1000,1,123,"google.com",Download.getFileAdd());
    }
}
