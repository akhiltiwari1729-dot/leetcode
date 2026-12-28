class Solution {
    public int findDelayedArrivalTime(int arrivalTime, int delayedTime) {
        int netTime=0;
        netTime= arrivalTime+delayedTime;
        if(netTime==24){
           return 0;
        } 
        else if(netTime>24) {
         netTime=netTime-24;
        }
         return netTime;
         }
}