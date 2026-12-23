class Solution {
    public int latestTimeCatchTheBus(int[] buses, int[] passengers, int capacity) {

        // Sorting the buses departure timings & pass. arrival timings to bus stop...
        Arrays.sort(buses);
        Arrays.sort(passengers);

        // j points out the passenger and count is for no of pass. boarded into the bus...
        int j = 0;
        int count = 0;

        for(int bus : buses) {
            // Initially each bus contains 0 passengers...
            count = 0;

            // COND 1 : j pass should be < pass. array length
            // COND 2 : passenger should arrive before bus departs
            // COND 3 : No of passengers have boarded into the bus and should be always the bus max capacity(like seats a bus can hold)... 
            while(j < passengers.length && passengers[j] <= bus && count < capacity) {
                // IF 3 CONDs satisfy, pass[i] have boarded into the bus & one of the seats in bus has occupied
                // until a bus should be filled max capacity or the passenger should arrive before the bus departs...
                // OR ElSE the bus departs(with or without vacant also)..
                j++;
                count++;
            }
            // ELSE moving onto the next bus...
        }

        // Calculating the time when I should arrive...
        int time;
        
        // Calculating time is based on 2 scenarios...
        // S1 : What if the last bus departs with vacant seat, so that I can arrive at exact bus departing time...
        if(count < capacity) {
            time = buses[buses.length - 1];
        } 

        // OR ELSE
        // S2 : I have to be in at bus stop before the last person arrival who has boarded...
        else {
            time = passengers[j - 1];
        }

        // Finding who is the last person timing who has boarded...
        int index = j - 1;


        // Finding the unique timing that I should arrive...
        // IF the timing is already taken by passenger, I should arrive before that passenger...
        // OR ELSE, I ll take that latest time to arrive and board into the bus :)  ....
        while(index >= 0 && passengers[index] == time) {
            time--;
            index--;
        }

        return time;
    }
}