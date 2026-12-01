class TimeMap {

    Map<String, List<Node>> mp;

    public TimeMap() {
        mp = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
       mp.computeIfAbsent(key, k -> new ArrayList<>()).add(new Node(value, timestamp));
    }
    
    public String get(String key, int timestamp) {
        List<Node> list = mp.get(key);
        if (list == null || list.isEmpty()) {
            return "";
        }
        
        int left = 0, right = list.size() - 1;
        String res = "";
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (list.get(mid).timestamp <= timestamp) {
                res = list.get(mid).value; 
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        
        return res;
    }

    class Node{
        String value;
        int timestamp;
        Node(String value, int timestamp){
            this.value = value;
            this.timestamp = timestamp;
        }
    }
}
