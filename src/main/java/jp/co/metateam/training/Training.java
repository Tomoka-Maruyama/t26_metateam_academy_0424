package jp.co.metateam.training;

public class Training {
    public static void main(String[] args) {
        // 問1
        int weightA = 10;
        int N = 30;
        System.out.println(N - weightA);


        // 問2
        int n = 50;
        int m = 3;
        int p = 10;
        System.out.println(n - m*p);

        // 問3
        String[] words = {"book","pen","car","computer"};
         int max = words[0].length();
         int min = words[0].length();
         for (int i = 0; i < words.length; i++){
            int t = words[i].length();

            if (t > max){
                max = t;
            }
            if(t < min){
                min = t;
            }
         }
         System.out.println(max - min);

    }
}
