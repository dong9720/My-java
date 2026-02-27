package ch01_variable_operator;

public class Printme {
    static void main() {
        // 이름 나이 키 몸구게 혈액형 유형 진위
        // 변수 정의 String = 문자열 int = 정수 double = 실수 char=캐릭터 boolean = 문자
        String name ;
        int age ;
        double height, weight  ;
        String blood ;
        char type ;
        boolean bool ;

        name =  "홍길동" ;
        age = 30 ;
        height = 175.2 ;
        weight = 65.7 ;
        blood  = "B" ;
        type = 'B' ;
        bool = true ;

        System.out.println("이름 : " + name);
        System.out.println("나이 : " + age);
        System.out.println("키 : " + height);
        System.out.println("몸무게 : " + weight);
        System.out.println("혈액형 : " + blood);
        System.out.println("유형 : " + type);
        System.out.println("진위 : " + bool);

    }
}
