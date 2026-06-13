package section10.access1;
    // 접근제한자 범위: (넓음) public > protected > default > private (좁음)
    // 클래스 접근 제한자: public, default
    // public: 모든 패키지, 모든 클래스
    // protected: 같은 패키지, 다른 패키지라도 상속 관계라면 접근 가능
    // default: 같은 패키지 (ex: section 10 내 다른 파일 접근 가능)
    // private: 같은 클래스
public class Public1 {

        public int a; // 모든 패키지, 모든 클래스에서 사용 가능

        public Public1(int a) { // 모든 패키지, 모든 클래스에서 사용 가능
            this.a = a;
        }

        public void print1() {
            System.out.println("public1 클래스의 print1() 메서드");
        }

}
