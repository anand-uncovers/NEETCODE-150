package ContainsDuplicate;

import java.util.HashSet;
import java.util.Scanner;

public class ContainsDuplicate {
    public  boolean hasDuplicate(int[] nums){

        HashSet<Integer> set = new HashSet<>();

        for(int i=0;i<nums.length;i++){
            if(!set.add(nums[i]))
                return true;
        }

        return false;

    }

    public static void main(String[]args){
        ContainsDuplicate cd = new ContainsDuplicate();
        Scanner sc = new Scanner(System.in);
        System.out.println("Length of Array: ");
        int n = sc.nextInt();
        System.out.println("Elements of array are: ");
        int nums[]= new int[n];
        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();
        }

        System.out.println("It is "+ cd.hasDuplicate(nums) + " that given array has duplicates");

    }

}
