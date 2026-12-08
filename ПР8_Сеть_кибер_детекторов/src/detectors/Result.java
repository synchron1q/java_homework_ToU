package detectors;

public class Result {
    public final int detectorId;
    public final int start;
    public final int end;
    public final long sum;
    public final int anomalies;

    public Result(int detectorId, int start, int end, long sum, int anomalies) {
        this.detectorId = detectorId;
        this.start = start;
        this.end = end;
        this.sum = sum;
        this.anomalies = anomalies;
    }
}
