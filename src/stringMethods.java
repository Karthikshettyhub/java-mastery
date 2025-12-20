public class stringMethods {



        public static void main(String[] args) {

            String s1 = " Java Programming ";
            String s2 = "Java";
            String s3 = "JAVA";
            String s4 = "Java Programming";


            // BASIC METHODS

            System.out.println("Length: " + s1.length());
            System.out.println("Is Empty: " + s1.isEmpty());
            System.out.println("Is Blank: " + s1.isBlank());

            // TRIM & CASE METHODS

            System.out.println("Trim: [" + s1.trim() + "]");
            System.out.println("To Upper Case: " + s1.toUpperCase());
            System.out.println("To Lower Case: " + s1.toLowerCase());

            // COMPARISON METHODS

            System.out.println("Equals: " + s2.equals(s3));
            System.out.println("Equals Ignore Case: " + s2.equalsIgnoreCase(s3));
            System.out.println("Compare To: " + s2.compareTo(s3));
            System.out.println("Compare To Ignore Case: " + s2.compareToIgnoreCase(s3));

            // SEARCH METHODS

            System.out.println("Contains 'Java': " + s4.contains("Java"));
            System.out.println("Starts With 'Java': " + s4.startsWith("Java"));
            System.out.println("Ends With 'ing': " + s4.endsWith("ing"));

            System.out.println("Index Of 'a': " + s4.indexOf('a'));
            System.out.println("Last Index Of 'a': " + s4.lastIndexOf('a'));

            // CHARACTER METHODS

            System.out.println("Char At 1: " + s4.charAt(1));

            char[] chars = s4.toCharArray();
            System.out.println("To Char Array: " + chars[0]);

            // SUBSTRING METHODS

            System.out.println("Substring(5): " + s4.substring(5));
            System.out.println("Substring(0,4): " + s4.substring(0, 4));

            // REPLACE METHODS

            System.out.println("Replace: " + s4.replace("Java", "Python"));
            System.out.println("Replace Char: " + s4.replace('a', 'A'));
            System.out.println("Replace All: " + s4.replaceAll("[aeiou]", "*"));
            System.out.println("Replace First: " + s4.replaceFirst("a", "@"));

            // SPLIT METHOD

            String[] words = s4.split(" ");
            System.out.println("Split result:");
            for (String word : words) {
                System.out.println(word);
            }

            // CONCATENATION

            System.out.println("Concat: " + s2.concat(" Language"));
            System.out.println("Using + : " + s2 + " Language");

            // VALUE CONVERSION

            int num = 100;
            String numStr = String.valueOf(num);
            System.out.println("Value Of: " + numStr);

            // INTERN METHOD

            String a = new String("Java");
            String b = a.intern();
            System.out.println("Intern comparison: " + (b == "Java"));

            // MATCHES (REGEX)

            System.out.println("Matches regex: " + s2.matches("[A-Za-z]+"));

            // JOIN METHOD (Java 8+)

            String joined = String.join("-", "Java", "Spring", "Boot");
            System.out.println("Join: " + joined);

            // FORMAT METHOD

            String formatted = String.format("Name: %s, Age: %d", "Karthik", 21);
            System.out.println("Format: " + formatted);

            // REPEAT (Java 11+)

            System.out.println("Repeat: " + s2.repeat(3));
        }


}
