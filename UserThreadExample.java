
package userthreadexample;


public class UserThreadExample {

    
    public static void main(String[] args) {
        Thread t=new Thread(() -> { System.out.println("inside user Thread: "+ Thread.currentThread().getName());
                }, "userThread-1");
                t.start();
                System.out.println("Main Thread ends: "+ Thread.currentThread().getName());
    }
    
}
