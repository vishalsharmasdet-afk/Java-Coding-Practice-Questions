package strings.day1;

public class reverseAString 
{
    public static void main(String[] args)
    {
        String str = "hello";
        String sentence = "I am learning Java";
        System.out.println("Input String: "+str);
        System.out.println("1. reversed word: "+reverseWord(str));
        System.out.println("2. reversed complete sentence: "+sentence+":"+reverseSentence(sentence));
        System.out.println("3. Reverse both word and character: "+sentence+" : "+reverseSentenceAndWord(sentence));
        System.out.println("4. Reverse sentence using stringBuilder:"+sentence+" : "+reverseUsingStringBuilder(sentence));
    }
    // reversing a single word. 
    public static String reverseWord(String str)
    {
        if (str==""){
            return null;
        }
        char[] arrayOfString = str.toCharArray();
        int i=0; 
        int j=arrayOfString.length-1; 
        while (i<j)
        {
            char temp = arrayOfString[i];
            arrayOfString[i]=arrayOfString[j];
            arrayOfString[j]=temp;

            i++;
            j--;
        }
        return new String(arrayOfString);
    }

    //reverse a complete sentence, not the characters. 
    // eg input -> I am learning Java 
    // op ->       Java learning am I 
    public static String reverseSentence(String sentence)
    {
        if (sentence.isEmpty()) return "";
        // in-order to break the sentence into characterOfArray, here we need to Spilt() because, if we will directly replace it will consider white_spaces also. 
        String[] words = sentence.split(" ");
        int i=0;
        int j=words.length-1;
        while (i<j)
        {
            String temp = words[i];
            words[i]=words[j];
            words[j]=temp;

            i++;
            j--;
        }
        // Now, characterOfString -> String || Have to use join()
        return String.join(" ", words);
    }
    // S03: Now, reverse both word and sentence. 
    /*
    IP: I am learning Java
    OP: avaJ gninrael ma I
    */
    public static String reverseSentenceAndWord(String sentence)
    {
        String[] words = sentence.split(" ");
        // reverse each words
        for (int i=0; i<words.length; i++)
        {
            words[i]=new StringBuilder(words[i]).reverse().toString();
        }
        // reverse the order of words. 
        int i=0, j=words.length-1;
        while(i<j){
            String temp =words[i];
            words[i]=words[j];
            words[j]=temp;
            i++;
            j--;
        }
        return String.join(" ",words);
    }
    // reverse a sentence using StringBuilder()
    public static StringBuilder reverseUsingStringBuilder(String sentence)
    {
        StringBuilder sb = new StringBuilder(sentence);
        return sb.reverse();
    }
}

/*
Logics -> 
S01 -> Reverse a word: 
1. Break the word/string into characterOfArray.
ip: hello
eg -> ['h','e','l','l','o']
2. Now use 2-pointer in-order to reverse the characters. 
3. At end, return in the form  of new String, because you can't use join() method over characters. 

----------------------------------------
S02: Reverse the sentence, not the characters. 
ip: I am learning Java
op: Java learning am I 
Logic -> 
1. Split the sentence into characterOfStrings using split() method
eg: ['I','am','learning','Java']
2. Reverse the words.
3. Join the characterOfString into String using join() method. 

---------------------------------------
S03: Reverse the sentence and character both. 
ip: I am learning Java.
op: avaJ gninrael ma I
Logic -> 
1. Split the sentnece into words. 
2. Reverse each word indivisually. 
3. Reverse the order of words 
4. Join them back into a sentence. 


*/