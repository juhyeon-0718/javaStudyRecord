package Section02;

public class ConsolePrint3 {
        //printf
    public static void main(String[] args) {
        System.out.printf("제 나이는 %d세입니다.\n",97);
        System.out.printf("제 평균 점수는 %.1f입니다.\n", 90.1234567);
        System.out.printf("제 평균 점수는 %.2f입니다.\n", 90.1234567);
        System.out.printf("제 평균 점수는 %.3f입니다.\n", 90.1234567);
        System.out.printf("제 이름은 %s입니다.\n", "김일남");
        System.out.printf("제 별명은 %s입니다.\n",1.0);
        System.out.printf("[%-5d]\n",1); //왼쪽정렬 -
        System.out.printf("[%05d]\n",10); //0으로 채우기 
        System.out.printf("[%5d]\n",100);
    }
}