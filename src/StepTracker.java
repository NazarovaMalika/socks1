import java.util.Scanner;
public class StepTracker {
    Scanner scanner;
    MonthData[] monthToData = new MonthData[12];
    int goalByStepsPerDay = 10000;
    Converter converter = new Converter();

    StepTracker(Scanner scan) {
        scanner = scan;

        for (int i = 0; i < monthToData.length; i++) {
            monthToData[i] = new MonthData();
        }
    }

    void addNewNumberStepsPerDay(){
        System.out.println("Enter the month number: ");
        int month = scanner.nextInt();
        if (month < 1 || month > 12){
            System.out.println("Wrong number.");
            return;
        }

        System.out.println("Enter the day number from 1 to 30 (inclusive): ");
        int day = scanner.nextInt();
        if(day < 1 || day > 30){
            System.out.println("Wrong number.");
            return;
        }

        System.out.println("Enter the number of steps: ");
        int steps = scanner.nextInt();
        if(steps<=0){
            System.out.println("Wrong number.");
            return;
        }

        MonthData monthData = monthToData[month - 1];
        monthData.days[day - 1] = steps;

    }

    void changeStepGoal(){
        System.out.println("Set a new goal: ");
        int stepGoal = scanner.nextInt();
        goalByStepsPerDay = stepGoal;
        if (stepGoal < 0 || stepGoal == 0){
            System.out.println("Input number more than 0.");
            scanner.nextInt();
        }
        System.out.println("A new goal is set: " + stepGoal);
    }
    void printStatistics(){
        System.out.println("Enter the month number: ");
        int month = scanner.nextInt();
        if (month < 1 || month > 12){
            System.out.println("Wrong number.");
            return;
        }

        MonthData monthData = monthToData[month - 1];
        int sumSteps = monthData.sumStepsFromMonth();
        monthData.printDaysAndStepsFromMonth();
        monthData.maxSteps();
        int averageSteps = sumSteps/30;
        converter.convertToKm(sumSteps);
        converter.convertStepsToKilocalories(sumSteps);
        monthData.bestSeries(goalByStepsPerDay);
        System.out.println();


    }

}
