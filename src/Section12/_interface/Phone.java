package Section12._interface;

/* 인터페이스
 - 구성요소: 추상 메서드(public abstract), 상수
 - 접근 제한자: public
 - 상수(변하지 않음): public static final, 대문자 스네이크 케이스로 작명
 */
public interface Phone {
    public static final int MAX_BAYYERY_CAPACITY = 100;

    public abstract void powerOn();

    public abstract void powerOff();

    boolean isOn();

    void watchUtube();

    public abstract void charge();

}
