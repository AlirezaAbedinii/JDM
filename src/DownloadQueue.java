import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.Serializable;
import java.util.ArrayList;

/**
 * DownloadQueue class
 * @author Alireza Abedini
 * @version 2018-05-18
 */
public class DownloadQueue implements Serializable{
    /**
     * fields of DownloadQueue
     */
    private static ArrayList<Download> downloadsQueue=new ArrayList<>();
    private static JFrame queueFrame;
    private static JPanel mainPanel;
    private static JPanel downloadPanels;
    private static GridLayout layout;
    private JPanel southPanel;

    /**
     * constructor
     */
    public DownloadQueue() {

        queueFrame=new JFrame();
        queueFrame.setSize(400,400);

        layout=new GridLayout(3,1,0,0);

        mainPanel=new JPanel();
        mainPanel.setLayout(new BorderLayout());
        queueFrame.add(mainPanel);

        downloadPanels=new JPanel();
        downloadPanels.setLayout(layout);
        mainPanel.add(downloadPanels);






    }

    /**
     * enqueue
     * @param in Download
     */
    public static void enqueue(Download in){
       downloadsQueue.add(in);
       createPanel(in);
    }

    /**
     * createPanel
     * @param in download
     */
    public static void createPanel(Download in){
        layout.setRows(layout.getRows()+1);

        JPanel downloadPanel=new JPanel();
        downloadPanel.setLayout(new BorderLayout());
        downloadPanels.add(downloadPanel);

        JProgressBar progress=new JProgressBar(0,in.getSize());
        progress.setValue(in.getDownloadedAmount());
        progress.setStringPainted(true);
        progress.setForeground(EventHandler.getBlue());

        if (in.getProgressBar()==null)
            downloadPanel.add(progress,BorderLayout.CENTER);
        else
            downloadPanel.add(in.getProgressBar(),BorderLayout.CENTER);


        JLabel name=new JLabel(in.getName());
        downloadPanel.add(name,BorderLayout.NORTH);

        JButton info=new JButton();
        ImageIcon img=new ImageIcon("src/info.png");
        info.setIcon(img);
        info.setToolTipText("information");
        info.setBorderPainted(false);
        info.setBackground(new Color(238,238,238));
        downloadPanel.add(info,BorderLayout.EAST);
        info.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                in.dlFrame();
            }
        });

        JButton dequeue=new JButton("Dequeue");
        dequeue.setBackground(EventHandler.getBlue());
        dequeue.setForeground(Color.WHITE);
        mainPanel.add(dequeue,BorderLayout.SOUTH);
        dequeue.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dequeueDownload();
                downloadPanels.validate();
                downloadPanels.repaint();
            }
        });


    }

    /**
     * dequeueDownload
     */
    public  static void dequeueDownload(){
        try {
            downloadPanels.remove(0);
            downloadsQueue.remove(0);

        }
        catch (Exception e){
            JOptionPane.showMessageDialog(null,"Queue is empty");
        }
    }

    /**
     * getter
     * @return downloadsQueue
     */
    public static ArrayList<Download> getDownloadsQueue() {
        return downloadsQueue;
    }

    /**
     * getter
     * @return mainPanel
     */
    public static JPanel getMainPanel() {
        return mainPanel;
    }

    /**
     * show QueueFrame
     */
    public static void showQueue(){
//        Iterator it=downloadsQueue.iterator();
//        boolean isDeleted=true;
//        while (it.hasNext()){
//            Download dl1= (Download) it.next();
//            for (Download dl2:GUI.getDownloads()){
//                System.out.println(1);
//                if (dl1.equals(dl2)){
//                    isDeleted=false;
//                    System.out.println(dl1.getName()+"="+dl2.getName());
//                }
//            }
//            if (isDeleted){
//                System.out.println("x");
//                downloadPanels.remove(downloadsQueue.indexOf(dl1));
//                it.remove();
//                downloadPanels.validate();
//                downloadPanels.repaint();
//                queueFrame.setVisible(false);
//                queueFrame.setVisible(true);
//
//            }
//            System.out.println("!");
//        }

        queueFrame.setVisible(true);
    }

}
