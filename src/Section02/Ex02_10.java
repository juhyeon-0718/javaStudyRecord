package Section02;

public class Ex02_10 {
    public static void main(String[] args) {
        int myAge = 25, yourAge = 33, temp; //변수 정의 
        
        // Swap 
        temp = myAge; 
        myAge = yourAge;
        yourAge = temp;

        System.out.println("myAge = " + myAge);
        System.out.println("yourAge = " + yourAge);
    }
}
