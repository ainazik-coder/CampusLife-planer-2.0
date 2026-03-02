public class Task02 extends Task01 {
    public Task02(String title, int estimatedTime, int daysLeft) {
        super(title, estimatedTime, daysLeft);
    }
    @Override
    public int calculateUrgency() {
        if (completed) {
            return 0;
        }
        return 20 - (daysLeft * 2);
    }
    @Override
    public String getDetails() {
        return "Assignment -> " + super.getDetails();
    }
}