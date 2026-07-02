package com.designpattern.creational.builder;

public class Employee {
    private String name;
    private String address;
    private String  work;
    private int    age;
    private int pin;

    private  Employee(Builder builder){
        this.name=builder.name;
        this.age= builder.age;
        this.pin= builder.pin;
        this.work= builder.work;
    }

    public static  class Builder{
        private String name;
        private String address;
        private String  work;
        private int    age;
        private int pin;

        public Builder age(int age){
            this.age=age;
            return this;
        }
        public Builder work(String work){
            this.work=work;
            return this;
        }
        public Builder pin(int pin){
            this.pin=pin;
            return this;
        }
        public Builder name(String name){
            this.name=name;
            return this;
        }
        public Employee build(){
            return new Employee(this);
        }
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", work='" + work + '\'' +
                ", age=" + age +
                ", pin=" + pin +
                '}';
    }
}
