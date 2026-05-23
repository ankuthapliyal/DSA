public class Stringstow {
   public static void main(String[] args) {
      StringBuilder sb = new StringBuilder("Anku");
    //  System.out.println(sb);

    //  //charAt index
    //  System.out.println(sb.charAt(0));

    //  //set charat index
    //  sb.setCharAt(0, 'T');
    //  System.out.println(sb);

    //  sb.insert(2, 'A');
    //  System.out.println(sb);

    //  sb.delete(2, 3);
    //  System.out.println(sb);

    //  sb.append('h');
    //  System.out.println(sb);
    //  System.out.println(sb.length());

     /* String revarce */ 
     
        for(int i=0; i<sb.length()/2; i++)
        {
             int front = i;
             int back = sb.length()-1-i;

             char frontchar = sb.charAt(front);
             char backchar = sb.charAt(back);

             sb.setCharAt(front, backchar);
             sb.setCharAt(back, frontchar);
        }
        System.out.println(sb);
   } 
}
