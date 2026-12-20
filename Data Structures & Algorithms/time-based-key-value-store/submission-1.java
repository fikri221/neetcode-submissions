// Pendekatan TreeMap
// class TimeMap {

    // private Map<String, TreeMap<Integer, String>> map;

    // public TimeMap() {
    //     map = new HashMap<>();
    // }
    
    // public void set(String key, String value, int timestamp) {
    //     map.putIfAbsent(key, new TreeMap<>());
    //     map.get(key).put(timestamp, value);
    // }
    
    // public String get(String key, int timestamp) {

    //     if (!map.containsKey(key)) {
    //         return "";
    //     }

    //     Map.Entry<Integer, String> entry = map.get(key).floorEntry(timestamp);

    //     if (entry == null) {
    //         return "";
    //     }

    //     return entry.getValue();
    // }
// }

// Pendekatan Binary Search
class TimeValue {
        int timestamp;
        String value;

        TimeValue(int timestamp, String value) {
            this.timestamp = timestamp;
            this.value = value;
        }
    }

    class TimeMap {

        Map<String, List<TimeValue>> map;

        public TimeMap() {
            map = new HashMap<>();
        }
        
        public void set(String key, String value, int timestamp) {
            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }
            
            map.get(key).add(new TimeValue(timestamp, value));
        }
        
        public String get(String key, int timestamp) {
            if (!map.containsKey(key)) {
                    return "";
            }

            List<TimeValue> list = map.get(key);

            int left = 0;
            int right = list.size() - 1;
            int result = -1;

            while(left <= right) {
                int mid = left + (right - left) / 2;
                if (list.get(mid).timestamp <= timestamp) {
                    result = mid;
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }

            return result != -1 ? list.get(result).value : "";
        }
    }
