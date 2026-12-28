/*import java.util.*;
class Demo{
	public static void main(String[] args){
		int[] ar = {120,10,2,100,89,6,30};
		
		for(int j=ar.length-1; j>0; j--){
			for(int i=0; i<ar.length-1; i++){
				if(ar[i]>ar[i+1]){
					int temp=ar[i];
					ar[i]=ar[i+1];
					ar[i+1]=temp;
				}
			}
		}
		System.out.print(Arrays.toString(ar));
	}
}*/

/*import java.util.*;
class Demo{
	public static void main(String[] args){
		int[] ar = {120,10,2,100,89,6,30};

		for(int j=0; j<ar.length-1; j++){
			
			int min = j;
			
			for(int i=j; i<ar.length; i++){	
				if(ar[min] > ar[i]){
					min = i;
				}
			}
			int temp = ar[j];
			ar[j] = ar[min];
			ar[min] = temp;
		}
		
		System.out.println(Arrays.toString(ar));
	}
}*/




//==============TwoDArrays=================


class Demo{
	public static void main(String[] args){
		int[][] twoD;
		twoD = new int[4][3];
		
		for(int i=0; i<twoD[0].length; i++){
			System.out.print(twoD[0][i] + "\t");
		}
		System.out.println();
		
		System.out.print(twoD[1][0] + "\t");
		System.out.print(twoD[1][1] + "\t");
		System.out.print(twoD[1][2] + "\t");
		
		System.out.println();
		
		System.out.print(twoD[2][0] + "\t");
		System.out.print(twoD[2][1] + "\t");
		System.out.print(twoD[2][2] + "\t");
		
		System.out.println();
		
		System.out.print(twoD[3][0] + "\t");
		System.out.print(twoD[3][1] + "\t");
		System.out.print(twoD[3][2] + "\t");
	}
}
