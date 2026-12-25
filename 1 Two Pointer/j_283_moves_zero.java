public class j_283_moves_zero {
    public static void main(String[] Args){
        int[] a={0,1,0,3,12};
        //int[] a={1,0,1};
        moveZeroes(a);
        System.out.print("Array: ");
        for(int i=0; i<a.length; i++){
            System.out.print(a[i]+" ");
        }
        

    }

    static void moveZeroes(int[] nums){
        int n=nums.length;
        int o=0, c=1;
        while(c!=n){
            if(nums[c]==0){
                if(nums[o]!=0){
                    o++;
                }
                c++;
                
                continue;
                
            }
            
            if(nums[o]==0){
               int temp=nums[o];
               nums[o]=nums[c];
               nums[c]=temp;
            }
            o++;
            c++;

        }
    }
}
