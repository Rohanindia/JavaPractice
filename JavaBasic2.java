import java.util.*;
public class JavaBasic2{
public static void calculatesum(){
Scanner sc=new Scanner(System.in);
System.out.println("enter the value for a ");
int a=sc.nextInt();
System.out.println( "value for b");
int b=sc.nextInt();
int sum=a+b;
System.out.println("sum="+sum);
}
public static void main(String args[]){
calculatesum();
}
}