import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/**
 * EventHandler Class
 *
 * @author Alireza Abedini
 * @version 2018-05-18
 */
public class EventHandler implements ActionListener {
    /**
     * eventHandler fields
     */
    public static ArrayList<DownloadPanel> downloadPanelsArrayList = new ArrayList<DownloadPanel>();
    private Color backGround = new Color(238, 238, 238);
    private static Color blue = new Color(56, 161, 244);
    private JDialog dialog = new JDialog();
    public static String fileADD = "C:\\Users\\Alireza\\Desktop";
    public static String lookAndFeelString = UIManager.getSystemLookAndFeelClassName();
    public static int limit;
    private static ArrayList<String> filteredStrings = new ArrayList<>();
    private static GridLayout filterLayout = new GridLayout(3, 1, 3, 3);
    private static ArrayList<String> sortBy = new ArrayList<>();
    private static ArrayList<Download> sorted = new ArrayList<>();
    private static boolean isAscending = true;
    private static int downloadingFiles=0;

    /**
     * constructor
     */
    public EventHandler() {

    }

    /**
     * actions perform here
     *
     * @param event event
     */
    @Override
    public void actionPerformed(ActionEvent event) {

        JButton pressedButton = new JButton();
        JMenuItem pressedMenuItem = new JMenuItem();
        if (event.getSource().getClass().equals(pressedButton.getClass())) {
            pressedButton = (JButton) event.getSource();
            try {
                buttonPressed(pressedButton);
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else if (event.getSource().getClass().equals(pressedMenuItem.getClass())) {
            pressedMenuItem = (JMenuItem) event.getSource();
            menuItemPressed(pressedMenuItem);
        }

    }

    /**
     * button pressed
     *
     * @param pressed pressed button
     */
    private void buttonPressed(JButton pressed) throws IOException {
//        System.out.println(pressed.getName());
        switch (pressed.getName()) {
            case "newDownload": {
                newDownload();
                break;
            }
            case "pause": {
                pause();
                break;
            }
            case "resume": {
                resume();
                break;
            }
            case "cancel": {
                cancel();
                break;
            }
            case "remove": {
                remove();
                break;
            }
            case "settings": {
                settings();
                break;
            }
            case "sort": {
                sort();
                break;
            }
            case "search": {
                search(GUI.getSearchString().getText());
                break;
            }
            case "export": {
                export();
                break;
            }

            default: {

//                String FolderName="C:\\Users\\Alireza\\Desktop";//Write your complete path here
//                try {
//                    Runtime.getRuntime().exec("rundll32 url.dll,FileProtocolHandler " + FolderName);
//                } catch (IOException e) {
//                    e.printStackTrace();
//                }
//                System.out.println("umad");
                break;
            }

        }
    }

    /**
     * menu item pressed
     *
     * @param pressed menu item
     */
    private void menuItemPressed(JMenuItem pressed) {
        switch (pressed.getText()) {
            case "New Download": {
                newDownload();
                break;
            }
            case "Pause": {
                pause();
                break;
            }
            case "Resume": {
                resume();
                break;
            }
            case "Cancel": {
                cancel();
                break;
            }
            case "Remove": {
                remove();
                break;
            }
            case "About": {
                about();
                break;
            }
            case "Exit": {
                exit();

                //System.exit(0);
                break;
            }
            case "Settings": {
                settings();
                break;
            }

            default: {

//                String FolderName="C:\\Users\\Alireza\\Desktop";//Write your complete path here
//                try {
//                    Runtime.getRuntime().exec("rundll32 url.dll,FileProtocolHandler " + FolderName);
//                } catch (IOException e) {
//                    e.printStackTrace();
//                }
//                System.out.println("umad");
                break;
            }

        }
    }

    /**
     * new Download frame
     */
    private void newDownload() {
        JFrame newDlFrame = new JFrame("new Download");
        newDlFrame.setVisible(true);
        newDlFrame.setSize(500, 400);

        JPanel mainPanel = new JPanel();
        JPanel outerMainPanel = new JPanel();
        outerMainPanel.setLayout(new BorderLayout());
        outerMainPanel.add(mainPanel, BorderLayout.CENTER);
        mainPanel.setLayout(new GridLayout(9, 1, 5, 5));
        newDlFrame.add(outerMainPanel);
        //mainPanel.setBackground(backGround);

        JPanel linkPanel = new JPanel();
        linkPanel.setLayout(new BorderLayout());
        JLabel linkIcon = new JLabel();
        ImageIcon img = new ImageIcon("src/link.png");
        linkIcon.setIcon(img);
        linkIcon.setOpaque(true);
        //linkIcon.setBackground(backGround);
        linkPanel.add(linkIcon, BorderLayout.WEST);
        JTextField downloadLink = new JTextField("");
        linkPanel.add(downloadLink, BorderLayout.CENTER);
        mainPanel.add(linkPanel);

        JPanel filePanel = new JPanel();
        filePanel.setLayout(new BorderLayout());
        JLabel fileIcon = new JLabel();
        img = new ImageIcon("src/file.png");
        fileIcon.setIcon(img);
        fileIcon.setOpaque(true);
        //fileIcon.setBackground(backGround);
        filePanel.add(fileIcon, BorderLayout.WEST);
        JTextField downloadFile = new JTextField(fileADD);
        downloadFile.setBackground(Color.WHITE);
        downloadFile.setEditable(false);
        filePanel.add(downloadFile, BorderLayout.CENTER);
        mainPanel.add(filePanel);

        JPanel namePanel = new JPanel();
        namePanel.setLayout(new BorderLayout());
        JLabel nameIcon = new JLabel();
        img = new ImageIcon("src/name.png");
        nameIcon.setIcon(img);
        nameIcon.setOpaque(true);
        //fileIcon.setBackground(backGround);
        namePanel.add(nameIcon, BorderLayout.WEST);
        JTextField downloadName = new JTextField("");
        namePanel.add(downloadName, BorderLayout.CENTER);
        mainPanel.add(namePanel);

        JRadioButton queue=new JRadioButton("queue");
        mainPanel.add(queue);

//        JPanel sizePanel = new JPanel();
//        sizePanel.setLayout(new BorderLayout());
//        JLabel sizeIcon = new JLabel();
//        img = new ImageIcon("src/size.png");
//        sizeIcon.setIcon(img);
//        sizeIcon.setOpaque(true);
//
//        sizePanel.add(sizeIcon, BorderLayout.WEST);
//        JTextField downloadSize = new JTextField("write the size of download");
//        sizePanel.add(downloadSize, BorderLayout.CENTER);
//        mainPanel.add(sizePanel);

//        JPanel speedPanel = new JPanel();
//        speedPanel.setLayout(new BorderLayout());
//        JLabel speedIcon = new JLabel();
//        img = new ImageIcon("src/speed.png");
//        speedIcon.setIcon(img);
//        speedIcon.setOpaque(true);

//        speedPanel.add(speedIcon, BorderLayout.WEST);
//        JTextField downloadSpeed = new JTextField("write the speed of download");
//        speedPanel.add(downloadSpeed, BorderLayout.CENTER);
//        mainPanel.add(speedPanel);

        JPanel southPanel = new JPanel();
        southPanel.setLayout(new BorderLayout());
        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setLayout(new GridLayout(1, 2, 5, 5));
        outerMainPanel.add(southPanel, BorderLayout.SOUTH);
        southPanel.add(buttonsPanel, BorderLayout.EAST);

        JButton cancelNewDownload = new JButton("Cancel");
        cancelNewDownload.setBackground(blue);
        cancelNewDownload.setForeground(Color.WHITE);
        JButton okNewDownload = new JButton("OK");
        okNewDownload.setBackground(blue);
        okNewDownload.setForeground(Color.WHITE);
        buttonsPanel.add(cancelNewDownload);
        buttonsPanel.add(okNewDownload);

        cancelNewDownload.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                newDlFrame.setVisible(false);
            }
        });

        okNewDownload.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    try (FileInputStream fi = new FileInputStream("settings.jdm")) {
                        ObjectInputStream os = new ObjectInputStream(fi);
                        SettingsInfo sInfo = (SettingsInfo) os.readObject();
                        filteredStrings = sInfo.getFiltered();
                    }
                    System.out.println(filteredStrings.size());
                    for (String str : filteredStrings) {
                        System.out.println(str);
                        if (downloadLink.getText().indexOf(str) == 0) {
                            JOptionPane.showMessageDialog(null, "filtered link");
                            return;
                        }
                    }
                    Download dl = new Download(downloadName.getText(),  0, downloadLink.getText(), downloadFile.getText());
                    if (queue.isSelected())
                        DownloadQueue.enqueue(dl);
                   dl.startDownloading();
                    newDlFrame.setVisible(false);
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Bad Input");
                }
            }
        });




    }

    /**
     * resume
     */
    private void resume() {

        if (isAnyThingSelected()) {
            try {
                Iterator it = downloadPanelsArrayList.iterator();
                DownloadPanel dlP=null;
                while (it.hasNext()) {
                    dlP = (DownloadPanel) it.next();
                    if (dlP.getIsSelected().isSelected()) {
                        dlP.getDownload().resume();
                    }
                }
            }
            catch (Exception e){
                e.printStackTrace();
            }
          //  JOptionPane.showMessageDialog(null, "Download Resumed");
        }
        else
            JOptionPane.showMessageDialog(null, "No item is selected");
    }

    /**
     * pause
     */
    private void pause() {

        if (isAnyThingSelected()) {
            try {
                Iterator it = downloadPanelsArrayList.iterator();
                DownloadPanel dlP=null;
                while (it.hasNext()) {
                    dlP = (DownloadPanel) it.next();
                    if (dlP.getIsSelected().isSelected()) {
                        //System.out.println("is Selected");
                        //System.out.println(dlP.getDownload());
                        if (!dlP.getDownload().isAddedToQueue())
                            dlP.getDownload().pause();
                        else {
                            DownloadQueue.getDownloadsQueue().get(dlP.getDownload().indexInQueue()).pause();
                         //   System.out.println("added to Queue");
                        }
                        //System.out.println("bade pause");
                    }
                }
            }
            catch (Exception e){
                e.printStackTrace();
            }
            JOptionPane.showMessageDialog(null, "Download Paused");
        }
        else
            JOptionPane.showMessageDialog(null, "No item is selected");
    }

    /**
     * cancel
     */
    private void cancel() {
        if (isAnyThingSelected()) {
            DownloadPanel dlp = null;
            Iterator it = downloadPanelsArrayList.iterator();
            while (it.hasNext()) {
                dlp = (DownloadPanel) it.next();
                if (dlp.getIsSelected().isSelected()) {
                   dlp.getDownload().pause();
                   dlp.getDownload().setDownloadedAmount(0);
                   dlp.getDownload().getProgressBar().setValue(0);
                   dlp.update();
                   dlp.getDownload().setCanceled(false);
                }
            }
            GUI.getDownloadPanels().validate();
            GUI.getDownloadPanels().repaint();
            //JOptionPane.showMessageDialog(null, "Items canceled");
        } else {
            JOptionPane.showMessageDialog(null, "No item is selected");
        }
//        try {
//            GUI.getDownloadPanels().remove(GUI.getDownloads().size() - 1);
//            GUI.getDownloads().remove(GUI.getDownloads().size() - 1);
//            GUI.getDownloadPanels().validate();
//            GUI.getDownloadPanels().repaint();
//            JOptionPane.showMessageDialog(null,"Last Download canceled");
//
//        }
//        catch (ArrayIndexOutOfBoundsException ex){
//            JOptionPane.showMessageDialog(null,"No Download is remain");
//        }


    }

    /**
     * remove
     */
    private void remove() {
        if (isAnyThingSelected()) {
            DownloadPanel dlp = null;
            Iterator it = downloadPanelsArrayList.iterator();
            while (it.hasNext()) {
                dlp = (DownloadPanel) it.next();

                if (dlp.getIsSelected().isSelected()) {
                    if (EventHandler.getDownloadingFiles()>=1)
                        EventHandler.setDownloadingFiles(-1);
                    cancel();
//                  RemovedDownloads.addToRemoved(GUI.getDownloads().get(downloadPanelsArrayList.indexOf(dlp)));
                    RemovedDownloads.createPanel(GUI.getDownloads().get(downloadPanelsArrayList.indexOf(dlp)));
                    RemovedDownloads.addToRemoved(GUI.getDownloads().get(downloadPanelsArrayList.indexOf(dlp)));
                    //System.out.println(GUI.getDownloads().get(downloadPanelsArrayList.indexOf(dlp)).getName());
                    //System.out.println(RemovedDownloads.getRemovedDownloads().size());
                    GUI.getDownloadPanels().remove(downloadPanelsArrayList.indexOf(dlp));
                    GUI.getDownloads().remove(downloadPanelsArrayList.indexOf(dlp));
                    it.remove();
                }
            }
            GUI.getDownloadPanels().validate();
            GUI.getDownloadPanels().repaint();
            //JOptionPane.showMessageDialog(null, "Items Removed");

        } else {
            JOptionPane.showMessageDialog(null, "No item is selected");
        }


        try (FileOutputStream fs = new FileOutputStream("removed.jdm")) {
            ObjectOutputStream os = new ObjectOutputStream(fs);
            os.writeObject(new RmvQueue());
            // System.out.println("removed");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * about frame
     */
    private void about() {
        JFrame aboutFrame = new JFrame("About");
        aboutFrame.setVisible(true);
        aboutFrame.setSize(300, 300);

        JPanel aboutPanel = new JPanel();
        aboutPanel.setLayout(new GridLayout(6, 1, 5, 5));
        aboutFrame.add(aboutPanel);

        JLabel programmerPic = new JLabel("Programmer:Alireza Abedini");
        ImageIcon img = new ImageIcon("src/programmer.png");
        programmerPic.setIcon(img);
        aboutPanel.add(programmerPic);

        JLabel idPic = new JLabel("Student Number:9631050");
        img = new ImageIcon("src/id.png");
        idPic.setIcon(img);
        aboutPanel.add(idPic);

        JLabel startPic = new JLabel("Start:2018/5/14");
        img = new ImageIcon("src/start.png");
        startPic.setIcon(img);
        aboutPanel.add(startPic);

        JLabel endPic = new JLabel("End:2018/5/18");
        img = new ImageIcon("src/end.png");
        endPic.setIcon(img);
        aboutPanel.add(endPic);

        JLabel informationPic = new JLabel("This app helps you download files");
        img = new ImageIcon("src/information.png");
        informationPic.setIcon(img);
        aboutPanel.add(informationPic);

        JButton okNewDownload = new JButton("OK");
        okNewDownload.setBackground(EventHandler.getBlue());
        okNewDownload.setForeground(Color.WHITE);
        aboutPanel.add(okNewDownload);
        okNewDownload.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                aboutFrame.setVisible(false);
            }
        });

    }

    /**
     * settings
     */
    private void settings() {
        SettingsInfo sInfo = new SettingsInfo();
        try (FileInputStream fi = new FileInputStream("settings.jdm")) {
            ObjectInputStream os = new ObjectInputStream(fi);
            sInfo = (SettingsInfo) os.readObject();
            if (sInfo != null) {
                System.out.println("!null");
                limit = sInfo.getLimit();
                lookAndFeelString = sInfo.getLookAndFeel();
                for (String str : sInfo.getFiltered()) {
                    filteredStrings.add(str);
                }

                UIManager.setLookAndFeel(lookAndFeelString);
                fileADD = sInfo.getFileAddress();
            } else {
                limit = -1;
                lookAndFeelString = "javax.swing.plaf.metal.MetalLookAndFeel";
                fileADD = "C:\\Users\\Alireza\\Desktop";
            }
            System.out.println("read:" + lookAndFeelString);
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


        JFrame mainFrame = new JFrame("Settings");
        mainFrame.setVisible(true);
        mainFrame.setSize(500, 300);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(6, 1, 5, 5));
        mainFrame.add(mainPanel);

        JPanel limits = new JPanel();
        limits.setLayout(new BorderLayout());
        JLabel limitIcon = new JLabel();
        limitIcon.setToolTipText("Number Of Simultaneous Downloads");
        ImageIcon img = new ImageIcon("src/limit.png");
        limitIcon.setIcon(img);
        limits.add(limitIcon, BorderLayout.WEST);
        JTextField limitNumber;
        if (limit != -1)
            limitNumber = new JTextField(limit + "");
        else
            limitNumber = new JTextField("Unlimited");
        limits.add(limitNumber, BorderLayout.CENTER);
        mainPanel.add(limits);

        JPanel file = new JPanel();
        mainPanel.add(file);
        file.setLayout(new BorderLayout());
        JLabel fileSelect = new JLabel();
        fileSelect.setToolTipText("Default download folder");
        img = new ImageIcon("src/fileSelect.png");
        fileSelect.setIcon(img);
        file.add(fileSelect, BorderLayout.WEST);
        JTextField fileAddd = new JTextField(fileADD);
        file.add(fileAddd, BorderLayout.CENTER);
        JButton browse = new JButton("Browse");
        browse.setBackground(blue);
        browse.setForeground(Color.WHITE);
        file.add(browse, BorderLayout.EAST);
        browse.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFileChooser chooser = new JFileChooser();
                chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

                int returnVal = chooser.showOpenDialog(browse);
                if (returnVal == JFileChooser.APPROVE_OPTION) {
                    System.out.println("You chose to open this file: " +
                            chooser.getSelectedFile().getName());
                }
                fileAddd.setText(String.valueOf(chooser.getCurrentDirectory()));

            }
        });


        JPanel lookAndFeel = new JPanel();
        lookAndFeel.setLayout(new BorderLayout());
        mainPanel.add(lookAndFeel);
        JLabel name = new JLabel("Choose The Look And Feel");
        name.setForeground(blue);
        lookAndFeel.add(name, BorderLayout.CENTER);

        JPanel buttonsGroup = new JPanel();
        lookAndFeel.add(buttonsGroup, BorderLayout.SOUTH);
        buttonsGroup.setLayout(new GridLayout(1, 3, 5, 5));
        boolean isThisTheLookAndFeel = false;
        JRadioButton system = new JRadioButton("System", isLookAndFeel("javax.swing.plaf.metal.MetalLookAndFeel"));
        system.setForeground(blue);
        buttonsGroup.add(system);
        system.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    lookAndFeelString = "javax.swing.plaf.metal.MetalLookAndFeel";
                    UIManager.setLookAndFeel
                            ("javax.swing.plaf.metal.MetalLookAndFeel");
                } catch (Exception ex) {
                    System.out.println(e);
                }
            }
        });

        JRadioButton windows = new JRadioButton("Windows", isLookAndFeel(UIManager.getSystemLookAndFeelClassName()));
        windows.setForeground(blue);
        buttonsGroup.add(windows);
        windows.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    lookAndFeelString = UIManager.getSystemLookAndFeelClassName();
                    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                } catch (ClassNotFoundException | IllegalAccessException | UnsupportedLookAndFeelException | InstantiationException ex) {
                    ex.printStackTrace();
                }
            }
        });

        JRadioButton motif = new JRadioButton("Motif", isLookAndFeel("com.sun.java.swing.plaf.motif.MotifLookAndFeel"));
        motif.setForeground(blue);
        buttonsGroup.add(motif);
        motif.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    lookAndFeelString = "com.sun.java.swing.plaf.motif.MotifLookAndFeel";
                    UIManager.setLookAndFeel
                            ("com.sun.java.swing.plaf.motif.MotifLookAndFeel");
                } catch (Exception ex) {
                    System.out.println("Couldn't load Motif L&F" + e);
                }
            }
        });

        ButtonGroup choices = new ButtonGroup();
        choices.add(system);
        choices.add(windows);
        choices.add(motif);

        JPanel buttonsPanel = new JPanel();
        mainPanel.add(buttonsPanel);

        JButton filtering = new JButton("Filtering");
        filtering.setBackground(blue);
        filtering.setForeground(Color.white);
        buttonsPanel.add(filtering);
        filtering.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                filter();
            }
        });

        JButton okNewDownload = new JButton("OK");
        okNewDownload.setBackground(EventHandler.getBlue());
        okNewDownload.setForeground(Color.WHITE);
        buttonsPanel.add(okNewDownload);
        //mainPanel.add(okNewDownload);
        okNewDownload.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    if (limitNumber.getText().equals("Unlimited")) {
                        Download.setFileAdd(fileAddd.getText());
                        System.out.println(Download.getFileAdd());
                        limit = -1;
                        JOptionPane.showMessageDialog(null, "Done");
                        mainFrame.setVisible(false);
                    }
                    else if (Integer.parseInt(limitNumber.getText()) < 1) {
                        JOptionPane.showMessageDialog(null, "Bad Input Try Again1");
                    }
                    else {
                        if (limitNumber.getText().equals("Unlimited")) {
                            Download.setFileAdd(fileAddd.getText());
                            System.out.println(Download.getFileAdd());
                            limit = -1;
                            JOptionPane.showMessageDialog(null, "Done");
                            mainFrame.setVisible(false);
                        } else {
                            Download.setFileAdd(fileAddd.getText());
                            limit = Integer.parseInt(limitNumber.getText());
                            System.out.println(Download.getFileAdd());
                            JOptionPane.showMessageDialog(null, "Done");
                            mainFrame.setVisible(false);
                        }
                    }
                        try (FileOutputStream fs = new FileOutputStream("settings.jdm")) {
                            System.out.println("limit:" + limit);
                            ObjectOutputStream os = new ObjectOutputStream(fs);
                            os.writeObject(new SettingsInfo());
                        }
                        catch (IOException ex) {
                            ex.printStackTrace();
                        }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Bad Input Try Again2");
                }
            }
        });
    }

    /**
     * exit method
     */
    private void exit() {
        GUI.getDownloadsInfos().clear();
        for (Download dl:GUI.getDownloads()){
            GUI.getDownloadsInfos().add(new DownloadsInfo(dl));
        }
        try (FileOutputStream fs = new FileOutputStream("list.jdm")) {
            ObjectOutputStream os = new ObjectOutputStream(fs);
            os.writeObject(new DownloadList());
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

        try (FileOutputStream fs2 = new FileOutputStream("queue.jdm")) {
            ObjectOutputStream os2 = new ObjectOutputStream(fs2);
            os2.writeObject(new DlQueue());
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

        try (FileOutputStream fs = new FileOutputStream("settings.jdm")) {
            ObjectOutputStream os = new ObjectOutputStream(fs);
            os.writeObject(new SettingsInfo());
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("look and feel:" + lookAndFeelString);

        System.exit(0);
    }

    /**
     * sort method
     */
    private void sort() {
        sorted.clear();
        sorted.addAll(GUI.getDownloads());
        JFrame mainFrame = new JFrame();
        mainFrame.setSize(100, 200);

        JPanel mainPanel = new JPanel();
        mainFrame.add(mainPanel);
        mainPanel.setLayout(new GridLayout(5, 1, 3, 3));

        JCheckBox byName = new JCheckBox("by name");
        mainPanel.add(byName);
        byName.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sortBy.add("byName");
            }
        });

        JCheckBox byDate = new JCheckBox("by date");
        mainPanel.add(byDate);
        byDate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sortBy.add("byDate");
            }
        });

        JCheckBox bySize = new JCheckBox("by size");
        mainPanel.add(bySize);
        bySize.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sortBy.add("bySize");
            }
        });

        JCheckBox isAscending = new JCheckBox("is ascending");
        mainPanel.add(isAscending);
        isAscending.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                EventHandler.isAscending = isAscending.isSelected();
            }
        });
        this.isAscending=isAscending.isSelected();
        JButton sortButton = new JButton("Sort");
        mainPanel.add(sortButton);
        sortButton.setBackground(blue);
        sortButton.setForeground(Color.white);
        sortButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sortDownloads();
            }

        });


        mainFrame.setVisible(true);
    }

    /**
     * sort downloads
     */
    private void sortDownloads() {
        for (int i = sortBy.size() - 1; i >= 0; i--) {
            if (sortBy.get(i).equals("byName")) {
                Collections.sort(sorted, Download.byName);
                System.out.println("sorted");
            } else if (sortBy.get(i).equals("byDate"))
                Collections.sort(sorted, Download.byDate);
            else if (sortBy.get(i).equals("bySize"))
                Collections.sort(sorted, Download.bySize);
        }
        GUI.getDownloadPanels().removeAll();

        if (this.isAscending) {
            for (int i = 0; i < sorted.size(); i++) {
                System.out.println(i);
                System.out.println(sorted.get(i).getName());
                Download newDl = new Download(sorted.get(i).getName(), sorted.get(i).getDownloadedAmount(), sorted.get(i).getLink(), fileADD, false);

            }
        } else
            for (int i = sorted.size() - 1; i >= 0; i--) {
                Download newDl = new Download(sorted.get(i).getName(), sorted.get(i).getDownloadedAmount(), sorted.get(i).getLink(), fileADD, false);
            }

        GUI.getMainFrame().repaint();
        GUI.getMainFrame().validate();
    }

    /**
     * search method
     *
     * @param search search
     */
    private void search(String search) {
        GUI.getDownloadPanels().removeAll();
        System.out.println("removedPanel");
        ArrayList<Integer> tmp = new ArrayList<>();
        boolean isNothingMatched = true;
        for (Download dl : GUI.getDownloads()) {
            if (dl.getLink().indexOf(search) != -1 || dl.getName().indexOf(search) != -1) {
                //Download newdl= new Download(dl.getName(),dl.getSize(),dl.getDownloadSpeed(),dl.getDownloadedAmount(),dl.getLink(),fileADD);
                tmp.add(GUI.getDownloads().indexOf(dl));
                isNothingMatched = false;
            }
        }
        if (isNothingMatched) {
            GUI.getMainFrame().repaint();
            GUI.getMainFrame().validate();
            return;
        }
        for (Integer i : tmp) {
            Download newDl = new Download(GUI.getDownloads().get(i).getName(),GUI.getDownloads().get(i).getDownloadedAmount(),GUI.getDownloads().get(i).getLink(),Download.getFileAdd(),false,GUI.getDownloads().get(i).getDownloadSpeed(),GUI.getDownloads().get(i).getDateOfStart());
        }


    }

    /**
     * export .jdm s to a zip
     *
     * @throws IOException
     */
    private void export() throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append("Test String");

        File f = new File("files.zip");
        ZipOutputStream out = new ZipOutputStream(new FileOutputStream(f));

        ZipEntry list = new ZipEntry("list.jdm");
        out.putNextEntry(list);

        ZipEntry queue = new ZipEntry("queue.jdm");
        out.putNextEntry(queue);

        ZipEntry removed = new ZipEntry("removed.jdm");
        out.putNextEntry(removed);

        ZipEntry settings = new ZipEntry("settings.jdm");
        out.putNextEntry(settings);

        byte[] data = sb.toString().getBytes();
        out.write(data, 0, data.length);
        out.closeEntry();

        out.close();
    }

    /**
     * filter method
     */
    private void filter() {
        JFrame filterFrame = new JFrame();
        filterFrame.setLayout(new BorderLayout());
        filterFrame.setSize(300, 400);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        filterFrame.add(mainPanel);

        JPanel northPanel = new JPanel();
        northPanel.setLayout(new BorderLayout());
        mainPanel.add(northPanel, BorderLayout.NORTH);

        JTextField filteredLink = new JTextField();
        northPanel.add(filteredLink, BorderLayout.CENTER);

        JPanel filteredPanels = new JPanel();
        filteredPanels.setLayout(new GridLayout(15, 1, 3, 3));
        mainPanel.add(filteredPanels, BorderLayout.CENTER);

        JButton filter = new JButton("Filter");
        filter.setForeground(Color.white);
        filter.setBackground(blue);
        northPanel.add(filter, BorderLayout.EAST);
        filter.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                filteredPanels.removeAll();

                for (String str : filteredStrings) {
                    JTextField address2 = new JTextField(str);
                    address2.setEditable(false);
                    filteredPanels.add(address2);
                    address2.addMouseListener(new MouseListener() {
                        @Override
                        public void mouseClicked(MouseEvent e) {

                        }

                        @Override
                        public void mousePressed(MouseEvent e) {
                            if (e.getClickCount() == 2) {
                                filteredPanels.remove(filteredStrings.indexOf(address2.getText()));
                                filteredStrings.remove(address2.getText());
                                filterFrame.repaint();
                                filterFrame.validate();
                            }
                        }

                        @Override
                        public void mouseReleased(MouseEvent e) {

                        }

                        @Override
                        public void mouseEntered(MouseEvent e) {

                        }

                        @Override
                        public void mouseExited(MouseEvent e) {

                        }
                    });
                }
                if (filteredLink.getText() != null) {
                    filteredStrings.add(filteredLink.getText());
                    filterLayout.setRows(filterLayout.getRows() + 1);
                    JTextField address = new JTextField(filteredLink.getText());
                    address.setEditable(false);
                    address.addMouseListener(new MouseListener() {
                        @Override
                        public void mouseClicked(MouseEvent e) {

                        }

                        @Override
                        public void mousePressed(MouseEvent e) {
                            if (e.getClickCount() == 2) {
                                filteredPanels.remove(filteredStrings.indexOf(address.getText()));
                                filteredStrings.remove(address.getText());
                                filterFrame.repaint();
                                filterFrame.validate();
                            }
                        }

                        @Override
                        public void mouseReleased(MouseEvent e) {

                        }

                        @Override
                        public void mouseEntered(MouseEvent e) {

                        }

                        @Override
                        public void mouseExited(MouseEvent e) {

                        }
                    });
                    filteredPanels.add(address);
                    System.out.println(filteredStrings.size());

                    filterFrame.repaint();
                    filterFrame.validate();
                }
                System.out.println();
            }

        });


        filterFrame.setVisible(true);

    }


    /**
     * is Any download selected
     *
     * @return true or false
     */
    private boolean isAnyThingSelected() {
        boolean flag = false;
        for (DownloadPanel dlp : downloadPanelsArrayList) {
            if (dlp.getIsSelected().isSelected()) {
                flag = true;
            }
        }
        return flag;
    }

    /**
     * checks look and feel
     *
     * @param lookAndFeel lookAndFeel
     * @return true false
     */
    private boolean isLookAndFeel(String lookAndFeel) {
        if (lookAndFeelString.equals(lookAndFeel))
            return true;
        return false;
    }

    /**
     * the blue color
     *
     * @return color
     */
    public static Color getBlue() {
        return blue;
    }

    /**
     * getter for look and feel
     *
     * @return look and feel
     */
    public static String getLookAndFeelString() {
        return lookAndFeelString;
    }

    /**
     * getter for limit
     *
     * @return
     */
    public static int getLimit() {
        return limit;
    }

    /**
     * getter for file addres
     *
     * @return
     */
    public static String getFileADD() {
        return fileADD;
    }

    /**
     * getter for filtered string
     *
     * @return filtered string
     */
    public static ArrayList<String> getFilteredStrings() {
        return filteredStrings;
    }

    /**
     * getter for is downloading files
     * @return int
     */
    public static int getDownloadingFiles() {
        return downloadingFiles;
    }

    /**
     * setter for is downloading files
     * @param downloadingFiles int
     */
    public static void setDownloadingFiles(int downloadingFiles) {
        EventHandler.downloadingFiles +=downloadingFiles;
    }
//    public static void SubDownloadingFileWith(int downloadingFiles) {
//        EventHandler.downloadingFiles = EventHandler.getDownloadingFiles()+downloadingFiles;
//    }
}
