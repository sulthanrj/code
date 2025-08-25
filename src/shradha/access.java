package shradha;
class bank{
    public String name;
    private String password;
    //getters && setters
    public String getPassword(){
        return this.password;

    }
    public void setPassword(String pass){
        this.password=pass;

    }
}

public class access {
    public static void main(String[] args) {
        bank b1=new bank();
        b1.name="SBI";
        //cannot  be accessed because it's private
        //b1.password="abc";
        b1.setPassword("abc");
        System.out.println(b1.getPassword());
    }
}
