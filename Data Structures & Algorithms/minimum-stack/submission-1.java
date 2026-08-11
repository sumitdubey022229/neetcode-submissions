class MinStack {

    public TreeMap<Integer,Integer> set;
    public List<Integer> list;
    public MinStack() {
        set = new TreeMap<Integer,Integer>();
        list = new ArrayList<Integer>();
    }
    
    public void push(int val) {
        list.add(val);
        set.put(val,set.getOrDefault(val,0)+1);
    }
    
    public void pop() {
        if(!list.isEmpty()){
            Integer top = new Integer(list.get(list.size()-1));
            list.remove(list.size()-1);
            int count = set.get(top);
            if(--count==0){
                set.remove(top);
                return;
            }

            set.put(top,count);
        }
    }
    
    public int top() {
        return list.get(list.size()-1);
    }
    
    public int getMin() {
        return set.firstKey();
    }
}
