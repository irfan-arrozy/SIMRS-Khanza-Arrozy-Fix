package fungsi;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class TTSQueue {

    private static final BlockingQueue<TTSData> queue =
            new LinkedBlockingQueue<>();

    static {

        Thread worker = new Thread(() -> {

            while (true) {

                try {

                    TTSData data = queue.take();

                    TTSPlayer.play(data);

                } catch (Exception ex) {

                    ex.printStackTrace();

                }

            }

        });

        worker.setDaemon(true);
        worker.start();

    }

    public static void enqueue(TTSData data){

        queue.offer(data);

    }

}