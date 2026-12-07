import java.util.*;
class C4{
    private String name;
    int rollno;

    public void display(){
        System.out.println(name);
        System.out.println(rollno);

    }
    public void setVal(String str,int num){
        name=str;
        rollno=num;
    }
    public String getVal(){
        return name;
    }
    
}
class C4Main{
    public static void main(String[] args){
        C4 obj1=new C4();
        obj1.setVal("rithik",22);
        obj1.display();

        C4 obj2=new C4();
        obj2.setVal("ronaldo",7);
        obj2.display();
        String s=obj2.getVal();
        System.out.println(s);


    }
}