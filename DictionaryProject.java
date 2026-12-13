import java.util.*;

public class DictionaryProject extends DictionaryService {

    public DictionaryProject(DictionaryStore store) {
        super(store);
    }

    @Override
    void displayHeader() {

        System.out.println("======================================");
        System.out.println("   DICTIONARY AND WORD SUGGESTION TOOL");
        System.out.println("======================================");
    }

    @Override
    void displayWelcomeMessage() {

        System.out.println(
                "Get ready to explore the world of Java OOPs!");
    }

    public static void main(String[] args) {

        try (DictionaryStore store = new DictionaryStore()) {

            // Parent reference holding child object
            DictionaryService app =
                    new DictionaryProject(store);

            // Runtime polymorphism
            app.start();

        } catch (Exception e) {

            System.out.println("Application Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
