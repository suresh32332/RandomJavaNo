import java.util.*;;

public class GuessNumber {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int guessNo = random.nextInt(10) +1;
        int userNo = 0;
        int attempts = 0;
     

        System.out.println("Wel come to Guess Number Game ");
        System.out.println("Guess Number  1 to 10 : ");
 

        while (userNo != guessNo) {
               System.out.println("Enter your No : ");
               userNo = sc.nextInt();
               attempts++;
      
           if(userNo < guessNo) {
                System.out.println("Too Low try Again !");
                System.out.println("correct no : " + guessNo);
              
            }
            else if(userNo > guessNo) {
                System.out.println("Too High try Again ! ");
                System.out.println("correct no : " + guessNo);
             
            }
            else {
                System.out.println("Your Guess No : " + userNo + " \n Your Attempts : " + attempts);
            }
            
        }
    
        
        sc.close();
    }
}
