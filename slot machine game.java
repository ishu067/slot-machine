
import java.util.Scanner;
import java.util.Random;
public class Main {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int balance = 100;
        int bet;
        String[] row;
        int getpayout;
        String playAgain;

        System.out.println("********************************");
        System.out.println("    Welcome to Machine Slots    ");
        System.out.println("Symbols : 😍 ❤️ 😎 🤩 🤤 🫠");
        System.out.println("********************************");

        while(balance > 0){
            System.out.println("\nCurrent amount : " + balance);
            System.out.print("Enter the bet amount : ");
            bet = scan.nextInt();
            scan.nextLine();

            if(balance < bet){
                System.out.println("Insufficient funds");
            }
            else if(bet < 0){
                System.out.println("Bet must be grater than 0");
            }
            else{
                balance -= bet;
            }
            System.out.println("Spinning........");

            row = spinning();
            getpayout = payout(row,bet);
            if (getpayout > 0 ){
                System.out.println("You won $" + getpayout);
            }
            else{
                System.out.println("Sorry you lost this round");
            }
            System.out.print("Do you want to play again (Y/N) : ");
            playAgain = scan.nextLine().toLowerCase();

            if(playAgain.equals("y")){
                continue;
            }
            else{
                System.out.println("Total balance : " + balance);
                System.out.println("ThankYou for playing.");
                System.out.println("Exit.......");
                break;
            }

        }
        scan.close();
    }
    static String[] spinning(){
        String[] symbols = {"😍","❤","😎","🤩","🤤","🫠"};
        String[] row = new String[3];
        Random random = new Random();

        for(int i = 0; i< row.length; i++ ){
            row[i] = symbols[random.nextInt(symbols.length)];
        }
        System.out.println("*****************");
        System.out.println(" " + String.join(" | ",row));
        System.out.println("*****************");
        return row;
    }
    static int payout(String[] row, int bet){
        if(row[0].equals(row[1]) && row[1].equals(row[2])){
            return switch(row[0]){
                case "😍" -> bet *3;
                case "❤" -> bet *4;
                case "😎" -> bet *5;
                case "🤩" -> bet *6;
                case "🤤" -> bet *7;
                case "🫠" -> bet *9;
                default -> 0;
            };
        }
        else if(row[0].equals(row[1])){
            return switch(row[0]){
                case "😍" -> bet *2;
                case "❤" -> bet *3;
                case "😎" -> bet *4;
                case "🤩" -> bet *5;
                case "🤤" -> bet *6;
                case "🫠" -> bet *7;
                default -> 0;
            };
        }
        else if(row[1].equals(row[2])){
            return switch(row[1]){
                case "😍" -> bet *2;
                case "❤" -> bet *3;
                case "😎" -> bet *4;
                case "🤩" -> bet *5;
                case "🤤" -> bet *6;
                case "🫠" -> bet *7;
                default -> 0;
            };
        }
        else if(row[0].equals(row[2])){
            return switch(row[0]){
                case "😍" -> bet *2;
                case "❤" -> bet *3;
                case "😎" -> bet *4;
                case "🤩" -> bet *5;
                case "🤤" -> bet *6;
                case "🫠" -> bet *7;
                default -> 0;
            };
        }
        return 0;
    }

}
