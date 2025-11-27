package exercises.shopping_app;

import edu.touro.mcon264.apps.collections.LinkedBasedList;
import edu.touro.mcon264.apps.collections.ListInterface;

import java.util.Iterator;
import java.util.Scanner;

public class ShoppingListApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ListInterface<ShoppingItem> shoppingList = new LinkedBasedList<>();
        boolean running = true;

        while (running) {
            printMenu();
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Enter aisle: ");
                    String aisle = scanner.nextLine().trim();
                    System.out.print("Enter item name: ");
                    String name = scanner.nextLine().trim();
                    ShoppingItem newItem = new ShoppingItem(aisle, name);
                    insertSorted(shoppingList, newItem);
                    System.out.println("Added: " + newItem);
                    break;
                case "2":
                    System.out.println("Current shopping list:");
                    printList(shoppingList);
                    break;
                case "3":
                    ShoppingItem next = shopNext(shoppingList);
                    if (next == null) {
                        System.out.println("All done! No items left to shop.");
                    } else {
                        System.out.println("Next item to buy: " + next);
                    }
                    break;
                case "0":
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Unknown option. Please try again.");
            }

            System.out.println();
        }
    }

    private static void printMenu() {
        System.out.println("=== Shopping List Menu ===");
        System.out.println("1. Add item");
        System.out.println("2. Show current shopping list");
        System.out.println("3. Shop next item");
        System.out.println("0. Exit");
    }

    private static void printList(ListInterface<ShoppingItem> shoppingList) {
        Iterator<ShoppingItem> iterator = shoppingList.iterator();
        while(iterator.hasNext()){
            System.out.print(iterator.next()+ ", ");
        }
    }

    public static void insertSorted(ListInterface<ShoppingItem> list, ShoppingItem newItem) {
        int index = 0;
        if(list.isEmpty()){
            list.add(index,newItem);
            return;
        }
        Iterator<ShoppingItem> iterator = list.iterator();
        while(iterator.hasNext()) {
            ShoppingItem item = iterator.next();
            if (newItem.compareTo(item) < 0) {
                list.add(index, newItem);
                return;
            };
            index++;
        }
        list.add(index, newItem);//if item belongs at the end
    }

    public static ShoppingItem shopNext(ListInterface<ShoppingItem> list) {
        Iterator<ShoppingItem> iterator = list.iterator();

        if(iterator.hasNext()){
            ShoppingItem nextItem = list.get(0);
            list.remove(0);
            return nextItem;
        }
        else{
            System.out.println("Next item not found");
            return null;
        }
    }
}
