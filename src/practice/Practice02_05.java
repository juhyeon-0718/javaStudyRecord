package practice;

public class Practice02_05 {
    public static void main(String[] args) {
        int x = 7, y = 9;
        String a = (x > y) ? "apple" : "banana"; // 7 > 9는 false -> banana 
        a += " juice"; // a = a + juice
        System.out.println(a); // banana juice 
    }
}
