import java.util.*;
class Appform{
    String name;
    int rollno;

    public void display(){
        System.out.println(name);
        System.out.println(rollno); 
        
    }
    public static void main(String[] args){
        Appform obj=new Appform();
        obj.name="rithik";
        obj.rollno=36;
        obj.display();

    }
}