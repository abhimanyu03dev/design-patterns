package com.designpattern.creational.prototype;

public class StudentReportCard implements Cloneable{
     String name;
      int marks;
    public StudentReportCard(String name,int marks){
        this.name=name;
        this.marks=marks;
    }
//    clone() method need to implemnet
    @Override
    public StudentReportCard clone() throws CloneNotSupportedException{
        return (StudentReportCard) super.clone();
    }

    public static void main(String[] args) throws Exception {
        StudentReportCard s1 = new StudentReportCard("Rahul", 80);
        StudentReportCard s2 = s1.clone();
        s2.marks = 95;
        System.out.println(s1.name + "  marks: " + s1.marks);
        System.out.println(s2.name + " marks: " + s2.marks);
    }
}
