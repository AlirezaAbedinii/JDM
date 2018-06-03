import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;

/**
 * GUI of the JDM
 * @author Alireza Abedini
 * @version 2018-05-18
 */
public class GUI {
    /**
     * instances of GUI class
     */
    private static JFrame mainFrame;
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
    private static ArrayList<DownloadsInfo> downloadsInfos;
    private static GridLayout downloadLayout;
    private static ArrayList<JButton> buttons;
    private static EventHandler listener;
    private static JTextField searchString;

    /**
     * constructor
     * @throws AWTException exception
     */
    public GUI() throws AWTException {
        listener=new EventHandler();
        mainFrame=new JFrame("JDM");
        mainFrame.setSize(1000,650);
        mainFrame.setLayout(new BorderLayout());
        mainFrame.setDefaultCloseOperation(WindowConstants.HIDE_ON_CLOSE);
        systemTray();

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
        downloadLayout=new GridLayout(4,1,40,0);
        downloadPanels.setLayout(downloadLayout);
        downloads=new ArrayList<Download>();
        downloadsInfos=new ArrayList<DownloadsInfo>();

//        Download dl1=new Download("File1.exe",2000,2,289,"ceit.com","Desktop");
//        Download dl2=new Download("File2.exe",2000,2,865,"ceit.com","Desktop");
//        Download dl3=new Download("file3.txt",1000,1,123,"google.com","Desktop");
        JScrollPane scrollPane=new JScrollPane(downloadPanels,ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED,ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        centerPanel.add(outerDownloadPanels,BorderLayout.CENTER);
        outerDownloadPanels.add(scrollPane,BorderLayout.CENTER);
        addActionListenerToButtons();
        showGui();
    }

    /**
     * create menu
     */
    private void createMenu(){
        menuBar=new JMenuBar();
        //menus
        JMenu download=new JMenu("Download");
        JMenu help=new JMenu("Help");
        menus.add(download);
        menus.add(help);
        //menu items
        JMenuItem newDownload=new JMenuItem("New Download",KeyEvent.VK_N);
        menuItems.add(newDownload);
        newDownload.setMnemonic(KeyEvent.VK_N);
        newDownload.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_N, ActionEvent.ALT_MASK));

        JMenuItem pause=new JMenuItem("Pause",KeyEvent.VK_P);
        menuItems.add(pause);
        pause.setMnemonic(KeyEvent.VK_P);
        pause.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_P, ActionEvent.ALT_MASK));

        JMenuItem resume=new JMenuItem("Resume",KeyEvent.VK_R);
        menuItems.add(resume);
        resume.setMnemonic(KeyEvent.VK_R);
        resume.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_R,ActionEvent.ALT_MASK));

        JMenuItem cancel=new JMenuItem("Cancel",KeyEvent.VK_C);
        menuItems.add(cancel);
        cancel.setMnemonic(KeyEvent.VK_C);
        cancel.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_C,ActionEvent.ALT_MASK));

        JMenuItem remove=new JMenuItem("Remove",KeyEvent.VK_M);
        menuItems.add(remove);
        remove.setMnemonic(KeyEvent.VK_M);
        remove.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_M,ActionEvent.ALT_MASK));

        JMenuItem settings=new JMenuItem("Settings",KeyEvent.VK_S);
        menuItems.add(settings);
        settings.setMnemonic(KeyEvent.VK_S);
        settings.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S,ActionEvent.ALT_MASK));

        JMenuItem exit=new JMenuItem("Exit",KeyEvent.VK_E);
        menuItems.add(exit);
        exit.setMnemonic(KeyEvent.VK_E);
        exit.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_E,ActionEvent.ALT_MASK));

        JMenuItem about=new JMenuItem("About",KeyEvent.VK_A);
        menuItems.add(about);
        about.setMnemonic(KeyEvent.VK_A);
        about.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_A,ActionEvent.ALT_MASK));
        help.add(about);
        download.add(newDownload);
        download.add(pause);
        download.add(resume);
        download.add(remove);
        download.add(cancel);
        download.add(settings);
        download.add(exit);

        menuBar.add(download);
        menuBar.add(help);

        for (JMenuItem item:menuItems){
            item.addActionListener((ActionListener)listener);
        }
        mainFrame.setJMenuBar(menuBar);
    }

    /**
     * create toolbar
     */
    private void createToolbar(){
        //toolbar.addSeparator();
        toolbar.setFloatable(false);

        JButton newDownload=new JButton("|"/*"New Download"*/);
        newDownload.setIcon(setIConSize("src/newDownload.png"));
        newDownload.setName("newDownload");
        newDownload.setToolTipText("add new download");
        toolbarButtons.add(newDownload);
        toolbar.add(newDownload);
        JButton pause=new JButton();
        pause.setIcon(setIConSize("src/pause.png"));
        pause.setName("pause");
        pause.setToolTipText("to pause an active download");
        toolbarButtons.add(pause);
        JButton resume=new JButton();
        resume.setIcon(setIConSize("src/resume.png"));
        resume.setName("resume");
        resume.setToolTipText("to resume a download");
        toolbarButtons.add(resume);
        JButton cancel=new JButton("|");
        cancel.setIcon(setIConSize("src/cancel.png"));
        cancel.setName("cancel");
        cancel.setToolTipText("to cancel a download");
        toolbarButtons.add(cancel);
        JButton remove=new JButton();
        remove.setIcon(setIConSize("src/remove.png"));
        remove.setName("remove");
        remove.setToolTipText("to remove a download");
        toolbarButtons.add(remove);

        JButton settings=new JButton("|");
        settings.setIcon(setIConSize("src/settings.png"));
        settings.setName("settings");
        settings.setToolTipText("setting of the app");
        toolbarButtons.add(settings);

        JButton sort=new JButton();
        sort.setIcon(setIConSize("src/sort.png"));
        sort.setName("sort");
        sort.setToolTipText("sort Downloads");
        toolbarButtons.add(sort);

        JButton search=new JButton();
        search.setIcon(setIConSize("src/search.png"));
        search.setToolTipText("searching");
        search.setName("search");
        toolbarButtons.add(search);

        JButton export=new JButton();
        export.setIcon(setIConSize("src/export.png"));
        export.setToolTipText("Add files to a zip file");
        export.setName("export");
        toolbarButtons.add(export);

        for (JButton button:toolbarButtons){
            toolbar.add(button);
            toolbar.add(Box.createRigidArea(new Dimension(5,0)));
        }
        searchString=new JTextField("search something");
        searchString.setSize(20,20);
        searchString.setBackground(new Color(238,238,238));
        toolbar.add(searchString);

        //toolbar.setBackground(new Color(207, 227, 196));
        //toolbar.setBackground(new Color(205, 236, 221));
        toolbar.setBackground(new Color(178,220,244));
        toolbar.setBounds(20,20,50,50);
        centerPanel.add(toolbar,BorderLayout.NORTH);
        mainPanel.add(centerPanel,BorderLayout.CENTER);
        for (JButton button1 : toolbarButtons){
           // button1.setBackground(new Color(205, 236, 221));
            button1.setBackground(new Color(178,220,244));
            button1.addActionListener((ActionListener)listener);
            //button1.setContentAreaFilled(false);
            //button1.setFocusPainted(false);
            button1.setBorderPainted(false);
        }
    }

    /**
     * set icon size
     * @param fileName image address
     * @return image icon
     */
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

    /**
     * create west panel
     */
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
        //westPanel.setBackground(new Color(50, 54, 63));
        westPanel.setBackground(new Color(10,10,10));
        JButton processing=new JButton("Processing");
        processing.setName("processing");
        img=new ImageIcon("src/processing.png");
        processing.setIcon(img);
        buttonsPanel.add(processing);
        processing.setForeground(new Color(255,255,255));
      //  processing.setBackground(new Color(50, 54, 63));
        processing.setBackground(new Color(10,10,10));
        processing.setBorderPainted(false);
        buttons.add(processing);

        JButton removed=new JButton("Removed");
        removed.setName("removed");
        img=new ImageIcon("src/removed.png");
        removed.setIcon(img);
        buttonsPanel.add(removed);
        removed.setForeground(new Color(255,255,255));
        //completed.setBackground(new Color(50, 54, 63));
        removed.setBackground(new Color(10,10,10));
        removed.setBorderPainted(false);
        removed.setSize(300,100);
       // buttons.add(completed);
        removed.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                RemovedDownloads.getDownloadPanels().removeAll();
                try (FileInputStream fi = new FileInputStream("removed.jdm")) {
                    ObjectInputStream os = new ObjectInputStream(fi);
                    try {
                        RmvQueue removedDownloads= (RmvQueue) os.readObject();
                        System.out.println(removedDownloads.getRemoved().size());
                        for (Download dl:removedDownloads.getRemoved()){
                            RemovedDownloads.addToRemoved(dl);
                            RemovedDownloads.createPanel(dl);
                        }
                        RemovedDownloads.showRemovedFrame();
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }

                } catch (FileNotFoundException ex) {
                } catch (IOException ex) {
                    System.out.println(ex);
                }
            }
        });

        JButton queue=new JButton("  queue       ");
        queue.setName("queue");
        img=new ImageIcon("src/queue.png");
        queue.setIcon(img);
        buttonsPanel.add(queue);
        queue.setForeground(new Color(239,239,239));
        //queue.setBackground(new Color(50, 54, 63));
        queue.setBackground(new Color(10,10,10));
        queue.setBorderPainted(false);
        queue.setSize(300,100);
        //buttons.add(queue);
        queue.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                DownloadQueue.showQueue();
            }
        });

        //buttonsPanel.setBackground(new Color(50, 54, 63));
        buttonsPanel.setBackground(new Color(10,10,10));

    }

    /**
     * create download panel
     * @param input download
     */
    public static void CreateDownloadPanel(Download input){
//        downloadLayout.setRows(downloadLayout.getRows()+1);
//
//        JPanel downloadPanel=new JPanel();
//        downloadPanel.setLayout(new BorderLayout(35,5));
//        JLabel downloadName=new JLabel(input.getName());
//        JLabel downloadIcon=new JLabel();
//        ImageIcon img=new ImageIcon("src/Icon1.png");
//        downloadIcon.setIcon(img);
//        downloadIcon.setSize(100,100);
//        JButton info=new JButton();
//        img=new ImageIcon("src/info.png");
//        info.setToolTipText("information");
//        info.setBorderPainted(false);
//        info.addActionListener(new ActionListener() {
//            @Override
//            public void actionPerformed(ActionEvent e) {
//                input.dlFrame();
//
//            }
//        });
//        info.setIcon(img);
//        info.setBackground(new Color(238,238,238));
//       // buttons.add(info);
//        JPanel outerSouthPanel=new JPanel();
//        outerSouthPanel.setLayout(new BorderLayout());
//        JPanel southPanel=new JPanel();
//        southPanel.setLayout(new GridLayout(1,4,10,10));
//        JButton get=new JButton();
//        String name=downloads.indexOf(input)+"";
//        get.setName(name+"get");
//        img=new ImageIcon("src/get.png");
//        get.setIcon(img);
//        get.setToolTipText("open");
//        get.setBackground(new Color(238,238,238));
//        southPanel.add(get);
//        //buttons.add(get);
//
//        JButton open=new JButton();
//        img=new ImageIcon("src/open.png");
//        open.setIcon(img);
//        open.setToolTipText("open folder");
//        open.setName(name+"open");
//        southPanel.add(open);
//        open.setBackground(new Color(238,238,238));
////        open.addActionListener(new ActionListener() {
////            @Override
////            public void actionPerformed(ActionEvent e) {
////                String FolderName=Download.getFileAdd();//Write your complete path here
////                try {
////                    Runtime.getRuntime().exec("rundll32 url.dll,FileProtocolHandler " + FolderName);
////                } catch (IOException ex) {
////                    ex.printStackTrace();
////                }
////            }
////        });
//        //buttons.add(open);
//
//        JButton cancel=new JButton();
//        img=new ImageIcon("src/icons8-multiply-16.png");
//        cancel.setIcon(img);
//        southPanel.add(cancel);
//        cancel.setName(name+"cancel");
//        cancel.setToolTipText("Cancel");
//        cancel.setBackground(new Color(238,238,238));
//        //buttons.add(cancel);
//
//        JLabel speed=new JLabel(""+input.getDownloadSpeed()*1000+"kb/sec");
//        southPanel.add(speed);
//        JLabel downloadSize=new JLabel(input.getDownloadedAmount()+"mb/"+input.getSize()+"mb");
//        outerSouthPanel.add(downloadSize,BorderLayout.EAST);
//        downloadPanel.setBorder(BorderFactory.createEmptyBorder(0,0,30,0));
//        downloadPanel.setBorder(BorderFactory.createLineBorder(new Color(200,200,200)));
//        outerSouthPanel.add(southPanel,BorderLayout.WEST);
//        downloadPanel.add(info,BorderLayout.EAST);
//        downloadPanel.add(downloadIcon,BorderLayout.WEST);
//        downloadPanel.add(downloadName,BorderLayout.NORTH);
//        downloadPanel.add(input.getProgressBar(),BorderLayout.CENTER);
//        downloadPanel.add(outerSouthPanel,BorderLayout.SOUTH);
//        downloadPanels.add(downloadPanel);
//
//        GUI.getMainFrame().setVisible(false);
//        GUI.showGui();
    }

    /**
     * getter
     * @return center panel
     */
    public static JPanel getCenterPanel() {
        return centerPanel;
    }

    /**
     * getter
     * @return downloads
     */
    public static ArrayList<Download> getDownloads() {
        return downloads;
    }

    /**
     * shows GUI
     */
    public static void showGui(){
        mainFrame.setVisible(true);
    }

    /**
     * getter
     * @return main Frame
     */
    public static JFrame getMainFrame() {
        return mainFrame;
    }

    /**
     * getter
     * @return the layout
     */
    public static GridLayout getDownloadLayout() {
        return downloadLayout;
    }

    /**
     * add listener to buttons
     */
    private void addActionListenerToButtons(){
        for (JButton button:buttons){
            button.addActionListener(listener);
        }
    }

    /**
     * getter
     * @return downloadPanels
     */
    public static JPanel getDownloadPanels() {
        return downloadPanels;
    }

    /**
     * getter for search string
     * @return search
     */
    public static JTextField getSearchString() {
        return searchString;
    }

    /**
     * get download information arrayList
     * @return
     */
    public static ArrayList<DownloadsInfo> getDownloadsInfos() {
        return downloadsInfos;
    }

    /**
     * minimizing in system tray
     * @throws AWTException exception
     */
    private void systemTray() throws AWTException {
        SystemTray tray = SystemTray.getSystemTray();
        TrayIcon trayIcon = new TrayIcon(new ImageIcon("src/tray.png").getImage());
        tray.add(trayIcon);
        trayIcon.setToolTip("JDM");
        trayIcon.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainFrame.setVisible(true);
            }
        });
    }
}

