public class Lasagna {
    public int expectedMinutesInOven() {
        return 40;
    }
    public int remainingMinutesInOven(int timeused) {
        int totalMins = expectedMinutesInOven();
        int remainingMins = totalMins - timeused;
        return remainingMins;
    }
    public int preparationTimeInMinutes(int layers) {
        return layers * 2;
    }
    public int totalTimeInMinutes(int layers, int minutesinOven ) {
        int preparationTime = preparationTimeInMinutes(layers);
        return preparationTime + minutesinOven;
    }
    public void main (String[] args){
        int layers = 3;
        int ovenMinutes = 20;

        int totalTime = totalTimeInMinutes(layers, ovenMinutes);
    }
}
