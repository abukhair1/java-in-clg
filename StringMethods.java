//Program to demonstrate String class methods.
/*String is a class in Java used to store a sequence of characters. 
String is immutable, which means its value cannot be changed after creation.*/

class StringMethods
{
    public static void main(String args[])
    {
        String s1 = "Hello Java";
        String s2 = "Hello";
        String s3 = "Java";

        System.out.println("Original String: " + s1);

        // length() - Returns the number of characters.
        System.out.println("Length: " + s1.length());

        // charAt() - Returns character at given index.
        System.out.println("Char At: " + s1.charAt(1));

        // substring() - Returns a part of the string.
        System.out.println("Substring: " + s1.substring(6));

        // toUpperCase() - Converts string into uppercase.
        System.out.println("Uppercase: " + s1.toUpperCase());

        // toLowerCase() - Converts string into lowercase.
        System.out.println("Lowercase: " + s1.toLowerCase());

        // equals() - Compares two strings.
        System.out.println("Equals: " + s2.equals(s3));

        // equalsIgnoreCase() - Compares strings ignoring case.
        System.out.println("Equals Ignore Case: " +
        s1.equalsIgnoreCase("hello java"));

        // concat() - Joins two strings.
        System.out.println("Concat: " + s2.concat(s3));

        // contains() - Checks whether string contains given text.
        System.out.println("Contains: " + s1.contains("Java"));

        // startsWith() - Checks starting characters.
        System.out.println("Starts With: " + s1.startsWith("Hello"));

        // endsWith() - Checks ending characters.
        System.out.println("Ends With: " + s1.endsWith("Java"));

        // indexOf() - Returns first position of character.
        System.out.println("Index Of: " + s1.indexOf('a'));

        // lastIndexOf() - Returns last position of character.
        System.out.println("Last Index Of: " + s1.lastIndexOf('a'));

        // replace() - Replaces old character with new character.
        System.out.println("Replace: " + s1.replace('a', 'o'));

        // trim() - Removes leading and trailing spaces.
        System.out.println("Trim: " + "  Hello  ".trim());

        // isEmpty() - Checks whether string is empty.
        System.out.println("Is Empty: " + s1.isEmpty());

        // compareTo() - Compares two strings alphabetically.
        System.out.println("Compare To: " + s2.compareTo(s3));

        // toString() - Returns string representation.
        System.out.println("To String: " + s1.toString());
    }
}

/*
Output:

Original String: Hello Java
Length: 10
Char At: e
Substring: Java
Uppercase: HELLO JAVA
Lowercase: hello java
Equals: false
Equals Ignore Case: true
Concat: HelloJava
Contains: true
Starts With: true
Ends With: true
Index Of: 7
Last Index Of: 9
Replace: Hello Jovo
Trim: Hello
Is Empty: false
Compare To: 2
To String: Hello Java
*/
