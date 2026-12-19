
public class rotate {
    // public static void main(String[] args) {
    //     int arr[] = {1, 2, 3, 4, 5,7,8,9};

    //     int last = arr[arr.length - 1];

    //     for (int i = arr.length - 1; i > 0; i--) {
    //         arr[i] = arr[i - 1];
    //     }//

    //     arr[0] = last;

    //     for (int num : arr) {
    //         System.out.print(num + " ");
    //     }
    // }
   

    public static void main(String[] args) {

        int[] arr = {1,2,3,4,5,6,7,8};
        int n = arr.length;
        int rotation = 3;

        int index = rotation - 1;
        int i = 0;

        // Reverse first 3 elements
        while(i < index) {
            int temp = arr[i];
            arr[i] = arr[index];
            arr[index] = temp;
            i++;
            index--;
        }
        // Reverse remaining elements
        i = rotation;                            //logic - if arr is 1,2,3,4,5,6
                //  if rotation of 3 reverse starting three eleme    3,2,1,4,5,6
        int j = n - 1;              //now reverse remaining ele      3,2,1,6,5,4
                                    //now reverse whole arr          4,5,6,1,2,3
        while(i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }

        // Reverse complete array
        i = 0;
        j = n - 1;

        while(i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }

        for(int ele : arr) {
            System.out.print(ele + " ");
        }
    }
}

// space complexity o(n)
//Time Complexity o(1) //becase not creating extra array and using varibles temporarly
