import java.util.*;

// ==========================================
// CLASS 2: ABSTRACT DICTIONARY SERVICE
// Demonstrates ABSTRACTION
// ==========================================

abstract class DictionaryService {

    protected DictionaryStore store;

    public DictionaryService(DictionaryStore store) {
        this.store = store;
        loadWords();
    }

    // Abstract methods
    abstract void displayHeader();

    abstract void displayWelcomeMessage();


    // ==========================================
    // LOAD DEFAULT WORDS
    // ==========================================

    protected void loadWords() {

        addDefaultWord("java",
                "Java is an object-oriented programming language.");

        addDefaultWord("computer",
                "An electronic device used to process data.");

        addDefaultWord("programming",
                "The process of writing computer instructions.");

        addDefaultWord("algorithm",
                "A step-by-step procedure to solve a problem.");

        addDefaultWord("database",
                "An organized collection of data.");

        addDefaultWord("network",
                "A group of connected computers.");

        addDefaultWord("software",
                "A collection of programs and instructions.");

        addDefaultWord("hardware",
                "Physical components of a computer.");

        addDefaultWord("developer",
                "A person who creates software.");

        addDefaultWord("education",
                "The process of gaining knowledge.");

        addDefaultWord("technology",
                "Application of scientific knowledge.");

        addDefaultWord("inheritance",
                "A feature of OOP where one class acquires another class properties.");

        addDefaultWord("polymorphism",
                "The ability of an object to take multiple forms.");

        addDefaultWord("encapsulation",
                "Wrapping data and methods into a single unit.");

        addDefaultWord("abstraction",
                "Hiding implementation details and showing essential features.");

        addDefaultWord("object",
                "An instance of a class.");

        addDefaultWord("class",
                "A blueprint used to create objects.");

        addDefaultWord("method",
                "A block of code that performs a specific task.");

        addDefaultWord("array",
                "A collection of elements of the same data type.");

        addDefaultWord("exception",
                "An event that interrupts normal program execution.");
    }


    // Add default word only if it does not exist
    private void addDefaultWord(String word, String meaning) {

        if (!store.contains(word)) {
            store.add(word, meaning);
        }
    }


    // ==========================================
    // SEARCH WORD
    // ==========================================

    public void searchWord(Scanner sc) {

        System.out.print("Enter word to search: ");
        String word = sc.nextLine().toLowerCase().trim();

        if (store.contains(word)) {

            System.out.println("\nWord: " + word);
            System.out.println("Meaning: " + store.getMeaning(word));

        } else {

            System.out.println("\nWord not found!");
            suggestWords(word, sc);
        }
    }


    // ==========================================
    // ADD NEW WORD
    // ==========================================

    public void addWord(Scanner sc) {

        System.out.print("Enter new word: ");
        String word = sc.nextLine().toLowerCase().trim();

        if (word.isEmpty()) {
            System.out.println("Word cannot be empty!");
            return;
        }

        if (store.contains(word)) {
            System.out.println("Word already exists!");
            return;
        }

        System.out.print("Enter meaning: ");
        String meaning = sc.nextLine().trim();

        if (meaning.isEmpty()) {
            System.out.println("Meaning cannot be empty!");
            return;
        }

        store.add(word, meaning);

        System.out.println("Word added successfully!");
    }


    // ==========================================
    // UPDATE WORD MEANING
    // ==========================================

    public void updateWord(Scanner sc) {

        System.out.print("Enter word to update: ");
        String word = sc.nextLine().toLowerCase().trim();

        if (store.contains(word)) {

            System.out.print("Enter new meaning: ");
            String meaning = sc.nextLine().trim();

            if (meaning.isEmpty()) {
                System.out.println("Meaning cannot be empty!");
                return;
            }

            store.add(word, meaning);

            System.out.println("Meaning updated successfully!");

        } else {

            System.out.println("Word not found!");
            suggestWords(word, sc);
        }
    }


    // ==========================================
    // DELETE WORD
    // ==========================================

    public void deleteWord(Scanner sc) {

        System.out.print("Enter word to delete: ");
        String word = sc.nextLine().toLowerCase().trim();

        if (store.contains(word)) {

            store.remove(word);

            System.out.println("Word deleted successfully!");

        } else {

            System.out.println("Word not found!");
        }
    }


    // ==========================================
    // DISPLAY WORDS ALPHABETICALLY
    // ==========================================

    public void displayWords() {

        if (store.isEmpty()) {
            System.out.println("Dictionary is empty!");
            return;
        }

        System.out.println("\n----- ALL DICTIONARY WORDS -----");

        TreeMap<String, String> sortedDictionary =
                store.getSortedDictionary();

        for (Map.Entry<String, String> entry :
                sortedDictionary.entrySet()) {

            System.out.println(entry.getKey() + " : " +
                    entry.getValue());
        }
    }


    // ==========================================
    // CALCULATE EDIT DISTANCE
    // ==========================================

    public int editDistance(String word1, String word2) {

        int m = word1.length();
        int n = word2.length();

        int[][] dp = new int[m + 1][n + 1];

        for (int i = 0; i <= m; i++) {
            dp[i][0] = i;
        }

        for (int j = 0; j <= n; j++) {
            dp[0][j] = j;
        }

        for (int i = 1; i <= m; i++) {

            for (int j = 1; j <= n; j++) {

                if (word1.charAt(i - 1) ==
                        word2.charAt(j - 1)) {

                    dp[i][j] = dp[i - 1][j - 1];

                } else {

                    int insert = dp[i][j - 1];
                    int delete = dp[i - 1][j];
                    int replace = dp[i - 1][j - 1];

                    dp[i][j] = 1 +
                            Math.min(insert,
                                    Math.min(delete, replace));
                }
            }
        }

        return dp[m][n];
    }


    // ==========================================
    // WORD SUGGESTION
    // ==========================================

    public void suggestWords(String input, Scanner sc) {

        input = input.trim().toLowerCase();

        if (input.isEmpty()) {
            System.out.println("Please enter something.");
            return;
        }

        ArrayList<String> suggestions = new ArrayList<>();

        for (String word : store.getWords()) {

            String meaning =
                    store.getMeaning(word).toLowerCase();

            if ((word.startsWith(input) ||
                    meaning.contains(input))
                    && !word.equalsIgnoreCase(input)) {

                suggestions.add(word);
            }
        }

        Collections.sort(suggestions,
                String.CASE_INSENSITIVE_ORDER);

        if (suggestions.isEmpty()) {
            System.out.println("No matching words found.");
            return;
        }

        System.out.println("\nDid you mean one of these words?");

        for (int i = 0; i < suggestions.size(); i++) {
            System.out.println((i + 1) + ". " +
                    suggestions.get(i));
        }

        System.out.println("0. Cancel");

        System.out.print("\nEnter your choice: ");

        try {

            int choice =
                    Integer.parseInt(sc.nextLine().trim());

            if (choice == 0) {

                System.out.println("Suggestion cancelled.");

            } else if (choice >= 1 &&
                    choice <= suggestions.size()) {

                String selectedWord =
                        suggestions.get(choice - 1);

                System.out.println("\nWord: " + selectedWord);
                System.out.println("Meaning: " +
                        store.getMeaning(selectedWord));

            } else {

                System.out.println("Invalid choice.");
            }

        } catch (NumberFormatException e) {

            System.out.println("Please enter a valid number.");
        }
    }


    // ==========================================
    // MAIN APPLICATION MENU
    // ==========================================

    public void start() {

        displayHeader();

        Scanner sc = new Scanner(System.in);

        System.out.print("\nPlease enter your name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            name = "User";
        }

        System.out.println("\nWelcome, " + name + "!");

        displayWelcomeMessage();

        int choice = 0;

        do {

            System.out.println("\nMAIN MENU");
            System.out.println("1. Search Word");
            System.out.println("2. Add New Word");
            System.out.println("3. Update Word Meaning");
            System.out.println("4. Delete Word");
            System.out.println("5. Display All Words");
            System.out.println("6. Word Suggestion");
            System.out.println("7. Exit");

            System.out.print("\nEnter your choice: ");

            try {

                choice = Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number!");
                choice = 0;
                continue;
            }

            switch (choice) {

                case 1:
                    searchWord(sc);
                    break;

                case 2:
                    addWord(sc);
                    break;

                case 3:
                    updateWord(sc);
                    break;

                case 4:
                    deleteWord(sc);
                    break;

                case 5:
                    displayWords();
                    break;

                case 6:

                    System.out.print(
                            "Enter a word, starting letters, or meaning: ");

                    String input =
                            sc.nextLine().toLowerCase().trim();

                    if (store.contains(input)) {

                        System.out.println("\nWord already exists!");
                        System.out.println("Meaning: " +
                                store.getMeaning(input));

                    } else {

                        suggestWords(input, sc);
                    }

                    break;

                case 7:
                    System.out.println(
                            "\nThank you for using Dictionary!");
                    break;

                default:
                    System.out.println(
                            "Invalid choice! Try again.");
            }

        } while (choice != 7);

        sc.close();
    }
}