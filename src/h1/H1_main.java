package h1;

public class H1_main {
	public static void main(String[] args) {
		
		// Array deklarieren und initialisieren
		int [] myArray = {5,6,7,10};
		// Array wiedergeben
		System.out.print("Vorher: ");
		
		for (int i = 0; i < myArray.length; i++) {
			System.out.print(myArray[i]+ " ");
		}
		System.out.println();
		
		//umdrehen
		int links = 0;
		int rechts = myArray.length -1;
		
		while (links<rechts) {
			int sichern = myArray[links];
			myArray[links] = myArray[rechts];
			myArray[rechts] = sichern;
			//zeiger zur mitte drehen
			links ++;
			rechts --;
		}
		// umgedrehte Version wieder geben
		System.out.print("Nachher: ");
		for (int b = 0; b < myArray.length; b++) {
			System.out.print(myArray[b]+ " ");
	}
		System.out.println();
	}
}
