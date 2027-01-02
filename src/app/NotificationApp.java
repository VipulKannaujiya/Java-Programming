package app;

interface Notification {
    public void sendNotification(String msg);
}

class Email implements Notification {
    String emailId;

    Email(String emailId) {
        this.emailId = emailId;
    }

    public String getEmailId() {
        return emailId;
    }

    @Override
    public void sendNotification(String msg) {
        System.out.println("Email : " + getEmailId());
        System.out.println("Message : " + msg);
    }
}

class SMS implements Notification {
    int phoneNumber;

    SMS(int phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }

    @Override
    public void sendNotification(String msg) {
        System.out.println("Sender Number : " + getPhoneNumber());
        System.out.println("Message : " + msg);
    }
}

class Whatsapp implements Notification {
    int phoneNumber;

    Whatsapp(int phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }

    @Override
    public void sendNotification(String msg) {
        System.out.println("Phone Number : " + getPhoneNumber());
        System.out.println("Message : " + msg);
    }
}

class NotificationApp {
    public static void main(String[] args) {
        Notification[] list = {
            new Email("vipulkannaujiya@gmail.com"),
            new SMS(1234567890),
            new Whatsapp(1234567898)
        };

        String[] msg = {
            "Hi Vipul, Kaise ho??",
            "Mujhe aapse business ke regarding kuch baat karni hai..",
            "Congratulation BOSS, Aapke 2027 ki networth 10M $ hai."
        };

        for (int i = 0; i < list.length; i++) {
            list[i].sendNotification(msg[i]);
            System.out.println("--------------------------------");
        }
    }
}