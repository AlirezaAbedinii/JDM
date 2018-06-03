import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;

/**
 * Downloads Class
 * @author Alireza Abedini
 * @version 2018-05-18
 */
public class Download implements Serializable {
    /**
     * fields of Download
     */
    private String name;
    private transient  JProgressBar progressBar;
    private int size;
    private int downloadedAmount;
    private int downloadSpeed;
    private int downloadPercent;
    private String link;
    private String dateOfStart;
    private static String fileAdd="C:\\Users\\Alireza\\Desktop";
    private transient Thread downloadThread;
    private boolean canStart;
    private boolean isDownloading;
    private boolean isCompleted=true;
    private boolean isCanceled=false;

    /**
     * constructor
     * @param name name
     * @param value value
     * @param link link
     * @param fileAdd address
     */
    public Download(String name,int value,String link,String fileAdd) {

        try {
            URL url=new URL(link);
            try {
                HttpURLConnection connection= (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("GET");
                this.size=Integer.parseInt(connection.getHeaderField("Content-length"));
            } catch (IOException e) {
                e.printStackTrace();
            }
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }

//        if ((EventHandler.getLimit()<=EventHandler.getDownloadingFiles() && EventHandler.getLimit()>0) || isCompleted()){
//            canStart=false;
//        }
//        else
//            canStart=true;

        this.name = name;

        this.link=link;
        this.fileAdd=EventHandler.getFileADD();
        downloadedAmount=value;
       // downloadPercent=downloadedAmount/size;
        progressBar=new JProgressBar(0,size);
        progressBar.setVisible(true);
        progressBar.setValue(value);
        progressBar.setStringPainted(true);
        progressBar.setForeground(new Color(52,152,219));
        GUI.getDownloads().add(this);
        Calendar cal=Calendar.getInstance();
        cal.setTime(new Date());
        DateFormat df=new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
        this.dateOfStart=df.format(cal.getTime());
        //GUI.CreateDownloadPanel(this);
//        startDownloading();

        DownloadPanel dlp=new DownloadPanel(this);
       // System.out.println("2");
    }

    /**
     * second constructor without adding in arraylist
     * @param name

     * @param value
     * @param link
     * @param fileAdd
     * @param addToDownloads
     */
    public Download(String name,int value,String link,String fileAdd,boolean addToDownloads) {
        try {
            URL url=new URL(link);
            try {
                HttpURLConnection connection= (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("GET");
                this.size=Integer.parseInt(connection.getHeaderField("Content-length"));
                System.out.println(size);
            } catch (IOException e) {
                e.printStackTrace();
            }
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }

        this.name = name;

        if ((EventHandler.getLimit()<=EventHandler.getDownloadingFiles() && EventHandler.getLimit()>0) || isCompleted()){
            canStart=false;
        }
        else
            canStart=true;
        //this.dateOfStart=dateOfStart;
       // this.size = size;
        //this.downloadSpeed = downloadSpeed;
        this.link=link;
        this.fileAdd=EventHandler.getFileADD();
        downloadedAmount=value;
        //downloadPercent=downloadedAmount/size;
        progressBar=new JProgressBar(0,size);
        progressBar.setVisible(true);
        progressBar.setValue(value);
        progressBar.setStringPainted(true);
        progressBar.setForeground(new Color(52,152,219));
        Calendar cal=Calendar.getInstance();
        cal.setTime(new Date());
        DateFormat df=new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
        this.dateOfStart=df.format(cal.getTime());
//        GUI.getDownloads().add(this);
        //GUI.CreateDownloadPanel(this);
//        startDownloading();

        DownloadPanel dlp=new DownloadPanel(this,false);
        // System.out.println("2");
    }

    /**
     * constructor
     * @param dlI download informations
     */
    public Download(DownloadsInfo dlI){
        Download dl=new Download(dlI.getNameInfo(),dlI.getDownloadedAmountInfo(),dlI.getLink(),dlI.getFileAddInfo());
        dl.downloadedAmount=dlI.getDownloadedAmountInfo();
        dl.getProgressBar().setValue(dl.downloadedAmount);
        System.out.println(dl.downloadedAmount);
    }

    /**
     * constructor
     * @param name
     * @param value
     * @param link
     * @param fileAdd
     * @param addToDownloads
     * @param downloadSpeed
     * @param dateOfStart
     */
    public Download(String name,int value,String link,String fileAdd,boolean addToDownloads,int downloadSpeed,String dateOfStart) {
        try {
            URL url=new URL(link);
            try {
                HttpURLConnection connection= (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("GET");
                this.size=Integer.parseInt(connection.getHeaderField("Content-length"));
                System.out.println(size);
            } catch (IOException e) {
                e.printStackTrace();
            }
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }

        this.name = name;

        if ((EventHandler.getLimit()<=EventHandler.getDownloadingFiles() && EventHandler.getLimit()>0) || isCompleted()){
            canStart=false;
        }
        else
            canStart=true;
        //this.dateOfStart=dateOfStart;
         //this.size = size;
        this.downloadSpeed = downloadSpeed;

        this.link=link;
        this.fileAdd=EventHandler.getFileADD();
        downloadedAmount=value;
        //downloadPercent=downloadedAmount/size;
        progressBar=new JProgressBar(0,size);
        progressBar.setVisible(true);
        progressBar.setValue(value);
        progressBar.setStringPainted(true);
        progressBar.setForeground(new Color(52,152,219));
//        Calendar cal=Calendar.getInstance();
//        cal.setTime(new Date());
//        DateFormat df=new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
        this.dateOfStart=dateOfStart;
//        GUI.getDownloads().add(this);
        //GUI.CreateDownloadPanel(this);
//        startDownloading();

        DownloadPanel dlp=new DownloadPanel(this,false);
        // System.out.println("2");
    }

    /**
     * getter
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * getter
     * @return progressBar
     */
    public JProgressBar getProgressBar() {
        return progressBar;
    }

    /**
     * getter
     * @return size
     */
    public int getSize() {
        return size;
    }

    /**
     * getter
     * @return downloadedAmount
     */
    public int getDownloadedAmount() {
        return downloadedAmount;
    }

    /**
     * getter
     * @return speed
     */
    public int getDownloadSpeed() {
        return downloadSpeed;
    }

    /**
     * getter
     * @return download percent
     */
    public int getDownloadPercent() {
        return downloadPercent;
    }

    /**
     * getter
     * @return date of start
     */
    public String getDateOfStart() {
        return dateOfStart;
    }

    /**
     * creates download informationFrame
     */
    public void dlFrame(){
        JFrame newDlFrame=new JFrame("Download information");
        newDlFrame.setVisible(true);
        newDlFrame.setSize(500,400);

        JPanel mainPanel=new JPanel();
        JPanel outerMainPanel=new JPanel();
        outerMainPanel.setLayout(new BorderLayout());
        outerMainPanel.add(mainPanel,BorderLayout.CENTER);
        mainPanel.setLayout(new GridLayout(7,1,5,5));
        newDlFrame.add(outerMainPanel);

        JPanel linkPanel=new JPanel();
        linkPanel.setLayout(new BorderLayout());
        JLabel  linkIcon=new JLabel("Download Link:");
        ImageIcon img=new ImageIcon("src/link.png");
        linkIcon.setIcon(img);
        linkIcon.setOpaque(true);
        linkPanel.add(linkIcon,BorderLayout.WEST);
        JLabel downloadLink=new JLabel(link);
        linkPanel.add(downloadLink,BorderLayout.CENTER);
        mainPanel.add(linkPanel);

        JPanel filePanel=new JPanel();
        filePanel.setLayout(new BorderLayout());
        JLabel  fileIcon=new JLabel("File Address:");
        img=new ImageIcon("src/file.png");
        fileIcon.setIcon(img);
        fileIcon.setOpaque(true);
        filePanel.add(fileIcon,BorderLayout.WEST);
        JLabel downloadFile=new JLabel("Desktop");
        filePanel.add(downloadFile,BorderLayout.CENTER);
        mainPanel.add(filePanel);

        JPanel namePanel=new JPanel();
        namePanel.setLayout(new BorderLayout());
        JLabel  nameIcon=new JLabel("Name:");
        img=new ImageIcon("src/name.png");
        nameIcon.setIcon(img);
        nameIcon.setOpaque(true);
        namePanel.add(nameIcon,BorderLayout.WEST);
        JLabel downloadName=new JLabel(name);
        namePanel.add(downloadName,BorderLayout.CENTER);
        mainPanel.add(namePanel);

        JPanel sizePanel=new JPanel();
        sizePanel.setLayout(new BorderLayout());
        JLabel  sizeIcon=new JLabel("Size:");
        img=new ImageIcon("src/size.png");
        sizeIcon.setIcon(img);
        sizeIcon.setOpaque(true);
        //fileIcon.setBackground(backGround);
        sizePanel.add(sizeIcon,BorderLayout.WEST);
        JLabel downloadSize=new JLabel(size+"mb");
        sizePanel.add(downloadSize,BorderLayout.CENTER);
        mainPanel.add(sizePanel);

        JPanel speedPanel=new JPanel();
        speedPanel.setLayout(new BorderLayout());
        JLabel  speedIcon=new JLabel("Speed:");
        img=new ImageIcon("src/speed.png");
        speedIcon.setIcon(img);
        speedIcon.setOpaque(true);
        speedPanel.add(speedIcon,BorderLayout.WEST);
        JLabel downloadSpeed=new JLabel((int) getDownloadSpeed()*1000+"kb/sec");
        speedPanel.add(downloadSpeed,BorderLayout.CENTER);
        mainPanel.add(speedPanel);

        JPanel southPanel=new JPanel();
        southPanel.setLayout(new BorderLayout());
        JPanel buttonsPanel=new JPanel();
        buttonsPanel.setLayout(new GridLayout(1,2,5,5));
        outerMainPanel.add(southPanel,BorderLayout.SOUTH);
        southPanel.add(buttonsPanel,BorderLayout.EAST);

        JButton okNewDownload=new JButton("OK");
        okNewDownload.setBackground(EventHandler.getBlue());
        okNewDownload.setForeground(Color.WHITE);
        buttonsPanel.add(okNewDownload);
        okNewDownload.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                newDlFrame.setVisible(false);
            }
        });



        newDlFrame.setVisible(true);
    }

    /**
     * checks if the dl is more than one
     * @return
     */
    public boolean isMoreThanOne(){
        int numberOfIn=0;
        for (Download dl:GUI.getDownloads()){
            if (this.equals(dl))
                numberOfIn++;
        }
        if (numberOfIn>1)
            return true;
        return false;
    }

    /**
     * setter
     * @param fileAddd file address
     */
    public static void setFileAdd(String fileAddd) {
        fileAdd = fileAddd;
    }

    /**
     * getter
     * @return file address
     */
    public static String getFileAdd() {
        return fileAdd;
    }

    /**
     * getter for link
     * @return link
     */
    public String getLink() {
        return link;
    }

    /**
     * Comparator for setting by name
     */
    public static Comparator<Download> byName=new Comparator<Download>() {
        @Override
        public int compare(Download o1, Download o2) {
            return o1.getName().toLowerCase().compareTo(o2.getName().toLowerCase());
        }
    };

    /**
     * comparator for by date sorting
     */
    public static Comparator<Download> byDate=new Comparator<Download>() {
        @Override
        public int compare(Download o1, Download o2) {
            return o1.getDateOfStart().toLowerCase().compareTo(o2.getDateOfStart().toLowerCase());
        }
    };

    /**
     * comparator for sorting by size
     */
    public static Comparator<Download> bySize=new Comparator<Download>() {
        @Override
        public int compare(Download o1, Download o2) {
            return (int)o1.getSize()-(int)o2.getSize();
        }
    };

    /**
     * pause download
     */
    public void pause(){
        isDownloading=false;
        if (downloadThread==null)
            return;
        downloadThread.suspend();
        System.out.println("paused");
        EventHandler.setDownloadingFiles(-1);
    }

    /**
     * resume download
     * @throws InterruptedException
     */
    public void resume() throws InterruptedException {
        if (downloadedAmount!=0 && underLimit()){
            isDownloading=true;
            EventHandler.setDownloadingFiles(1);
            System.out.println("download resumed");
            downloadThread.resume();
            EventHandler.setDownloadingFiles(1);
        }
            if (downloadedAmount==0 && underLimit()){
                isCanceled=false;
                System.out.println("download started");
                startDownloading();
                isDownloading=true;
                EventHandler.setDownloadingFiles(1);
            }
        System.out.println("limit:"+EventHandler.getLimit());
        System.out.println("Downloading:"+EventHandler.getDownloadingFiles());
        System.out.println(name+"is downloading"+isDownloading);
    }

    /**
     * start a download
     * @throws InterruptedException
     */
    public void startDownloading() throws InterruptedException {
        if (!underLimit())
            return;
        downloadThread = new Thread(){
            public void run(){
                isCompleted=false;
                Boolean isTheFirst=false;

                if (isAddedToQueue()){
                    System.out.println(name+"addedToQueue");
                    if (indexInQueue()==0){
                        isTheFirst=true;
                        System.out.println(name+"index 0");
                    }
                    while (!isTheFirst && !DownloadQueue.getDownloadsQueue().get(indexInQueue()-1).isCompleted){

                    }

                }

                isCompleted=false;
                isDownloading=true;
               // System.out.println(EventHandler.getDownloadingFiles());
               // System.out.println(EventHandler.getDownloadingFiles());
                URL url= null;
                try {
                    url = new URL(link);
                } catch (MalformedURLException e) {
                    e.printStackTrace();
                }
                try {
                    EventHandler.setDownloadingFiles(1);
                    System.out.println("limit"+EventHandler.getLimit());
                    System.out.println("downloading"+EventHandler.getDownloadingFiles());
                    downloadFromUrl(url);

                    JOptionPane.showMessageDialog(null,"Download Completed");
                    isCompleted=true;
                    EventHandler.setDownloadingFiles(-1);
                    isDownloading=false;
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        };
        downloadThread.start();//start the thread
//        if (){
//            System.out.println("Completed");
//            JOptionPane.showMessageDialog(null,"Download Completed");
//            canStart=false;
//            EventHandler.setDownloadingFiles(EventHandler.getDownloadingFiles()-1);
//        }
    }

    /**
     * download file from a url
     * @param url
     * @throws IOException
     */
    public void downloadFromUrl(URL url) throws IOException {
        InputStream is = null;
        FileOutputStream fos = null;

        try {
            HttpURLConnection urlConn;

            urlConn = (HttpURLConnection) url.openConnection();//connect

            urlConn.setConnectTimeout(100000);
            is = urlConn.getInputStream();               //get connection inputstream
            fos = new FileOutputStream(fileAdd+"\\"+name);   //open outputstream to local file

            byte[] buffer = new byte[4096];              //declare 4KB buffer
            int len;
            int startTime= (int) System.nanoTime();
            int deltaT;
            //while we have availble data, continue downloading and storing to local file
            while ((len = is.read(buffer)) > 0) {
                startTime= (int) System.nanoTime();
                fos.write(buffer, 0, len);
               // size=urlConn.getContentLength();
                downloadedAmount=downloadedAmount+len;
                deltaT= (int) System.nanoTime()-startTime;
                //System.out.println(name);
                downloadSpeed=len*100000/deltaT;
//                System.out.println(len);
//                System.out.println(downloadSpeed);
//                System.out.println(downloadedAmount);
                //downloadSpeed=len/((int)System.nanoTime()/1000-(int)startTime)/1000;
                SwingUtilities.invokeLater(new Runnable() {
                    @Override
                    public void run() {

                        size=urlConn.getContentLength();
                        progressBar.setValue(downloadedAmount);
                        getTheDownloadPanel().update();
                        GUI.getMainFrame().repaint();
                        GUI.getMainFrame().validate();

                    }
                });
//                sleep(40);

                //getTheDownloadPanel().setProgressBarValue(urlConn.getContentLength());
            }
            System.out.println(name+"Comletedalksdhaskjdbkjasbd");
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (is != null) {
                    is.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            } finally {
                if (fos != null) {
                    fos.close();
                }
            }
        }
    }

    /**
     * get the download pane
     * @return
     */
    public DownloadPanel getTheDownloadPanel(){
        for (DownloadPanel dlP:EventHandler.downloadPanelsArrayList){
            if (dlP.getDownload().equals(this)){
                return dlP;
            }
        }
        return null;
    }


    /**
     * checks if download is completed
     * @return true or false
     */
    public boolean isCompleted(){
        if (downloadedAmount>=size){
            return true;
        }
        return false;
    }


    /**
     * override equals
     * @param obj object
     * @return true or false
     */
    @Override
    public boolean equals(Object obj) {
        Download in= (Download) obj;
        if(name.equals(in.getName()) && size==in.getSize()){
            return true;
        }
        else
            return false;
    }

    /**
     * checks if the limit is lower than number of downloading files
     * @return true false
     */
    public boolean underLimit(){
        return !((EventHandler.getLimit()<=EventHandler.getDownloadingFiles() && EventHandler.getLimit()>0));
    }

    /**
     * set a download cancel
     * @param canceled
     */
    public void setCanceled(boolean canceled) {
        isCanceled = canceled;
    }

    /**
     * set the downloaded amount
     * @param downloadedAmount
     */
    public void setDownloadedAmount(int downloadedAmount) {
        this.downloadedAmount = downloadedAmount;
    }

    /**
     * checks if the download is added to the queue
     * @return true or false
     */
    public boolean isAddedToQueue(){
        for (Download dl:DownloadQueue.getDownloadsQueue()){
            if (this.equals(dl))
                return true;
        }
        return false;
    }

    /**
     * checks the index of a download in the queue
     * @return index
     */
    public int indexInQueue(){
        for (Download dl:DownloadQueue.getDownloadsQueue()){
            if (this.equals(dl))
                return DownloadQueue.getDownloadsQueue().indexOf(dl);
        }
        return -1;
    }
}