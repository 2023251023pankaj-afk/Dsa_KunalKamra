import java.util.*;
/*public class arraylist {
   public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
       System.out.println("Enter the elements");
        for(int i = 0;i<6;i++){
            list.add(sc.nextInt());
        }
       System.out.println(list);
    }
    }

 */


                       //   MULTIDIMENSION ARRAYLIST(ARRAYLIST OF ARRAYLIST)
/* class arraylist{
    static void main(String[] args) {
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 3; i++) {
            list.add( new ArrayList<>());
        }
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                list.get(i).add(sc.nextInt());
            }

        }
        System.out.println(list);
    }
}

 */
                            //SWAPING OF ELEMENTS OF THE ARRAY


class Swap{
   public static void main(String[] args) {
       int [] arr = { 1,2,3,4,5};
        int n = arr.length;
        swap(arr,1,4);
        System.out.println(Arrays.toString(arr));
        swapArray(arr);
       System.out.println(Arrays.toString(arr));
    }
    static void swap(int[] arr,int index1, int index2){
        int temp = arr[1];
        arr[1] = arr[4];
        arr[4] = temp;
    }
    static void swapArray(int[] arr){
        int s =0;
        int e = arr.length-1;
       while(s<e){
           int temp = arr[s];
           arr[s]= arr[e];
           arr[e]=temp;
           s++;
           e--;
       }
    }

}



                               //       FIND  MAXIIMUM ELEMENT

 /*class findMax {
    static void main(String[] args) {
        int[] arr = { 1,34,5,6,76,88,3,10};
        System.out.println(MaxElement(arr));
    }
    static int MaxElement(int [] arr){
        int max = 0;
        for (int i = 1; i < arr.length; i++) {
            if(arr[i]>max){
                max=arr[i];
            }
        }
        return max;

    }
}

  */