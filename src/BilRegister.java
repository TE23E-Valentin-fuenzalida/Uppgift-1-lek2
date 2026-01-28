import java.util.ArrayList;

public class BilRegister {
    ArrayList<Bil> bilar;

    public BilRegister() {
        bilar = new ArrayList();
    }

    public Bil  hittabil(String registreringsnummer) {

        for (Bil bil : bilar) {
            if (bil.get_registreringsnummer().equals(registreringsnummer)) {
                return bil;
            }
        }
        return null;
    }
    
    public void läggTillBil(Bil bil){
        if (hittabil(bil.get_registreringsnummer()) == null) {
            bilar.add(bil);
        }
        else throw new IllegalArgumentException("Fel: bilen finns redan");
    }

    public void taBortBil(String registreringsnummer){
        Bil bil = hittabil(registreringsnummer);
        if (bil!=null) {
            bilar.remove(bil);
            }
        else throw new IllegalArgumentException("Fel: bilen finns redan");
    }

    @Override
    public String toString(){
        String sträng = "";
        for (Bil bil : bilar) {
            sträng+= bil+"\n";
        }
        return sträng;
    }

}