import java.io.*;
import java.util.*;

public class FlashCard
{
    public static void main(String[] args) throws IOException 
    {
        
        Map<String, String> flashcards = new HashMap<>();
        

        String fileName = "data/numbers.txt";
        FileReader fin = new FileReader(fileName);
        Scanner info = new Scanner(fin);
        // delimiters are # signs, line feeds,carriage returns
        info.useDelimiter("[#\\n\\r]");  
        
        // get information about the first key and value, 
        //which are the meanings of each <key, value> pair
        String keyInfo = info.next();
        String valueInfo = info.next();
        info.nextLine();

        
        String key;
        String value;

        boolean done = false;
        
        while (!done)  
        {
            if(info.hasNext()){
                key = info.next().trim();  
            value = info.next().trim();
            info.nextLine();
            
        
            flashcards.put(key, value);
           
        }
         else{
                done = true;
            }
            
    }
        String choice = "";
        Scanner scan = new Scanner(System.in);
        

        boolean correctChoice = false;
        while(!correctChoice){
            System.out.println("Select an option to continue:");
            System.out.println("1. Practice Terms");
            System.out.println("2. Complete a Quiz");
            System.out.println("3. Quit");
            if (!scan.hasNextLine()) {
                System.out.println("Goodbye.");
                correctChoice = true;
                continue;
            }
            choice = scan.nextLine().trim();
            if(choice.equals("1")){
                option(valueInfo, flashcards, fileName, scan);
            }
            else if(choice.equals("2")){
                quiz(flashcards, scan);
            }
            else if(choice.equals("3")){
                System.out.println("Goodbye.");
                correctChoice = true;
            }
            else{
            System.out.println("Invalid option.");
            System.out.println("Select a valid number");
            }
        }
        
        
        
    }

    public static void option(String valueInfo, Map<String, String> flashcards, String fileName) throws IOException {
        option(valueInfo, flashcards, fileName, new Scanner(System.in));
    }

    public static void option(String valueInfo, Map<String, String> flashcards, String fileName, Scanner scan) throws IOException {
        String input = "";
        boolean stringY = false;
        String pair = "";
        
   
        while(!stringY){
            boolean again = false;
            boolean add = false;
            
            System.out.println("Enter a String");
            if (!scan.hasNextLine()) {
                System.out.println("No more input. Returning to the menu.");
                return;
            }
            input = scan.nextLine().trim();

            if (flashcards.containsKey(input)) {
                    System.out.println(valueInfo + flashcards.get(input));
                    stringY = true;
                }
                else {
                    System.out.println("No information avalible. Would you like to add this term to the set?");
                    Boolean response = readBoolean(scan);
                    if (response == null) {
                        return;
                    }
                    add = response;
                    if(add){
                        System.out.println("What is the pair to this term?");
                        if (!scan.hasNextLine()) {
                            System.out.println("No more input. Returning to the menu.");
                            return;
                        }
                        pair = scan.nextLine();
                        flashcards.put(input, pair);
                        try (BufferedWriter output = new BufferedWriter(new FileWriter(fileName, true))) { //used the Github AI to write this
                            output.write(input + "#" + pair);
                            output.newLine();
                        }
                    }
                }
                    
            while(!again){
                System.out.println("Do you want to try again? (True/False)");
                Boolean response = readBoolean(scan);
                if (response == null) {
                    return;
                }
                stringY = !response;
                again = true;
            }
            
            
        }
        
    }

    private static Boolean readBoolean(Scanner scan) {
        while (scan.hasNextLine()) {
            String response = scan.nextLine().trim();
            if (response.equalsIgnoreCase("true")) {
                return true;
            }
            if (response.equalsIgnoreCase("false")) {
                return false;
            }
            System.out.println("Please enter True or False.");
        }
        System.out.println("No more input. Returning to the menu.");
        return null;
    }

    public static void quiz(Map<String, String> flashcards) {
        quiz(flashcards, new Scanner(System.in));
    }

    public static void quiz(Map<String, String> flashcards, Scanner scan) {
        if (flashcards.isEmpty()) {
            System.out.println("There are no flashcards to quiz.");
            return;
        }

        List<String> keys = new ArrayList<>(flashcards.keySet());
        Collections.shuffle(keys); //used ai to write this line
        int correct = 0;

        for (String key : keys) {
            System.out.println("What is the pair for: " + key + "?");
            if (!scan.hasNextLine()) {
                System.out.println("No more input. Quiz ended early.");
                return;
            }
            String answer = scan.nextLine().trim();
            String expected = flashcards.get(key).trim();

            if (answer.equalsIgnoreCase(expected)) {
                System.out.println("Correct!");
                correct++;
            } else {
                System.out.println("Incorrect. The correct answer is: " + expected);
            }
        }

        System.out.println("Quiz complete. You got " + correct + " out of " + keys.size() + " correct.");
    }
} 

