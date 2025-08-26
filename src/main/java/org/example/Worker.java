package org.example;

class Worker extends Student {
    private double salary;

    // Конструктор класса Worker
    public Worker(String name, int age, double salary) {
        super(name, age);
        this.salary = salary;
    }

    // Методы для доступа и изменения зарплаты
    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    // Реализация метода displayInfo для класса Worker
    @Override
    public void displayInfo() {
        System.out.println("Имя: " + getName());
        System.out.println("Возраст: " + getAge());
        System.out.println("Зарплата: " + getSalary());
    }
}