public class Bil {
    private String märke;
    private String modell;
    private String registreringsnummer;
    private int årsmodell;
    private int hastighet;

    public Bil(){
        this.märke="Okänd";
        this.modell="Okänd";
        this.registreringsnummer="Okänd";
        this.årsmodell=0;
        this.hastighet=0;
    }
    
    public Bil(String märke, String modell, String registreringsnummer, int årsmodell){
        if (märke==null || märke.trim().isEmpty()) {
            throw new IllegalArgumentException("Fel: Märke får inte vara tomt");
        }
        
        if (modell==null || modell.trim().isEmpty()) {
            throw new IllegalArgumentException("Fel: Modell får inte vara tomt");
        }
        
        if (registreringsnummer==null || registreringsnummer.trim().isEmpty()) {
            throw new IllegalArgumentException("Fel: registreringsnummer får inte vara tomt");
        }
        
        if (årsmodell<1860 || årsmodell>2026) {
            throw new IllegalArgumentException("Fel: Märke får inte vara tomt");
        }
        this.märke=märke;
        this.modell=modell;
        this.registreringsnummer=registreringsnummer;
        this.årsmodell=årsmodell;
        this.hastighet=0;
    }

    public String get_märke(){
        return märke;
    }
    public String get_modell(){
        return modell;
    }
    public String get_registreringsnummer(){
        return registreringsnummer;
    }
    public int get_årsmodel(){
        return årsmodell;
    }
    public int get_hastighet(){
        return hastighet;
    }
    public void set_modell(String modell){
        if (modell==null || modell.trim().isEmpty()) {
            throw new IllegalArgumentException("Fel: Modell får ej vara tom");
        }
        this.modell=modell;
    }

    public void ökaHastighet(int ökning){
        if (ökning<=0) {
            throw new IllegalArgumentException("Fel: Ökning får ej vara negativt eller noll");
        }
        hastighet+=ökning;
    }
    public void bromsa(int minskning){
        if (minskning<=0) {
            throw new IllegalArgumentException("Fel: minskning får ej vara negativt eller noll");
        }
        if (minskning>hastighet) {
            hastighet=0;
        }
        hastighet-=minskning;
    }
    @Override
    public String toString(){
        return "Märke: "+märke+", Modell"+modell+", Reg_nr: "+registreringsnummer+", Årsmodell: "+årsmodell;
    }

    
}
