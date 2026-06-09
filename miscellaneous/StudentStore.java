public class StudentStore {
    private Entry[] entries;
    private int size;
    
    public StudentStore(int capacity){
        entries = new Entry[capacity];
        size = 0;
    }

    public void put(String key, int val){
        for(int i = 0; i < size; i++){
            if(entries[i].key.equals(key)){
                entries[i].value = val;
                return;
            }
        }

        if(size == entries.length) {
            throw new IllegalStateException("Capacity reached. Cannot add more elements");
        }

        Entry e = new Entry(key, val);
        entries[size++] = e;

        return;
    }
}
