package LoopBasedPrograms;

public class Fibonacci {
    public static void main(String[] args) {
        int a=0,b=1;
        System.out.println(a); //0
        System.out.println(b); //1

        for(int i=1;i<=5;i++){
            int c=a+b;
            System.out.println(c); //1
            a=b;
            b=c;
        }
    }
}
