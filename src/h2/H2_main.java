package h2;

public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		        // Deklaration und Initialisierung der Variablen
		        int n = 299;
		        int digits = 0;
		        int[] a = new int[9]; // Array mit 9 Zellen, automatisch mit 0 vorbelegt
		        
		        // Sonderfall: n ist 0
		        if (n == 0) {
		            digits = 1;
		            a[8] = 0; // letzte Stelle bleibt 0
		        } else {
		            // Ziffern zählen und ins Array eintragen
		            int temp = n;
		            int index = 8; // Start bei der letzten Position (Index 8)
		            
		            while (temp > 0) {
		                int ziffer = temp % 10;  // letzte Ziffer extrahieren
		                a[index] = ziffer;       // Ziffer ins Array speichern
		                temp = temp / 10;        // letzte Ziffer entfernen
		                digits++;                // Ziffernzähler erhöhen
		                index--;                 // eine Position nach links
		            }
		        }
		        
		        // Ausgabe zur Überprüfung
		        System.out.println("n = " + n);
		        System.out.println("Anzahl Ziffern: " + digits);
		        System.out.print("Array a: ");
		        for (int i = 0; i < a.length; i++) {
		            System.out.print(a[i] + " ");
		        }
		    
		
		
	}

}
