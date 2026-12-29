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


/*class Demo{
	public static void main(String[] args){
		int[][] twoD;
		twoD = new int[][]{{1,2,3,16},{4,5,6,15},{7,8,9,14},{10,11,12,13},{101,102,103,104}};
		
		for(int j=0; j<twoD.length; j++){
			for(int i=0; i<twoD[j].length; i++){
				System.out.print(twoD[j][i] + "\t");
			}
			System.out.println();
		}
	}
}*/



//================Task================================

/*import java.util.*;
class Demo{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		
		System.out.print("Enter number of Students : ");
		int Snum = input.nextInt();
		input.nextLine();
		
		int StudentAr[][] = new int[Snum][];
		
		String nameArray[] = new String[Snum];
		
		for(int i=0; i<StudentAr.length; i++){
			System.out.print("Input Student name : ");
			String name = input.nextLine();
			nameArray[i] = name;
			
			System.out.print("input number of subject for " + nameArray[i] + " : ");
			int SubjectCount = input.nextInt();
			input.nextLine();
			StudentAr[i] = new int[SubjectCount];
		}
		
		Random r = new Random();
		for(int i=0; i<StudentAr.length; i++){
			for(int j=0; j<StudentAr[i].length; j++){
				StudentAr[i][j] = r.nextInt(100);
			}
		}
		
		for(int i=0; i<nameArray.length; i++){
			System.out.print(nameArray[i] + " : ");
			for(int j=0; j<StudentAr[i].length; j++){
				System.out.print(StudentAr[i][j] + "\t");
			}
			System.out.println();
		}
		
	}
}*/



//================Task 2================================


class Demo{
	public static void main(String[] args){
		int[][] marks=new int[][]{
			{65,76,87,89,42,56},
			{23,43,54,65,67,78},
			{65,46,78,73},
			{98,89,87},
			{78,89,87,90,88}
		};

		double[] avg = new double[marks.length];
		for(int i=0; i<marks.length; i++){
			int total=0;
			for(int j=0; j<marks[i].length; j++){
				total += marks[i][j];
			}
			avg[i] = total/marks.length;
		}
		
		for(int i=0; i<marks.length; i++){
			System.out.print(avg[i] + "\t");
			for(int j=0; j<marks[i].length; j++){
				System.out.print(marks[i][j] + "\t");
			}
			System.out.println();
		}
	}
}
