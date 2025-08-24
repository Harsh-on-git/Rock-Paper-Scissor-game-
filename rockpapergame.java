import java .util.Scanner;
import java .util.Random;



public class rockpapergame {
    public static void main(String[] args) {
      /* 0 for rock
      1 for paper
      2 for scissor*/

        Scanner sc = new Scanner(System.in); 
        System.out.println("enter 0 for rock\t 1 for paper\t 2 for scissor");
        int userinput = sc.nextInt();

        Random random = new Random();
        int computerinput = random.nextInt(3);

        if (userinput == computerinput) {
            System.out.println("DRAW");
        }
        else if (userinput==1 && computerinput==0 || userinput==0 && computerinput==2 || userinput==2 && computerinput==1 ) {
            System.out.println("YOU WIN");
            
        }
        else {
            System.out.println("computer win");
        }
        System.out.println("computre choice: " +computerinput);

        if (computerinput==0) {
            System.out.println("computer choice : rock");
            
        }
else if (computerinput==1){
    System.out.println("computer choice : paper");
}
else if(computerinput==2){
    System.out.println("computer cjoice : scissor");
}
sc.close();
    
    
    }}
