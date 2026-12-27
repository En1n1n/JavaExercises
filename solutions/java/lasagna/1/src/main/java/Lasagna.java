public class Lasagna {
    private static final int MinsPerLayer = 2;
    // TODO: define the 'expectedMinutesInOven()' method
    public int expectedMinutesInOven() {
        return 40;
    }
    // TODO: define the 'remainingMinutesInOven()' method
    public int remainingMinutesInOven(int timeused) {
        int totalMins = expectedMinutesInOven();
        int remainingMins = totalMins - timeused;
        return remainingMins;
    }
    // TODO: define the 'preparationTimeInMinutes()' method
    public int preparationTimeInMinutes(int layers) {
        return layers * 2;
    }
    // TODO: define the 'totalTimeInMinutes()' method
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
