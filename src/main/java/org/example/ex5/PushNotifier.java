package org.example.ex5;

public class PushNotifier implements Notifier {
    @Override
    public void send(String message) {
        System.out.println("Enviando PUSH: " + message);
    }
}
