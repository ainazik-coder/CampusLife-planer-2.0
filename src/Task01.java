public class Task01 {
    protected String title;
    protected int estimatedTime;
    protected int daysLeft;
    protected boolean completed;
    public Task01(String title, int estimatedTime, int daysLeft) {
        this.title = title;
        this.estimatedTime = estimatedTime;
        this.daysLeft = daysLeft;
        this.completed = false;
    }
    public void markCompleted() {
        completed = true;
    }
    public int calculateUrgency() {
        if (completed) {
            return 0;
        }
        return 10 - daysLeft;
    }
    public int getRemainingTime() {
        if (completed) {
            return 0;
        }
        return estimatedTime;
    }
    public String getDetails() {
        return "Title: " + title +
                ", Time: " + estimatedTime +
                ", Days left: " + daysLeft +
                ", Completed: " + completed;
    }
}