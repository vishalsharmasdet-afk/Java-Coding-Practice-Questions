package strings.day1;
import java.util.Arrays;

public class reverseString2 {
    public static void main(String[] args) {
        String sentence = "MatchMo is my company";
        System.out.println("Output: "+ " : "+reverseAlphabitcally(sentence));
    }
    /*
    let's you have a string (eg: MatchMo is my company) 
    you need to reverse the sentence in the smallest to lasgest word length
    and in the alphabatically order. (eg op: is my company MatchMo).
    */
    /*
    Logic -> 
    1. Split the sentence. 
    2. Sort words 
    3. Then, count the length of each word. 
    4. And arrage them, if length of 2 or more words is same, then check them alphabatically. 
    5. Join to return the sentence .
    */
    public static String reverseAlphabitcally(String sentence)
    {
        String[] words = sentence.split(" "); // ["MatchMo","is","my","company"]
        System.out.println(Arrays.toString(words));

        for (int i=0; i<words.length; i++)
        {
            for (int j=i+1; j<words.length; j++)
            {
                if(shouldSwap(words[i], words[j]))
                {
                    String temp = words[i];
                    words[i]=words[j];
                    words[j]=temp;
                }
            }
        }
        return String.join(" ", words);

    }
    public static boolean shouldSwap(String a, String b) 
    { 
        // 1st, comparing the length. 
        if(a.length() > b.length())
        {
            return true;
        }
        // 2nd, if lengths are same, then compare alphabatically. 
        if (a.length()==b.length() && a.compareToIgnoreCase(b)>0)
        {
            return true;
        }
        return false;
    }

}
