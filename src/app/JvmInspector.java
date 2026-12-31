package app;
public class JvmInspector {
    public static void main(String[] args) {
        System.out.println("Java Version : " + System.getProperty("java.version"));
        System.out.println("OS Name : " + System.getProperty("os.name"));
        System.out.println("App Mode : " + System.getProperty("app.mode", "development"));
        System.out.println("Max Memory : " + (Runtime.getRuntime().maxMemory() / (1024 * 1024) + "MB"));        
    }
}