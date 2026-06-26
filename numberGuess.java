//number Guessing game  {{COMPLETED}}

import java.util.Scanner;

public class numberGuess {
    public static void main(String[] args) {
        boolean match=true;int count=1;
        System.out.println("Enter a Number between 1 TO 100 to guess :");
        Scanner obj=new Scanner(System.in);

        int guess=(int) (Math.random()*100+1);
        while(match){
            int input=obj.nextInt();
           
            if(guess==input){
                System.out.println("-".repeat(30));
                System.out.println("-".repeat(30));
                System.out.println("woow you did it in : "+count+"'th attemp");
                match=false;
                obj.close();
            }
            else if(input>guess){
                System.out.println("you Entered too high");
                System.out.print("AGAIN Enter : ");
            }
            else{
                System.out.println("you Entered too loo");
                System.out.print("AGAIN Enter : ");
            }
            count++;
        }
        
    }
}
