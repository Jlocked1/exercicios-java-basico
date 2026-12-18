public class Main {

    public static void main(String[] args) {
        BotMarketing bot = new BotMarketing();

        bot.sendSMS();
        bot.sendEmail();
        bot.sendSocialMedias();
        bot.sendWhatsapp();
    }
}
