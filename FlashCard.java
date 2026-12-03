import java.io.*;
import java.util.*;

public class FlashCard
{
    public static void main(String[] args) throws IOException 
    {
        // Create your map, you can assume it will always be <String, String>
        Map<String, String> flashcards = new HashMap<>();
        
        // Set up file reading   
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
        //replace false with the appropriate method call
        while (!done)   // Reads the key/value pairs from the file and puts them into the map   
        {
            if(info.hasNext()){
                key = info.next().trim();  
            value = info.next().trim();
            info.nextLine();
            
            //Add the <key, value> pair to the map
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
            choice = scan.nextLine().trim();
            if(choice.equals("1")){
                option(valueInfo, flashcards, fileName);
            }
            else if(choice.equals("2")){
                quiz(flashcards);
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
        Scanner scan = new Scanner(System.in);
        String input = "";
        boolean stringY = false;
        String pair = "";
        
        // Interact with user, getting keys and displaying value
        while(!stringY){
            boolean again = false;
            boolean add = false;
            
            try{
                System.out.println("Enter a String");
                input = scan.nextLine();
                
            }
            catch(Exception e){
                scan.next();
                System.out.print("That was not a string please try again.");
            }
            if (flashcards.containsKey(input)) {
                    System.out.println(valueInfo + flashcards.get(input));
                    stringY = true;
                }
                else {
                    System.out.println("No information avalible. Would you like to add this term to the set?");
                    add = scan.nextBoolean();
                    scan.nextLine();
                    if(add){
                        System.out.println("What is the pair to this term?");
                        pair = scan.nextLine();
                        flashcards.put(input, pair);
                        try (BufferedWriter output = new BufferedWriter(new FileWriter(fileName, true))) { //used the Github AI to write this
                            output.write(input + "#" + pair);
                            output.newLine();
                        }
                    }
                }
                    
            while(!again){
                try{
                System.out.println("Do you want to try again? (True/False)");
                stringY = !scan.nextBoolean();
                scan.nextLine();
                again = true;
            }
            catch(Exception e){
                scan.next();
                System.out.println("Please enter True or False.");
            }
            }
            
            
        }
        
    }

    public static void quiz(Map<String, String> flashcards) {
        if (flashcards.isEmpty()) {
            System.out.println("There are no flashcards to quiz.");
            return;
        }

        List<String> keys = new ArrayList<>(flashcards.keySet());
        Collections.shuffle(keys); //used ai to write this line
        Scanner scan = new Scanner(System.in);
        int correct = 0;

        for (String key : keys) {
            System.out.println("What is the pair for: " + key + "?");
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

