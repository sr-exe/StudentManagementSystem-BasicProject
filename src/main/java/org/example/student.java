package org.example;

public class student {

    private int rollno;
    private String name;
    private String email;
    static String college = "ABC college";

    public student(int r, String n, String e){
       this.rollno = r;
        this.name = n;
        this.email = e;

    }

    static void collegeinfo(){
        System.out.println("Welcome to ABC College !");
    }



        // Getters
        public int getrollno() {
            return rollno;
        }

        public String getname() {
            return name;
        }

        public String getemail() {
            return email;
        }

        // Setters
        public void setrollno(int r) {
            this.rollno = r;
        }

        public void setname(String n) {
            this.name = n;
        }

        public void setemail(String e) {
            this.email = e;
        }
    }
