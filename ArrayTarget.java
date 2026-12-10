import java.util.Scanner;
class ArrayTarget{
    public static void main(string[] args){
        Scanner scn = new scanner(System.in);
        int size = sc.nextInt();
        int a[] = new int[size];
        for(int i = 0; i , arr.length)
            a[i] = sc.nextInt();
        int target = sc.nextInt();
        for(int i=0;i<size;i++) //i=0<4
        {
            for (int j=0;j<size;j++) //j=0<4
            {
                if(a[i]+a[j]==target) //2+7=9
                System.out.println("["+i+" "+j"]");
            }
        }
        sc.close
    } 
}
    
