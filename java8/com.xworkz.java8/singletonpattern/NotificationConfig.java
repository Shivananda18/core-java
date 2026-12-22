package singletonpattern;

public class NotificationConfig {

        // Step 1: Create a private static instance
        private static NotificationConfig instance;

        // Step 2: Make constructor private
     private    NotificationConfig() {
            System.out.println("NotificationConfig object created");
        }

        // Step 3: Provide a public static method
        public static NotificationConfig getInstance() {

            if (instance == null) {
                instance = new NotificationConfig();
            }

            return instance;
        }

        public void sendNotification() {
            System.out.println("Notification service is running");
        }
    }

