import javax.swing.*;
import java.awt.*;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;

/**
 * Main Class
 *
 * @author Alireza Abedini
 * @version 2018-05-18
 */
public class Main {
    /**
     * creates DownloadList
     * @param dlList downloadList
     */
    private static void createDownload(DownloadList dlList) {
        for (DownloadsInfo dl1 : dlList.getDownloads()) {
        Download newDl=new Download(dl1);
        }
    }

    /**
     * create download queue
     **/
    private static void createDownloadQueue(DlQueue dlQueue){
        DownloadQueue dlQ = new DownloadQueue();

        //System.out.println(DownloadQueue.getDownloadsQueue().size());
        for (Download dl:dlQueue.getQueue()){
            DownloadQueue.enqueue(dl);
        }
    }

    /**
     * main method
     * @param args not used
     * @throws AWTException
     */
    public static void main(String[] args) throws AWTException {
        DownloadQueue dlQueue=new DownloadQueue();
        RemovedDownloads removedDls=new RemovedDownloads();
        GUI gui = new GUI();
        try (FileInputStream fi = new FileInputStream("list.jdm")) {
            ObjectInputStream os = new ObjectInputStream(fi);
            try {
                DownloadList dlList = (DownloadList) os.readObject();
                createDownload(dlList);
                os.close();
            } catch (Exception e) {
                System.out.println(e);
            }

        } catch (FileNotFoundException e) {
        } catch (IOException e) {
            System.out.println(e);
        }

        try(FileInputStream fi=new FileInputStream("queue.jdm")) {
            ObjectInputStream os=new ObjectInputStream(fi);
            try {
                DlQueue fileQueue= (DlQueue) os.readObject();
                createDownloadQueue(fileQueue);

            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
            os.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }



        try (FileInputStream fi = new FileInputStream("settings.jdm")) {
            ObjectInputStream os = new ObjectInputStream(fi);
            SettingsInfo sInfo = (SettingsInfo) os.readObject();
            if (sInfo != null) {
                System.out.println("!null");
                EventHandler.limit = sInfo.getLimit();
                EventHandler.lookAndFeelString = sInfo.getLookAndFeel();
                for (String str : sInfo.getFiltered()) {
                    EventHandler.getFilteredStrings().add(str);
                }

                UIManager.setLookAndFeel(EventHandler.lookAndFeelString);
                EventHandler.fileADD = sInfo.getFileAddress();
            } else {
                EventHandler.limit = -1;
                EventHandler.lookAndFeelString = "javax.swing.plaf.metal.MetalLookAndFeel";
                EventHandler.fileADD = "C:\\Users\\Alireza\\Desktop";
            }
            //System.out.println("read:" + EventHandler.getLookAndFeelString());
        } catch (IOException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (InstantiationException e) {
            e.printStackTrace();
        } catch (UnsupportedLookAndFeelException e) {
            e.printStackTrace();
        }


    }
}
