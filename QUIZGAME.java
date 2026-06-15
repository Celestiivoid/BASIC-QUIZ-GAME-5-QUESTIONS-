import java.util.Scanner;
public class QUIZGAME {
    static Scanner scanner = new Scanner(System.in);
    static String username = "admin";
    static String password = "1234";
    static int score = 0;
    public static void main(String[] args) {

        while(!LOGIN()) {
            continue;
        }

        while(true) {
            System.out.println("==========QUIZ-GAME==========");
            System.out.println("[1] START QUIZ");
            System.out.println("[2] EXIT");
            System.out.println("Enter an option: ");
            int option = -1;

            try {
                option = Integer.parseInt(scanner.nextLine());
                if(option < 1 || option >= 3) {
                    System.out.println("Out of range!");
                    continue;
                }
            } catch(NumberFormatException e) {
                System.out.println("Numbers only!");
                continue;
            }

            switch(option) {
                case 1 -> QUIZ();
                case 2 -> {
                    while(true) {
                        System.out.println("Do you want to exit? (Yes/No)");
                        String exit = scanner.nextLine();

                        if(exit.equalsIgnoreCase("No")) {
                            break;
                        }
                        else if(exit.equalsIgnoreCase("Yes")) {
                            return;
                        }
                        else {
                            System.out.println("Invalid input!");
                        }
                    }
                }
            }
        }
    }
    static boolean LOGIN() {
        System.out.println("QUIZ GAME LOGIN");
        System.out.println("USERNAME: ");
        String name = scanner.nextLine();

        System.out.println("PASSWORD: ");
        String pass = scanner.nextLine();

        if(name.isEmpty() || pass.isEmpty()) {
            System.out.println("Fields cannot be empty.");
            return false;
        }

        if(name.equals(username) && pass.equals(password)) {
            System.out.println("Login successful!");
            return true;
        }

        else {
            System.out.println("Invalid credentials!");
            return false;
        }
    }

    static void QUIZ() {
            while(true) {
            score = 0;
            System.out.println("Question 1/5");
            System.out.println("1.) What color is the apple? ");
            System.out.println("A. Blue");
            System.out.println("B. Violet");
            System.out.println("C. Red");
            System.out.println("D. Orange");

            System.out.println("Your answer: ");
            String answer = scanner.nextLine();
            
            if(!answer.equalsIgnoreCase("C")) {
                System.out.println("Incorrect!");
                System.out.println("Correct answer: C");
                System.out.println("Score: " + score);
            }
            else {
                System.out.println("Correct! the answer is: " + answer);
                score++;
                System.out.println("Score: " + score);
            }

            System.out.println("Question 2/5");
            System.out.println("2.) What color is banana?");
            System.out.println("A. Yellow");
            System.out.println("B. Violet");
            System.out.println("C. Red");
            System.out.println("D. Orange");
            System.out.println("Your answer: ");
            answer = scanner.nextLine();

            if(!answer.equalsIgnoreCase("A")) {
                System.out.println("Incorrect!");
                System.out.println("Correct answer: A");
                System.out.println("Score: " + score);
            }
            else {
                System.out.println("Correct! the answer is: " + answer);
                score++;
                System.out.println("Score: " + score);
            }

            System.out.println("Question 3/5");
            System.out.println("3.) What color is eggplant?");
            System.out.println("A. Yellow");
            System.out.println("B. Violet");
            System.out.println("C. Red");
            System.out.println("D. Orange");
            System.out.println("Your answer: ");
            answer = scanner.nextLine();

            if(!answer.equalsIgnoreCase("B")) {
                System.out.println("Incorrect!");
                System.out.println("Correct answer: B");
                System.out.println("Score: " + score);
            }
            else {
                System.out.println("Correct! the answer is: " + answer);
                score++;
                System.out.println("Score: " + score);
            }

            System.out.println("Question 4/5");
            System.out.println("4.) What color is watermelon?");
            System.out.println("A. Yellow");
            System.out.println("B. Violet");
            System.out.println("C. Red");
            System.out.println("D. Green");
            System.out.println("Your answer: ");
            answer = scanner.nextLine();

            if(!answer.equalsIgnoreCase("D")) {
                System.out.println("Incorrect!");
                System.out.println("Correct answer: D");
                System.out.println("Score: " + score);
            }
            else {
                System.out.println("Correct! the answer is: " + answer);
                score++;
                System.out.println("Score: " + score);
            }

            System.out.println("Question 5/5");
            System.out.println("5.) What color is Peach?");
            System.out.println("A. Yellow");
            System.out.println("B. Violet");
            System.out.println("C. Pink");
            System.out.println("D. Green");
            System.out.println("Your answer: ");
            answer = scanner.nextLine();

            if(!answer.equalsIgnoreCase("C")) {
                System.out.println("Incorrect!");
                System.out.println("Correct answer: C");
                System.out.println("Score: " + score);
            }
            else {
                System.out.println("Correct! the answer is: " + answer);
                score++;
                System.out.println("Score: " + score);
            }
            System.out.println("Congrats in completing the quiz!");
            System.out.println("Score: " + score + "/5");
            if(score >= 4) {
                System.out.println("Excellent");
            } else if(score >= 2) {
                System.out.println("Passed");
            } else if(score <= 1) {
                System.out.println("Failed");
            }
                while(true) {
                    System.out.println("Play Again? (Y/N)");
                    String action = scanner.nextLine();

                    if(action.equalsIgnoreCase("Y")) {
                        break;
                    }
                    else if(action.equalsIgnoreCase("N")) {
                        return;
                    }
                    else {
                        System.out.println("Invalid input.");
                    }
                }
            }
        
    }
}