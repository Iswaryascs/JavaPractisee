
class Parent {
    static void show() { System.out.println("Parent"); }
}

class Child extends Parent {
    static void show() { System.out.println("Child"); }
}

public class MethodHiding {
    public static void main(String[] args) {
    	
    	
        Parent p = new Child();
        Child c = new Child();
        p.show(); // prints "Parent" (method hiding)
        c.show();
      
    }
}


