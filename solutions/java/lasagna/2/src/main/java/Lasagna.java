public class Lasagna {
    public int expectedMinutesInOven() {
        return 40;
    }

    public int remainingMinutesInOven(int minutesInOven) {
        int expectedMinutes = expectedMinutesInOven();
        return expectedMinutes - minutesInOven;
    }

    public int preparationTimeInMinutes(int numberOfLayers) {
        return numberOfLayers * 2;
    }

    public int totalTimeInMinutes(int numberOfLayers, int timeInOven) {
        int preparationTime = preparationTimeInMinutes(numberOfLayers);

        return preparationTime + timeInOven;
    }
}