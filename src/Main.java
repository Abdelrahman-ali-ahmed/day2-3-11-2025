import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main (String[] args){
//      boolean isStudent =true;

//      boolean isSenior;
//      double price = 9.99;
//      if(isStudent){
//          System.out.println("you get student discount");
//          price *=0.9;
//      }else{
//          price *=1;
//      }
//        System.out.printf("the price of ticket is:$%.2f",price);
        String name= "    Abdelrahman    ";
        Scanner scanner=new Scanner(System.in);
        char letter =name.charAt(3);
        int index= name.lastIndexOf("a");
        int len=name.length();

        System.out.println("please inter your email :");
        String email= scanner.nextLine();        name=name.toLowerCase();
//        name=name.replace("a","e");
        name=name.toUpperCase();
        name=name.trim();
       String username=email.substring(0,email.indexOf("@"));
       String domain= email.substring(email.indexOf("@")+1);

        System.out.println(len);
        System.out.println(index);
        System.out.println(name);
        System.out.println(letter);
        System.out.println(name.isEmpty());
        System.out.println(name.contains("X"));
        System.out.println(name.equals("pass"));
        System.out.println(domain);
        System.out.println(username);
        System.out.println(name.substring(0,5));
        scanner.close();
    }
}
