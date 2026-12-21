package org.example;

public class student {

    private int rollno;
    private String  email;
    private String name;

    student(String n, String e, int r){
        this.name = n;
        this.email = e;
        this.rollno = r;


    }
//getter
    public String getname(){
        return name;
    }

    public String getemail(){
        return email;
    }
    public int getroll(){
        return rollno;
    }

//    setter
    public void setname(String n){
        this.name = n;
    }

    public void setemail(String e){
        this.email = e;
    }

    public void setroll(int r){
        this.rollno = r;
    }


}
