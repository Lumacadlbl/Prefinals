package main;

import config.config;
import java.util.*;

public class main {

    // ===================== VIEW FUNCTIONS =====================
    public static void viewPeople() {
        String query = "SELECT * FROM people_tbl";
        String[] headers = {"ID", "Name", "Contact", "Role"};
        String[] columns = {"people_id", "name", "contact", "role"};
        config conf = new config();
        conf.viewRecords(query, headers, columns);
    }

    public static void viewRecords() {
        String query = "SELECT * FROM record_tbl";
        String[] headers = {"ID", "Complainant", "Offender", "Date", "Description", "Status"};
        String[] columns = {"record_id", "complainant_id", "offender_id", "incident_date", "description", "status"};
        config conf = new config();
        conf.viewRecords(query, headers, columns);
    }

    public static void viewEvidence() {
        String query = "SELECT * FROM evidence_tbl";
        String[] headers = {"ID", "Record ID", "Type", "Content"};
        String[] columns = {"evidence_id", "record_id", "evidence_type", "content"};
        config conf = new config();
        conf.viewRecords(query, headers, columns);
    }

    // ===================== MAIN FUNCTION =====================
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        config conf = new config();

        int choice;
        do {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Email: ");
                    String loginEmail = sc.nextLine();
                    System.out.print("Enter Password: ");
                    String loginPass = sc.nextLine();

                    String loginQry = "SELECT * FROM user_tbl WHERE u_email = ? AND u_password = ?";
                    List<Map<String, Object>> loginResult = conf.fetchRecords(loginQry, loginEmail, loginPass);

                    if (loginResult.isEmpty()) {
                        System.out.println("INVALID CREDENTIALS");
                    } else {
                        Map<String, Object> user = loginResult.get(0);
                        String role = user.get("u_role").toString();
                        String name = user.get("u_name").toString();

                        System.out.println("\nLOGIN SUCCESS! Welcome, " + name + " (" + role + ")");

                        // Directly call role-based menu
                        blotterMenu(sc, conf, role);
                    }
                    break;

                case 2:
                    System.out.print("Enter Name: ");
                    String regName = sc.nextLine();
                    System.out.print("Enter Email: ");
                    String regEmail = sc.nextLine();

                    while (true) {
                        String checkQry = "SELECT * FROM user_tbl WHERE u_email = ?";
                        List<Map<String, Object>> res = conf.fetchRecords(checkQry, regEmail);
                        if (res.isEmpty()) break;
                        System.out.print("Email already exists. Enter another: ");
                        regEmail = sc.nextLine();
                    }

                    System.out.println("Select User Role:");
                    System.out.println("1. Admin");
                    System.out.println("2. Secretary");
                    System.out.println("3. Official");
                    int roleChoice = sc.nextInt();
                    sc.nextLine();
                    String regRole = (roleChoice == 1) ? "Admin" : (roleChoice == 2 ? "Secretary" : "Official");

                    System.out.print("Enter Password: ");
                    String regPass = sc.nextLine();

                    String regSql = "INSERT INTO user_tbl(u_name, u_email, u_password, u_role) VALUES (?, ?, ?, ?)";
                    conf.addRecord(regSql, regName, regEmail, regPass, regRole);
                    System.out.println("Account Registered!");
                    break;

                case 3:
                    System.out.println("Exiting System...");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (true);
    }

    // ===================== ROLE-BASED MENU =====================
    public static void blotterMenu(Scanner sc, config conf, String role) {
        switch (role.toLowerCase()) {
            case "admin":
                adminMenu(sc, conf);
                break;
            case "secretary":
                secretaryMenu(sc, conf);
                break;
            case "official":
                officialMenu(sc, conf);
                break;
            default:
                System.out.println("Unknown role!");
        }
    }

    // ===================== ADMIN MENU =====================
    public static void adminMenu(Scanner sc, config conf) {
        while (true) {
            System.out.println("\n=== ADMIN MENU ===");
            System.out.println("1. Add Individual");
            System.out.println("2. File Blotter Case");
            System.out.println("3. Add Evidence");
            System.out.println("4. View Data");
            System.out.println("5. Update Case Record");
            System.out.println("6. Delete Case Record");
            System.out.println("7. Logout");
            System.out.print("Enter Choice: ");
            int choi = sc.nextInt();
            sc.nextLine();

            switch (choi) {
                case 1:
                    addIndividual(sc, conf);
                    break;
                case 2: 
                    fileCase(sc, conf);
                    break;
                case 3:
                    addEvidence(sc, conf);
                    break;
                case 4: 
                    viewDataMenu(sc);
                    break;
                case 5:
                    updateRecord(sc, conf);
                    break;
                case 6: 
                    deleteRecord(sc, conf);
                    break;
                case 7:
                {
                    System.out.println("Logging out...");
                    return;
                }
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // ===================== SECRETARY MENU =====================
    public static void secretaryMenu(Scanner sc, config conf) {
        while (true) {
            System.out.println("\n=== SECRETARY MENU ===");
            System.out.println("1. Add Individual");
            System.out.println("2. File Blotter Case");
            System.out.println("3. View Data");
            System.out.println("4. Update Case Record");
            System.out.println("5. Logout");
            System.out.print("Enter Choice: ");
            int choi = sc.nextInt();
            sc.nextLine();

            switch (choi) {
                case 1:
                    addIndividual(sc, conf);
                    break;
                case 2: 
                    fileCase(sc, conf);
                    break;
                case 3:viewDataMenu(sc);
                
                break;
                case 4:
                    updateRecord(sc, conf);
                    break;
                case 5:
                {
                    System.out.println("Logging out...");
                    return;
                }
                default :
                    System.out.println("Invalid choice!");
            }
        }
    }

    // ===================== OFFICIAL MENU =====================
    public static void officialMenu(Scanner sc, config conf) {
        while (true) {
            System.out.println("\n=== OFFICIAL MENU ===");
            System.out.println("1. View Individuals");
            System.out.println("2. View Case Records");
            System.out.println("3. View Evidence");
            System.out.println("4. Logout");
            System.out.print("Enter Choice: ");
            int choi = sc.nextInt();

            switch (choi) {
                case 1:
                    viewPeople();
                    break;
                case 2:
                    viewRecords();
                    break;
                case 3: 
                    viewEvidence();
                    break;
                case 4: {
                    System.out.println("Logging out...");
                    return;
                }
                default:
                    
                    System.out.println("Invalid choice!");
            }
        }
    }

    // ===================== COMMON BLOTTTER FUNCTIONS =====================
    public static void addIndividual(Scanner sc, config conf) {
        System.out.println("=== Add Individual ===");
        System.out.print("Enter Name: ");
        String pname = sc.nextLine();
        System.out.print("Enter Contact: ");
        String pcontact = sc.nextLine();
        System.out.print("Enter Role (Complainant/Offender): ");
        String prole = sc.nextLine();
        String sql = "INSERT INTO people_tbl(name, contact, role) VALUES(?, ?, ?)";
        conf.addRecord(sql, pname, pcontact, prole);
    }

    public static void fileCase(Scanner sc, config conf) {
        viewPeople();
        System.out.println("=== File Blotter Case ===");
        System.out.print("Enter Complainant ID: ");
        int cid = sc.nextInt();
        System.out.print("Enter Offender ID: ");
        int oid = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Date (YYYY-MM-DD): ");
        String date = sc.nextLine();
        System.out.print("Enter Case Description: ");
        String des = sc.nextLine();
        System.out.print("Status (Active/Settled): ");
        String statRec = sc.nextLine();
        String sql2 = "INSERT INTO record_tbl (complainant_id, offender_id, incident_date, description, status) VALUES (?, ?, ?, ?, ?)";
        conf.addRecord(sql2, cid, oid, date, des, statRec);
    }

    public static void addEvidence(Scanner sc, config conf) {
        viewRecords();
        System.out.println("=== Add Evidence ===");
        System.out.print("Enter Case Record ID: ");
        int reid = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Evidence Type: ");
        String evi = sc.nextLine();
        System.out.print("Enter Evidence Content: ");
        String conev = sc.nextLine();
        String sql3 = "INSERT INTO evidence_tbl (record_id, evidence_type, content) VALUES (?, ?, ?)";
        conf.addRecord(sql3, reid, evi, conev);
    }

    public static void viewDataMenu(Scanner sc) {
        System.out.println("1. View Individuals");
        System.out.println("2. View Case Records");
        System.out.println("3. View Evidence");
        int act = sc.nextInt();
        switch (act) {
            case 1: 
                viewPeople();
                break;
            case 2: 
                viewRecords();
                break;
            case 3: 
                viewEvidence();
                break;
        }
    }

    public static void updateRecord(Scanner sc, config conf) {
        viewRecords();
        System.out.println("=== Update Case Record ===");
        System.out.print("Enter Record ID: ");
        int idr = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter New Date (YYYY-MM-DD): ");
        String ndate = sc.nextLine();
        System.out.print("Enter New Description: ");
        String ndes = sc.nextLine();
        System.out.print("New Status (Active/Settled): ");
        String nstat = sc.nextLine();
        String sqlUpdate = "UPDATE record_tbl SET incident_date = ?, description = ?, status = ? WHERE record_id = ?";
        conf.updateRecord(sqlUpdate, ndate, ndes, nstat, idr);
    }

    public static void deleteRecord(Scanner sc, config conf) {
        viewRecords();
        System.out.print("Enter Record ID to Delete: ");
        int del = sc.nextInt();
        String sqlDelete = "DELETE FROM record_tbl WHERE record_id = ?";
        conf.deleteRecord(sqlDelete, del);
    }
}
