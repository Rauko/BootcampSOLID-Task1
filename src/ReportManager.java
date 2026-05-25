import java.util.List;

public class ReportManager {
    private final ReportFormatter formatter;
    private final ReportValidator validator;

    public ReportManager(ReportFormatter formatter, ReportValidator validator) {
        this.formatter = formatter;
        this.validator = validator;
    }

    public String generateReport(List<String> data) {
        validator.validate(data);
        return formatter.format(data);
    }
}
