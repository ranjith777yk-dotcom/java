public class problem10 {
    public static void main(String[] args) {
        
       int age =20;
       int p=1000;
       char a;
       if(age<18){ a='A'; }
       else if(age>59){ a='C'; }
       else { a='B'; }
       switch(a){
           case 1:
               System.out.println(p*6.5);
               break;
           case 2:
               System.out.println("two");
               break;
           case 3:
               System.out.println("three");
               break;
           default:
               System.out.println("not found");
       }
    }
}
