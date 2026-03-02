public class Task04 extends Task01 {
    public Task04(String title, int estimatedTime, int daysLeft) {
        super(title, estimatedTime, daysLeft);
    }
    @Override
    public int calculateUrgency() {
        if (completed) {
            return 0;
        }
        return 5 - daysLeft;
    }
    @Override
    public String getDetails() {
        return "ClubEvent -> " + super.getDetails();
    }
}