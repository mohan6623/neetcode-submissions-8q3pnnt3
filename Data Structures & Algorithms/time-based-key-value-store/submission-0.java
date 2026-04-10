class TimeMap {

    private Map<String, List<Pair<String, Integer>>> res;

    public TimeMap() {
        res = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        res.computeIfAbsent(key, k -> new ArrayList<>()).add(new Pair<>(value, timestamp));
    }
    
    public String get(String key, int timestamp) {
        
        if(!res.containsKey(key)){
            return "";
        }
        List<Pair<String, Integer>> times = res.get(key);
        int low = 0, high = times.size()-1;

        while(low <= high){
            int mid = low + (high-low)/2;
            Pair<String, Integer> p = times.get(mid);
            if(p.getValue() <= timestamp){
                low = mid+1;
            }else{
                high = mid-1;
            }
        }
        return high >= 0 ? times.get(high).getKey() : "";
    }
}

private static class Pair<K, V>{
    private final K key;
    private final V value;

    public Pair(K key, V value){
        this.key = key;
        this.value = value;
    }   

    public K getKey(){
        return key;
    }
    public V getValue(){
        return value;
    }

}
