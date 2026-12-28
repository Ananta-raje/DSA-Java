
public class RemoveDupliatesFromString {

    public static String removeDuplicates(String s){

        char[] ch = s.toCharArray();
        String newString = " ";
        for (char c : ch) {
            if (newString.indexOf(c) == -1) {
                newString += c;
            }
        }

        return newString;
    }
    public static void main(String[] args) {
        String s = "ananta";
      
        System.out.println(removeDuplicates(s));
    }
}
