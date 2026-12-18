public class RelogioUSA extends Relogio {

    @Override
    public void recebeRelogio(Relogio brl) {
        if (brl.getHora() >= 13 && brl.getHora() <= 23) {
            setHora(brl.getHora()-12);
            setPeriod("PM");
        } else if (brl.getHora() == 0) {
            setHora(12);
            setPeriod("AM");
        } else if (brl.getHora() == 12) {
            setHora(brl.getHora());
            setPeriod("PM");
        } else {
            setHora(brl.getHora());
            setPeriod("AM");
        }

        setMinuto(brl.getMinuto());
        setSegundo(brl.getSegundo());
    }

    @Override
    public String formatar() {
        return super.formatar() + " " + getPeriod();
    }
}
