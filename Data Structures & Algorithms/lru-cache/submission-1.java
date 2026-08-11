class LRUCache {
    ListNode head;
    ListNode tail;
    Map<Integer,ListNode> map;
    int capacity;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        map = new HashMap<Integer,ListNode>();
    }

    public int get(int key) {
        System.out.println("------------getting key: " + key );
        if(this.map.containsKey(key)){
            ListNode node = this.map.get(key);
            removeNode(key);
            addNewCache(node.val,key);
            // this.head.printList();
            return node.val;
        }
        System.out.println("key: not found " + key);
        return -1;
    }

    public void put(int key, int value) {
        System.out.println("-------------putting key: " + key + " value: " + value);
        if(this.map.containsKey(key)){
            this.removeNode(key);
        }else{
            if(this.map.size()==capacity){
                this.map.remove(new Integer(this.tail.key));
                this.tail = this.tail.prev;
                if(this.tail!=null)
                    this.tail.next = null;
            }
        }
        this.addNewCache(value,key);
        // this.head.printList();
    }

    public void removeNode(int key){
        ListNode toRemove = this.map.get(key);
        if(this.tail==this.head){
            this.tail = this.head = null;
            return;
        }
        else if(this.tail==toRemove){
            this.tail = this.tail.prev;
            this.tail.next = null;
            return;
        }
        else if(head==toRemove){
            head = head.next;
        }else{
            ListNode temp =
            toRemove.prev.next = toRemove.next;
            toRemove.next.prev = toRemove.prev;
        }
        // this.head.printList();
    }

    public void addNewCache(int value, int key){
        ListNode newCache = new ListNode(value,key,this.head,null);
        if(this.head!=null){
            this.head.prev = newCache;
        }
        this.head = newCache;
        if(tail==null){
            tail = newCache;
        }
        this.map.put(key,newCache);
    }

    class ListNode{
        int val;
        int key;
        ListNode next;
        ListNode prev;

        ListNode(int val, int key, ListNode next, ListNode prev){
            this.val = val;
            this.key = key;
            this.next = next;
            this.prev = prev;
        }

        @Override
        public String toString() {
            return "ListNode{" +
                    "val=" + val +
                    ", key=" + key +
                    ", next=" + (next != null ? next.val : "null") +
                    ", prev=" + (prev != null ? prev.val : "null") +
                    '}';
        }

        public void printList() {
            ListNode current = this;
            StringBuilder sb = new StringBuilder();
            while (current != null) {
                sb.append(current.toString()).append(" ->");
                current = current.next;
            }
            System.out.println(sb.toString() + " null");
        }

    }
}
