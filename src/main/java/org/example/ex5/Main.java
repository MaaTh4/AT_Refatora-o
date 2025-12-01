package org.example.ex5;

public class Main {
    public static void main(String[] args) {

        NotificationService emailService =
                new NotificationService(new EmailNotifier());

        NotificationService smsService =
                new NotificationService(new SmsNotifier());

        NotificationService pushService =
                new NotificationService(new PushNotifier());

        emailService.notifyUser("Bem-vindo!");
        smsService.notifyUser("Seu código é 1234");
        pushService.notifyUser("Você recebeu uma nova notificação" );
    }
}

