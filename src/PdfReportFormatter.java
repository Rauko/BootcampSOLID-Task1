import java.util.List;

public class PdfReportFormatter implements ReportFormatter {
    @Override
    public String format(List<String> data) {
        StringBuilder report = new StringBuilder("Generating PDF...").append(System.lineSeparator());
        for (String line : data) {
            report.append("[PDF] ").append(line).append(System.lineSeparator());
        }
        return report.toString();
    }
}
