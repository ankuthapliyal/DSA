
public class Triedatastruc {
    
    static class Node {
        Node[] children;
        boolean endofword;

        Node(){
           children = new Node[26];  // a to z
           for(int i=0; i<26; i++){
            children[i] = null;
           } 
           endofword = false;
        }
    }
    static Node root = new Node(); 
    
    static void insert(String word) {
        Node curr= root;
        for(int i=0; i<word.length(); i++) {//O(L)
             int index = word.charAt(i) - 'a';

             if(curr.children[index] == null){
                //add new node
                curr.children[index] = new Node();
             }
             
             if(i == word.length() - 1) {
                curr.children[index].endofword = true;
             }
             curr = curr.children[index];
        }
    }

    static  boolean search(String key) {
        Node curr = root;
        for(int i=0; i<key.length(); i++){
             int index = key.charAt(i) - 'a';
             Node node = curr.children[index];

             if(node== null){
                return false;
             }

             if(i == key.length() - 1 && node.endofword == false){
                return false;
             }
             curr = curr.children[index];
        }
        return true;
    }

    /* word break problem */
    static boolean wordBreak(String key){

        if(key.length() == 0){
            return true;
        }

        for(int i=1; i<=key.length(); i++){
           String firstPart = key.substring(0,1);
           String secPart = key.substring(i);
           if(search(firstPart) && wordBreak(secPart)) {
            return true;
           } 
        }
        return false;
    }

    /* Start with */
    static boolean startwith(String prefix){
        Node curr = root;

        for(int i=0; i<prefix.length(); i++){
           int index = prefix.charAt(i) - 'a';
           Node node = curr.children[index];
           if(node == null){
             return false;
           }

           curr = curr.children[index];
        }
        return true;
    }

    /* count unique substrings */
    static int countNode(Node root){
      if(root == null){
         return 0;
      }
      int count = 0;
      for(int i=0; i<26; i++){
          if(root.children[i] != null){
              count += countNode(root.children[i]);
          }
      }
      return count + 1;
    }
    /* longest word with all prefixes */ 
    static String ans = " "; 

    static void longestWord(Node root, StringBuilder temp){
      if(root == null){
         return;
      }
      for(int i=0; i<26; i++){
         if(root.children[i] != null && root.children[i].endofword == true){
            temp.append((char)(i+'a'));
            if(temp.length() > ans.length()){
               ans = temp.toString();
            }
            longestWord(root.children[i], temp);

            temp.deleteCharAt(temp.length() - 1);
         }
      } 
    }

    public static void main(String[] args) {
        // String words[] = {"the", "a", "there", "their", "any"};
        // for(int i=0; i<words.length; i++){
        //     insert(words[i]);
        // }

        // System.out.println(search("their"));
        // System.out.println(search("thor"));
        // System.out.println(search("an"));

      //   String words[] = {"i", "like", "sam", "samsung", "mobile"};
      //   String key =  "ilikesamsung";

      //   for(int i=0; i<words.length; i++){
      //       insert(words[i]);
      //   }
      //   System.out.println(wordBreak(key));

         // String words[] = {"apple", "app", "mango", "man", "woman"};
         // String prefix =  "man";
         
         // for(int i=0; i<words.length; i++){
         //    insert(words[i]);
         // }
         // System.out.println(startwith(prefix));

         // String str = "ababa";
         // for(int i=0; i<str.length(); i++){
         //    String suffix = str.substring(i);
         //    System.out.println(suffix);
         //    insert(suffix);
         // }
         // System.out.println(countNode(root));

         String words[] = {"a", "banana", "app", "appl", "ap", "apply", "apple"};
         for(int i=0; i<words.length; i++){
            insert(words[i]);
         }
          longestWord(root, new StringBuilder(" "));
          System.out.println(ans);
    }    
}
