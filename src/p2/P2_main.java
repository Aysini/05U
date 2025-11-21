package p2;

public class P2_main {
	public static void main(String[] args) {
		
		int[] numbers =  {4,2,3,4,1};
		
		int max = 0;
		int minIndex = 0;
		
		 // Schritt 1: max auf den ersten Wert im Array setzen
        max = numbers[0]; //Nimm den Wert an Position 0 aus dem Array" In unserem Beispiel ist numbers[0] = 4
        minIndex = 0; //Wir setzen auch minIndex auf 0, weil momentan das erste Element (an Index 0) unser Maximum ist
        
        // Schritt 2: das Array ab Index 1 durchlaufen
        for (int i = 1; i < numbers.length; i++) { //Wir starten bei Index 1 (nicht 0, weil Index 0 schon in max steht!) ,ist 5, also läuft die Schleife während i = 1, 2, 3, 4
            if (numbers[i] > max) { //Prüfe: Ist der aktuelle Wert (numbers[i]) größer als unser bisheriges Maximum (max)?
                max = numbers[i]; //Wenn ja: Dann haben wir ein neues Maximum gefunden!Speichere diesen neuen größten Wert in max, wenn nein dann wieder hoch, sodass alle werte getestet werden bis das maximum gefundne wird, wenn keins gefundne wird heißt es unser startwert also an stelle 0 ist schon das Größte
                minIndex = i; //Gleichzeitig merken wir uns, wo (an welchem Index) wir dieses neue Maximum gefunden haben
            } // danach wird i++ also einmal größer
        }
        
        // Ausgabe
        System.out.println("Max: " + max);
        System.out.println("MinIndex: " + minIndex);
		        
    }
}
