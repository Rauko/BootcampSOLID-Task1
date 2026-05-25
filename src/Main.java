import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> data = Arrays.asList("First row", "Second row", "Third row");

        ReportValidator validator = new DefaultReportValidator();
        ReportStorage storage = new FileReportStorage();
        ReportSender sender = new EmailReportSender();

        ReportManager pdfReportManager = new ReportManager(new PdfReportFormatter(), validator);
        String pdfReport = pdfReportManager.generateReport(data);
        storage.save(pdfReport);

        ReportManager csvReportManager = new ReportManager(new CsvReportFormatter(), validator);
        String csvReport = csvReportManager.generateReport(data);
        sender.send(csvReport);
    }
}
