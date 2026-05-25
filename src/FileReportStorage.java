public class FileReportStorage implements ReportStorage {
    @Override
    public void save(String content) {
        System.out.println("Saving to file:");
        System.out.println(content);
    }
}
