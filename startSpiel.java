import java.util.Scanner;
public class startSpiel {
  
  public static void main(String[] args) {
    Spieler spieler1 = new Spieler("Spieler 1", 'x');
    Spieler spieler2 = new Spieler("Spieler 2", 'O');
    Spieler aktuellerSpieler = spieler1;
    
    Spielfeld spielfeld = new Spielfeld();
    
    Scanner scanner = new Scanner(System.in);
    boolean unentschieden = true;
    
    while (true){
      spielfeld.zeigeSpielfeld();
      System.out.print(aktuellerSpieler.getName() + ", wähle als erstes die Spalte:   ");
      int y = scanner.nextInt()-1;
      System.out.print("Wähle jetzt die Zeile:                  ");
      int x = scanner.nextInt()-1;
      
      if (!spielfeld.setzeSymbol(x, y, aktuellerSpieler.getSymbol())) {
        System.out.println("Ungültiger Zug, versuche es erneut!");
        continue;
      }
      
      if (spielfeld.pruefeVerlust(aktuellerSpieler.getSymbol())) {
        spielfeld.zeigeSpielfeld();
        System.out.println(aktuellerSpieler.getName() + " hat verloren!");
        unentschieden = false;
        break;
      }
      
      if (aktuellerSpieler == spieler1){
        aktuellerSpieler = spieler2;
      }else {
         aktuellerSpieler = spieler1;
      } 
    } 
    
    if (unentschieden) {
      System.out.println("Das Spiel endet mit einem unentschieden!");
    } 
  } 

} 
