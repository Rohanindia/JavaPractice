import java.io.*;
public class Charecter {
    public static void main(String[] args) {
        for(int i=0;i<10;i++){
            if(i==5){
                continue;
            }
            if(i==6){
                break;
            }
            System.out.println(i);
        }
    }
}