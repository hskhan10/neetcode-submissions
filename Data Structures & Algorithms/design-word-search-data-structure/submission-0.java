class WordDictionary {
    class Node {
        Map<Character, Node> children;
        boolean isDot;
        boolean isWord;

        public Node() {
            children = new HashMap<>();
        }
    }

    private static final char DOT = '.';    
    Node root;

    public WordDictionary() {
        root = new Node();
    }

    public void addWord(String word) {
        int wordLen = word.length();
        Node current = root;

        for (int i = 0; i < wordLen; i++) {
            char curChar = word.charAt(i);
            current = current.children.computeIfAbsent(curChar, k -> new Node());
        }
        current.isWord = true;
    }

    public boolean search(String word) {
        return dfsSearch(word, 0, root);
    }

    // Recursive DFS
    public boolean dfsSearch(String word, int index, Node node) {
        // Base case
        if (index == word.length()) {
            return node.isWord;
        }

        char curChar = word.charAt(index);
        if (curChar == DOT) {
            for (Node childNode : node.children.values()) {
                // If any child results in a successful DFS match, success
                if (dfsSearch(word, index + 1, childNode)) {
                    return true;
                }
            }
            return false;
        }

        // if char is normal
        if (!node.children.containsKey(curChar)) {
            return false;
        }

        return dfsSearch(word, index + 1, node.children.get(curChar)); 
    }
}
