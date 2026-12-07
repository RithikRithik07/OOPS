class Pol{
    void min(int a,int b){
        if(a<b){
            System.out.println(a);
        }else{
            System.out.println(b);
        }
    }
    void min(int a,int b,int c){
        if(a<b && a<c){
            System.out.println(a);
        }else if(b<a && b<c){
            System.out.println(b);
        }else{
            System.out.println(c);
        }
    }
}
class PolyMOl{
    public static void main(String[] args){
        Pol obj=new Pol();
        obj.min(10,2);
        obj.min(10,4,11);
    }
}