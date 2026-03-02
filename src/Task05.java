import java.util.ArrayList;
public class Task05 {
    public static void main(String[] args) {
        ArrayList<Task01> planList = new ArrayList<>();
        Task02 assignment =
                new Task02("Math homework", 90, 2);
        Task03 exam =
                new Task03("Physics exam study", 180, 1);
        Task04 club =
                new Task04("Chess club meeting", 60, 5);
        planList.add(assignment);
        planList.add(exam);
        planList.add(club);
        System.out.println("All plan items:");
        for (Task01 item : planList) {
            System.out.println(item.getDetails());
            System.out.println("Urgency: " + item.calculateUrgency());
            System.out.println();
        }
        assignment.markCompleted();
        int totalTime = 0;
        Task01 mostUrgent = planList.get(0);
        for (Task01 item : planList) {
            totalTime += item.getRemainingTime();
            if (item.calculateUrgency() >
                    mostUrgent.calculateUrgency()) {
                mostUrgent = item;
            }
        }
        System.out.println("After completing one item:");
        for (Task01 item : planList) {
            System.out.println(item.getDetails());
        }
        System.out.println();
        System.out.println("Total remaining time: " + totalTime);
        System.out.println("Most urgent item:");
        System.out.println(mostUrgent.getDetails());
    }
}