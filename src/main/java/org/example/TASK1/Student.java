package org.example.TASK1;

public class Student {
    public String name;
    public double grade;
    public int age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        if (grade < 100 && grade > 0) {
            this.grade = grade;
        }else {
            System.out.println("Sehv ball");
        }
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }


    public boolean checkGrade(double grade) {
       if(grade>=50){
           return true;
       }
        return false;


    }

    public void getInfo(){
        System.out.println("name"+name);
        System.out.println("grade"+grade);
        System.out.println("age"+age);
        System.out.println("check grade"+checkGrade(grade));
    }
}

