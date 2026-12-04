package com.botwrecompandroid;

import android.app.Application;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
public class App extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() {
            @Override
            public void uncaughtException(Thread thread, Throwable e) {
                try {
                    File dir = getExternalFilesDir(null);
                    if (dir != null) {
                        if (!dir.exists()) dir.mkdirs();
                        File file = new File(dir, "crash_log.txt");
                        PrintWriter writer = new PrintWriter(new FileWriter(file));
                        e.printStackTrace(writer);
                        writer.close();
                    }
                } catch (Exception ex) {}
                System.exit(1);
            }
        });
    }
}