import java.io.Serializable;

public class SettingsInfo implements Serializable {
    private String fileAddress;
    private int limit;
    private String lookAndFeel;

    public SettingsInfo() {
        this.fileAddress = Download.getFileAdd();
        this.limit = EventHandler.getLimit();
        this.lookAndFeel = EventHandler.getLookAndFeelString();
    }

    public String getFileAddress() {
        return fileAddress;
    }

    public int getLimit() {
        return limit;
    }

    public String getLookAndFeel() {
        return lookAndFeel;
    }
}
