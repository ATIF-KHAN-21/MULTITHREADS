public class SetNameThred {
    
    public static void main(String[] args){

     Thread t1 = new Thread(()->{

          System.out.println(Thread.currentThread().getName());
 
     }); 
     t1.setName("worker_1");
     
     t1.start();
    }
}
