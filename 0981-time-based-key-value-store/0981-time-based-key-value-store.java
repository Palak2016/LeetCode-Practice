class Pair{
    int timestamp;
    String val;
    Pair(int timestamp,String val){
        this.timestamp=timestamp;
        this.val=val;
    }
}

class TimeMap {
    private HashMap<String, ArrayList<Pair>> map;
    public TimeMap() {
        map=new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        if(map.containsKey(key)){
            map.get(key).add(new Pair(timestamp,value));
        }
        else{
            ArrayList<Pair> arr=new ArrayList<>();
            arr.add(new Pair(timestamp,value));
            map.put(key,arr);
        }
    }
    
    public String get(String key, int timestamp) {
        String prevtime="";
        if(map.containsKey(key)){
            ArrayList<Pair> arr=map.get(key);
            int low=0;
            int high=arr.size()-1;
            while(low<=high){
                int mid=(low+high)/2;
                int timeval=arr.get(mid).timestamp;
                if(timeval==timestamp){
                    return arr.get(mid).val;
                }
                else if(timeval<timestamp){
                    prevtime=arr.get(mid).val;
                    low=mid+1;
                }
                else{
                    high=mid-1;
                }
            }
        }
        return prevtime;
    }
}

/**
 * Your TimeMap object will be instantiated and called as such:
 * TimeMap obj = new TimeMap();
 * obj.set(key,value,timestamp);
 * String param_2 = obj.get(key,timestamp);
 */