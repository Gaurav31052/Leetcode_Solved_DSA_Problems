class Solution {
     class TrieNode {
        TrieNode[] children = new TrieNode[26];
        List<String> suggestions = new ArrayList<>();
    }

    public List<List<String>> suggestedProducts(
            String[] products, String searchWord) {

        TrieNode root = new TrieNode();

        // Step 1: Sort products lexicographically
        Arrays.sort(products);

        // Step 2: Build Trie
        for (String product : products) {

            TrieNode curr = root;

            for (char ch : product.toCharArray()) {

                int index = ch - 'a';

                if (curr.children[index] == null) {
                    curr.children[index] = new TrieNode();
                }

                curr = curr.children[index];

                // Store only first 3 products
                if (curr.suggestions.size() < 3) {
                    curr.suggestions.add(product);
                }
            }
        }

        // Step 3: Search suggestions
        List<List<String>> result = new ArrayList<>();

        TrieNode curr = root;

        for (char ch : searchWord.toCharArray()) {

            int index = ch - 'a';

            if (curr != null) {
                curr = curr.children[index];
            }

            if (curr == null) {
                result.add(new ArrayList<>());
            } else {
                result.add(curr.suggestions);
            }
        }

        return result;
            }
}