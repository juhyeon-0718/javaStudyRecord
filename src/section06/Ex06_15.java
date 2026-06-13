package section06;
import java.util.Arrays;
// 2차원 배열 : int [][] arr = new int [행 갯수][열 갯수]
public class Ex06_15 {
    public static void main(String[] args) {
    int [] arr = new int[3]; // 1차항 배열은 크기 작성 필수

    System.out.println(Arrays.toString(arr));

    int [][] multiArr = new int[2][3]; // 다차항 배열은 바깥쪽 배열 크기 작성 필수

    //[0,0,0] [0,0]
    //multiArr[0]= new int[3]; 
    //multiArr[1]= new int[3];

    multiArr[0][0]= 1;
    multiArr[0][1]= 2;
    multiArr[0][2]= 3;
    multiArr[1][0]= 4;
    multiArr[1][1]= 5;
    multiArr[1][2]= 6;

    
    System.out.println(Arrays.toString(multiArr[0]));  
    System.out.println(Arrays.toString(multiArr[1]));  

    }
    
}
