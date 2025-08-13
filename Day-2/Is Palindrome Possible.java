import java.io.*;
import  java.util.*;
@SuppressWarnings("unused")
class UserMainCode{
    public int isPalinNumPossible(int input1){
         String numStr = String.valueOf(input1);
        int[] freq = new int[10];
        for (char c : numStr.toCharArray()) {
            freq[c - '0']++;
        }
        int oddCount = 0;
        for (int count : freq) {
            if (count % 2 != 0) {
                oddCount++;
            }
        }
        
        if (oddCount <= 1) {
            return 2; 
        } else {
            return 1; 
        }

    }
}