 void main() {
     
     BilRegister register = new BilRegister();
     
     register.läggTillBil(new Bil("Volvo", "XC90", "ABC123", 2019));
     register.läggTillBil(new Bil("Saab", "9.5", "XYZ789", 2010));
     register.läggTillBil(new Bil("Tesla", "Modell Y", "DEF456", 2023));
     
     IO.println("alla bilar i registret");
     IO.println(register.toString());
     
     register.taBortBil("XYZ789");
     IO.println("\nEfter att ha tagit bort en bil");
     IO.println(register.toString());
     
     Bil bil = register.hittabil("DEF456");
     IO.println("\nHittad bil: "+bil);

     try {
        register.läggTillBil(new Bil("Volvo", "XC90", "ABC123", 2019));
     } catch (IllegalArgumentException e) {
        IO.println("\nFel: "+e.getMessage());
     }
     
     
     /* Bil bil = new Bil("Volvo", "XC90", "ABC123", 2019);
     IO.println(bil.toString());

    bil.ökaHastighet(50);
    IO.println("Efter ökning: "+bil.get_hastighet());
    
    bil.bromsa(20);
    IO.println("Efter bromsning: "+bil.get_hastighet());

    try {
        bil.ökaHastighet(-10);
    } catch (IllegalArgumentException e) {
        IO.println("Fel: "+e.getMessage());
    }
    try {
        Bil bil2 = new Bil("´", "volvo", "245",0);
    } catch (IllegalArgumentException e) {
        IO.println("Fel när bil2 skapades: "+e.getMessage());
    }
 */
}
