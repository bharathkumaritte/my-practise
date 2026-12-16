package threads;

class MyThread extends Thread {

    public void run() {
        // overrraiding the run methods
        for (int i = 0; i < 5; i++) {
            System.out.println(Thread.currentThread().getName() + "=" + i); // for knowing which thread ececuting
        }
    }
}

class MyRunnable implements Runnable {

    @Override
    public void run() {
        System.out.println(
            "welcome  thread concept\n  current thread name is" + Thread.currentThread().getName()
        );
    }
}

public class ThreadDemo {

    public static void main(String[] args) throws InterruptedException {
        /*	MyThread t1=new MyThread();
		MyThread t2=new  MyThread();
		t1.setName("first");// naming  thethread
		t2.setName("second");// by having mul thread on same task the  output diff for every time
		//System.out.println(t1.getState());
		t1.start();// to start thread
		//t1.start();---> here we cant have 2 time samethread starting 
		t2.start();
		//System.out.println(t1.getState());
		//t1.run();
		//System.out.println(Thread.currentThread().getName());
	}
*/
        MyRunnable t1 = new MyRunnable();
        MyRunnable t2 = new MyRunnable();
        Thread t = new Thread(t1, "ram");
        Thread d = new Thread(t2, "sam");
        t.start();
        t.sleep(1000);
        d.start();
    }
}
