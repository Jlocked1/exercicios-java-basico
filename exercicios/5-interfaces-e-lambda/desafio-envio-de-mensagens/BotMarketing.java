public record BotMarketing() implements SendMarketing {
    @Override
    public void sendSMS() {
        System.out.println("Enviando mensagem de marketing via SMS");
    }

    @Override
    public void sendEmail() {
        System.out.println("Enviando mensagem de marketing via Email");
    }

    @Override
    public void sendSocialMedias() {
        System.out.println("Enviando mensagem de marketing via Redes Sociais");
    }

    @Override
    public void sendWhatsapp() {
        System.out.println("Enviando mensagem de marketing via Whatsapp");
    }
}
