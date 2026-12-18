package Array;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Arrayss obj =new Arrayss();
        int []numbers=new int [5];
        int  [] numbers2={1,88,4,2,5,78,6,3,80};
        Arrays.sort(numbers2);
        obj.traversal(numbers2);


//

        int result=obj.binarySearch(numbers2,780,0,numbers2.length-1);
        if (result!=-1)
            System.out.println("found at index"+result);
        else
            System.out.println("value not found");

        //System.out.println(Arrays.toString(numbers));
        //System.out.println(Arrays.toString(numbers2));
       // numbers[2]=9;
        //obj.input(numbers);
        //obj.traversal(numbers); العكس
        //obj.traversal2(numbers);
       // obj.update(numbers2,2,100);
        //obj.reverse_traversal(numbers2);
        //obj.shift_left_delet(numbers2,2);
        //obj.shift_left_delet(numbers2,2);
        obj.linearSearch(numbers2,78);

        //obj.traversal(numbers2);


        // obj.reverse_traversal(numbers);
    }
}
