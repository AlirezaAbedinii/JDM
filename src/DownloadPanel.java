import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
/**
 * DownloadPanel Class
 * @author Alireza Abedini
 * @version 2018-05-18
 */
public class DownloadPanel {
    /**
     * downloadPanel fields
     */
    private Download download;
    private JProgressBar progressBar;
    private JLabel iconOfDownload;
    private String nameOfDownload;
    private JButton infoOfDownload;
    private JButton openOfDownload;
    private JButton cancelOfDownload;
    private JButton getOfDownload;
    private JButton addToQueue;
    private JRadioButton isSelected;
    private static JLabel downloadSize;
    private static JLabel speed;

    /**
     * constructor
     * @param input download
     */
    public DownloadPanel(Download input){
        download=input;

        GUI.getDownloadLayout().setRows(GUI.getDownloadLayout().getRows()+1);

        JPanel downloadPanel=new JPanel();
        downloadPanel.setLayout(new BorderLayout(35,5));
        JLabel downloadName= new JLabel(input.getName());
        JLabel downloadIcon=new JLabel();
        ImageIcon img=new ImageIcon("src/Icon1.png");
        downloadIcon.setIcon(img);
        downloadIcon.setSize(100,100);
        JButton info=new JButton();
        img=new ImageIcon("src/info.png");
        info.setToolTipText("information");
        info.setBorderPainted(false);
        info.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                input.dlFrame();

            }
        });
        info.setIcon(img);
        info.setBackground(new Color(238,238,238));
        // buttons.add(info);
        JPanel outerSouthPanel=new JPanel();
        outerSouthPanel.setLayout(new BorderLayout());
        JPanel southPanel=new JPanel();
        southPanel.setLayout(new GridLayout(1,6,10,10));
        JButton get=new JButton();
        String name=GUI.getDownloads().indexOf(input)+"";
        get.setName(name+"get");
        img=new ImageIcon("src/get.png");
        get.setIcon(img);
        get.setToolTipText("open");
        get.setBackground(new Color(238,238,238));
        southPanel.add(get);
        //buttons.add(get);

        JButton open=new JButton();
        img=new ImageIcon("src/open.png");
        open.setIcon(img);
        open.setToolTipText("open folder");
        open.setName(name+"open");
        southPanel.add(open);
        open.setBackground(new Color(238,238,238));
//        open.addActionListener(new ActionListener() {
//            @Override
//            public void actionPerformed(ActionEvent e) {
//                String FolderName=Download.getFileAdd();//Write your complete path here
//                try {
//                    Runtime.getRuntime().exec("rundll32 url.dll,FileProtocolHandler " + FolderName);
//                } catch (IOException ex) {
//                    ex.printStackTrace();
//                }
//            }
//        });
        //buttons.add(open);

        JButton cancel=new JButton();
        img=new ImageIcon("src/icons8-multiply-16.png");
        cancel.setIcon(img);
        southPanel.add(cancel);
        cancel.setName(name+"cancel");
        cancel.setToolTipText("Cancel");
        cancel.setBackground(new Color(238,238,238));
        //buttons.add(cancel);

        JButton queue1=new JButton();
        img=new ImageIcon("src/queue1.png");
        queue1.setIcon(img);
        southPanel.add(queue1);
        queue1.setName(name+"queue1");
        queue1.setToolTipText("queue");
        queue1.setBackground(new Color(238,238,238));

        isSelected=new JRadioButton();
        isSelected.setBackground(new Color(238,238,238));
        isSelected.setForeground(EventHandler.getBlue());
        southPanel.add(isSelected);


         speed=new JLabel(""+input.getDownloadSpeed()*1000+"kb/sec");
        southPanel.add(speed);
         downloadSize=new JLabel(input.getDownloadedAmount()+"kb/"+input.getSize()+"kb");
        outerSouthPanel.add(downloadSize,BorderLayout.EAST);
        downloadPanel.setBorder(BorderFactory.createEmptyBorder(0,0,30,0));
        downloadPanel.setBorder(BorderFactory.createLineBorder(new Color(200,200,200)));
        outerSouthPanel.add(southPanel,BorderLayout.WEST);
        downloadPanel.add(info,BorderLayout.EAST);
        downloadPanel.add(downloadIcon,BorderLayout.WEST);
        downloadPanel.add(downloadName,BorderLayout.NORTH);
        downloadPanel.add(input.getProgressBar(),BorderLayout.CENTER);
        downloadPanel.add(outerSouthPanel,BorderLayout.SOUTH);
        GUI.getDownloadPanels().add(downloadPanel);

        progressBar=input.getProgressBar();
        iconOfDownload=downloadIcon;
        nameOfDownload=input.getName();
        cancelOfDownload=cancel;
        openOfDownload=open;
        getOfDownload=get;
        addToQueue=queue1;

        openOfDownload.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    System.out.println(Download.getFileAdd());
                    Runtime.getRuntime().exec("rundll32 url.dll,FileProtocolHandler " + Download.getFileAdd());
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        });

        cancelOfDownload.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    GUI.getDownloadPanels().remove(GUI.getDownloads().indexOf(input));
                    GUI.getDownloads().remove(input);
                    GUI.getDownloadPanels().validate();
                    GUI.getDownloadPanels().repaint();
                    //JOptionPane.showMessageDialog(null,"Last Download canceled");

                }
                catch (ArrayIndexOutOfBoundsException ex){
                    JOptionPane.showMessageDialog(null,"No Download is remain");
                }
            }
        });

        addToQueue.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                for(Download dl:DownloadQueue.getDownloadsQueue()){
                    if (input.equals(dl)){
                        JOptionPane.showMessageDialog(null,"This Download Is Added to the queue before");
                        return;
                    }
                }
                DownloadQueue.enqueue(input);
            }
        });

        EventHandler.downloadPanelsArrayList.add(this);

        GUI.getMainFrame().setVisible(false);
        GUI.showGui();
    }

    /**
     * second constructor without adding in arraylist
     * @param input download
     * @param flag
     */
    public DownloadPanel(Download input,boolean flag){

        GUI.getDownloadLayout().setRows(GUI.getDownloadLayout().getRows()+1);

        JPanel downloadPanel=new JPanel();
        downloadPanel.setLayout(new BorderLayout(35,5));
        JLabel downloadName= new JLabel(input.getName());
        JLabel downloadIcon=new JLabel();
        ImageIcon img=new ImageIcon("src/Icon1.png");
        downloadIcon.setIcon(img);
        downloadIcon.setSize(100,100);
        JButton info=new JButton();
        img=new ImageIcon("src/info.png");
        info.setToolTipText("information");
        info.setBorderPainted(false);
        info.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                input.dlFrame();

            }
        });
        info.setIcon(img);
        info.setBackground(new Color(238,238,238));
        // buttons.add(info);
        JPanel outerSouthPanel=new JPanel();
        outerSouthPanel.setLayout(new BorderLayout());
        JPanel southPanel=new JPanel();
        southPanel.setLayout(new GridLayout(1,6,10,10));
        JButton get=new JButton();
        String name=GUI.getDownloads().indexOf(input)+"";
        get.setName(name+"get");
        img=new ImageIcon("src/get.png");
        get.setIcon(img);
        get.setToolTipText("open");
        get.setBackground(new Color(238,238,238));
        southPanel.add(get);
        //buttons.add(get);

        JButton open=new JButton();
        img=new ImageIcon("src/open.png");
        open.setIcon(img);
        open.setToolTipText("open folder");
        open.setName(name+"open");
        southPanel.add(open);
        open.setBackground(new Color(238,238,238));
//        open.addActionListener(new ActionListener() {
//            @Override
//            public void actionPerformed(ActionEvent e) {
//                String FolderName=Download.getFileAdd();//Write your complete path here
//                try {
//                    Runtime.getRuntime().exec("rundll32 url.dll,FileProtocolHandler " + FolderName);
//                } catch (IOException ex) {
//                    ex.printStackTrace();
//                }
//            }
//        });
        //buttons.add(open);

        JButton cancel=new JButton();
        img=new ImageIcon("src/icons8-multiply-16.png");
        cancel.setIcon(img);
        southPanel.add(cancel);
        cancel.setName(name+"cancel");
        cancel.setToolTipText("Cancel");
        cancel.setBackground(new Color(238,238,238));
        //buttons.add(cancel);

        JButton queue1=new JButton();
        img=new ImageIcon("src/queue1.png");
        queue1.setIcon(img);
        southPanel.add(queue1);
        queue1.setName(name+"queue1");
        queue1.setToolTipText("queue");
        queue1.setBackground(new Color(238,238,238));

        isSelected=new JRadioButton();
        isSelected.setBackground(new Color(238,238,238));
        isSelected.setForeground(EventHandler.getBlue());
        southPanel.add(isSelected);


        JLabel speed=new JLabel(""+input.getDownloadSpeed()*1000+"kb/sec");
        southPanel.add(speed);
        JLabel downloadSize=new JLabel(input.getDownloadedAmount()+"mb/"+input.getSize()+"mb");
        outerSouthPanel.add(downloadSize,BorderLayout.EAST);
        downloadPanel.setBorder(BorderFactory.createEmptyBorder(0,0,30,0));
        downloadPanel.setBorder(BorderFactory.createLineBorder(new Color(200,200,200)));
        outerSouthPanel.add(southPanel,BorderLayout.WEST);
        downloadPanel.add(info,BorderLayout.EAST);
        downloadPanel.add(downloadIcon,BorderLayout.WEST);
        downloadPanel.add(downloadName,BorderLayout.NORTH);
        downloadPanel.add(input.getProgressBar(),BorderLayout.CENTER);
        downloadPanel.add(outerSouthPanel,BorderLayout.SOUTH);
        GUI.getDownloadPanels().add(downloadPanel);

        progressBar=input.getProgressBar();
        iconOfDownload=downloadIcon;
        nameOfDownload=input.getName();
        cancelOfDownload=cancel;
        openOfDownload=open;
        getOfDownload=get;
        addToQueue=queue1;

        openOfDownload.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    System.out.println(Download.getFileAdd());
                    Runtime.getRuntime().exec("rundll32 url.dll,FileProtocolHandler " + Download.getFileAdd());
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        });

        cancelOfDownload.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    GUI.getDownloadPanels().remove(GUI.getDownloads().indexOf(input));
                    GUI.getDownloads().remove(input);
                    GUI.getDownloadPanels().validate();
                    GUI.getDownloadPanels().repaint();
                    //JOptionPane.showMessageDialog(null,"Last Download canceled");

                }
                catch (ArrayIndexOutOfBoundsException ex){
                    JOptionPane.showMessageDialog(null,"No Download is remain");
                }
            }
        });

        addToQueue.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                for(Download dl:DownloadQueue.getDownloadsQueue()){
                    if (input.equals(dl)){
                        JOptionPane.showMessageDialog(null,"This Download Is Added to the queue before");
                        return;
                    }
                }
                DownloadQueue.enqueue(input);
            }
        });

        //EventHandler.downloadPanelsArrayList.add(this);

        GUI.getMainFrame().setVisible(false);
        GUI.showGui();
    }


    /**
     * getter
     * @return JRadioButton
     */
    public JRadioButton getIsSelected() {
        return isSelected;
    }

    /**
     * getter for download
     * @return download
     */
    public Download getDownload() {
        return download;
    }

    public void setProgressBarValue(int value){
        progressBar.setValue(value);
    }

    public void update(){
        downloadSize.setText(download.getDownloadedAmount()+"kb/"+download.getSize()+"kb");
        speed.setText(""+download.getDownloadSpeed()*1000+"kb/sec");

    }

    /**
     * toString
     * @return
     */
    @Override
    public String toString() {
        return "DownloadPanel{" +
                "download=" + download +
                ", progressBar=" + progressBar +
                ", iconOfDownload=" + iconOfDownload +
                ", nameOfDownload='" + nameOfDownload + '\'' +
                ", infoOfDownload=" + infoOfDownload +
                ", openOfDownload=" + openOfDownload +
                ", cancelOfDownload=" + cancelOfDownload +
                ", getOfDownload=" + getOfDownload +
                ", addToQueue=" + addToQueue +
                ", isSelected=" + isSelected +
                '}';
    }
}
