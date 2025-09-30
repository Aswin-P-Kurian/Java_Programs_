public class Main2{
    public static void main(String[] args) {
        String str = "Java is awesome";

	System.out.println("----------Java is awesome----------");

        System.out.println("Length : " + str.length());

        System.out.println("Uppercase String : " + str.toUpperCase());

        System.out.println("Lowercase String : " + str.toLowerCase());

	System.out.println("Substrings : '" + str.substring(7));
	 
	System.out.println("Replace : " +str.replace("awesome", "fantastic"));

	System.out.print("Concatenate : ");
	System.out.println( str + " and fun!");

	System.out.println("Index of first occurrence  : " + str.indexOf("a",0));

	System.out.println("Index of last occurrence  : " + str.lastIndexOf("s"));
        }

}
