package shradha;

class student{
    String name;
    int age;
    public void info(){
        System.out.println(this.name);
        System.out.println(this.age);
    }
    student(String name,int age){
        this.name=name;
        this.age=age;
    }
    //copy constructor
    student(student s2){
        this.name=s2.name;
        this.age=s2.age;

    }
}

public class sample {
    public static void main(String[] args) {
        student s1=new student("arpit",24);

        s1.info();
    }
}
