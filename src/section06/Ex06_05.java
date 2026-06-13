package section06;

public class Ex06_05 {
    public static void main(String[] args) {

        char[] cards = { '1', 'L', 'O', 'V', '2', '3', 'E' };
        String myWord = "";

        for (int i = 0; i < cards.length; i++) {
            int word = cards[i];
            if ((word >= 65 && word <= 90) || (word >= 97 && word <= 122)) {

                myWord += (char) word;
            }
        }
        System.out.println("단어: " + myWord);
    }
}
