
//Program to demonstrate StringBuffer class methods.
/* StringBuffer is a class in Java used to create and modify strings. 
It is mutable, which means its contents can be changed without creating a new object.*/

class StringBufferMethods
{
    public static void main(String args[])
    {
        StringBuffer sb = new StringBuffer("Hello");

        System.out.println("Original String: " + sb);

        // append() - Adds text at the end of string.
        sb.append(" Java");
        System.out.println("Append: " + sb);

        // insert() - Inserts text at specified position.
        sb.insert(5, " World");
        System.out.println("Insert: " + sb);

        // replace() - Replaces characters in given range.
        sb.replace(6, 11, "India");
        System.out.println("Replace: " + sb);

        // delete() - Deletes characters from given range.
        sb.delete(5, 11);
        System.out.println("Delete: " + sb);

        // reverse() - Reverses the string.
        sb.reverse();
        System.out.println("Reverse: " + sb);

        // length() - Returns the number of characters.
        System.out.println("Length: " + sb.length());

        // capacity() - Returns current storage capacity.
        System.out.println("Capacity: " + sb.capacity());

        // charAt() - Returns character at given index.
        System.out.println("Char At: " + sb.charAt(1));

        // setCharAt() - Changes character at given index.
        sb.setCharAt(1, 'A');
        System.out.println("Set Char At: " + sb);

        // ensureCapacity() - Increases capacity if required.
        sb.ensureCapacity(50);
        System.out.println("Capacity: " + sb.capacity());

        // setLength() - Changes the length of string.
        sb.setLength(5);
        System.out.println("Set Length: " + sb);

        // substring() - Returns a part of the string.
        System.out.println("Substring: " + sb.substring(1, 4));

        // indexOf() - Returns first position of given text.
        System.out.println("Index Of: " + sb.indexOf("A"));

        // lastIndexOf() - Returns last position of given text.
        System.out.println("Last Index Of: " + sb.lastIndexOf("A"));

        // deleteCharAt() - Deletes character at given index.
        sb.deleteCharAt(1);
        System.out.println("Delete Char At: " + sb);

        // toString() - Converts StringBuffer into String.
        System.out.println("To String: " + sb.toString());
    }
}

/*
Output:

Original String: Hello
Append: Hello Java
Insert: Hello World Java
Replace: Hello India Java
Delete: Hello Java
Reverse: avaJ olleH
Length: 10
Capacity: 21
Char At: v
Set Char At: aAaJ olleH
Capacity: 50
Set Length: aAaJ
Substring: AaJ
Index Of: 1
Last Index Of: 1
Delete Char At: aJ
To String: aJ
*/



