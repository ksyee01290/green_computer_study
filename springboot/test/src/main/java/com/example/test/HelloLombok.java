package com.example.test;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
// @Setter
public class HelloLombok {
    private final String hello;
    private final int lombok;

    // private String hello;
    // private int lombok;

    // public String getHello() {return hello;}
    // public int getLombok() {return lombok;}

    // public void setHello(String hello) {this.hello = hello;}
    // public void setLombok(int lombok) {this.lombok = lombok;}
    
    public static void main(String[] args) {
        HelloLombok helloLombok = new HelloLombok("as", 5);
        // helloLombok.setHello("헬로");
        // helloLombok.setLombok(5);

        System.out.println(helloLombok.getHello());
        System.out.println(helloLombok.getLombok());
    }
}
