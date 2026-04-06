
package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import net.proteanit.sql.DbUtils;


public class config {
    //Connection Method to SQLITE
public static Connection connectDB() {
        Connection con = null;
        try {
            Class.forName("org.sqlite.JDBC"); // Load the SQLite JDBC driver
            con = DriverManager.getConnection("jdbc:sqlite:shelter.db?busy_timeout=5000"); // Establish connection
            System.out.println("Connection Successful");
        } catch (Exception e) {
            System.out.println("Connection Failed: " + e);
        }
        return con;
    }

public void addRecord(String sql, Object... values) {
    try (Connection conn = this.connectDB(); // Use the connectDB method
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        // Loop through the values and set them in the prepared statement dynamically
        for (int i = 0; i < values.length; i++) {
            if (values[i] instanceof Integer) {
                pstmt.setInt(i + 1, (Integer) values[i]); // If the value is Integer
            } else if (values[i] instanceof Double) {
                pstmt.setDouble(i + 1, (Double) values[i]); // If the value is Double
            } else if (values[i] instanceof Float) {
                pstmt.setFloat(i + 1, (Float) values[i]); // If the value is Float
            } else if (values[i] instanceof Long) {
                pstmt.setLong(i + 1, (Long) values[i]); // If the value is Long
            } else if (values[i] instanceof Boolean) {
                pstmt.setBoolean(i + 1, (Boolean) values[i]); // If the value is Boolean
            } else if (values[i] instanceof java.util.Date) {
                pstmt.setDate(i + 1, new java.sql.Date(((java.util.Date) values[i]).getTime())); // If the value is Date
            } else if (values[i] instanceof java.sql.Date) {
                pstmt.setDate(i + 1, (java.sql.Date) values[i]); // If it's already a SQL Date
            } else if (values[i] instanceof java.sql.Timestamp) {
                pstmt.setTimestamp(i + 1, (java.sql.Timestamp) values[i]); // If the value is Timestamp
            } else {
                pstmt.setString(i + 1, values[i].toString()); // Default to String for other types
            }
        }

        pstmt.executeUpdate();
        System.out.println("Record added successfully!");
    } catch (SQLException e) {
        System.out.println("Error adding record: " + e.getMessage());
    }
    
}

public String authenticate(String sql, Object... values) {
        try (Connection conn = connectDB();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            for (int i = 0; i < values.length; i++) {
                pstmt.setObject(i + 1, values[i]);
            }

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("u_type"); // Siguroa nga "u_type" ang column name sa imong DB
                }
            }
        } catch (SQLException e) {
            System.out.println("Login Error: " + e.getMessage());
        }
        return null;
    }

public void displayData(String sql, javax.swing.JTable table) {
    try (Connection conn = connectDB(); 
         PreparedStatement pst = conn.prepareStatement(sql);
         ResultSet rs = pst.executeQuery()) {
        
        table.setModel(net.proteanit.sql.DbUtils.resultSetToTableModel(rs));
        // Pag-abot diri, automatic manirado ang conn, pst, ug rs
        
    } catch (SQLException e) {
        System.out.println("Error Displaying Data: " + e.getMessage());
    }
}
public boolean checkRecordExists(String sql, Object... values) {
        try (Connection conn = connectDB();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            for (int i = 0; i < values.length; i++) {
                pst.setObject(i + 1, values[i]);
            }
            
            try (ResultSet rs = pst.executeQuery()) {
                return rs.next(); 
            }
        } catch (SQLException e) {
            System.out.println("Check Record Error: " + e.getMessage());
            return false;
        }
    }


  public ResultSet getRecords(String sql) throws SQLException {
    Connection conn = connectDB(); // Nag-create og connection pero wala gi-close diri
    Statement stmt = conn.createStatement();
    return stmt.executeQuery(sql);
}

    public void updateRecords(String string) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public Connection getConnection() {
    return connectDB(); // return a valid Connection object
}
// Simplified and robust Update Method
public void updateRecord(String sql, Object... values) {
    // Ang try(...) mo-close sa pstmt ug conn bisan naay error
    try (Connection conn = connectDB(); 
         PreparedStatement pstmt = conn.prepareStatement(sql)) {
        
        for (int i = 0; i < values.length; i++) {
            pstmt.setObject(i + 1, values[i]);
        }
        
        pstmt.executeUpdate();
        System.out.println("Update Successful!");
    } catch (SQLException e) {
        System.out.println("Error updating record: " + e.getMessage());
    }
}
public void deleteRecord(String sql, Object... values) {
    try (Connection conn = connectDB(); 
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        for (int i = 0; i < values.length; i++) {
            pstmt.setObject(i + 1, values[i]);
        }

        pstmt.executeUpdate();
        System.out.println("Record deleted successfully!");
    } catch (SQLException e) {
        System.out.println("Error deleting record: " + e.getMessage());
    }
}
// Method para makuha ang usa ka value (sama sa COUNT)
public String getSingleValue(String sql, Object... values) {
        try (Connection conn = connectDB(); 
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            for (int i = 0; i < values.length; i++) {
                pstmt.setObject(i + 1, values[i]);
            }

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString(1);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error getSingleValue: " + e.getMessage());
        }
        return "0";
    }
// I-update kini sa imong config.java
public int insertRecord(String sql, Object... values) {
    try (Connection conn = connectDB(); 
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        // Dynamic setting sa parameters
        for (int i = 0; i < values.length; i++) {
            pstmt.setObject(i + 1, values[i]);
        }

        int rowsAffected = pstmt.executeUpdate();
        if (rowsAffected > 0) {
            System.out.println("Record inserted successfully!");
            return 1; // Success
        } else {
            return 0; // No rows inserted
        }
    } catch (SQLException e) {
        System.out.println("Insert Error: " + e.getMessage());
        return 0; // Error encountered
    }
}
public void executeUpdate(String sql, Object... values) {
        try (Connection conn = connectDB(); 
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            for (int i = 0; i < values.length; i++) {
                pstmt.setObject(i + 1, values[i]);
            }
            
            pstmt.executeUpdate();
            System.out.println("Operation Successful!");
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}


     
