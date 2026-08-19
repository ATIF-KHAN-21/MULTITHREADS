public class ThreadUsingRunnable {
    
    public static void main(String[] args){
        // //  MyRunnable r1 = new MyRunnable();
        //  Thread t1 = new Thread(r1);
        //  t1.start();
        // System.out.println(Thread.currentThread().getName());
         
        Thread t1 = new Thread(()->{
            System.out.println("Current thread is "+Thread.currentThread().getName());
        });
        t1.start();
        t1.run();
    }
}
//Thread using Runnable interface
// class MyRunnable implements Runnable{

//       @Override
//       public void run(){
//          System.out.println("Thread is running:");
//       }
// }

// t1.start() --> JVM ask OS to create a new Thread 
//Thread get stack and pc space
//now it execute by cpu