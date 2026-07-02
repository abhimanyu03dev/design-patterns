package com.designpattern.structural.composite;

public class Client {
    static void main() {
        File file1 = new File("Resume.pdf");// this all are file name
        File file2 = new File("Photo.jpge");
        File file3 = new File("code.java");
        Folder documents = new Folder("Documents");// this all are folder name
        Folder office = new Folder("Office");// this all are folder name
        documents.add(file1);
        documents.add(file2);
        office.add(file3);

        Folder root = new Folder("root");// here this is root folder
        root.add(documents);
        root.add(office);
        root.display();
    }
}
