import java.util.*;

class Project {

    static String[][] supplier = new String[2][2];
    static int supplier_count = 0;
    static Scanner input = new Scanner(System.in);
   
    static String[] item_category = new String[2];
    static int item_count = 0;

    static String[][] code = new String[2][6];
    static int code_count = 0;

    static String user_name = "ovindi";
    static String password = "1234";

    private final static void clearConsole() {
        final String os = System.getProperty("os.name");
        try {
            if (os.equals("Linux")) {
                System.out.print("\033\143");
            } else if (os.equals("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (final Exception e) {
            System.err.println(e.getMessage());
        }
    }
        
    // Fixed: Improved array expansion method for suppliers
    public static void arraylength() {
        String[][] newsupplier = new String[supplier.length * 2][2];
        for (int i = 0; i < supplier_count; i++) {
            newsupplier[i][0] = supplier[i][0];
            newsupplier[i][1] = supplier[i][1];       
        }
        supplier = newsupplier;
    }

    public static void itemlength() {
        String[] newitem_category = new String[item_category.length * 2];
        for (int i = 0; i < item_count; i++) {
            newitem_category[i] = item_category[i];
        }
        item_category = newitem_category;
    }

    public static void expandCodeArray() {
        String[][] newcode = new String[code.length * 2][6];
        for (int i = 0; i < code_count; i++) {
            for (int j = 0; j < 6; j++) {
                newcode[i][j] = code[i][j];
            }
        }
        code = newcode;
    }

    public static void homePage() {
        clearConsole();
        
        System.out.println("\n+---------------------------------------------------------------------------------------------------------------+");
        System.out.println("|                                WELCOME TO IJSE STOCK MANAGEMENT SYSTEM                                        |");
        System.out.println("+---------------------------------------------------------------------------------------------------------------+\n");

        System.out.println("[1] Change the Credentials   [2] Supplier Manage ");
        System.out.println("[3] Stock Mange              [4] Log out ");
        System.out.println("[5] Exit the system \n");

        System.out.print("Enter an option to continue > ");
        String option = input.next();
        switch (option) {
            case "1":
                ChangetheCredentials();
                break;
            case "2":
                supplierManage();
                break;
            case "3":
                stockMange();
                break;
            case "4":
                loginPage();
                break;
            case "5":
                exit();
                break;
            default:
                System.out.println("Invalid option! Please try again.");
                homePage();
                break;
        }
    }

    public static void loginPage() {
        clearConsole();

        System.out.println("+--------------------------------------------------------------------------------------------------------------+");
        System.out.println("|                                                 LOGIN PAGE                                                   |");
        System.out.println("+--------------------------------------------------------------------------------------------------------------+\n");
       
        while (true) {
            System.out.print("User Name : ");
            String username = input.next();
        
            if (username.equals(user_name)) {
                while (true) {
                    System.out.print("\nPassword : ");
                    String pass = input.next();
                    if (pass.equals(password)) {
                        homePage();
                        return;
                    } else {
                        System.out.println("Password is incorrect. Please try again!\n");
                    }
                }
            } else {
                System.out.println("User name is invalid. Please try again!\n");
            }
        }
    }

    public static void ChangetheCredentials() {
        clearConsole();
        
        System.out.println("+--------------------------------------------------------------------------------------------------------------+");
        System.out.println("|                                         CREDENTIAL MANAGE                                                    |");
        System.out.println("+--------------------------------------------------------------------------------------------------------------+\n");

        while (true) {
            System.out.print("Please enter the name to verify it's you: ");
            String verify = input.next();
            if (verify.equals(user_name)) {
                System.out.println("Hey " + verify);
                
                while (true) {
                    System.out.print("\nEnter your current password: ");
                    String cpassword = input.next();
                    
                    if (cpassword.equals(password)) {
                        System.out.print("Enter your new password: ");
                        String ppassword = input.next();
                        password = ppassword;
                        System.out.print("\nPassword changed successfully! Do you want to go home page (Y/N): ");
                        String yesNo = input.next();

                        if (yesNo.equalsIgnoreCase("Y")) {
                            homePage();
                            return;
                        } else {
                            return;
                        }
                    } else {
                        System.out.println("Incorrect password. Try again!");
                    }
                }
            } else {
                System.out.println("Invalid user name. Try again!\n");
            }
        }
    }

    public static void supplierManage() {
        clearConsole();

        System.out.println("+---------------------------------------------------------------------------------------------------------------+");
        System.out.println("|                                           SUPPLIER MANAGE                                                     |");
        System.out.println("+---------------------------------------------------------------------------------------------------------------+\n");

        System.out.println("[1] Add Supplier          [2] Update Supplier");
        System.out.println("[3] Delete Supplier       [4] View Supplier ");
        System.out.println("[5] Search Supplier       [6] Home Page\n");

        System.out.print("Enter an option to continue > ");
        String option = input.next();

        switch (option) {
            case "1":
                addSupplier();
                break;
            case "2":
                updateSupplier();
                break;
            case "3":
                deleteSupplier();
                break;
            case "4":
                viewSupplier();
                break;
            case "5":
                searchSupplier();
                break;
            case "6":
                homePage();
                break;
            default:
                System.out.println("Invalid Option! Please choose between 1 - 6");
                supplierManage();
                break;
        }
    }

    public static void addSupplier() {
        clearConsole();
        System.out.println("+---------------------------------------------------------------------------------------------------------------+");
        System.out.println("|                                           ADD SUPPLIER                                                        |");
        System.out.println("+---------------------------------------------------------------------------------------------------------------+\n");

        while (true) {
            if (supplier_count >= supplier.length) {
                arraylength();
            }

            System.out.print("Supplier ID: ");
            String id = input.next();

            boolean duplicate = false;
            for (int i = 0; i < supplier_count; i++) {
                if (supplier[i][0] != null && supplier[i][0].equals(id)) {
                    duplicate = true;
                    break;
                }
            }

            if (duplicate) {
                System.out.println("Already exists. Try another ID.\n");
                continue;
            } 

            System.out.print("Supplier Name: ");
            String sname = input.next();

            supplier[supplier_count][0] = id;
            supplier[supplier_count][1] = sname;
            supplier_count++;

            System.out.print("\nSupplier added successfully! ");

            while (true) {
                System.out.print("Do you want to add another supplier? (Y/N) ");
                String again = input.next();
                if (again.equalsIgnoreCase("Y")) {
                    addSupplier();
                    break;
                } else if (again.equalsIgnoreCase("N")) {
                    supplierManage();
                    return;
                } else {
                    System.out.println("\nInvalid input! Please enter 'Y' or 'N'.");
                }
            }
        }
    }

    public static void updateSupplier() {
        clearConsole();
        System.out.println("+---------------------------------------------------------------------------------------------------------------+");
        System.out.println("|                                        UPDATE SUPPLIER                                                        |");
        System.out.println("+---------------------------------------------------------------------------------------------------------------+\n");

        if (supplier_count == 0) {
            System.out.println("No suppliers found. Please add suppliers first.");
            System.out.print("Press Enter to continue...");
            input.nextLine();
            input.nextLine();
            supplierManage();
            return;
        }

        while (true) {
            System.out.print("Supplier ID: ");
            String id = input.next();

            int index = -1;
            for (int i = 0; i < supplier_count; i++) {
                if (supplier[i][0].equals(id)) {
                    index = i;
                    break;
                }
            }
            
            if (index == -1) {
                System.out.println("Can't find supplier ID. Try again!\n");
                continue;
            }
            
            System.out.println("Supplier Name: " + supplier[index][1]);
            System.out.print("\nEnter the new supplier name: ");
            String newname = input.next();
            supplier[index][1] = newname;
            System.out.print("Updated Successfully! ");

            while (true) {
                System.out.print("Do you want to update another supplier? (Y/N) ");
                String again = input.next();
                if (again.equalsIgnoreCase("Y")) {
                    break;
                } else if (again.equalsIgnoreCase("N")) {
                    supplierManage();
                    return;
                } else {
                    System.out.println("Invalid input! Please enter 'Y' or 'N'.");
                }
            }
        }
    }

    public static void deleteSupplier() {
        clearConsole();

        System.out.println("+---------------------------------------------------------------------------------------------------------------+");
        System.out.println("|                                         DELETE SUPPLIER                                                       |");
        System.out.println("+---------------------------------------------------------------------------------------------------------------+\n");

        if (supplier_count == 0) {
            System.out.println("No suppliers found. Please add suppliers first.");
            System.out.print("Press Enter to continue...");
            input.nextLine();
            input.nextLine();
            supplierManage();
            return;
        }

        while (true) {
            System.out.print("Supplier ID: ");
            String id = input.next();

            int index = -1;
            for (int i = 0; i < supplier_count; i++) {
                if (supplier[i][0].equals(id)) {
                    index = i;
                    break;
                }
            }
            
            if (index == -1) {
                System.out.println("Can't find supplier ID. Try again!\n");
                continue;
            }
            
            for (int i = index; i < supplier_count - 1; i++) {
                supplier[i][0] = supplier[i + 1][0];
                supplier[i][1] = supplier[i + 1][1];
            }
            supplier[supplier_count - 1][0] = null;
            supplier[supplier_count - 1][1] = null;
            supplier_count--;

            System.out.println("Deleted successfully!");

            while (true) {
                System.out.print("Do you want to delete another? (Y/N): ");
                String again = input.next();
                if (again.equalsIgnoreCase("Y")) {
                    break;
                } else if (again.equalsIgnoreCase("N")) {
                    supplierManage();
                    return;
                } else {
                    System.out.println("Invalid input! Please enter 'Y' or 'N'.");
                }
            }
        }
    }
    
    public static void viewSupplier() {
        clearConsole();
        System.out.println("+---------------------------------------------------------------------------------------------------------------+");
        System.out.println("|                                           VIEW SUPPLIER                                                       |");
        System.out.println("+---------------------------------------------------------------------------------------------------------------+\n");
         
        if (supplier_count == 0) {
            System.out.println("No suppliers found in the system.");
        } else {
            System.out.println("\n+----------------------+--------------------------+");
            System.out.printf("| %-20s | %-24s |\n", "  Supplier Id", "    Supplier Name ");
            System.out.println("+----------------------+--------------------------+");

            for (int i = 0; i < supplier_count; i++) {
                System.out.printf("| %-20s | %-24s |\n", supplier[i][0], supplier[i][1]);
            }
            System.out.println("+----------------------+--------------------------+");
        }

        System.out.print("Do you want to go to the supplier manage (Y/N) ");
        String agein = input.next();
        if(agein.equalsIgnoreCase("Y")){
            supplierManage();
            return;
        }else{
            viewSupplier();
            return;
        }
        
    }

    public static void searchSupplier() {
        clearConsole();

        System.out.println("+---------------------------------------------------------------------------------------------------------------+");
        System.out.println("|                                          SEARCH SUPPLIER                                                      |");
        System.out.println("+---------------------------------------------------------------------------------------------------------------+\n");

        if (supplier_count == 0) {
            System.out.println("No suppliers found. Please add suppliers first.");
            System.out.print("Press Enter to continue...");
            input.nextLine();
            input.nextLine();
            supplierManage();
            return;
        }

        while (true) {
            System.out.print("Supplier ID: ");
            String id = input.next();

            int index = -1;
            for (int i = 0; i < supplier_count; i++) {
                if (supplier[i][0].equals(id)) {
                    index = i;
                    break;
                }
            }
            
            if (index == -1) {
                System.out.println("Can't find supplier ID. Try again!\n");
                continue;
            }
            
            System.out.println("Supplier Name: " + supplier[index][1]);
            
            while (true) {
                System.out.print("added successfully! Do you want to search another? (Y/N) ");
                String again = input.next();
                if (again.equalsIgnoreCase("Y")) {
                    break;
                } else if (again.equalsIgnoreCase("N")) {
                    supplierManage();
                    return;
                } else {
                    System.out.println("Invalid input! Please enter 'Y' or 'N'.");
                }
            }
            if (true) break; 
        }
    }

    public static void stockMange() {
        clearConsole();

        System.out.println("\n+----------------------------------------------------------------------------------------------------------------+");
        System.out.println("|                                             STOCK MANAGEMENT                                                   |");
        System.out.println("+----------------------------------------------------------------------------------------------------------------+\n");

        System.out.println("[1] Manage Item Categories    [2] Add Item ");
        System.out.println("[3] Get Items Supplier Wise   [4] View Items ");
        System.out.println("[5] Rank Items Per Unit Price [6] Home Page \n");

        System.out.print("Enter an option to continue > ");
        String option = input.next();

        switch (option) {
            case "1":
                manageItemCategories();
                break;
            case "2":
                addItem();
                break;
            case "3":
                supplierWise();
                break;
            case "4":
                viewItems();
                break;
            case "5":
                rankUnit();
                break;
            case "6":
                homePage();
                break;
            default:
                System.out.println("Invalid option! Please try again.");
                stockMange();
                break;
        }
    }

    public static void manageItemCategories() {
        clearConsole();

        System.out.println("+---------------------------------------------------------------------------------------------------------------+");
        System.out.println("|                                           MANAGE ITEM CATEGORY                                                |");
        System.out.println("+---------------------------------------------------------------------------------------------------------------+\n");

        System.out.println("[1] Add New Item Category   [2] Delete Item Category ");
        System.out.println("[3] Update Item Category    [4] Stock Management \n ");
            
        System.out.print("Enter an option to continue > ");
        String option = input.next();

        switch (option) {
            case "1":
                addNewItemCategory();
                break;
            case "2":
                deleteItemcategory();
                break;
            case "3":
                updateItemCategory();
                break;
            case "4":
                stockMange();
                break;
            default:
                System.out.println("Invalid option! Please try again.");
                manageItemCategories();
                break;
        }
    } 

    public static void addNewItemCategory() {
        clearConsole();

        System.out.println("+---------------------------------------------------------------------------------------------------------------+");
        System.out.println("|                                             ADD ITEM CATEGORY                                                 |");
        System.out.println("+---------------------------------------------------------------------------------------------------------------+\n");
         
        while (true) {
            if (item_count >= item_category.length) {
                itemlength();
            }
            
            System.out.print("Enter the new item category: ");
            String item = input.next();

            boolean duplicate = false;
            for (int i = 0; i < item_count; i++) {
                if (item_category[i] != null && item_category[i].equalsIgnoreCase(item)) {
                    duplicate = true;
                    break;
                }
            }

            if (duplicate) {
                System.out.println("Category already exists! Try another name.\n");
                continue;
            }

            item_category[item_count] = item;
            item_count++;
            System.out.print("Added successfully! ");
            
            while (true) {
                System.out.print("Do you want to add another category? (Y/N) ");
                String again = input.next();
                if (again.equalsIgnoreCase("Y")) {
                    addNewItemCategory();
                    break;
                } else if (again.equalsIgnoreCase("N")) {
                    stockMange();
                    return;
                } else {
                    System.out.println("Invalid input! Please enter 'Y' or 'N'.\n");
                }
            }
        }
    } 

    public static void updateItemCategory() {
        clearConsole();

        System.out.println("+---------------------------------------------------------------------------------------------------------------+");
        System.out.println("|                                           UPDATE ITEM CATEGORY                                                |");
        System.out.println("+---------------------------------------------------------------------------------------------------------------+\n");

        if (item_count == 0) {
            System.out.println("No item categories found. Please add categories first.");
            System.out.print("Press Enter to continue...");
            input.nextLine();
            input.nextLine();
            manageItemCategories();
            return;
        }

        while (true) {
            System.out.print("Enter item category name: ");
            String item = input.next();

            int index = -1;
            for (int i = 0; i < item_count; i++) {
                if (item_category[i] != null && item_category[i].equals(item)) {
                    index = i;
                    break;
                }
            }
            
            if (index == -1) {
                System.out.println("Can't find item category.\n");
                continue;
            }
            
            System.out.println("Item Name: " + item_category[index]);
            System.out.print("\nEnter the new category name: ");
            String newitem = input.next();
            item_category[index] = newitem;
            System.out.print("Updated Successfully! ");

            while (true) {
                System.out.print("Do you want to update another item? (Y/N) ");
                String again = input.next();
                if (again.equalsIgnoreCase("Y")) {
                    updateItemCategory();
                    break;
                } else if (again.equalsIgnoreCase("N")) {
                    manageItemCategories();
                    return;
                } else {
                    System.out.println("Invalid input! Please enter 'Y' or 'N'.");
                }
            }
        }
    }

    public static void deleteItemcategory() {
        clearConsole();

        System.out.println("+---------------------------------------------------------------------------------------------------------------+");
        System.out.println("|                                        DELETE ITEM CATEGORY                                                   |");
        System.out.println("+---------------------------------------------------------------------------------------------------------------+\n");

        if (item_count == 0) {
            System.out.println("No item categories found. Please add categories first.");
            System.out.print("Press Enter to continue...");
            input.nextLine();
            input.nextLine();
            manageItemCategories();
            return;
        }

        while (true) {
            System.out.print("Item Category Name: ");
            String item = input.next();

            int index = -1;
            for (int i = 0; i < item_count; i++) {
                if (item_category[i] != null && item_category[i].equals(item)) {
                    index = i;
                    break;
                }
            }
            
            if (index == -1) {
                System.out.println("Can't find item category. Try again!\n");
                continue;
            }
            
            for (int i = index; i < item_count - 1; i++) {
                item_category[i] = item_category[i + 1];
            }
            item_category[item_count - 1] = null;
            item_count--;

            System.out.print("Deleted successfully! ");

            while (true) {
                System.out.print("Do you want to delete another? (Y/N)  ");
                String again = input.next();
                if (again.equalsIgnoreCase("Y")) {
                    break;
                } else if (again.equalsIgnoreCase("N")) {
                    manageItemCategories();
                    return;
                } else {
                    System.out.println("Invalid input! Please enter 'Y' or 'N'.");
                }
            }
        }
    }

    public static void addItem() {
        clearConsole();

        System.out.println("+---------------------------------------------------------------------------------------------------------------+");
        System.out.println("|                                                   ADD ITEM                                                    |");
        System.out.println("+---------------------------------------------------------------------------------------------------------------+\n");

        if (item_count == 0) {
            System.out.println("OOPS! It seems that you don't have any item categories in the system.");
            System.out.print("Do you want to add a new item category? (Y/N): ");
            String again = input.next();
            if (again.equalsIgnoreCase("Y")) {
                addNewItemCategory();
                return;
            } else {
                stockMange();
                return;
            }
        }
        
        if (supplier_count == 0) {
            System.out.println("OOPS! It seems that you don't have any suppliers in the system.");
            System.out.print("Do you want to add a new supplier? (Y/N): ");
            String sagain = input.next();
            if (sagain.equalsIgnoreCase("Y")) {
                addSupplier();
                return;
            } else {
                stockMange();
                return;
            }
        }

        while (true) {
            if (code_count >= code.length) {
                expandCodeArray();
            }
            
            System.out.print("Item Code: ");
            String itemcode = input.next();
            
            boolean duplicate = false;
            for (int i = 0; i < code_count; i++) {
                if (code[i][0] != null && code[i][0].equals(itemcode)) {
                    duplicate = true;
                    break;
                }
            }

            if (duplicate) {
                System.out.println("Already added. Try another code!\n");
                continue;     
            }

            System.out.println("\nSupplier list:");
            System.out.println("+---------------+----------------------+----------------------+");
            System.out.println("|       #       |     SUPPLIER ID      |     SUPPLIER NAME    |");
            System.out.println("+---------------+----------------------+----------------------+");

            for (int i = 0; i < supplier_count; i++) {
                System.out.printf("| %-13d | %-20s | %-20s |\n", (i + 1), supplier[i][0], supplier[i][1]);
            }
            System.out.println("+---------------+----------------------+----------------------+");

            int suppliernumber;
            while (true) {
                System.out.print("\nEnter the supplier number > ");
                try {
                    suppliernumber = input.nextInt() - 1;
                    if (suppliernumber >= 0 && suppliernumber < supplier_count) {
                        break;
                    } else {
                        System.out.println("Invalid supplier number! Please try again.");
                    }
                } catch (Exception e) {
                    System.out.println("Please enter a valid number!");
                    input.next();
                }
            }
            
            String addSupplierID = supplier[suppliernumber][0];

            System.out.println("\nItem Categories:");
            System.out.println("+---------------+----------------------+");
            System.out.println("|       #       |   CATEGORY NAME      |");
            System.out.println("+---------------+----------------------+");

            for (int i = 0; i < item_count; i++) {
                System.out.printf("| %-13d | %-20s |\n", (i + 1), item_category[i]);
            }
            System.out.println("+---------------+----------------------+");

            int categorynumber;
            while (true) {
                System.out.print("\nEnter the category number > ");
                try {
                    categorynumber = input.nextInt() - 1;
                    if (categorynumber >= 0 && categorynumber < item_count) {
                        break;
                    } else {
                        System.out.println("Invalid category number! Please try again.");
                    }
                } catch (Exception e) {
                    System.out.println("Please enter a valid number!");
                    input.next();
                }
            }
            
            String addcategoryname = item_category[categorynumber];

            input.nextLine();
            System.out.print("\nDescription : ");
            String description = input.nextLine();

            System.out.print("Unit price : ");
            String price = input.next();

            System.out.print("Qty on hand : ");
            String qty = input.next();

            code[code_count][0] = itemcode;
            code[code_count][1] = addSupplierID;
            code[code_count][2] = addcategoryname;
            code[code_count][3] = description;
            code[code_count][4] = price;
            code[code_count][5] = qty;
            code_count++;

            System.out.print("Added successfully! ");

            while (true) {
                System.out.print("Do you want to add another item? (Y/N)  ");
                String again = input.next();
                if (again.equalsIgnoreCase("Y")) {
                    addItem();
                    break;
                } else if (again.equalsIgnoreCase("N")) {
                    stockMange();
                    return;
                } else {
                    System.out.println("Invalid input! Please enter 'Y' or 'N'.\n");
                }
            }
        }
    }  
    
    public static void supplierWise() {
        clearConsole();

        System.out.println("+---------------------------------------------------------------------------------------------------------------+");
        System.out.println("|                                           SEARCH ITEMS SUPPLIER WISE                                          |");
        System.out.println("+---------------------------------------------------------------------------------------------------------------+\n");

        if (supplier_count == 0) {
            System.out.println("No suppliers found! Please add supplier first.\n");
            System.out.print("Do you want to go to Supplier management? (Y/N): ");
            String again = input.next();
            if (again.equalsIgnoreCase("Y")) {
                supplierManage();
                return;
            } else {
                stockMange();
                return;
            }
        }

        while (true) {
            System.out.print("Enter Supplier ID: ");
            String id = input.next();

            int index = -1;
            for (int i = 0; i < supplier_count; i++) {
                if (supplier[i][0].equalsIgnoreCase(id)) {
                    index = i;
                    break;
                }
            }

            if (index == -1) {
                System.out.println("Supplier ID not found. Please try again.\n");
                continue;
            }

            System.out.println("\n+------------+----------------------+--------------+--------------+----------------------+");
            System.out.printf("| %-10s | %-20s | %-12s | %-12s | %-20s |\n", "ITEM CODE", "DESCRIPTION", "UNIT PRICE", "QTY ON HAND", "CATEGORY");
            System.out.println("+------------+----------------------+--------------+--------------+----------------------+");

            boolean foundItem = false;
            for (int i = 0; i < code_count; i++) {
                if (code[i][1] != null && code[i][1].equalsIgnoreCase(id)) {
                    foundItem = true;
                    System.out.printf("| %-10s | %-20s | %-12s | %-12s | %-20s |\n", 
                        code[i][0], code[i][3], code[i][4], code[i][5], code[i][2]);
                }
            }

            if (!foundItem) {
                System.out.println("|                                No items found for this supplier!                               |");
            }

            System.out.println("+------------+----------------------+--------------+--------------+----------------------+");

           while (true) {
                System.out.print("Search successfully! Do you want to search another? (Y/N)  ");
                String again = input.next();

                if (again.equalsIgnoreCase("Y")) {
                    supplierWise();
                    return;  
                } else if (again.equalsIgnoreCase("N")) {
                    stockMange();
                    return;
                } else {
                    System.out.println("Invalid input! Please enter 'Y' or 'N'.");
                }
            }
        }
    }

    public static void viewItems() {
        clearConsole();
        System.out.println("+---------------------------------------------------------------------------------------------------------------+");
        System.out.println("|                                           VIEW ITEMS                                                          |");
        System.out.println("+---------------------------------------------------------------------------------------------------------------+\n");

        if (code_count == 0) {
            System.out.println("No items found in the system.");
            System.out.print("Press Enter to continue...");
            input.nextLine();
            input.nextLine();
            stockMange();
            return;
        }

        for (int i = 0; i < item_count; i++) {
            if (item_category[i] != null) {
                System.out.println("\n" + item_category[i] + ":");
                
                System.out.println("+------------+----------------------+--------------+--------------+----------------------+");
                System.out.printf("| %-10s | %-20s | %-12s | %-12s | %-20s |%n","SID" ,"ITEM CODE", "DESCRIPTION", "UNIT PRICE", "QTY ON HAND" );
                System.out.println("+------------+----------------------+--------------+--------------+----------------------+");

                boolean hasItems = false;
                for (int j = 0; j < code_count; j++) {
                    if (code[j][2] != null && code[j][2].equals(item_category[i])) {
                        hasItems = true;
                        System.out.printf("| %-10s | %-20s | %-12s | %-12s | %-20s |\n", 
                             code[j][1],code[j][0], code[j][3], code[j][4], code[j][5]);
                    }
                }
                
                if (!hasItems) {
                System.out.println("|                                No items found in this category!                        |");
                }
                
                System.out.println("+------------+----------------------+--------------+--------------+----------------------+");
            }
        }

        System.out.print("\nDO yo want to go stock manage page (Y/N)? ");
        String option = input.next();
        if(option.equalsIgnoreCase("Y")){
            stockMange();
        }
        if (option.equalsIgnoreCase("N")) {
            viewItems();
        }
    }

    public static void rankUnit() {
        clearConsole();
        System.out.println("+---------------------------------------------------------------------------------------------------------------+");
        System.out.println("|                                        RANK ITEMS PER UNIT PRICE                                              |");
        System.out.println("+---------------------------------------------------------------------------------------------------------------+\n");

        if (code_count == 0) {
            System.out.println("No items found in the system.");
            System.out.print("Press Enter to continue...");
            input.nextLine();
            input.nextLine();
            stockMange();
            return;
        }

        String[][] sortedItems = new String[code_count][6];
        for (int i = 0; i < code_count; i++) {
            for (int j = 0; j < 6; j++) {
                sortedItems[i][j] = code[i][j];
            }
        }

        for (int i = 0; i < code_count - 1; i++) {
            for (int j = 0; j < code_count - 1 - i; j++) {
                try {
                    double price1 = Double.parseDouble(sortedItems[j][4]);
                    double price2 = Double.parseDouble(sortedItems[j + 1][4]);
                    
                    if (price1 < price2) {
                        String[] temp = sortedItems[j];
                        sortedItems[j] = sortedItems[j + 1];
                        sortedItems[j + 1] = temp;
                    }
                } catch (NumberFormatException e) {
                    continue;
                }
            }
        }

        System.out.println("+------------+----------------------+--------------+--------------+----------------------+----------------------+");
        System.out.printf("| %-10s | %-20s | %-12s | %-12s | %-20s | %-20s |\n", 
            "SID","CODE", "DESCRIPTION", "UNIT PRICE", "QTY ON HAND", "CATEGORY");
        System.out.println("+------------+----------------------+--------------+--------------+----------------------+----------------------+");

        for (int i = 0; i < code_count; i++) {
            System.out.printf("| %-10s | %-20s | %-12s | %-12s | %-20s | %-20s |\n", 
                sortedItems[i][1], sortedItems[i][0], sortedItems[i][3], sortedItems[i][4], 
                sortedItems[i][5], sortedItems[i][2]);
        }
        System.out.println("+------------+----------------------+--------------+--------------+----------------------+----------------------+");

        System.out.print("\nDO yo want to go stock manage page (Y/N)? ");
        String option = input.next();
        if(option.equalsIgnoreCase("Y")){
            stockMange();
        }
        if (option.equalsIgnoreCase("N")) {
            rankUnit();
        }
    }

    public static void exit(){
        clearConsole();

        System.out.println("-----------------------------");
        System.out.println("(Program exited with code : 0)");
        System.out.print("Press return to continue ");
        input.nextLine();
        input.nextLine();
        input.close();
        System.exit(0);
        
    }
    public static void main(String[] args) {
        loginPage();
    }
}