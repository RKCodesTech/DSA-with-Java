public class Segregate0s1s2Pointers {
    // Given an array containing only 0s and 1s, rearrange it so that all 0s come before all 1s. \
// Perform the operation in-place without using an extra array.

    public static void main(String[] args) {
        int[] arr= {0,0,0,1,0,1,0,1,0,1,0,1,0,1,1,0,1,0,1,0,1,1};
        int n= arr.length;
        int i=0;
        int j=n-1;
        while(i<j){
            if (arr[i]==0) i++;
            if (arr[j]==1) j--;
            if(arr[i]==1&&arr[j]==0){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                i++;
                j--;
            }
        }
        for (int m : arr) {
            System.out.println(m);
        }
     
}

}
// TC O(N)
// SC O(1)