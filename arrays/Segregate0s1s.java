// Given an array containing only 0s and 1s, rearrange it so that all 0s come before all 1s. \
// Perform the operation in-place without using an extra array.
public class Segregate0s1s {
    public static void main(String[] args) {
        int[] arr= {0,0,0,1,0,1,0,1,0,1,0,1,0,1,1,0,1,0,1,0,1,1};
        int countzero=0;
        int counntone=0;
        int n= arr.length;
        for(int i=0;i<n;i++ ){
            if(arr[i]==0){
                countzero++;
            }else{
                counntone++;
            }
        }
        for(int i=0;i<countzero-1;i++){
            arr[i]=0;
        }
        for(int i=countzero;i<n;i++){
            arr[i]=1;
        }
        for (int i : arr) {
            System.out.println(i);
        }
    }
}
// TC-O(N)
//SC -O(1) 