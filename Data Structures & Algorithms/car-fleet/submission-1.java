class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int [][] car = new int[position.length][2];
        //array of array [[position,speed],...]
        for(int i=0;i<speed.length;i++){
            car[i] = new int[]{position[i],speed[i]};
        }
      Arrays.sort(car, (a, b) -> Integer.compare(b[0], a[0]));//b[0]-a[0]

       int fleet=position.length;
       double lastFleetTime =0;
       for(int i=0;i<car.length;i++){
        double currFleetTime = (double)(target-car[i][0])/car[i][1];
        if(lastFleetTime>=currFleetTime){//car merge
           fleet--; 
        }else{
            lastFleetTime = currFleetTime;
        }
       }
       return fleet;
    }
}
