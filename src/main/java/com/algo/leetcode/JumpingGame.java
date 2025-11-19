package main.java.com.algo.leetcode;

public class JumpingGame {
    public static void main(String[] args) {
        int[] input = new int[]{2,1,2,0,2,5};//{2,3,1,0,2,5};
        System.out.println(isReachable(input));
        System.out.println(minJumps(input));
    }

    /**
     * This implementation will NOT return min jumps but only jumps
     * @param input
     * @return
     */
    private static int minJumps(int[] input) {
        int goal = input.length-1;
        int jumps = 0;
        for (int i = input.length-2; i >= 0 ; i--) {
            if(i+input[i] >= goal){
                goal = i;
                jumps ++;
            }
        }
        if(goal == 0)
            return jumps;
        return -1;
    }

    private static boolean isReachable(int[] input) {
        int goal = input.length-1;
        for (int i = input.length-2; i >= 0 ; i--) {
            if(i+input[i] >= goal){
                goal = i;
            }
        }
        return goal == 0;
    }
}
