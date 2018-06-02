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

        this.name = name;
        //this.dateOfStart=dateOfStart;
        //this.size = size;
        //this.downloadSpeed = downloadSpeed;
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

    public Download(DownloadsInfo dlI){
        Download dl=new Download(dlI.getNameInfo(),dlI.getDownloadedAmountInfo(),dlI.getLink(),dlI.getFileAddInfo());
        dl.downloadedAmount=dlI.getDownloadedAmountInfo();
        dl.getProgressBar().setValue(dl.downloadedAmount);
        System.out.println(dl.downloadedAmount);
    }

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

    public void pause(){
        downloadThread.suspend();
    }

    public void resume(){
        downloadThread.resume();
    }

    public void startDownloading(){
        downloadThread = new Thread(){
            public void run(){
                URL url= null;
                try {
                    url = new URL(link);
                } catch (MalformedURLException e) {
                    e.printStackTrace();
                }
                try {
                    downloadFromUrl(url);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        };
        downloadThread.start();//start the thread
    }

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

    private DownloadPanel getTheDownloadPanel(){
        for (DownloadPanel dlP:EventHandler.downloadPanelsArrayList){
            if (dlP.getDownload().equals(this)){
                return dlP;
            }
        }
        return null;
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
}