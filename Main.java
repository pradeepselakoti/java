import java.util.Scanner;

class Main{

  public static void  main(String [] ar){
    Scanner s = new Scanner(System.in);

    System.out.println("Enter the size of array.");
    int n = s.nextInt();
    
    int arr [] = new int[n];

    int sum=0;

    System.out.println("Enter the number");
    for(int i=0;i<n;i++){
      arr[i] = s.nextInt();
    }

    System.out.println("The sum is :");
    for(int i=0;i<n;i++){
      sum = sum+arr[i];
    }

    System.out.println(sum);
  } 
}