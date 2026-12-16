//This approach get done by O(1) average time complexity .

// in this approach i use two hashmap 
//one for (key,Node) and another one for (key,freq)

class LFUCache {

  //1
    class Node {
        int key, value, freq = 1;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }
// global variable declaration
    private final Map<Integer, Node> keyMap = new HashMap<>();                  
    private final Map<Integer, LinkedHashSet<Node>> freqMap = new HashMap<>();
    private final int capacity;
    private int minFreq = 0;

  // construction call
    public LFUCache(int capacity) {
        this.capacity = capacity;
    }
 // Get function
    public int get(int key) {
        Node node = keyMap.get(key);
        if (node == null) return -1;
        update(node);
        return node.value;
    }
// Get put function 
    public void put(int key, int value) {
        if (capacity == 0) return; // if capacity is 0 then not perform 

        Node node = keyMap.get(key);
        if (node != null) {
            node.value = value;
            update(node);
            return;
        }

        if (keyMap.size() == capacity) {
            Node victim = freqMap.get(minFreq).iterator().next();
            freqMap.get(minFreq).remove(victim);
            keyMap.remove(victim.key);
        }

        Node newNode = new Node(key, value);
        keyMap.put(key, newNode);
        freqMap.computeIfAbsent(1, f -> new LinkedHashSet<>()).add(newNode);
        minFreq = 1;
    }

    private void update(Node node) {
        LinkedHashSet<Node> set = freqMap.get(node.freq);
        set.remove(node);

        if (node.freq == minFreq && set.isEmpty()) {
            minFreq++;
        }

        node.freq++;
        freqMap.computeIfAbsent(node.freq, f -> new LinkedHashSet<>()).add(node);
    }
}   
