import java.util.List;

public class DefaultReportValidator implements ReportValidator {
    @Override
    public void validate(List<String> data) {
        if (data == null || data.isEmpty()) {
            throw new RuntimeException("Data is empty");
        }
    }
}
