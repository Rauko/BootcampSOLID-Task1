import java.util.List;

public class CsvReportFormatter implements ReportFormatter {
    @Override
    public String format(List<String> data) {
        StringBuilder report = new StringBuilder("Generating CSV...").append(System.lineSeparator());
        for (String line : data) {
            report.append(line).append(",").append(System.lineSeparator());
        }
        return report.toString();
    }
}
