package com.ingo;
//import java.sql.SQLOutput;
import java.util.Scanner;
public class test {
public static void main(String [] args){
//
////        Scanner sc =new Scanner(System.in);
////
//////        test object=new test();
////        System.out.println("enter your marks:");
////       int marks=sc.nextInt();
////       if(marks>=40){
////           System.out.println("PASS");
////       }
////       else{
////           System.out.println("failed");
////       }
////       if(marks>=40&&marks<=70){
////           System.out.println("GRADE:C");
////       }
////       else if(marks>70&&marks<=90){
////           System.out.println("GRADE:B");
////       } else if (marks>90) {
////           System.out.println("GRADE:A");
////
////       }
////       else{
////           System.out.println("GRADE:D");
////       }
////
////        System.out.println("enter your choice:");
////        int choice =sc.nextInt();
////       switch(choice) {
////           case 1:
////               System.out.println("DISPLAY RESULT");
////               break;
////
////           case 2:
////               System.out.println("DISPLAY GRADE");
////               break;
////           case 3:
////               System.out.println("both");
////               break;
////           default:
////               System.out.println("invalid choice");
////       }
////        sc.close();
//        Scanner sc= new Scanner(System.in);
//        System.out.println("Enter number of customers:");
//        int m =sc.nextInt();
//        System.out.println("Enter number of accounts per customer:");
//        int n =sc.nextInt();
//
//        int [][]accounts=new int [m][n];
//       for(int i=0; i<m; i++){
//           for(int j=0;j<n;j++){
//               System.out.println("enter amounts:");
//               accounts[i][j]=sc.nextInt();
//           }
//
//       }
//       int maxwealth=0;
//       for(int i=0; i<m;i++){
//           int sum =0;
//           for(int j=0;j<n; j++){
//              sum+=accounts[i][j];
//
//           }
//            maxwealth=Math.max(sum, maxwealth);
//           System.out.println("customer  "+i + "and"+"wealth"+" is =" +sum);
//       }
//        System.out.println("max wealth is ="+maxwealth +"of customer=");
//       sc.close();




    Scanner sc =new Scanner(System.in);
    System.out.println("enter size of array :");
    int n=sc.nextInt();
    System.out.println("enter elements of array :");
    int []nums=new int[n];
    for(int i=0; i<n; i++){
        nums[i]=sc.nextInt();
    }
    System.out.println("enter target :");
     int target =sc.nextInt();
    for(int i=0; i<n;i++){
        for(int j=i+1; j<n;j++){
            if(nums[i]+nums[j]==target) {
                System.out.println("targeted indexes is  +( " +i+","+j+")");
            }
        }

    }
  }
}

