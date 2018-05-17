import com.sun.xml.internal.messaging.saaj.soap.JpegDataContentHandler;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class GUI {
    private JFrame mainFrame;
    private JPanel mainPanel;
    private static JPanel centerPanel;
    private JPanel westPanel;
    private JMenuBar menuBar;
    private JToolBar toolbar;
    private ArrayList<JMenu> menus;
    private ArrayList<JMenuItem> menuItems;
    private ArrayList<JButton> toolbarButtons;
    private static JPanel downloadPanels;
    private static JPanel outerDownloadPanels;
    private static ArrayList<Download> downloads;
    private static GridLayout downloadLayout;
    private static ArrayList<JButton> buttons;
    public GUI() {
        mainFrame=new JFrame("JDM");
        mainFrame.setSize(400,400);
        mainFrame.setLayout(new BorderLayout());
        menus=new ArrayList<JMenu>();
        menuItems=new ArrayList<JMenuItem>();
        createMenu();
        mainPanel=new JPanel();
       // panels.add(mainPanel);
        mainPanel.setLayout(new BorderLayout());
        centerPanel=new JPanel();
        //panels.add(centerPanel);
        westPanel=new JPanel();
        westPanel.setSize(100,3000);
        centerPanel.setLayout(new BorderLayout());
        toolbarButtons=new ArrayList<JButton>();
        mainFrame.add(mainPanel);
        mainPanel.add(centerPanel,BorderLayout.CENTER);
       // centerPanel.setBackground(new Color(230,245,248));
        toolbar=new JToolBar();
        //JButton bt=new JButton("a");
        //westPanel.add(bt);
        westPanel.setLayout(new GridLayout(4,1,0,0));
        mainPanel.add(westPanel,BorderLayout.WEST);
        createToolbar();
        buttons=new ArrayList<>();

        createWestPanel();
        downloadPanels=new JPanel();
        outerDownloadPanels=new JPanel();
        outerDownloadPanels.setLayout(new BorderLayout());
        outerDownloadPanels.add(downloadPanels,BorderLayout.NORTH);
        downloadLayout=new GridLayout(1,1,40,0);
        downloadPanels.setLayout(downloadLayout);
        downloads=new ArrayList<Download>();

//        Download dl1=new Download("File1.exe","2018,2,4",2000,2,289);
//        Download dl2=new Download("File2.exe","2018,2,4",2000,2,865);
        Download dl1=new Download("File1.exe","2018,2,4",2000,2,289);
        Download dl2=new Download("File2.exe","2018,2,4",2000,2,865);
        Download dl3=new Download("file3.txt","2012,1,21",1000,1,123);
        JScrollPane scrollPane=new JScrollPane(downloadPanels,ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED,ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        centerPanel.add(outerDownloadPanels,BorderLayout.CENTER);
        outerDownloadPanels.add(scrollPane,BorderLayout.CENTER);
        mainFrame.setSize(900,700);
        showGui();
    }

    private void createMenu(){
        menuBar=new JMenuBar();
        //menus
        JMenu download=new JMenu("Download");
        JMenu help=new JMenu("Help");
        menus.add(download);
        menus.add(help);
        //menu items
        JMenuItem newDownload=new JMenuItem("New Download");
        menuItems.add(newDownload);
        newDownload.setMnemonic('n');
        JMenuItem pause=new JMenuItem("Pause");
        menuItems.add(pause);
        pause.setMnemonic('p');
        JMenuItem resume=new JMenuItem("Resume");
        menuItems.add(resume);
        resume.setMnemonic('r');
        JMenuItem cancel=new JMenuItem("Cancel");
        menuItems.add(cancel);
        cancel.setMnemonic('c');
        JMenuItem settings=new JMenuItem("Settings");
        menuItems.add(settings);
        settings.setMnemonic('s');
        JMenuItem exit=new JMenuItem("Exit");
        menuItems.add(exit);
        exit.setMnemonic('e');
        JMenuItem about=new JMenuItem("About");
        menuItems.add(about);
        about.setMnemonic('a');
        help.add(about);
        download.add(newDownload);
        download.add(pause);
        download.add(resume);
        download.add(cancel);
        download.add(settings);
        download.add(exit);
        menuBar.add(download);
        menuBar.add(help);

        mainFrame.setJMenuBar(menuBar);



    }

    private void createToolbar(){
        //toolbar.addSeparator();
        toolbar.setFloatable(false);

        JButton newDownload=new JButton("|"/*"New Download"*/);
        newDownload.setIcon(setIConSize("src/newDownload.png"));
        newDownload.setToolTipText("add new download");
        toolbarButtons.add(newDownload);
        toolbar.add(newDownload);
        JButton pause=new JButton();
        pause.setIcon(setIConSize("src/pause.png"));
        pause.setToolTipText("to pause an active download");
        toolbarButtons.add(pause);
        JButton resume=new JButton();
        resume.setIcon(setIConSize("src/resume.png"));
        resume.setToolTipText("to resume a download");
        toolbarButtons.add(resume);
        JButton cancel=new JButton("|");
        cancel.setIcon(setIConSize("src/cancel.png"));
        cancel.setToolTipText("to cancel a download");
        toolbarButtons.add(cancel);
        JButton remove=new JButton();
        remove.setIcon(setIConSize("src/remove.png"));
        remove.setToolTipText("to remove a download");
        toolbarButtons.add(remove);
        JButton settings=new JButton();
        settings.setIcon(setIConSize("src/settings.png"));
        settings.setToolTipText("setting of the app");
        toolbarButtons.add(settings);
        for (JButton button:toolbarButtons){
            toolbar.add(button);
            toolbar.add(Box.createRigidArea(new Dimension(5,0)));
        }
        //toolbar.setBackground(new Color(207, 227, 196));
        toolbar.setBackground(new Color(205, 236, 221));
        toolbar.setBounds(20,20,50,50);
        centerPanel.add(toolbar,BorderLayout.NORTH);
        mainPanel.add(centerPanel,BorderLayout.CENTER);
        for (JButton button1 : toolbarButtons){
            button1.setBackground(new Color(205, 236, 221));

            //button1.setContentAreaFilled(false);
            //button1.setFocusPainted(false);
            button1.setBorderPainted(false);
        }
    }

    public static ImageIcon setIConSize(String fileName){
        try {
            ImageIcon img=new ImageIcon(fileName);
            Image image = img.getImage();
            Image newimg = image.getScaledInstance(40, 40,  java.awt.Image.SCALE_SMOOTH);
            img = new ImageIcon(newimg);
            //Image img = ImageIO.read(getClass().getResource("/resources/amirkabir1.png"));
            return img;
        } catch (Exception ex) {
            return null;
        }
    }

    private void createWestPanel(){
        JPanel buttonsPanel=new JPanel();
        buttonsPanel.setLayout(new GridLayout(3,1,0,0));
        Image myPicture = null;
        JLabel picLabel=null;

        ImageIcon img=new ImageIcon("src/logo.png");
        picLabel = new JLabel();
        picLabel.setIcon(img);
        westPanel.add(picLabel);
        westPanel.add(buttonsPanel);
        westPanel.setBackground(new Color(50, 54, 63));

        JButton processing=new JButton("Processing");
        img=new ImageIcon("src/processing.png");
        processing.setIcon(img);
        buttonsPanel.add(processing);
        processing.setForeground(new Color(239,239,239));
        processing.setBackground(new Color(50, 54, 63));
        processing.setBorderPainted(false);
        buttons.add(processing);

        JButton completed=new JButton("Completed");
        img=new ImageIcon("src/completed.png");
        completed.setIcon(img);
        buttonsPanel.add(completed);
        completed.setForeground(new Color(239,239,239));
        completed.setBackground(new Color(50, 54, 63));
        completed.setBorderPainted(false);
        completed.setSize(300,100);
        buttons.add(completed);

        JButton queue=new JButton("  queue       ");
        img=new ImageIcon("src/queue.png");
        queue.setIcon(img);
        buttonsPanel.add(queue);
        queue.setForeground(new Color(239,239,239));
        queue.setBackground(new Color(50, 54, 63));
        queue.setBorderPainted(false);
        queue.setSize(300,100);
        buttons.add(queue);
        buttonsPanel.setBackground(new Color(50, 54, 63));
    }

    public static void CreateDownloadPanel(Download input){
        downloadLayout.setRows(downloads.size());
        downloads.add(input);
        JPanel downloadPanel=new JPanel();
        downloadPanel.setLayout(new BorderLayout(35,5));
        JLabel downloadName=new JLabel(input.getName());
        JLabel downloadIcon=new JLabel();
        ImageIcon img=new ImageIcon("src/Icon1.png");
        downloadIcon.setIcon(img);
        downloadIcon.setSize(100,100);
        JButton info=new JButton();
        img=new ImageIcon("src/info.png");
        info.setToolTipText("information");
        info.setIcon(img);
        info.setBackground(new Color(238,238,238));
        buttons.add(info);
        JPanel outerSouthPanel=new JPanel();
        outerSouthPanel.setLayout(new BorderLayout());
        JPanel southPanel=new JPanel();
        southPanel.setLayout(new GridLayout(1,4,10,10));
        JButton get=new JButton();
        img=new ImageIcon("src/get.png");
        get.setIcon(img);
        get.setToolTipText("open");
        get.setBackground(new Color(238,238,238));
        southPanel.add(get);
        buttons.add(get);

        JButton open=new JButton();
        img=new ImageIcon("src/open.png");
        open.setIcon(img);
        open.setToolTipText("open folder");
        southPanel.add(open);
        open.setBackground(new Color(238,238,238));
        buttons.add(open);

        JButton cancel=new JButton();
        img=new ImageIcon("src/icons8-multiply-16.png");
        cancel.setIcon(img);
        southPanel.add(cancel);
        cancel.setToolTipText("Cancel");
        cancel.setBackground(new Color(238,238,238));
        buttons.add(cancel);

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
        downloadPanels.add(downloadPanel);
    }

//    private JScrollPane createScrollPane(){
//        JScrollPane vertical;
//        vertical = new JScrollPane();
//        vertical.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
//        return vertical;
//    }

    public JPanel getCenterPanel() {
        return centerPanel;
    }

    public static ArrayList<Download> getDownloads() {
        return downloads;
    }

    private void showGui(){
        mainFrame.setVisible(true);
    }

}

