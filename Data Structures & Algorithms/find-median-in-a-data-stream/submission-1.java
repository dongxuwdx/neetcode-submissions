class MedianFinder {

    private PriorityQueue<Integer> small;
    private PriorityQueue<Integer> large;

    public MedianFinder() {
        large = new PriorityQueue<Integer>((a ,b) -> a - b);
        small = new PriorityQueue<Integer>((a ,b) -> b - a);
    }
    
    public void addNum(int num) {
        small.add(num);

        if(!small.isEmpty()
            &&!large.isEmpty()
            &&small.peek()>large.peek()){
                large.add(small.poll());
            }
        
        if(small.size()>large.size()+1){
            large.add(small.poll());
        }else if(large.size()>small.size()){
            small.add(large.poll());
        }
    }
    
    public double findMedian() {
        double ans;
        if(small.size()>large.size()){
            ans = small.peek();
        }else{
            ans = (large.peek() + small.peek())/2.0;
        }
        
        return ans;
    }
}
