package classes;

import java.util.Iterator;
import java.util.LinkedList;

public class CustomHashMap<K, V> {

    private static final int INITIAL_CAPACITY = 16;
    private static final float LOAD_FACTOR = 0.75f;

    private LinkedList<Entry<K, V>>[] entries;
    private int size = 0;

    private static class Entry<K, V> {
        K key;
        V value;

        Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    public CustomHashMap() {
        entries = new LinkedList[INITIAL_CAPACITY];
    }

    public void put(K key, V value) {
        int index = getIndex(key);
        if (entries[index] == null) {
            entries[index] = new LinkedList<>();
        }
        for (Entry<K, V> entry : entries[index]) {
            if (entry.key.equals(key)) {
                entry.value = value;
                return;
            }
        }

        entries[index].add(new Entry<>(key, value));
        size++;
        if ((float) size / entries.length > LOAD_FACTOR) {
            resize();
        }
    }

    // Метод get
    public V get(K key) {
        int index = getIndex(key);
        LinkedList<Entry<K, V>> entry1 = entries[index];
        if (entry1 != null) {
            for (Entry<K, V> entry : entry1) {
                if (entry.key.equals(key)) {
                    return entry.value;
                }
            }
        }
        return null;
    }


    public void remove(K key) {
        int index = getIndex(key);
        LinkedList<Entry<K, V>> entry = entries[index];
        if (entry != null) {
            Iterator<Entry<K, V>> iterator = entry.iterator();
            while (iterator.hasNext()) {
                if (iterator.next().key.equals(key)) {
                    iterator.remove();
                    size--;
                    return;
                }
            }
        }
    }


    private int getIndex(K key) {
        return (key == null) ? 0 : Math.abs(key.hashCode()) % entries.length;
    }


    private void resize() {
        LinkedList<Entry<K, V>>[] oldEntries = entries;
        entries = new LinkedList[oldEntries.length * 2];
        size = 0;
        for (LinkedList<Entry<K, V>> entries : oldEntries) {
            if (entries != null) {
                for (Entry<K, V> entry : entries) {
                    put(entry.key, entry.value);
                }
            }
        }
    }


    public void printMap() {
        for (int i = 0; i < entries.length; i++) {
            LinkedList<Entry<K, V>> entry1 = entries[i];
            if (entry1 != null && !entry1.isEmpty()) {
                System.out.print("Entry " + i + ": ");
                for (Entry<K, V> entry : entry1) {
                    System.out.print("[" + entry.key + "=" + entry.value + "] ");
                }
                System.out.println();
            }
        }
    }

}
