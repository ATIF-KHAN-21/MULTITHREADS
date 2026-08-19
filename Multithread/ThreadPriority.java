public class ThreadPriority {
    
    public static void main(String[] args)
    {
        Thread t1  = new Thread(()->{

             System.out.println("Custom threas running1:");
        });
        Thread t2  = new Thread(()->{

             System.out.println("Custom threas running2:");
        });
        t1.start();
        
        t2.start();
         t1.setPriority(10);
    }
}


// Daemon thread() -> Background running thread
// -> stop immediatly once main thread is completed

// -> Help in garbage collection