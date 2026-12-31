import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class App {

    // Define the database URL prefix pointing to your local file
    private static final String DB_URL = "jdbc:sqlite:store_inventory.db";

    /**
     * Establishes a connection to the SQLite database.
     * @return Connection object
     */
    public static Connection connect() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(DB_URL);
        } catch (SQLException e) {
            System.out.println("Database connection failed: " + e.getMessage());
        }
        return conn;
    }

    /**
     * Creates the products table automatically if it doesn't exist yet.
     */
    public static void createNewTable() {
        // SQL statement to create a new table
        String sql = "CREATE TABLE IF NOT EXISTS products ("
                   + "  product_id INTEGER PRIMARY KEY AUTOINCREMENT,"
                   + "  product_name TEXT NOT NULL,"
                   + "  price REAL NOT NULL,"
                   + "  stock_qty INTEGER NOT NULL"
                   + ");";
        
        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {
            
            // Execute the SQL statement
            stmt.execute(sql);
            System.out.println("Success: 'products' table is ready!");
            
        } catch (SQLException e) {
            System.out.println("Error creating table: " + e.getMessage());
        }
    }

    /**
     * Helper method to easily insert a product into the table.
     */
    public static void insertProduct(String name, double price, int qty) {
        String sql = "INSERT INTO products(product_name, price, stock_qty) VALUES(?,?,?)";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            // Set the values dynamically to avoid SQL injection security flaws
            pstmt.setString(1, name);
            pstmt.setDouble(2, price);
            pstmt.setInt(3, qty);
            
            pstmt.executeUpdate();
            System.out.println("Success: Inserted " + name + " into inventory.");
            
        } catch (SQLException e) {
            System.out.println("Error inserting product: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        System.out.println("Initializing Database...");
        
        // 1. Initialize the table layout
        createNewTable();

        // 2. Try inserting a sample testing item
        insertProduct("Parle-G Biscuit", 10.00, 50);
        insertProduct("Amul Butter 100g", 56.00, 20);
    }
}