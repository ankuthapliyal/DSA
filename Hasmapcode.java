
import java.util.ArrayList;
import java.util.LinkedList;

public class Hasmapcode {

    static class HashMap<K, V> {

        private class Node {

            K key;
            V value;

            public Node(K key, V value) {
                this.key = key;
                this.value = value;
            }
        }

        private int n; //n
        private int N;
        private LinkedList<Node> buckets[];  // N = buckets.length

        @SuppressWarnings("unchecked")
        HashMap() {
            this.N = 4;
            this.buckets = new LinkedList[4];
            for (int i = 0; i < 4; i++) {
                this.buckets[i] = new LinkedList<>();
            }
        }

        private int hashFunction(K key) { //0 to n-1
            int bi = key.hashCode();
            return Math.abs(bi) % N; //%
        }

        private int searchinLL(K key, int bi) {
            LinkedList<Node> ll = buckets[bi];
            int di = 0;
            for (int i = 0; i < ll.size(); i++) {
                if (ll.get(i).key.equals(key)) {
                    return i; // di data index
                }
            }
            return -1;
        }

        @SuppressWarnings("unchecked")
        private void rehash() {
            LinkedList<Node> oldBucket[] = buckets;
            N = N * 2;
            buckets = new LinkedList[N];

            for (int k = 0; k < N; k++) {
                buckets[k] = new LinkedList<>();
            }
            for (int i = 0; i < oldBucket.length; i++) {
                LinkedList<Node> ll = oldBucket[i];
                for (int j = 0; j < ll.size(); j++) {
                    Node node = ll.get(j);
                    put(node.key, node.value);
                }
            }
        }

        void put(K key, V value) {
            int bi = hashFunction(key);
            int di = searchinLL(key, bi);  // data index

            if (di == -1) { //key doesn't exist
                buckets[bi].add(new Node(key, value));
                n++;
            } else { // key exist
                Node node = buckets[bi].get(di);
                node.value = value;
            }

            double lembda = (double) n / N;
            if (lembda > 2.0) {  // rehashing
                rehash();
            }
        }

        boolean containsKey(K key) {
            int bi = hashFunction(key);
            int di = searchinLL(key, bi);  // data index

            if (di == -1) { //key doesn't exist
                return false;
            } else { // key exist
                return true;
            }
        }

        V remove(K key) {
            int bi = hashFunction(key);
            int di = searchinLL(key, bi);  // data index

            if (di == -1) { //key doesn't exist
                return null;
            } else { // key exist
                Node node = buckets[bi].remove(di);
                n--;
                return node.value;
            }
        }

        V get(K key) {
            int bi = hashFunction(key);
            int di = searchinLL(key, bi);  // data index

            if (di == -1) { //key doesn't exist
                return null;
            } else { // key exist
                Node node = buckets[bi].get(di);
                return node.value;
            }
        }

        ArrayList<K> keyset() {
            ArrayList<K> keys = new ArrayList<>();
            for (int i = 0; i < buckets.length; i++) {  //bi
                LinkedList<Node> ll = buckets[i];
                for (int k = 0; k < ll.size(); k++) { // di
                    Node node = ll.get(k);
                    keys.add(node.key);
                }
            }
            return keys;
        }

        boolean isEmpty() {
            return n == 0;
        }

    }

    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("India", 190);
        map.put("China", 200);
        map.put("US", 210);

        ArrayList<String> keys = map.keyset();
        for (int i = 0; i < keys.size(); i++) {
            System.out.println(keys.get(i) + " " + map.get(keys.get(i)));
        }
        map.remove("China");
        System.out.println(map.get("China"));
    }
}
