public class Converter {
    int convertToKm(int steps){
        int distance = steps*75/100000;
        System.out.println("Your distance is: " + distance);
        return distance;
    }
    int convertStepsToKilocalories(int steps){
        int calories = steps*50/1000;
        System.out.println("Calories you burnt so far: " + calories);
        return calories;
    }
}
