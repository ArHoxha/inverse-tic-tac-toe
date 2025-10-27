
public class Spielfeld {  
  private char[][] felder;                                    // 2D-Array für das Spielfeld    
  public Spielfeld(){                                        // Konstruktor
    felder = new char[4][4];                                 // Initialisiere das 4x4-Spielfeld
    feld();
  }
  
  public void feld(){                                        // Setze alle Felder mit '-'    
    for (int i = 0; i < 4; i++) {
      for (int j = 0; j < 4; j++) {
        felder[i][j] = '-';
      } 
    } 
  } 
  
    public void zeigeSpielfeld() {
    for (int i = 0; i < 4; i++ ) {
      for (int j = 0; j < 4; j++ ) {
        System.out.print(felder[i][j]+" ");        
      } 
      System.out.println();
    }
  }  
   
    public boolean setzeSymbol(int x, int y, char symbol) {
        if (x >= 0 && x < 4 && y >= 0 && y < 4 && felder[x][y] == '-') {
      felder[x][y] = symbol;
      return true;
    }
    return false;
   } 
  
  public boolean pruefeVerlust(char symbol) {
    // Zeilen prüfen
    for (int i = 0; i < felder.length; i++) {
        for (int j = 0; j <= felder[i].length - 3; j++) {
            if (felder[i][j] == symbol && felder[i][j + 1] == symbol && felder[i][j + 2] == symbol) {
                return true;
            }
        }
    }

    // Spalten prüfen
    for (int j = 0; j < felder[0].length; j++) {
        for (int i = 0; i <= felder.length - 3; i++) {
            if (felder[i][j] == symbol && felder[i + 1][j] == symbol && felder[i + 2][j] == symbol) {
                return true;
            }
        }
    }

    // Hauptdiagonale prüfen
    for (int i = 0; i <= felder.length - 3; i++) {
        for (int j = 0; j <= felder[i].length - 3; j++) {
            if (felder[i][j] == symbol && felder[i + 1][j + 1] == symbol && felder[i + 2][j + 2] == symbol) {
                return true;
            }
        }
    }

    // Nebendiagonale prüfen
    for (int i = 0; i <= felder.length - 3; i++) {
        for (int j = 2; j < felder[i].length; j++) {
            if (felder[i][j] == symbol && felder[i + 1][j - 1] == symbol && felder[i + 2][j - 2] == symbol) {
                return true;
            }
        }
    }
    return false;
}
} 
