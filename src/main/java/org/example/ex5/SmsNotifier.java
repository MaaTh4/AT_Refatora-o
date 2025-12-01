package org.example.ex5;


public class SmsNotifier implements Notifier {
    @Override
    public void send(String message) {
        System.out.println("Enviando SMS: " + message);
    }
}

