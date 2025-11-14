public abstract class ReportCreator {

    protected abstract Report createReport();

    public void process() {
        Report report = createReport();
        report.prepare();
        report.generate();
    }
}
