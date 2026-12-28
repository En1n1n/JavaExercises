
class BirdWatcher {
    private final int[] birdsPerDay;
    
    public BirdWatcher(int[] birdsPerDay) {
        this.birdsPerDay = birdsPerDay.clone();
    }

    public static int[] getLastWeek() {
        return new int[] {0,2,5,3,7,8,4};
    }

    public int getToday() {
        return birdsPerDay[birdsPerDay.length -1];
    }

    public void incrementTodaysCount() {
        birdsPerDay[birdsPerDay.length - 1]++; 
    }

    public boolean hasDayWithoutBirds() {
        boolean noBirds = false;
        for (int i = 0; i < this.birdsPerDay.length; i++){
            if (this.birdsPerDay[i] == 0){
             noBirds = true;
            }
        }
       return noBirds;    
    }

    public int getCountForFirstDays(int numberOfDays) {
        int count = 0;
        int end = this.birdsPerDay.length;

        if (numberOfDays <= this.birdsPerDay.length) {
            end = numberOfDays;
        }
        for (int i = 0; i < end; i++) {
            count = count + this.birdsPerDay[i]; 
        }
        return count;
    }

    public int getBusyDays() {
        int BusyDays = 0;
        for (int i = 0; i < this.birdsPerDay.length; i++){
        if (this.birdsPerDay[i] >= 5){
            BusyDays++;
        } 
        }
        return BusyDays;  
    }
}
