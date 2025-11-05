public class MonthData {
    int[] days = new int [30];

    void printDaysAndStepsFromMonth(){
        for (int i = 0; i < days.length; i++){
            System.out.println((i+1) + " day " + days[i] + " steps.");
        }
    }

    int sumStepsFromMonth(){
        int sumSteps = 0;
        for (int i = 0; i < days.length; i++){
            sumSteps += days[i];
        }
        return sumSteps;
    }

    int maxSteps(){
        int maxSteps = 0;
        for(int i = 0; i < days.length; i++){
            if (days[i] > maxSteps){
                maxSteps = days[i];
            }
        }
        System.out.println("Max steps: " + maxSteps);
        return maxSteps;
    }

    int bestSeries(int goalByStepsPerDay){
        int currentSeries = 0;
        int finalSeries = 0;
        for (int i = 0; i < days.length; i++){
            if (days[i] >= finalSeries){
                currentSeries++;
            }
            if (currentSeries > finalSeries){
                finalSeries = currentSeries;
            }
        }
        System.out.println("Your best series: "+ finalSeries);
        return finalSeries;
    }
}
