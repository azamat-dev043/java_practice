class BirdWatcher {
    private final int[] birdsPerDay;

    public BirdWatcher(int[] birdsPerDay) {
        this.birdsPerDay = birdsPerDay.clone();
    }

    public static int[] getLastWeek() {
        int[] lastWeek = {0, 2, 5, 3, 7, 8, 4};
        return lastWeek;

        
    }

    public int getToday() {
        return birdsPerDay[birdsPerDay.length - 1];

    }

    public void incrementTodaysCount() {
        int incrementCount = birdsPerDay[birdsPerDay.length-1]++;
    }

    public boolean hasDayWithoutBirds() {
        for (int i = 0; i < birdsPerDay.length; i++) {
            if (birdsPerDay[i] == 0) {
                return true;
            }
        }
        return false;
    }

    public int getCountForFirstDays(int numberOfDays) {
        int sum = 0;
        int sumTotal = 0;
        if (numberOfDays <= birdsPerDay.length) {

            for (int i = 0; i < numberOfDays; i++) {
                sum += birdsPerDay[i];
            
            }
            return sum;
        } else if (numberOfDays > birdsPerDay.length) {

            for (int i = 0; i < birdsPerDay.length; i++) {
                sumTotal+= birdsPerDay[i];
            
            }        
            return sumTotal;
        }

        return sum;
        
    }

    public int getBusyDays() {
        int sumOfBusyDays = 0;

        for (int i = 0; i < birdsPerDay.length; i++) {
            if (birdsPerDay[i] >= 5) {
                sumOfBusyDays += 1;
            }
        }

        return sumOfBusyDays;
    }
}
