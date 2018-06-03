import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.Serializable;
import java.util.ArrayList;

/**
 * removed Download Class
 * @author Alireza Abedini
 * @version 1.0
 */
public class RemovedDownloads implements Serializable {
    private static ArrayList<Download> removedDownloads = new ArrayList<>();
    private static JFrame removedFrame;
    private static JPanel mainPanel;
    private static JPanel downloadPanels;
    private static GridLayout layout;
    private JPanel southPanel;


    /**
     * constructor
     */
    public RemovedDownloads() {
        //removedDownloads=new ArrayList<>();
        removedFrame = new JFrame();
        removedFrame.setSize(400, 200);

        mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());

        layout = new GridLayout(3, 1, 0, 0);


        downloadPanels = new JPanel();
        downloadPanels.setLayout(layout);

        southPanel = new JPanel();

        removedFrame.setContentPane(mainPanel);

        mainPanel.add(downloadPanels, BorderLayout.CENTER);

        JScrollPane scrollPane=new JScrollPane(downloadPanels,ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED,ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        mainPanel.add(scrollPane);

    }

    /**
     * getter for removed downloads
     * @return download
     */
    public static ArrayList<Download> getRemovedDownloads() {
        return removedDownloads;
    }

    /**
     * add
     * @param rmv
     */
    public static void addToRemoved(Download rmv) {
        if (!isAdded(rmv))
            removedDownloads.add(rmv);
    }

    /**
     * is added a download or not
     * @param in
     * @return
     */
    private static boolean isAdded(Download in){
        boolean isAdded=false;
        for (Download dl:removedDownloads){
            if (in.equals(dl)){
                isAdded=true;
            }
        }
        return isAdded;
    }

    /**
     * create panel
     * @param in dl
     */
    public static void createPanel(Download in) {
//        if (isAdded(in)){
//            return;
//        }
        layout.setRows(layout.getRows() + 1);

        JPanel downloadPanel = new JPanel();
        downloadPanel.setLayout(new BorderLayout());
        downloadPanels.add(downloadPanel);

        //downloadPanel.add(in.getTheDownloadPanel().getProgressBar(), BorderLayout.CENTER);

        JProgressBar progress=new JProgressBar(0,in.getSize());
        progress.setValue(in.getDownloadedAmount());
        downloadPanel.add(progress,BorderLayout.CENTER);
        progress.setStringPainted(true);


        JLabel name = new JLabel(in.getName());
        downloadPanel.add(name, BorderLayout.NORTH);

        JButton info = new JButton();
        ImageIcon img = new ImageIcon("src/info.png");
        info.setIcon(img);
        info.setToolTipText("information");
        info.setBorderPainted(false);
        info.setBackground(new Color(238, 238, 238));
        downloadPanel.add(info, BorderLayout.EAST);
        info.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                in.dlFrame();
            }
        });


//          downloadPanels.validate();
//          downloadPanels.repaint();


        JButton dequeue = new JButton("Ok");
        dequeue.setBackground(EventHandler.getBlue());
        dequeue.setForeground(Color.WHITE);
        mainPanel.add(dequeue, BorderLayout.SOUTH);
        dequeue.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removedFrame.setVisible(false);
//                  downloadPanels.validate();
//                  downloadPanels.repaint();
            }
        });
    }

    /**
     * getter for download panels
     * @return
     */
    public static JPanel getDownloadPanels() {
        return downloadPanels;
    }

    /**
     * show the frame
     */
    public static void showRemovedFrame() {
        removedFrame.setVisible(true);
    }


}
