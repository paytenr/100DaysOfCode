package Week01Java;
import java.util.ArrayList;
import java.util.Scanner;

//Day 4: Do-To List

public class ToDoList{

    //variables
    static Scanner scanner = new Scanner(System.in);
    static ArrayList<String> todo = new ArrayList<>();
    static int choice;
    public static void main(String[] args) {
        DisplayMenu();  
    }

    public static void DisplayMenu(){
        boolean running = true;

        while(running == true){
            System.out.print("========================" +
                                "\nTO-DO LIST"+
                            "\n========================" +

                                "\n1. View Tasks" +
                                "\n2. Add Task" +
                                "\n3. Complete Task"+
                                "\n4. Delete Task"+
                                "\n5. Exit"+

                                "\n\nChoice (Enter Number):");

                                choice = scanner.nextInt();
                                scanner.nextLine();

                                switch(choice){

                                    case 1:
                                        viewTasks();
                                        break;
                                    
                                    case 2:
                                        addTask();
                                        break;

                                    case 3:
                                        completeTask();
                                        break;

                                    case 4:
                                        deleteTask();
                                        break;


                                    case 5:
                                        running = false;
                                        break;

                                    default:
                                        break;
                                }


        }
    }

    public static void viewTasks(){
        String choice;


        if(todo.isEmpty()){
            System.out.println("Nothing to see here. Add a task?");
            System.out.println("\n\nChoice (Yes[Y] or No[N]):");
            choice = scanner.nextLine();
            System.out.println();

            if(choice.equalsIgnoreCase("yes") || choice.equalsIgnoreCase("y")){
                addTask();
            }

            else{
                System.out.println("Okay, going back to menu...");
                System.out.println();
                
            }

            
        }

        System.out.println("YOUR TO-DO LIST:");

        for (int i = 0; i < todo.size(); i++) {
            System.out.println((i + 1) + ". " + todo.get(i));
        }
        System.out.println();
        System.out.println();

    }

    public static void addTask(){
        String addedTask;
        boolean adding = true;
        String choice;

        while(adding == true){

            System.out.println("What task would you like to add?:\t");
            addedTask = scanner.nextLine();

            todo.add(addedTask);

            System.out.println("Added: " + addedTask);
            System.out.println();
            System.out.println("Add another task?");
            System.out.println("\n\nChoice (Yes[Y] or No[N]):");
            choice = scanner.nextLine();
            System.out.println();

            if(choice.equalsIgnoreCase("yes") || choice.equalsIgnoreCase("y")){
                addTask();
            }

            else{
                System.out.println("Okay, going back to menu...");
                System.out.println();
                adding = false;
                DisplayMenu();
                
            }
        }

        
    }

    public static void completeTask(){
        int completed;

        viewTasks();
        System.out.println("What task did you complete? Pick one number:");
        completed = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < todo.size(); i++) {

            String task = todo.get(completed-1);

            if(completed == (i+1)){
                todo.set(completed-1, task + " (COMPLETED)");
            }
            
        }







    }

    public static void deleteTask(){
        int deletedTask;
        boolean deleting = true;
        String choice;

        viewTasks();

        while(deleting == true){

            System.out.println("What task would you like to delete? Pick one number:\t");
            deletedTask = scanner.nextInt();

            todo.remove(deletedTask-1);

            System.out.println("Deleted: " + deletedTask);
            System.out.println();
            System.out.println("Delete another task?");
            System.out.println("\n\nChoice (Yes[Y] or No[N]):");
            choice = scanner.nextLine();
            System.out.println();

            if(choice.equalsIgnoreCase("yes") || choice.equalsIgnoreCase("y")){
                deleteTask();
            }

            else{
                System.out.println("Okay, going back to menu...");
                System.out.println();
                deleting = false;
                
            }
        }

        
    }
}
