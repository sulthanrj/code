package oop;
class student{
    int roll;
    String name;
    float marks;
    void changeName(String newName){
        this.name=newName;
    }
    void greet(){
        System.out.println("hello"+this.name);
    }

    student(){
        //constructor calling a constructor;
        //this.roll=13;
        //this.name="rohini";
        //this.marks=90;
        this(13,"default",90);


    }
    student(int rno,String naam,float marks){
        this.roll=rno;
        this.name=naam;
        this.marks=marks;
    }


}

public class intro {
    public static void main(String[] args) {
        student[] students=new student[5];
        student rohini=new student();
        student random=new student();
        System.out.println(random.name);
        int a=3,b=4;

        int temp=a;
        a=b;
        b=temp;
        System.out.println(a+" "+b);



    }

}
