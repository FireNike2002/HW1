//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    class Table<K, V> {

        private int hash(K key) {
            return (key == null) ? 0 : Math.abs(key.hashCode()) % capacity;
        }

        public void put(K key, V value) {
            int index = hash(key);
            Entry<K, V> head = table[index];

            Entry<K, V> current = head;
            while (current != null) {
                if (current.key.equals(key)) {
                    current.value = value; // обновление
                    return;
                }
                current = current.next;
            }

            Entry<K, V> newEntry = new Entry<>(key, value);
            newEntry.next = head;
            table[index] = newEntry;
        }

        public V get(K key) {
            int index = hash(key);
            Entry<K, V> current = table[index];

            while (current != null) {
                if (current.key.equals(key)) {
                    return current.value;
                }
                current = current.next;
            }

            return null;
        }

        public void remove(K key) {
            int index = hash(key);
            Entry<K, V> current = table[index];
            Entry<K, V> prev = null;

            while (current != null) {
                if (current.key.equals(key)) {
                    if (prev == null) {
                        table[index] = current.next;
                    } else {
                        prev.next = current.next;
                    }
                    return;
                }
                prev = current;
                current = current.next;
            }
        }

        static class Entry<K, V> {
            K key;
            V value;
            Entry<K, V> next;

            Entry(K key, V value) {
                this.key = key;
                this.value = value;
            }
        }

        private Entry<K, V>[] table;
        private int capacity = 16;

        public Table() {
            table = new Entry[capacity];
        }
    }
}


