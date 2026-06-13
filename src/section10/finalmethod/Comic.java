package section10.finalmethod;

public class Comic extends Book {
    boolean isColor;

    Comic(String title, String author, boolean color) {
        super(title, author);
        this.isColor = isColor;
    }

    @Override
    void info_Title() {
        System.out.println("만화책 제목:  " + title);
    }

    @Override
    void info_Author() {
        System.out.println("만화책 저자:  " + author);
    }

    void info_Color() {
        if (isColor) {
            System.out.println("이 만화책은 컬러입니다.");
        } else {
            System.out.println("이 만화책은 흑백입니다. ");
        }
    }

}
