package pertemuan6;

class TugasThread extends Thread {
    private String namaThread;

    public TugasThread(String namaThread) {
        this.namaThread = namaThread;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(namaThread + " sedang berjalan - langkah " + i);
        }
    }
}

public class ThreadTurunan {
    public static void main(String[] args) {
        TugasThread t1 = new TugasThread("Thread-Anak");
        t1.start();
    }
}