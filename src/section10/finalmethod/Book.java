package section10.finalmethod;

class Book {
    String title;
    String author;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    void info_Title() {
        System.out.println("책 제목: " + title);
    }

    void info_Author() {
        System.out.println("책 저자: " + author);
    }
}
