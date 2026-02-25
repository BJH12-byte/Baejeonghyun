package com.wanted.c_operator;

public class Application {
    public static void main(String[] args) {
        int b=3;
        int a=10;
        System.out.println("덧셈 :" + (a+b)); //문자열은 강력하여 문자열+숫자=문자형 ()로 감싸줘야 함
        System.out.println("나눗셈: " + (a/b));
        System.out.println("나머지: "+ (a%b));
        System.out.println("곰셈: "+ (a*b));

        // 비교 연산
        // 두 값을 비교하여 참(True),거짓(False)를 반환하는 연산자.
        // ==,!=,<,>,<=,>=
        boolean isGreater= a>b;
        System.out.println("isGreater = " + isGreater);

        // 논리연산
        // 하나 이상의 "조건을 결합"하여 최종적인 참 또는 거짓을 평가한다.
        // &&(논리 AND), ||(논리 or),!(논리 NOT)
        boolean isTrue= true;
        boolean isFalse= false;

        System.out.println("둘 다 참인가? " + (isTrue&&isFalse));
        System.out.println("둘 중 하나가 거짓인가? " + (isTrue||isFalse));
        System.out.println("Not은 너가 거짓이라는 걸 부정한다. " + !isFalse);

        //증감 연산
        // 변수의 값을 1씩 증가 시키거나 감소시키는 연산자
        // ++(증가),--(감소)

        int age=20;
        System.out.println("age = " + ++age);
        System.out.println("age= " + (age++));
        System.out.println("age = " + age);
    }
}
