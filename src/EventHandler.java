import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.ArrayList;
import java.util.Iterator;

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
    private static String fileADD = "C:\\Users\\Alireza\\Desktop";
    private static String lookAndFeelString = UIManager.getSystemLookAndFeelClassName();
    private static int limit;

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
            buttonPressed(pressedButton);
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
    private void buttonPressed(JButton pressed) {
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
        mainPanel.setLayout(new GridLayout(7, 1, 5, 5));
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
        JTextField downloadLink = new JTextField("\n\nwrite download link here");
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
        JTextField downloadName = new JTextField("  write the name here");
        namePanel.add(downloadName, BorderLayout.CENTER);
        mainPanel.add(namePanel);

        JPanel sizePanel = new JPanel();
        sizePanel.setLayout(new BorderLayout());
        JLabel sizeIcon = new JLabel();
        img = new ImageIcon("src/size.png");
        sizeIcon.setIcon(img);
        sizeIcon.setOpaque(true);
        //fileIcon.setBackground(backGround);
        sizePanel.add(sizeIcon, BorderLayout.WEST);
        JTextField downloadSize = new JTextField("write the size of download");
        sizePanel.add(downloadSize, BorderLayout.CENTER);
        mainPanel.add(sizePanel);

        JPanel speedPanel = new JPanel();
        speedPanel.setLayout(new BorderLayout());
        JLabel speedIcon = new JLabel();
        img = new ImageIcon("src/speed.png");
        speedIcon.setIcon(img);
        speedIcon.setOpaque(true);
        //fileIcon.setBackground(backGround);
        speedPanel.add(speedIcon, BorderLayout.WEST);
        JTextField downloadSpeed = new JTextField("write the speed of download");
        speedPanel.add(downloadSpeed, BorderLayout.CENTER);
        mainPanel.add(speedPanel);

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
                    Download dl = new Download(downloadName.getText(), Integer.parseInt(downloadSize.getText()), Integer.parseInt(downloadSpeed.getText()), 0, downloadLink.getText(), downloadFile.getText());
                    newDlFrame.setVisible(false);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Bad Input");
                }
            }
        });


    }

    /**
     * resume
     */
    private void resume() {

        if (isAnyThingSelected())
            JOptionPane.showMessageDialog(null, "Download Resumed");
        else
            JOptionPane.showMessageDialog(null, "No item is selected");
    }

    /**
     * pause
     */
    private void pause() {

        if (isAnyThingSelected())
            JOptionPane.showMessageDialog(null, "Download Paused");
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
                    GUI.getDownloadPanels().remove(downloadPanelsArrayList.indexOf(dlp));
                    GUI.getDownloads().remove(downloadPanelsArrayList.indexOf(dlp));
                    it.remove();
                }
            }
            GUI.getDownloadPanels().validate();
            GUI.getDownloadPanels().repaint();
            JOptionPane.showMessageDialog(null, "Items canceled");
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
//                    RemovedDownloads.addToRemoved(GUI.getDownloads().get(downloadPanelsArrayList.indexOf(dlp)));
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
            JOptionPane.showMessageDialog(null, "Items Removed");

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

        try (FileInputStream fi = new FileInputStream("settings.jdm")) {
            ObjectInputStream os = new ObjectInputStream(fi);
            SettingsInfo sInfo = (SettingsInfo) os.readObject();
            if (sInfo != null) {
                System.out.println("!null");
                limit = sInfo.getLimit();
                lookAndFeelString = getLookAndFeelString();
                UIManager.setLookAndFeel(lookAndFeelString);
                fileADD = sInfo.getFileAddress();
            } else {
                limit = -1;
                lookAndFeelString = "javax.swing.plaf.metal.MetalLookAndFeel";
                fileADD = "C:\\Users\\Alireza\\Desktop";
            }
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
        JTextField limitNumber = new JTextField(limit + "");
        if (limitNumber.getText().equals(-1))
            limitNumber.setText("Unlimited");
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

        JRadioButton system = new JRadioButton("System", true);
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

        JRadioButton windows = new JRadioButton("Windows");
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

        JRadioButton mac = new JRadioButton("Mac");
        mac.setForeground(blue);
        buttonsGroup.add(mac);
        mac.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    lookAndFeelString = "com.sun.java.swing.plaf.motif.MotifLookAndFeel";
                    UIManager.setLookAndFeel
                            ("com.sun.java.swing.plaf.motif.MotifLookAndFeel");
                } catch (Exception ex) {
                    System.out.println("Couldn't load Mac L&F" + e);
                }
            }
        });

        ButtonGroup choices = new ButtonGroup();
        choices.add(system);
        choices.add(windows);
        choices.add(mac);

        JButton okNewDownload = new JButton("OK");
        okNewDownload.setBackground(EventHandler.getBlue());
        okNewDownload.setForeground(Color.WHITE);
        mainPanel.add(okNewDownload);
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
                    } else if (Integer.parseInt(limitNumber.getText()) < 1) {
                        JOptionPane.showMessageDialog(null, "Bad Input Try Again1");
                    } else {
                        Download.setFileAdd(fileAddd.getText());
                        limit = Integer.parseInt(limitNumber.getText());
                        System.out.println(Download.getFileAdd());
                        JOptionPane.showMessageDialog(null, "Done");
                        mainFrame.setVisible(false);
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Bad Input Try Again2");
                }
            }
        });
    }


    private void exit() {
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

        System.exit(0);
    }

    private void sort() {
        //Todo:fill this
    }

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
            Download newDl = new Download(GUI.getDownloads().get(i).getName(), GUI.getDownloads().get(i).getSize(), GUI.getDownloads().get(i).getDownloadSpeed(), GUI.getDownloads().get(i).getDownloadedAmount(), GUI.getDownloads().get(i).getLink(), fileADD, false);
        }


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
     * the blue color
     *
     * @return color
     */
    public static Color getBlue() {
        return blue;
    }

    public static String getLookAndFeelString() {
        return lookAndFeelString;
    }

    public static int getLimit() {
        return limit;
    }

    public static String getFileADD() {
        return fileADD;
    }
}
