class Solution {
    public int numRescueBoats(int[] people, int limit) {

        // If no people are present...
        if(people == null || people.length == 0) {
            return 0;
        }

        // Making the people to stand according to their weight from low to high weight...
        Arrays.sort(people);

        int left = 0;
        int right = people.length - 1;
        int boats = 0;

        while(left <= right) {
            
            // If the right person itself exceeds the boat limit
            if(people[right] > limit) {
                right--;
                continue;
            }

            // If two persons can sit in the boat... if not, we'll make the right person only to sit....
            if(people[left] + people[right] <= limit) {
                left++;
            }

            //only right person will be travelling in the boat...
            right--;
            boats++;
        }

        return boats;
    }
}