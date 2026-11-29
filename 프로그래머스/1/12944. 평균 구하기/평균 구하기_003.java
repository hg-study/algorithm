import java.util.*;

class Solution {
    public double solution(int[] arr) {
        
        return Arrays.stream(arr)
                     .average() // 평균
                     .orElse(0);
        
    }
}