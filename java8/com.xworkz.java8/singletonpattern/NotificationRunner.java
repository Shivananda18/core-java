package singletonpattern;

public class NotificationRunner {

    public static void main(String[] args) {

        NotificationConfig notificationConfig= NotificationConfig.getInstance();

        NotificationConfig notificationConfig1= NotificationConfig.getInstance();

        NotificationConfig notificationConfig2= NotificationConfig.getInstance();

notificationConfig1.sendNotification();

        System.out.println(notificationConfig==notificationConfig2);
    }
}
