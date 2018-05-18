import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class DownloadQueue {
    private static ArrayList<Download> downloadsQueue;
    private static JFrame queueFrame;
    private static JPanel mainPanel;
    private static JPanel downloadPanels;
    private static GridLayout layout;
    private JPanel southPanel;

    public DownloadQueue() {
        this.downloadsQueue = new ArrayList<Download>();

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

    public static void enqueue(Download in){
       downloadsQueue.add(in);
       createPanel(in);
    }

    public void dequeue(){
        downloadsQueue.remove(0);
    }

    public static void createPanel(Download in){
        layout.setRows(layout.getRows()+1);

        JPanel downloadPanel=new JPanel();
        downloadPanel.setLayout(new BorderLayout());
        downloadPanels.add(downloadPanel);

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

    public static void dequeueDownload(){
        try {
            downloadPanels.remove(0);
            downloadsQueue.remove(0);

        }
        catch (Exception e){
            JOptionPane.showMessageDialog(null,"Queue is empty");
        }
    }

    public static ArrayList<Download> getDownloadsQueue() {
        return downloadsQueue;
    }

    public static JPanel getMainPanel() {
        return mainPanel;
    }

    public static void showQueue(){
//        Iterator<Download> it=downloadsQueue.iterator();
//        boolean isDeleted=true;
//        while (it.hasNext()){
//            Download dl1=it.next();
//            for (Download dl2:GUI.getDownloads()){
//                if (dl1.equals(dl2))
//                    isDeleted=false;
//            }
//            if (isDeleted){
//                downloadPanels.remove(downloadsQueue.indexOf(it));
//                downloadsQueue.remove(it);
//                downloadPanels.validate();
//                downloadPanels.repaint();
//
//            }
//            System.out.println("!");
//        }

        queueFrame.setVisible(true);
    }

}
