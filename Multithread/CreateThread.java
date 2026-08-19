public class CreateThread {
    
    public static void main(String[] args){
         
        MyThread t1 = new MyThread();
        t1.start();

    }
}

class MyThread extends Thread{

     @Override
     public void run(){

        // whatever logic is need to perform write it here
        System.out.println("Thread is running");
     }
}
//t1.start() --> JVM ask OS to create a new Thread 
//Thread get stack and pc space
//now it execute by cpu