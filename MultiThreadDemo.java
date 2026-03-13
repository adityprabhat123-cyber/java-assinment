class NumberThread implements Runnable {

    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Number: " + i);
        }
    }
}

class AlphabetThread implements Runnable {

    @Override
    public void run() {
        for (char c = 'A'; c <= 'J'; c++) {
            System.out.println("Alphabet: " + c);
        }
    }
}

public class MultiThreadDemo {

    public static void main(String[] args) {

        Thread t1 = new Thread(new NumberThread());
        Thread t2 = new Thread(new AlphabetThread());

        t1.start();
        t2.start();
    }
}
