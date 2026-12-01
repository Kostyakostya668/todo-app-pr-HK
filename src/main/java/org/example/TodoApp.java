package org.example;

public class TodoApp {
    public static void main(String[] args) {

        TodoList list = new TodoList();

        list.add("123");

        System.out.println(list.size());
        System.out.println("space");

        System.out.println(list.getAll());

    }
}