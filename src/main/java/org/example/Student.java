package org.example;

abstract class Student {
    private String name;
    private int age;

    // Конструктор класса Student
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Методы для доступа и изменения имени
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Методы для доступа и изменения возраста
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // Абстрактный метод для получения информации о студенте
    public abstract void displayInfo();
}