package main.java.com.algo.general;

public class MedianOfTwoSortedArrays {
    public static void main(String[] args) {
      /*  int[] arr1 = new int[]{1,3,5,7,9};
        int[] arr2 = new int[]{2,4,6,10};*/
        int[] arr1 = new int[]{1,2};
        int[] arr2 = new int[]{3,4};
        System.out.println(calculateMedian(arr1, arr2));
    }

    private static double calculateMedian(int[] nums1, int[] nums2) {
        int totalSize = nums1.length + nums2.length;
        int requiredSize = totalSize % 2 == 0 ? 2 : 1;
        int arr1Low = 0;
        int arr2Low = 0;
        int arr1High = nums1.length-1;
        int arr2High = nums2.length-1;
        int low = 0;
        int high = Integer.MAX_VALUE;
        while (totalSize >= requiredSize){
            if(nums1[arr1High] > nums2[arr2High]){
                arr1High--;
                totalSize--;
                high = nums1[arr1High];
            } else{
                arr2High--;
                totalSize--;
                high = nums2[arr2High];
            }

            if(nums1[arr1Low] > nums2[arr2Low]){
                arr2Low++;
                totalSize--;
                low = nums2[arr2Low];
            } else{
                arr1Low++;
                totalSize--;
                low = nums1[arr1Low];
            }
        }
        return (low+high)/2.0;
    }
}
