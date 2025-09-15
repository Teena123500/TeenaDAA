import java.util.HashMap;

class TrieNode 
{
    HashMap<Character, TrieNode> children = new HashMap<>();
}

public class DistinctSubstrings 
{
    public static void main(String[] args) 
    {
        String s = "abab";
        System.out.println("Number of Distinct Substrings (including empty): " + countDistinctSubstrings(s));
    }

    public static int countDistinctSubstrings(String s) 
    {
        TrieNode root = new TrieNode();
        int count = 0;  // counts distinct substrings

    
        for (int i = 0; i < s.length(); i++) 
        {
            TrieNode node = root;
            for (int j = i; j < s.length(); j++) 
            {
                char c = s.charAt(j);
                if (!node.children.containsKey(c)) 
                {
                    node.children.put(c, new TrieNode());
                    count++; // new substring found
                }
                node = node.children.get(c);
            }
        }

        return count + 1; // +1 for empty substring
    }
}
