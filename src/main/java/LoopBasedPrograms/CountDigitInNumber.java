package LoopBasedPrograms;

public class CountDigitInNumber {
    public static void main(String[] args) {
        int num=0;
        int count=0;

        while(num>0){
            count++;
            num=num/10;
        }
        System.out.println("digits="+count);
    }
}
