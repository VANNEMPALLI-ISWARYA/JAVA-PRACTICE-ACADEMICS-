class mythread extends Thread {
    public void run() {
        for (int i = 0; i < 7; i++) {
            try {
                System.out.println(Thread.currentThread().getName() + i);
                Thread.sleep(1000);
            } catch (Exception e) {
                e.getMessage();

            }

        }
    }

    public static void main(String[] args) {
        mythread o = new mythread();
        Thread t1 = new Thread(o);
        Thread t2 = new Thread(o);

        t1.start();
        t2.start();

    }
}