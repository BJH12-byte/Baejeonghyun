package com.wanted.b_variable.chap01;

import java.util.Scanner;

public class Applicaiton2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Scanner 클래스는 사용자의 입력을 저장할 수 았다.
        System.out.println("이름을 입력해주세요 : ");
        String name = sc.nextLine();
        System.out.println("입력한 Name 값:" + name);
    }
}
