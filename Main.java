import java.sql.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/todo_db";

        String user = "root";

        String password = "Sreemanth@1234";

        try {

            // Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create Connection
            Connection con =
                    DriverManager.getConnection(
                            url,
                            user,
                            password
                    );

            while(true) {

                System.out.println("\n========== TODO MANAGEMENT SYSTEM ==========");

                System.out.println("1. Add Task");
                System.out.println("2. View Tasks");
                System.out.println("3. Delete Task");
                System.out.println("4. Update Task");
                System.out.println("5. Complete Task");
                System.out.println("6. Search Task");
                System.out.println("7. Exit");

                System.out.print("Choose Option: ");

                int choice = sc.nextInt();
                sc.nextLine();

                // =========================================
                // ADD TASK
                // =========================================

                if(choice == 1) {

                    System.out.print("Enter Task: ");

                    String task = sc.nextLine();

                    String sql =
                            "INSERT INTO tasks(task_name, status) VALUES(?, ?)";

                    PreparedStatement ps =
                            con.prepareStatement(sql);

                    ps.setString(1, task);
                    ps.setString(2, "Pending");

                    ps.executeUpdate();

                    System.out.println("✅ Task Added Successfully!");
                }

                // =========================================
                // VIEW TASKS
                // =========================================

                else if(choice == 2) {

                    String sql =
                            "SELECT * FROM tasks";

                    Statement st =
                            con.createStatement();

                    ResultSet rs =
                            st.executeQuery(sql);

                    System.out.println("\n========== TASK LIST ==========");

                    boolean found = false;

                    while(rs.next()) {

                        found = true;

                        System.out.println(
                                rs.getInt("id")
                                + " -> "
                                + rs.getString("task_name")
                                + " | Status: "
                                + rs.getString("status")
                        );
                    }

                    if(!found) {

                        System.out.println("No Tasks Found!");
                    }
                }

                // =========================================
                // DELETE TASK
                // =========================================

                else if(choice == 3) {

                    System.out.print("Enter Task ID to Delete: ");

                    int id = sc.nextInt();

                    String sql =
                            "DELETE FROM tasks WHERE id=?";

                    PreparedStatement ps =
                            con.prepareStatement(sql);

                    ps.setInt(1, id);

                    int rows = ps.executeUpdate();

                    if(rows > 0) {

                        System.out.println("✅ Task Deleted Successfully!");
                    }

                    else {

                        System.out.println("❌ Task ID Not Found!");
                    }
                }

                // =========================================
                // UPDATE TASK
                // =========================================

                else if(choice == 4) {

                    System.out.print("Enter Task ID to Update: ");

                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Task: ");

                    String newTask = sc.nextLine();

                    String sql =
                            "UPDATE tasks SET task_name=? WHERE id=?";

                    PreparedStatement ps =
                            con.prepareStatement(sql);

                    ps.setString(1, newTask);
                    ps.setInt(2, id);

                    int rows = ps.executeUpdate();

                    if(rows > 0) {

                        System.out.println("✅ Task Updated Successfully!");
                    }

                    else {

                        System.out.println("❌ Task ID Not Found!");
                    }
                }

                // =========================================
                // COMPLETE TASK
                // =========================================

                else if(choice == 5) {

                    System.out.print("Enter Task ID to Complete: ");

                    int id = sc.nextInt();

                    String sql =
                            "UPDATE tasks SET status='Completed' WHERE id=?";

                    PreparedStatement ps =
                            con.prepareStatement(sql);

                    ps.setInt(1, id);

                    int rows = ps.executeUpdate();

                    if(rows > 0) {

                        System.out.println("✅ Task Marked as Completed!");
                    }

                    else {

                        System.out.println("❌ Task ID Not Found!");
                    }
                }

                // =========================================
                // SEARCH TASK
                // =========================================

                else if(choice == 6) {

                    System.out.print("Enter Keyword to Search: ");

                    String keyword = sc.nextLine();

                    String sql =
                            "SELECT * FROM tasks WHERE task_name LIKE ?";

                    PreparedStatement ps =
                            con.prepareStatement(sql);

                    ps.setString(1, "%" + keyword + "%");

                    ResultSet rs =
                            ps.executeQuery();

                    System.out.println("\n========== SEARCH RESULTS ==========");

                    boolean found = false;

                    while(rs.next()) {

                        found = true;

                        System.out.println(
                                rs.getInt("id")
                                + " -> "
                                + rs.getString("task_name")
                                + " | Status: "
                                + rs.getString("status")
                        );
                    }

                    if(!found) {

                        System.out.println("❌ No Matching Tasks Found!");
                    }
                }

                // =========================================
                // EXIT
                // =========================================

                else if(choice == 7) {

                    System.out.println("✅ Exiting Program...");

                    break;
                }

                // =========================================
                // INVALID OPTION
                // =========================================

                else {

                    System.out.println("❌ Invalid Choice!");
                }
            }

            // Close Connection
            con.close();
        }

        catch(Exception e) {

            System.out.println(e);
        }
    }
}