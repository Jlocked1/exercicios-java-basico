public class RelogioBRL extends Relogio {

    @Override
    public void recebeRelogio(Relogio usa) {

        if(usa.getHora() == 12 && usa.getPeriod().equals("PM")) {
            setHora(12);
        } else if(usa.getHora() == 12 && usa.getPeriod().equals("AM")) {
            setHora(0);
        } else if(usa.getPeriod().equals("PM")) {
            setHora(usa.getHora()+12);
        } else {
            setHora(usa.getHora());
        }

        setMinuto(usa.getMinuto());
        setSegundo(usa.getSegundo());
    }
}
