class Account{
    public String name;
    protected String email;
    private int password;

    //getters & setters
    public int getPassword(){
        return this.password;
    }

    public void setPassword(int pass){
        this.password = pass;
    }
}
public class Encapsolation{
     public static void main(String[] args) {
        Account a1 = new Account();
        a1.name = "Sonu Thapliyal";
        a1.email = "sonuthapliyal2004@gmail.com";
        a1.setPassword(1536);
        System.out.println(a1.getPassword()+a1.name+a1.email);
     }
}