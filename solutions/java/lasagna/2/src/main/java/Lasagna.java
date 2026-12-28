public class Lasagna {
    private static final int MinsPerLayer = 2;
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
    public int totalTimeInMinutes(int noOfLayers, int minutesinOven ) {
        int preparationTime = noOfLayers * MinsPerLayer;
        return preparationTime + minutesinOven;
    }
    public void main (String[] args){
        int layers = 3;
        int ovenMinutes = 20;

        int totalTime = totalTimeInMinutes(layers, ovenMinutes);
    }
}
