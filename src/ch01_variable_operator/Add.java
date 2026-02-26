package ch01_variable_operator;

public class Add {
    static void main() {
        // 3 더하기 5는 8입니다.
        // 변수 정의(선언)
        // 4 곱하기 8은 32입니다.
        int x ; // 정수형 데이터를 위하여 x를 준비하세요.
        int y ;
        int result ;

        // 오른쪽에서 왼쪽으로 대입,할당 = assign
        // 변수의 값을 할당(대입)
        x = 3 ; // 읽기 or 쓰기 = 쓰기
        y = 5 ;
        result = x + y ; // + 기호는 덧셈 ,여기는 읽기 쓰기 3 읽기 2

        System.out.println("x = " + x); // + 기호는 문자열 결합
        System.out.println("y = " + y);
        System.out.println("result = " + result);

        // 3 더하기 5는 8입니다.
        System.out.println(x + " 더하기 " + y + " 는 " + result + " 입니다.");

        x = 4 ; // overwrite 덮어쓰기 밟아버리기~ 값이 수시로 바뀌면 변수 (variable)
        y = 8 ;
        result = x * y ;
        System.out.println(x + " 곱하기 "+ y + " 은 " + result + "입니다.");

    }
}
