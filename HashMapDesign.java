public class HashMapDesign {
    public static void main(String[] args) {
        MyHashMap map = new MyHashMap(4);

        map.put(1, 1);
        map.put(2, 2);
        System.out.println(map.get(1)); // returns 1
        System.out.println(map.get(3)); // returns -1 (not found)
        map.put(2, 1); // update the existing value
        System.out.println(map.get(2)); // returns 1
        map.remove(2); // remove the mapping for 2
        System.out.println(map.get(2)); // returns -1 (not found)
    }
}


class MyHashMap {

    private static class Entry {
        int key;
        int value;

        Entry(int k, int v) {
            key = k;
            value = v;
        }
    }

    private final Entry DELETED = new Entry(-1, -1);

    private Entry[] table;
    private int size;
    private int capacity;

    public MyHashMap(int cap) {
        capacity = cap;
        table = new Entry[capacity];
    }

    private int hash(int key) {
        return Math.abs(key) % capacity;
    }

    public void put(int key, int value) {

        if ((double) size / capacity > 0.7) {
            resize();
        }

        int idx = hash(key);

        while (table[idx] != null &&
               table[idx] != DELETED &&
               table[idx].key != key) {

            idx = (idx + 1) % capacity;
        }

        if (table[idx] == null || table[idx] == DELETED)
            size++;

        table[idx] = new Entry(key, value);
    }

    public int get(int key) {

        int idx = hash(key);
        int start = idx;

        while (table[idx] != null) {

            if (table[idx] != DELETED &&
                table[idx].key == key)
                return table[idx].value;

            idx = (idx + 1) % capacity;

            if (idx == start)
                break;
        }

        return -1;
    }

    public void remove(int key) {

        int idx = hash(key);
        int start = idx;

        while (table[idx] != null) {

            if (table[idx] != DELETED &&
                table[idx].key == key) {

                table[idx] = DELETED;
                size--;
                return;
            }

            idx = (idx + 1) % capacity;

            if (idx == start)
                break;
        }
    }

    private void resize() {

        Entry[] old = table;

        capacity *= 2;
        table = new Entry[capacity];
        size = 0;

        for (Entry e : old) {
            if (e != null && e != DELETED) {
                put(e.key, e.value);
            }
        }
    }
}