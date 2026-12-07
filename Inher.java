class Animal{
    int legs=4;

    public static void eat(){
        System.out.println("animal eats");
    }
    public static void walk(){
        System.out.println("animal walks");
    }
}
class Dog extends Animal{
    boolean canBark=true;

    
}
class Inher{
    public static void main(String[] args){
        Dog obj=new Dog();
        System.out.println(obj.legs);
        System.out.println(obj.canBark);
        obj.eat();
        obj.walk();

        
    }
}