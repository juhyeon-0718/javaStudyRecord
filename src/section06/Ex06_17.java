package section06;
// == vs equals()
public class Ex06_17 {
    public static void main(String[] args) {
        String str1= new String("!23");
        String str2= new String("!23");
        
        System.out.println(str1);
        System.out.println(str2);

        System.out.println(str1 == str2); // false 
        System.out.println(str1.equals(str2)); //true 
    }
}
