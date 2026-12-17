class MinStack {
public  int [] arr;
public int topIndex;
public  int []minValue;
public int topMinIndex;
    public MinStack() {
        this.arr = new int [10];
        this.topIndex = -1;
        this.minValue = new int [10];
        this.minValue[0] = Integer.MAX_VALUE;
        this.topMinIndex =-1;
    }
    
    public void push(int val) {
        if(topIndex+1==arr.length){
            this.arr = Arrays.copyOf(arr,arr.length*2);
        }
        if(topMinIndex+1 == minValue.length){
            this.minValue = Arrays.copyOf(minValue,minValue.length*2);
        }
        topIndex++;
        arr[topIndex] = val;
        int currentMin = topMinIndex==-1 ? val:Math.min(minValue[topMinIndex],val);
        topMinIndex++;
        minValue[topMinIndex]=currentMin;
    }
    
    public void pop() {
        if(topIndex<0) return;
        topIndex--;
        topMinIndex--;
    }
    
    public int top() {
        if(topIndex<0) return -1;
        return arr[topIndex];
    }
    
    public int getMin() {
        return topMinIndex==-1?-1:minValue[topMinIndex];
    }
}
