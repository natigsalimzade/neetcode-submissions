class TimeMap {
    private record Entry(int timestamp, String value) {}
    private final Map<String, List<Entry>> map = new HashMap<>();

    public TimeMap() { }

    public void set(String key, String value, int timestamp) {
        map.computeIfAbsent(key, k -> new ArrayList<>()).add(new Entry(timestamp, value));
    }

    public String get(String key, int timestamp) {
        List<Entry> list = map.get(key);
        if (list == null) return "";

        int low = 0, high = list.size() - 1;
        String result = "";
        while (low <= high) {                         
            int mid = low + (high - low) / 2;
            if (list.get(mid).timestamp() <= timestamp) {
                result = list.get(mid).value();  
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return result;
    }
}
