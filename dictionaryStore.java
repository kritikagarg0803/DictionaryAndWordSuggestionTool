import java.util.*;
import java.sql.*;

// CLASS 1: DICTIONARY STORE
// Demonstrates ENCAPSULATION + JDBC

class DictionaryStore implements AutoCloseable {

    private HashMap<String, String> dictionary = new HashMap<>();

    private Connection con;

    // Constructor: Establish JDBC connection
    public DictionaryStore() throws SQLException {

        String url = "jdbc:mysql://localhost:3306/dictionary_db";
        String username = "root";
        String password = "Sohanigarg2612@";

        con = DriverManager.getConnection(url, username, password);

        System.out.println("MySQL Connected Successfully!");

        createTable();
        loadFromDatabase();
    }

    // Create table
    private void createTable() throws SQLException {

        String sql = "CREATE TABLE IF NOT EXISTS words (" +
                "word VARCHAR(100) PRIMARY KEY, " +
                "meaning TEXT NOT NULL)";

        try (Statement stmt = con.createStatement()) {
            stmt.executeUpdate(sql);
        }
    }

    // Load words from MySQL into HashMap
    private void loadFromDatabase() throws SQLException {

        String sql = "SELECT word, meaning FROM words";

        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                String word = rs.getString("word");
                String meaning = rs.getString("meaning");

                dictionary.put(word, meaning);
            }
        }

        System.out.println("Dictionary Loaded: " +
                dictionary.size() + " words");
    }

    // Add or update word in MySQL and HashMap
    public void add(String word, String meaning) {

        String sql = "INSERT INTO words (word, meaning) VALUES (?, ?) " +
                "ON DUPLICATE KEY UPDATE meaning = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, word);
            ps.setString(2, meaning);
            ps.setString(3, meaning);

            ps.executeUpdate();

            dictionary.put(word, meaning);

        } catch (SQLException e) {
            throw new RuntimeException("Error adding word", e);
        }
    }

    // Search word
    public String getMeaning(String word) {
        return dictionary.get(word);
    }

    // Check whether word exists
    public boolean contains(String word) {
        return dictionary.containsKey(word);
    }

    // Delete word from MySQL and HashMap
    public void remove(String word) {

        String sql = "DELETE FROM words WHERE word = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, word);
            ps.executeUpdate();

            dictionary.remove(word);

        } catch (SQLException e) {
            throw new RuntimeException("Error deleting word", e);
        }
    }

    // Check if dictionary is empty
    public boolean isEmpty() {
        return dictionary.isEmpty();
    }

    // Return sorted dictionary
    public TreeMap<String, String> getSortedDictionary() {
        return new TreeMap<>(dictionary);
    }

    // Return all words
    public Set<String> getWords() {
        return new HashSet<>(dictionary.keySet());
    }

    // Total number of words
    public int size() {
        return dictionary.size();
    }

    // Close database connection
    @Override
    public void close() throws SQLException {

        if (con != null && !con.isClosed()) {
            con.close();
            System.out.println("Database connection closed.");
        }
    }
}
