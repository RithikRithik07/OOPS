class Cons{
    int rollno;
    int marks;

    Cons(){
        System.out.println("this is the default cons");
        rollno=21;
        marks=60;
    }

}
class Cons1{
    public static void main(String[] args){
        Cons obj=new Cons();
        System.out.println(obj.marks);
        System.out.println(obj.rollno);
    }
}