/*Make a generic Pair class (like Map.Entry). Make necessary changes to avoid raw types.
Test it.*/
public class task3 {
    public static class Pair<K, V> {
        private K key;
        private V value;
        public Pair(K key, V value) {
            this.key = key;
            this.value = value;
        }
        public K getKey() {
            return key;
        }
        public V getValue() {
            return value;
        }
    }
    public static void main(String[] args) 
    {
        Pair<String, Integer> pair1 = new Pair<>("One", 1);
        System.out.println("Key: " + pair1.getKey() + ", Value: " + pair1.getValue());

        Pair<Double, String> pair2 = new Pair<>(3.14, "Pi");
        System.out.println("Key: " + pair2.getKey() + ", Value: " + pair2.getValue());
    }
    
}
