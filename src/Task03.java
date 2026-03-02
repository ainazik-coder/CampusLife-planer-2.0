public class Task03 extends Task01 {
    public Task03(String title, int estimatedTime, int daysLeft) {
        super(title, estimatedTime, daysLeft);
    }
    @Override
    public int calculateUrgency() {
        if (completed) {
            return 0;
        }
        return 30 - (daysLeft * 3);
    }
    @Override
    public String getDetails() {
        return "ExamPreparation -> " + super.getDetails();
    }
}