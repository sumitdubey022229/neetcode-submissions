class KthLargest {
    BinaryHeap<Integer> maxHeap;
    int k;
    public KthLargest(int k, int[] nums) {
        this.k = k;
        maxHeap = new BinaryHeap<Integer>(Comparator.naturalOrder());
        for(int num : nums) {
            this.maxHeap.add(num);
        }
        this.maxHeap.heapify();
        while(maxHeap.size() > k) {
            maxHeap.poll();
        }
        

    }
    
    public int add(int val) {
        if(maxHeap.size() < k) {
            maxHeap.add(val);
        } else if(val > maxHeap.peek()) {
            maxHeap.poll();
            maxHeap.add(val);
        }
        return maxHeap.peek();
        
    }


 class BinaryHeap<E> {
    private final ArrayList<E> data = new ArrayList<>();
    private final Comparator<? super E> cmp;

    public BinaryHeap(Comparator<? super E> comparator) {
        this.cmp = Objects.requireNonNull(comparator);
    }

    public boolean add(E e) {
        data.add(e);
        heapifyUp(data.size() - 1);
        return true;
    }

    public E peek() {
        return data.isEmpty() ? null : data.get(0);
    }

    public E poll() {
        if (data.isEmpty())
            return null;
        E root = data.get(0);
        E last = data.remove(data.size() - 1);
        if (!data.isEmpty()) {
            data.set(0, last);
            heapifyDown(0);
        }
        return root;
    }

    public int size() {
        return data.size();
    }

    public boolean isEmpty() {
        return data.isEmpty();
    }

    public void clear() {
        data.clear();
    }

    private void heapify() {
        for (int i = parent(data.size() - 1); i >= 0; i--)
            heapifyDown(i);
    }

    private void heapifyUp(int idx) {
        while (idx > 0) {
            int p = parent(idx);
            if (cmp.compare(data.get(idx), data.get(p)) < 0) {
                swap(idx, p);
                idx = p;
            } else
                break;
        }
    }

    private void heapifyDown(int idx) {
        int n = data.size();
        while (true) {
            int l = left(idx), r = right(idx), best = idx;
            if (l < n && cmp.compare(data.get(l), data.get(best)) < 0)
                best = l;
            if (r < n && cmp.compare(data.get(r), data.get(best)) < 0)
                best = r;
            if (best == idx)
                break;
            swap(idx, best);
            idx = best;
        }
    }

    private int parent(int i) {
        return (i - 1) / 2;
    }

    private int left(int i) {
        return 2 * i + 1;
    }

    private int right(int i) {
        return 2 * i + 2;
    }

    private void swap(int i, int j) {
        E t = data.get(i);
        data.set(i, data.get(j));
        data.set(j, t);
    }
    @Override
    public String toString() {
        return data.toString();
    }
}


}

/**
 * Your KthLargest object will be instantiated and called as such:
 * KthLargest obj = new KthLargest(k, nums);
 * int param_1 = obj.add(val);
 */