class TimeMap {

    private class Pair {

        String value;
        int timestamp;

        public Pair(String value, int timestamp) {
            this.value = value;
            this.timestamp = timestamp;   
        }

    }

    Map<String, List<Pair>> map;

    public TimeMap() {
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {

        if(!map.containsKey(key)) {
            map.put(key, new ArrayList<>());
        }

        map.get(key).add(new Pair(value, timestamp));
        
    }
    
    public String get(String key, int timestamp) {

        if(!map.containsKey(key)) return "";

        List<Pair> values = map.get(key);

        int l = 0;
        int r = values.size() - 1;

        int closestIdx = -1;

        while(l <= r) {

            int mid = l + (r - l) / 2;

            if(values.get(mid).timestamp > timestamp) {
                r = mid - 1;
            } else {
                closestIdx = Math.max(closestIdx, mid);
                l = mid + 1;
            }

        }

        return closestIdx == -1 ? "" :  values.get(closestIdx).value;

    }
}
