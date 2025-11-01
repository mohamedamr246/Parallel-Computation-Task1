
package livethreadsinsgroup;


public class LiveThreadsInsGroup  {

    
    public static void main(String[] args) throws InterruptedException {
        ThreadGroup group=new ThreadGroup("Workers");
        Thread t1=new Thread(group, () -> {
    System.out.println(Thread.currentThread().getName()+" in "+ Thread.currentThread().getThreadGroup().getName());
}, "Worker-1");
        
        Thread t2=new Thread(group, () -> {
    System.out.println(Thread.currentThread().getName()+" in "+ Thread.currentThread().getThreadGroup().getName());
}, "Worker-2");

        t1.start();
        t2.start();
        
        Thread.sleep(100);
        System.out.println("Active Threads in Group: " + group.activeCount());
        group.list();

    }
    
}
