package fungsi;

import java.io.File;
import java.io.FileWriter;

public class TTS {

    public static void speak(String text) {

        try {

            File appDir = new File(System.getProperty("user.dir"));
            File piperDir = new File(appDir, "piper");

            FileWriter fw = new FileWriter(new File(piperDir, "text.txt"));
            fw.write(text);
            fw.close();

            ProcessBuilder pb = new ProcessBuilder(
                    new File(piperDir, "tts.bat").getAbsolutePath()
            );

            pb.directory(piperDir);
            pb.start();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}