package patterns.singleton;

public class AppConfig {

    private static AppConfig instance;
    private String dbUrl                  = "jdbc:mysql://localhost:3306/taskflow";
    private String appName                = "TaskFlow";
    private int    maxMembresParProgramme = 10;
    private String version                = "1.0.0";

    private AppConfig() {
        System.out.println("[AppConfig] Instance créée.");
    }

    public static synchronized AppConfig getInstance() {
        if (instance == null) instance = new AppConfig();
        return instance;
    }

    public String getDbUrl()                         { return dbUrl; }
    public void   setDbUrl(String u)                 { this.dbUrl = u; }
    public String getAppName()                       { return appName; }
    public String getVersion()                       { return version; }
    public int    getMaxMembresParProgramme()        { return maxMembresParProgramme; }
    public void   setMaxMembresParProgramme(int max) { this.maxMembresParProgramme = max; }

    @Override
    public String toString() {
        return "AppConfig{app=" + appName + ", v=" + version + "}";
    }
}