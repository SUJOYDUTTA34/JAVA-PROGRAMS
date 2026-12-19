public class P07StringMethods {
    public static void main(String[] args) {
        String language = "Java";
        String title = language.concat(" Lab");
        System.out.println("concat(): " + title);
        System.out.println("Original string: " + language);
        System.out.println("equals(): " + title.equals("Java Lab"));

        StringBuffer buffer = new StringBuffer("java");
        buffer.setCharAt(0, 'J');
        System.out.println("setCharAt(): " + buffer);
        buffer.append(" Lab");
        System.out.println("append(): " + buffer);
        buffer.insert(5, "Programming ");
        System.out.println("insert(): " + buffer);
        buffer.setLength(4);
        System.out.println("setLength(): " + buffer);
    }
}
