1. How to convert a string into character of arrays ? 
Ans: using string.toCharArray() 
eg-> char[] charArray = string.toCharArray();

2. Let's say I want to split the sentence into character of array (eg: I am learning Java) I want to split like -> (['I','am','learning','Java']) without including the white spaces, then how you can do ? 
Ans: You need to use split() method there. 
eg -> String[] words = sentence.split(" ");

3. How to reverse a string ? 
Ans: Using a StringBuilder().reverse()
eg -> System.out.println(StringBuilder(string).reverse())

4. How to compare two strings alphabatically ? 
Ans: Using method -> compareToIgnoreCase() 
eg -> Comparing String "a" with String "b". 
So you can use -> a.compareToIgnoreCase(b)