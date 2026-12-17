class PrefixTree {

    class Node {
        Node[] children = new Node[26];
        boolean isWord;
    }

    private Node root;

    public PrefixTree() {
         root = new Node();
    }

    public void insert(String word) {
        int wordLen = word.length();
        Node node = root;

        for (int i = 0; i < wordLen; i++) {
            int charIndex = word.charAt(i) - 'a';

            // check if node does not have desired child
            if (node.children[charIndex] == null) {
                node.children[charIndex] = new Node();
            }

            node = node.children[charIndex];
        }
        node.isWord = true;
    }

    public boolean search(String word) {
        int wordLen = word.length();
        Node current = root;
        
        for (int i = 0; i < wordLen; i++) {
            int targetIndex = word.charAt(i) - 'a';

            // child does not have targetChar
            if (current.children[targetIndex] == null) {
                return false;
            }

            // has targetChar keep traversing
            current = current.children[targetIndex];
        }

        return current.isWord;
    }

    public boolean startsWith(String prefix) {
        int wordLen = prefix.length();
        Node current = root;
        int traverseLen = 0;
        
        for (int i = 0; i < wordLen; i++) {
            int targetIndex = prefix.charAt(i) - 'a';

            // child does not have targetChar
            if (current.children[targetIndex] == null) {
                return false;
            }

            // has targetChar keep traversing
            current = current.children[targetIndex];
            traverseLen++;
        }

        return true;
    }

}
