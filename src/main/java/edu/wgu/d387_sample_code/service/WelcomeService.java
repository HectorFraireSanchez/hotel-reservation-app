package edu.wgu.d387_sample_code.service;

import org.springframework.stereotype.Service;
import java.util.Locale;
import java.util.ResourceBundle;

@Service
public class WelcomeService {

    public String[] getWelcomeMessages() throws InterruptedException {
        String[] welcomeMessages = new String[2];

        Thread enThread = new Thread(() -> {
            ResourceBundle bundle = ResourceBundle.getBundle("welcome", new Locale("en", "CA"));
            welcomeMessages[0] = bundle.getString("welcome");
        });

        Thread frThread = new Thread(() -> {
            ResourceBundle bundle = ResourceBundle.getBundle("welcome", new Locale("fr", "CA"));
            welcomeMessages[1] = bundle.getString("welcome");
        });

        enThread.start();
        frThread.start();

        enThread.join();
        frThread.join();

        return welcomeMessages;
    }
}