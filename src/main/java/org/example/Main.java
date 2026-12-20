package org.example;

import java.util.Scanner;
import java.util.ArrayList;
public class Main{
    public static  void main(String[] args){




        Scanner sc = new Scanner(System.in);
        ArrayList<student> students = new ArrayList<>();
        int choice ;


        while (true){

            System.out.println("=========== STUDENT MANAGEMENT ============");
            System.out.println();
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Update Student");
            System.out.println("6. Exit");

            System.out.print("\nEnter your choice : ");

            choice = sc.nextInt();

            switch (choice) {
                case 1 :
                    System.out.print("Enter roll number : ");
                    int r = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name : ");
                    String n = sc.nextLine();

                    System.out.print("Enter Email : ");
                    String e = sc.nextLine();

                    student s = new student(r,n, e);


                    students.add(s);
                    System.out.println("Student added successfully ");

                    break;

                case 2 :


                    for (student  stud : students ){
                        System.out.println("Roll no : " + stud.getrollno());
                        System.out.println("name : " + stud.getname());
                        System.out.println("Email : " + stud.getemail());
                        System.out.println("College : " + student.college );
                        System.out.println("-------------------------------");

//                        for (int i = 0; i < students.size(); i++) {
//
//                            Student stud = students.get(i);------- we also can use this loop same as above
                    }
                    student.collegeinfo();
                    break;

                case 3 :
                    System.out.print("Enter roll number to search : " );
                    int searchroll = sc.nextInt();

                    boolean found = false ;
                    for(student stud : students){
                        if(stud.getrollno() == searchroll){
                            System.out.println("----------");

                            System.out.println("Student found !");
                            System.out.println("----------");

                            System.out.println("roll no : " + stud.getrollno());
                            System.out.println("name : " + stud.getname());
                            System.out.println("email : "+ stud.getemail());

                         found = true;
                         break;
                        }
                    }
                    if (found == false ){
                        System.out.println("Student not found !");
                    }
                    break;


                case 4 :
                    System.out.print("Enter roll no to delete student : ");
                    int searchroll1 = sc.nextInt();
                    boolean deleted = false;

                    for (int i = 0; i < students.size(); i++) {

                        if (students.get(i).getrollno() == searchroll1) {

                            students.remove(i);

                            System.out.println("Student removed successfully");
                            deleted = true;
                            break;
                        }
                    }

                    if(deleted == false ){
                        System.out.println("Student not found ");
                    }
                    break;

                case 5 :
                    System.out.print("Enter roll no to update info : ");
                    int updateRoll = sc.nextInt();

                    boolean found1 = false;
                    for(student stud : students){
                        if(stud.getrollno() == updateRoll){
                            System.out.println("Student found ! ");
                             found1 = true;


                            System.out.print("Enter email : ");
                            sc.nextLine();

                            String newEmail =  sc.nextLine();
                            stud.setemail(newEmail);

                            System.out.println("Email updated successfully! ");
                            break;

                        }
                    }
                    if (found1 == false){
                        System.out.println("Student not found");
                    }

                    break;

                case 6 :
                    System.out.println("Exit selected .... thanks for using ");
                    sc.close();
                    return;

                default :
                    System.out.println("Invalid selection");

            }

        }
    }
}