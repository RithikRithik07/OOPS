import java.util.*;
class C3{
    String name;
    int rollno;

    public void display(){
        System.out.println(name);
        System.out.println(rollno);

    }
}
class C3Main{
    public static void main(String[] args){
        C3 obj1=new C3();
        obj1.name="rithik";
        obj1.rollno=22;
        obj1.display();

        C3 obj2=new C3();
        obj2.name="ronaldo";
        obj2.rollno=7;
        obj2.display();
    }
}