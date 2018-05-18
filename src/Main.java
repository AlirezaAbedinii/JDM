import java.awt.*;

public class Main {

    public static void main(String[] args) throws AWTException {
        DownloadQueue dlQ=new DownloadQueue();
        GUI gui=new GUI();
        Download dl1=new Download("File1.exe",2000,2,289,"ceit.com",Download.getFileAdd());
        Download dl2=new Download("File2.exe",2000,2,865,"ceit.com",Download.getFileAdd());
        Download dl3=new Download("file3.txt",1000,1,123,"google.com",Download.getFileAdd());
//        Download dl1=new Download("File1.exe","2018,2,4",2000,2,289);
//        Download dl2=new Download("File2.exe","2018,2,4",2000,2,865);
//        Download dl3=new Download("file3.txt","2012,1,21",1000,1,123);

    }



}
