package com.ahmadihsan.bigOnotation;


public class LinearAndBinarySearch {
    public static void main(String[] args) {
        int[] nums = {5,7,9,11,13,15};
        int target = 13;

//        int result1 = linearSearch(nums, target);
//        int result2 = binarySearch(nums, target);
        int result3 = binarySearchWithRecursive(nums, target, 0, nums.length-1);


//        if(result1 != -1)  {
//            System.out.println("get result with linear in index :" + result1);
//        } else {
//            System.out.println("result not found");
//        }
//        if(result2 != -1) {
//            System.out.println("get result with binary search in index :" + result2);
//        } else {
//            System.out.println("result not found");
//        }
        if(result3 != -1) {
            System.out.println("get result with binary search with recursive in index :" + result3);
        } else {
            System.out.println("result not found");
        }

    }

    private static int binarySearchWithRecursive(int[] nums, int target, int left, int right) {
        if (left > right) {
            return -1;
        }

        int mid = (left + right) / 2;

        if (nums[mid] == target) {
            return mid;
        } else if (nums[mid] < target) {
            return binarySearchWithRecursive(nums, target, mid + 1, right);
        } else {
            return binarySearchWithRecursive(nums, target, left, mid - 1);
        }

    }

    private static int linearSearch(int[] nums, int target) {
        int step = 0;

        for (int i = 0; i < nums.length; i++) {
            step++;
            if(nums[i] == target){
                System.out.println("step increment in : " + step) ;
                return i;
            }
        }
        return -1;
    }

    private static int binarySearch(int[] nums, int target) {
//      {7, 9, 11, 13, 15, 17}
//        cari 15
        int step = 0;
        int left = 0;
        int right = nums.length - 1;

        while(left <=  right) {
            step++;
            int mid = (left + right) / 2;
           System.out.println("step increment in : " + step + " (mid=" + mid + ")");

            if(nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }
}
