package Array;

import java.util.Scanner;

public class Arrayss {
    Scanner sacnner=new Scanner(System.in);
    public void traversal(int [] a){
        for (int i=0;i<a.length;i++)
            System.out.println("index["+i+"]="+a[i]);
    }
    public void reverse_traversal(int [] a){
    for (int i= a.length-1;i>=0;i--)
            System.out.println("index["+i+"]="+a[i]);}
    public void traversal2(int [] a){
        for (int e:a)
            System.out.println(e);
    }
    public void input(int [] a){
        System.out.println("inter"+a.length+"numbers :");
        for (int i= a.length-1;i>=0;i--)
            a[i]=sacnner.nextInt();

    }
    public void input1(int [] a){
        for (int i=0;i<a.length;i++)
            System.out.println("index["+i+"]="+a[i]);}
    public void update(int[]a, int index,int nvalue){
        if (index<0 || index>+a.length)
            System.out.println("Index not found");
        else{
            a[index]=nvalue;
        }}
        public void delete(int[]a, int index){
            if (index < 0 || index > +a.length)
                System.out.println("Index not found");
            else {
                a[index] = 0;
            }
        }//a[1,2,3,4,5]
    public void shift_left_delet(int[]a, int index) {
        if (index < 0 || index > +a.length)
            System.out.println("Index not found");
        else {
            for (int i = index; i < a.length - 1; i++) {
                a[i] = a[i + 1];
            }
            a[a.length - 1] = Integer.MIN_VALUE;
        }

    }
    public int linearSearch(int []a, int svalue){
        for (int i = 0; i <a.length ; i++) {
            if (svalue == a[i])
                return i;
        }
        return -1;
    }//a={3,7,9,11,15,19}  s=15    f=3   l=5
    public int binarySearch(int []a ,int svalue, int findex, int lindex){
   while(findex<=lindex) {
       int mid = (findex + lindex) / 2;   //4
       if (svalue == a[mid])
           return mid;
       if (svalue > a[mid])
           findex = mid + 1;  //3
       if (svalue < a[mid])
           lindex = mid - 1;
   }
   return -1;
    }
    public int binarySearch(int []a ,int svalue){
        int findex=0;
        int lindex=a.length-1;
        while(findex<=lindex) {
            int mid = (findex + lindex) / 2;   //4
            if (svalue == a[mid])
                return mid;
            if (svalue > a[mid])
                findex = mid + 1;  //3
            if (svalue < a[mid])
                lindex = mid - 1;
        }
        return -1;
    }




}


