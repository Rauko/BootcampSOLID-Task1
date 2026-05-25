import java.util.List;

public class ReportManager {
    /*
     * DIP violation: ReportManager depends on a String flag instead of an abstraction for report formatting. 
	 * The class must know which concrete formats exist: "PDF", "CSV", etc.
     */
    private String reportType;

    public ReportManager(String reportType) {
        this.reportType = reportType;
    }

    public void generateReport(List<String> data) {
        /*
         * SRP violation: This method is responsible not only for report generation, but also for selecting the
		 * formatting algorithm.
         *
         * OCP violation: Every new report type requires changing this method and adding a new if/else branch.
         */
        if (reportType.equals("PDF")) {
            System.out.println("Generating PDF...");
            for (String line : data) {
                System.out.println("[PDF] " + line);
            }
        } else if (reportType.equals("CSV")) {
            System.out.println("Generating CSV...");
            for (String line : data) {
                System.out.println(line + ",");
            }
        }
    }

    public void saveToFile(String content) {
        /*
         * SRP violation: Saving is a separate responsibility and should not be handled by ReportManager.
         *
         * DIP violation: The method is tied to a concrete output mechanism instead of depending on a storage abstraction.
         */
        System.out.println("Saving to file: " + content);
    }

    public void sendByEmail(String content) {
        /*
         * SRP violation: Sending an email is a separate responsibility and should be moved out of ReportManager.
         *
         * DIP violation: The method is tied to a concrete email-sending detail instead of an abstraction.
         */
        System.out.println("Sending email with: " + content);
    }

    public void validateData(List<String> data) {
        /*
         * SRP violation: Validation is another separate responsibility. ReportManager already
         * generates reports, saves them, and sends emails.
         */
        if (data == null || data.isEmpty()) {
            throw new RuntimeException("Data is empty");
        }
    }
}