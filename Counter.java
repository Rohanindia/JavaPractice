import java.io.*;
import java.util.*;
public class Counter{
public static void main(String[] args){
int i=1,sum=0;
System.out.println("enter the numbr");
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();

while(i<=n){
sum += i;
i++;
}
System.out.println(" "+sum);


}
}