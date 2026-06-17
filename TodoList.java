import java.util.ArrayList;
public class TodoList{
     static ArrayList<String> tasks=new ArrayList<>();
        static void addTask(String task){
            tasks.add(task);
        }
        static void deleteTask(String task){
            if(tasks.contains(task)){
            tasks.remove(task);
            System.out.println(task+" deleted Successfully.");
            }
            else{
                System.out.println("Task not Found.");
            }
        }
        static void display(){
            System.out.println("Tasks:");
            for(String task:tasks){
                
                System.out.println(task);
            }
        }
        static void markTaskComplete(String task){
         int index=tasks.indexOf(task);
         if(index!=-1){
            tasks.set(index,task+" (Completed)");
         }
         else{
            System.out.println("Task not Found");
         }
        }
    public static void main(String[] args){
        System.out.println("Before Changes:");
        addTask("Study Java");
        addTask("Complete Internship Assignment");
        addTask("Practice coding");
        addTask("Upload Projects to Github");
        addTask("Read Java Notes");
        addTask("Prepare LinkedIn post");
        addTask("Attend Online Classes");
        addTask("Do Projects");
        display();
        System.out.println("Changes in Tasks:");
        deleteTask("Read Java Notes");
        deleteTask("Upload Projects to Github");
        markTaskComplete("Complete Internship Assignment");
        markTaskComplete("Revise OOps Concepts");
        System.out.println("After Changes:");
        display();

        }
    
}