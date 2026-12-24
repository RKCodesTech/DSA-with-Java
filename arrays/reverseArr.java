

public class reverseArr {
    public static void main(String[] args) {
        int[] arr={3,5,6,3,6,8,9};
        int n=arr.length;
        int i=0,j=n-1;
        while(i<j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j] =temp;
        i++;
        j--;
        }
        for(int ele:arr){
            System.out.println(ele);
        }
    }
}
