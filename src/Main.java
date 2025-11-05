import java.util.Scanner;
public class Main {
     public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);
         StepTracker stepTracker = new StepTracker(scanner);
         MonthData monthData = new MonthData();

         while (true) {
             printMenu();
             int command = scanner.nextInt();
             if (command == 1){
                 System.out.println("Command 1 is processing.");
                 stepTracker.addNewNumberStepsPerDay();
             } else if (command == 2) {
                 System.out.println("Command 2 is processing.");
                 stepTracker.changeStepGoal();
             } else if (command == 3) {
                 System.out.println("Command 3 is processing.");
                 stepTracker.printStatistics();
             } else if (command == 4) {
                 System.out.println("Goodbye!");
                 scanner.close();
                 return;
             } else {
                 System.out.println("No such command found.");
             }
         }

    }
    public static void printMenu(){
        System.out.println("Choose number from 1 to 4");
        System.out.println("1 - Input steps amount per one day");
        System.out.println("2 - Set a new goal for the step tracker");
        System.out.println("3 - Print statistics for a specific month");
        System.out.println("4 - Exit");
    }
}