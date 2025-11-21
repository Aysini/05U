package p3;

public class P3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int [][] a = { {1,2,3}, {4,5,6}, {7,8,9} };
		

		for (int i = 0; i < a.length; i++) {
		    for (int j = 0; j < a[i].length; j++) { //a[i].length das ist ja die länge der ersten zeile also 3, j wird so oft wiederholt bis es bei 3 ankommt dann wird die for schleife wieder von anfang gemacht aber diesmal für die zweite zeile (i=1) , also j=0, j=1, j=2 
		        System.out.print(a[i][j] + " ");
		    }
		    System.out.println();
		}
        //Start: i = 0 a[0] ist {1,2,3}. j = 0 → a[0][0] = 1 → Ausgabe: 1. j = 1 → a[0][1] = 2 → Ausgabe: 2. j = 2 → a[0][2] = 3 → Ausgabe: 3
	//a)
		for (int i = 0; i < a.length; i++) {
		    for (int j = 0; j < a[i].length; j++) {
		        a[i][j] = a[i][j] + 1;  // oder: a[i][j]++;
		    }
		}

		// Matrix ausgeben
		System.out.println("Matrix nach Erhöhung:");
		for (int i = 0; i < a.length; i++) {
		    for (int j = 0; j < a[i].length; j++) {
		        System.out.print(a[i][j] + " ");
		    }
		    System.out.println();
		}
	//b)
		a = new int [][] { {1,2,3}, {4,5,6}, {7,8,9} };
		
		int result; 
		result = 0;
		for (int i = 0; i < a.length; i++) {
		    for (int j = 0; j < a[i].length; j++) { //a[i].length das ist ja die länge der ersten zeile also 3, j wird so oft wiederholt bis es bei 3 ankommt dann wird die for schleife wieder von anfang gemacht aber diesmal für die zweite zeile (i=1) , also j=0, j=1, j=2 
		        
		        result += a[i][j];
		    }
		}
		System.out.println(result);
	//c)
		
	}

}
