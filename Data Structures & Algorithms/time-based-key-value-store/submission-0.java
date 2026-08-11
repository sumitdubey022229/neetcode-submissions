class TimeMap {
    HashMap<String, List<Value>> map;

    public TimeMap() {
        map = new HashMap<String, List<Value>>();
    }
    
    public void set(String key, String value, int timestamp) {
        List<Value> list = this.map.getOrDefault(key,new ArrayList<Value>());
        list.add(new Value(timestamp,value));
        map.put(key,list);
    }
    
    public String get(String key, int timestamp) {
        if(this.map.containsKey(key)){
            String lastValue = "";
            List<Value> values = this.map.get(key);
            int start=0,end=values.size()-1;
            while(start<=end){
                int mid = (start+end)/2;
                Value val = values.get(mid);
                if(val.timestamp==timestamp){
                    return val.value;
                }else if(val.timestamp>timestamp){
                    end = mid-1;
                }else {
                    lastValue = val.value;
                    start=mid+1;
                }
            }
            return lastValue;
        }else{
            return "";
        }
    }

    class Value{
        int timestamp;
        String value;

        public Value(int time,String value){
            this.timestamp = time;
            this.value = value;
        }

        public String toString(){
            return " timestamp "+this.timestamp+" value- "+this.value;
        }
    }
}
