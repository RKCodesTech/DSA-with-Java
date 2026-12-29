public class WaveArray {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7};
        int n=arr.length;
        for(int i=0;i<n;i+=2){
            if(i==n){
             break;
            }
           int temp=arr[i];
                arr[i]=arr[i+1];
                arr[i+1]=temp;
        }
        for (int i : arr) {
            System.out.print(i);
        }
    }
}
// TC-O(N)
//SC -O(1)