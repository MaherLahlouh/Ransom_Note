//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.Scanner;

class Solution{
    public boolean canConstruct(String ransomNote,String magazine){
         int []frequency=new int[26];
         for (int i=0; i<magazine.length(); i++){
             char c=magazine.charAt(i);
             frequency[c-'a']++;
         }
         for (int i=0; i<ransomNote.length(); i++){
             char c=ransomNote.charAt(i);
             if (frequency[c-'a'] == 0 ){
                 return false;
             }else {
                 frequency[c-'a']--;
             }
         }
         return true;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Please Enter the Ransom Note : ");
        String ransomNote = scanner.nextLine();

        System.out.print("Please Enter The Magazine : ");
        String magazine = scanner.nextLine();

        Solution solution = new Solution();
        boolean result = solution.canConstruct(ransomNote, magazine);

        if (result) {
            System.out.println("Yes you can build it from the magazine");
        } else {
            System.out.println("NO you can't build it from the magazine");
        }

        scanner.close();

    }
}