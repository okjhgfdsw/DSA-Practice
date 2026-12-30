class Solution {
    public int arraySum(int arr[]) {
        int i=0;
        return Sum(arr,i);
        
    }
    public static int Sum(int []arr,int i){
        if(i==arr.length){
            return 0;
        }
        return arr[i]+Sum(arr,i+1);
    }
}
