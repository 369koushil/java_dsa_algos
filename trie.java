import java.util.*;



class TrieNode{
    TrieNode[]nodes=new TrieNode[26];
    boolean isEnd=false;
}

public class Trie{
     TrieNode root;
    public Trie(){
        this.root=new TrieNode();
    }
    public  void insert(String s){
        TrieNode node=root;
        int n=s.length();
        for(int i=0;i<n;i++){
            int idx=s.charAt(i)-'a';
            if(node.nodes[idx]==null){
                node.nodes[idx]=new TrieNode();
            }
            node=node.nodes[idx];
        }
        node.isEnd=true;
    }
     public static void main(String[] args) {
        Trie trie = new Trie();
        trie.insert("apple");
        trie.insert("app");
        trie.insert("bat");
        System.out.println("Words inserted successfully.");
    }
    
    public boolean search(String s){
        TrieNode curr=root;
        for(char ch:s){
            if(curr.nodes[ch-'a']==null){
                return false;
            }
            curr=curr.nodes[ch-'a'];
        }
        return curr.isEnd;
    }
    
}
