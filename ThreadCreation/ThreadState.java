package ThreadCreation;

class Person{
    synchronized void testmethod(){
        //Sleeping both t1 and t2 thread
        try{Thread.sleep(5000);}catch(InterruptedException e){}
    } 
}
class TestThreadState{
    public static void main(String[] args){
        //THis willl be obj lockand will be used in sync method for monitor lock
        Person p = new Person();
        Thread t1 = new Thread(()->{p.testmethod();});
        Thread t2 = new Thread(()->{p.testmethod();});

        t1.start();
        t2.start();
        System.out.println("t1: "+t1.getState());
        System.out.println("t2: "+t2.getState());
        //Make Main thread to sleep and let t1 to sleep and t2 to be blocked 
        //without this both will not show true state
        try{Thread.sleep(100);}catch(InterruptedException  e){}
        
        System.out.println("t1: "+t1.getState());
        System.out.println("t2: "+t2.getState());
    }
}