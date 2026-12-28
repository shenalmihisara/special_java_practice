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
		twoD = new int[][]{{1,2,3,16},{4,5,6,15},{7,8,9,14},{10,11,12,13},{101,102,103,104}};
		
		for(int i=0; i<twoD[0].length; i++){
			System.out.print(twoD[0][i] + "\t");
		}
		System.out.println();
		
		for(int i=0; i<twoD[1].length; i++){
			System.out.print(twoD[1][i] + "\t");
		}
		
		System.out.println();
		
		for(int i=0; i<twoD[2].length; i++){
			System.out.print(twoD[2][i] + "\t");
		}
		
		System.out.println();
		
		for(int i=0; i<twoD[3].length; i++){
			System.out.print(twoD[3][i] + "\t");
		}
		
		System.out.println();
		
		for(int i=0; i<twoD[4].length; i++){
			System.out.print(twoD[4][i] + "\t");
		}
	}
}
