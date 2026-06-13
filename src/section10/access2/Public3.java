package section10.access2;

public class Public3 {
    public static void main(String[] args) {
        // Default1 d1 = new Default1; > 다른 패키지(default 접근제한자 적용됨)에 있어 접근 불가능  

        // Private1 p1 = new Private1(); > 접근 불가능. private는 동일 패키지에 있더라도 접근 불가. 동일 클래스 내에서만 가능
    }
}
