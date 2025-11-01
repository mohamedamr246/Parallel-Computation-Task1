
package daemonthreadexample;


public class DaemonThreadExample {

  
    public static void main(String[] args) {
        Thread daemon;
        daemon = new Thread(() -> {
            try {
                while (true) {
                System.out.println("Daemon Thread Running: " + Thread.currentThread().getName());
                Thread.sleep(500);
            }
            } catch (InterruptedException e) {
                System.out.println("Daemon Interrupted");
            }
        },"My daemon Thread");
       daemon.setDaemon(true);
       daemon.start();
       
    System.out.println("Main Thread ends: " + Thread.currentThread().getName()); 

    }
    
}
