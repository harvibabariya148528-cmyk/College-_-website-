
import java.util.Scanner;
class all_Pattern_In_One{
	public static void solidRact(int x, int y){
		for(int a = 1; a<=x; a++){
			for(int b =1; b<=y; b++){
				System.out.print(" |*| ");
				}
				System.out.println();
				return;
		}
	}
		
	public static void holloRact(int x1, int y1){
		// outerloo ->for rows
		for(int i = 1; i<=y1; i++){
			
			// inner loop -> for colum
			for(int j = 1; j<=x1; j++){
					if(i==1|| i==y1||j==1||j==x1){
							System.out.print(" * ");
						}
						
						else{
							System.out.print("    ");
							}
				}
				
				System.out.println();
			}
		return;
	}
		
	public static void halfPiramid(int x2 ){
		// outer loop
		for(int i = 1;i<=x2; i++){
			
			//inner loop
			for(int j = 1;j<=i; j++){
				System.out.print(" * ");
				}
				
				System.out.println();
			}
			return;
		}
		
	public static void halfInvertPiramid(int x3){
		// outer loop -> row n to 1
		for(int i = x3; i>=1;i--){
			
			// inner loop
			for( int j=1 ; j<=i ; j++){
				System.out.print(" * ");
				}
				
				System.out.println();
			}
			return;
		}
		
	public static void halfInvertPiramid180Rotate(int x4){
		//outer loop
		for( int i = 1; i<=x4; i++){
			
			// inner loop -> space print
			for( int j = 1; j<=(x4-i); j++){
				System.out.print("    ");
				}
				
				// inner loop -> stare print
				for(int j =1; j<=i; j++){
				System.out.print(" * ");	
					}
					System.out.println();
			}
			return;
		}
		
	public static void floydsTriangle(int x5, int y5 ){
		// outer loop
		for(int i = 1;i<=x5; i++){
			
			//inner loop
			for(int j = 1;j<=i; j++){
				System.out.print(y5+" ");
				y5++;
				}
				System.out.println();
			}
		return;
		}
		
	public static void butterFlyPattern(int x6){
		// upper half
		
			for(int i = 1; i<=x6 ;i++){
			
			// first part
			for(int j = 1; j<=i; j++){
				System.out.print("*");
				}
				
			// spase
				int space1 = 2*(x6-i);
				for(int j = 1; j<=space1; j++){
					System.out.print("  ");
					}
					
					for(int j = 1; j<=i;j++){
						System.out.print("*");
						}
				System.out.println();
			}
			
		// lower half
			
			for(int i = x6; i>=1;i--){
				
			
			// first part
			for(int j = 1; j<=i; j++){
				System.out.print("*");
				}
				
			// spase
				int space1 = 2*(x6-i);
				for(int j = 1; j<=space1; j++){
					System.out.print("  ");
					}
					
				// second part
				for(int j = 1; j<=i; j++){
					System.out.print("*");
					}
				
				System.out.println();
			}
			return;
		}
		
	public static void dimondPattern(int x7){
			// upper part
				for(int i = 1; i<=x7 ;i++){
				
				// space
					for(int j = 1; j<=(x7-i); j++){
						System.out.print("  ");
						}
						
				// star ( first)
					for(int j = 1; j<=((2*i)-1); j++){
						System.out.print("*");
						}
						
					System.out.println();
				}
				
				
				
			// Lower part
				for(int i = x7; i>=1 ;i--){
				
				// space
					for(int j = 1; j<=(x7-i); j++){
						System.out.print("  ");
						}
						
				// star ( first)
					for(int j = 1; j<=((2*i)-1); j++){
						System.out.print("*");
						}
						
					System.out.println();
				}
		return;
		}
		public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("( 1 )	Print the solid ractangle");
		System.out.println();
		System.out.println("( 2 )	Print the Hollo ractangle ");
		System.out.println();
		System.out.println("( 3 )	Print the Half piramid ");
		System.out.println();
		System.out.println("( 4 )	Print the Half Inverted piramid ");
		System.out.println();
		System.out.println("( 5 )	Print the Half Inverted piramid{180* roteted}");
		System.out.println();
		System.out.println("( 6 )	Print the Floyd's triangle");
		System.out.println();
		System.out.println("( 7 )	Print the Butterfly pattern");
		System.out.println();
		System.out.println("( 8 )	Print the Dimond pattern");
		System.out.println();
		System.out.println("Enter the number which want you draw a pattern");
			System.out.println();
			int a= sc.nextInt();
			switch(a){
				case 1:
					System.out.println("Enter the length of rectangle");
					int x = sc.nextInt();	
					System.out.println("Enter the length of rectangle");
					int y = sc.nextInt();
					solidRact(x,y);
				break;

				case 2:
					System.out.println("Enter the length of rectangle");
					int x1 = sc.nextInt();	
						System.out.println("Enter the length of rectangle");
					int y1 = sc.nextInt();
					holloRact(x1,y1);
				break;

				case 3:
					System.out.println("Enter the side of piramid");
					int x2 = sc.nextInt();
					halfPiramid(x2);
				break;

				case 4:
					System.out.println("Enter the side of piramid");
					int x3 = sc.nextInt();
					 halfInvertPiramid(x3);
				break;

				case 5:
					System.out.println("Enter the side of piramid");
					int x4 = sc.nextInt();
					halfInvertPiramid180Rotate(x4);
				break;

				case 6:
					System.out.println("Enter the side of piramid");
					int x5 = sc.nextInt();
					int y5 = 1;
					floydsTriangle(x5,y5);
				break;

				case 7:
					System.out.println("Enter the length of  the one wing");
					int x6 = sc.nextInt();
					butterFlyPattern(x6);
				break;

				case 8:
					System.out.println("Enter the length base of dimond");
					int x7 = sc.nextInt();
					dimondPattern(x7);
				break;
				
				case 9:
					System.out.println("This number is not in list");
				}
		}
	}