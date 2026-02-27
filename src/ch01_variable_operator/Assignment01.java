package ch01_variable_operator;

public class Assignment01 {
    static void main() {
        int x = 5 ; // 정수형 변수 x에 숫자 5를 대입/할당(assign)해 주세요.
        System.out.println("x : " + x);

        // x = 3 ; // 숫자 3 덮어 쓰기
        x += 3 ; //  띄어쓰기 금G  x = x + 3 ; // 누적해서 대입
        System.out.println("x : " + x);

        x *= 4 ;
        System.out.println("x : " + x);

        x %= 5 ;
        System.out.println("x : " + x);

        x -= 1 ;
        System.out.println("x : " + x);

        x += 5 ;
        System.out.println("x : " + x);

    }
}
