package OOPS;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        class Solution {
            static boolean isSubsetSum(int arr[], int sum, int i, int [][]mem){
                if(sum == 0)
                    return true;

                if(i >= arr.length || sum < 0)
                    return false;

                if(mem[i][sum] != -1)
                    return mem[i][sum] == 1 ? true : false;

                boolean val = isSubsetSum(arr, sum - arr[i], i + 1, mem) || isSubsetSum(arr, sum, i + 1,mem);
                mem[i][sum] = val ? 1 : 0;
                return val;
            }
            static Boolean isSubsetSum(int arr[], int sum) {
                int n = arr.length;
                int [][]mem = new int[n + 1][sum + 1];
                for(var m : mem)
                    Arrays.fill(m, -1);
                return isSubsetSum(arr, sum, 0, mem);
            }
        }
    }
}

