public class ThreadsMethods {
    
    public static void main (String[] args) throws InterruptedException
    {   
        Thread t1 = new Thread(()->{
          try{
              Thread.sleep(2000);
          }catch(InterruptedException e) {}
           
        });
       System.out.println(t1.isAlive());
       t1.start();
       System.out.println(t1.isAlive());
    
       try{
          
          Thread.sleep(3000);
       }catch(InterruptedException e){}

         System.out.println(t1.isAlive());

     }
}


//Runnable -> TIME_WAITED ->Runnable

   // try{

        //     Thread.sleep(2000);  // it not releas lock

        // }
        // catch(InterruptedException e){}
        //   System.out.println("Main Thread end");
     

     //Join
    //Main thread in Waiting stage
    //t1 thread in running->terminate
    //main -> wait->runnable

    //    t1.start();

    //   Thread.sleep(2000);
    //   t1.interrupt();  // by default false

    //   t1.join(); //let  the t1 run first


    //yeild Mrthod -> I want t give my cpu time who has same priority
    // but Os REJECT because time is in OS hand

    //interrupt()-> stop the thread by sending signal
    //grasfull stop the thread
    //You can run long running task
    ///interrupt -> return flage value (t/f);
    //isInterrupt -> return flage value(T/F) but also reset to false

           // try{
            //     Thread.sleep(2000);
            // }catch(InterruptedException e){}
            //  System.out.println("Thread-0 start:");
        // while(!Thread.currentThread().isInterrupted()){
        //         System.out.println("Running:");
        //     }

    //isAlive() ->betwwen start and terminate

    // currentThread() -> provide reference 