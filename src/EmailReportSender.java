public class EmailReportSender implements ReportSender {
    @Override
    public void send(String content) {
        System.out.println("Sending email with:");
        System.out.println(content);
    }
}
