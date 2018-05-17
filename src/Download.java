import javax.swing.*;
import java.awt.*;

public class Download {
    private String name;
    private JProgressBar progressBar;
    private int size;
    private int downloadedAmount;
    private int downloadSpeed;
    private int downloadPercent;
    private String dateOfStart;
    public Download(String name,String dateOfStart, int size, int downloadSpeed,int value) {
        this.name = name;
        this.dateOfStart=dateOfStart;
        this.size = size;
        this.downloadSpeed = downloadSpeed;
        downloadedAmount=value;
        downloadPercent=downloadedAmount/size;
        progressBar=new JProgressBar(0,size);
        progressBar.setVisible(true);
        progressBar.setValue(value);
        progressBar.setStringPainted(true);
        progressBar.setForeground(new Color(0,200,0));
        GUI.getDownloads().add(this);
        GUI.CreateDownloadPanel(this);

    }

    public String getName() {
        return name;
    }

    public JProgressBar getProgressBar() {
        return progressBar;
    }

    public float getSize() {
        return size;
    }

    public float getDownloadedAmount() {
        return downloadedAmount;
    }

    public float getDownloadSpeed() {
        return downloadSpeed;
    }

    public float getDownloadPercent() {
        return downloadPercent;
    }

    public String getDateOfStart() {
        return dateOfStart;
    }

}


