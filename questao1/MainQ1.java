public class MainQ1 {
    public static void main(String[] args) {

        ReportCreator dailyCreator = new DailyReportCreator();
        dailyCreator.process();

        System.out.println();

        ReportCreator weeklyCreator = new WeeklyReportCreator();
        weeklyCreator.process();
    }
}
