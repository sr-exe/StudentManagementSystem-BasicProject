package org.example;
import java.util.Scanner;
import java .util.ArrayList;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        ArrayList<student> students = new ArrayList<>();
        int choice;

        while(true){

            System.out.println("========== STUDENT MANAGEMENT SYSTEM ============");
            System.out.println("1. Add students");
            System.out.println("2. View Students");
            System.out.println("3. Delete student ");
            System.out.println("4. Update");
            System.out.println("5. Exit");
            System.out.println("-----------------------------------------");
            System.out.println("Enter Your choice : ");
            System.out.println("------------------------------------------");

            choice = sc.nextInt();

        switch(choice) {
            case 1 :
                sc.nextLine();

                System.out.print("Enter name : ");
                String name = sc.nextLine();

                System.out.print("Enter email : ");
                String email = sc.nextLine();

                System.out.print("Enter roll no : ");
                int rollno = sc.nextInt();

                student s = new student(name, email, rollno);
                students.add(s);
                System.out.println("----------------------");
                System.out.println("Student Added successfully! ");
                System.out.println("-----------------------");

                break;

            case 2 :

                if(students.isEmpty()) {
                    System.out.println("-------------------------");
                    System.out.println("No students found ");
                    System.out.println("-------------------------");
                 } else{
                for(student stud : students) {
                    System.out.println("Student name : " + stud.getname());
                    System.out.println("Student email : " + stud.getemail());
                    System.out.println("Student rollno : " + stud.getroll());

                  }
                }
                break;

            case 3 :

                if(students.isEmpty()){
                    System.out.println("No students available to delete !");
                    break;
                }

                System.out.print("Enter roll number to delete : ");
                int newroll = sc.nextInt();
                boolean found = false;

               for(int i = 0; i < students.size(); i++){
                   if(students.get(i).getroll() == newroll){

                       students.remove(i);
                       found = true;

                       System.out.println("Student Deleted successfully !");
                       break;
                   }

               }
                if(found == false ){
                    System.out.println("------------------");
                    System.out.println("Student not found !");
                    System.out.println("-------------------");
                }

               break;

            case 4 :

                if(students.isEmpty()){
                    System.out.println("No students available ! ");
                    break;
                }

                System.out.print("Enter roll no to update : ");
                int rollnew = sc.nextInt();


                boolean found1 = false;

                for(int i = 0 ; i < students.size(); i++){


                    if(students.get(i).getroll() == rollnew){
                        found1 = true;
                        sc.nextLine();

                        System.out.print("Enter email to set new one : ");
                        String newemail = sc.nextLine();
                        students.get(i).setemail(newemail);

                        System.out.print("Email updated successfully! ");
                        System.out.println();
                        System.out.println();
                        break;
                    }
                }

                if(found1 == false){
                    System.out.println("Student not found ");
                }

                break;


            case 5:
                System.out.println("Exitting ......");
                sc.close();
                return;

            default :
                System.out.println("Invalid input ! ");
        }

        }
    }
}
