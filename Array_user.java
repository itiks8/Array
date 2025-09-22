package array;

import java.util.Scanner;

public class Array_user
{
    public static void main(String[] args) {
        Scanner obj= new Scanner(System.in);
        System.out.println("enter size");
        int size= obj.nextInt();
                int arr[]= new int[size];
        System.out.println("enter elements:");
        int i;
        for(i=0;i<size;i++)
        {
            arr[i]= obj.nextInt();
        }
        System.out.println("elements are:");
        for(i=0;i<arr.length;i++)
        {
            System.out.println(arr[i]);
        }
    }
}
