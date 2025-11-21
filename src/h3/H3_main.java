package h3;

public class H3_main {
	
	    public static void main(String[] args) {
	        // Deklaration und Initialisierung des 2D-Arrays
	        int[][] einheiten = {
	            {50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1},
	            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}
	        };
	        
	        // Beliebiger Geldbetrag in Cent
	        int input = 6279;
	        
	        // Gieriger Algorithmus: Zerlege in möglichst wenige Scheine/Münzen
	        int restbetrag = input;
	        
	        for (int i = 0; i < 15; i++) {
	            // Wie oft passt die aktuelle Einheit in den Restbetrag?
	            einheiten[1][i] = restbetrag / einheiten[0][i];
	            // Berechne den neuen Restbetrag
	            restbetrag = restbetrag % einheiten[0][i];
	        }
	        
	        // Ausgabe zur Überprüfung
	        System.out.println("Eingabe: " + input + " Cent");
	        System.out.println();
	        System.out.println("Zerlegung:");
	        for (int i = 0; i < 15; i++) {
	            if (einheiten[1][i] > 0) {
	                System.out.println(einheiten[1][i] + " x " + einheiten[0][i] + " Cent");
	            }
	        }
	        
	        // Array-Ausgabe wie im Beispiel
	        System.out.println();
	        System.out.print("Zeile 1: ");
	        for (int i = 0; i < 15; i++) {
	            System.out.print(einheiten[0][i] + " ");
	        }
	        System.out.println();
	        System.out.print("Zeile 2: ");
	        for (int i = 0; i < 15; i++) {
	            System.out.print(einheiten[1][i] + " ");
	        }
	    
	}
}
