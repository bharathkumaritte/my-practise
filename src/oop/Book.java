package oop;

/*Task 1: Default Constructor
Problem: Book Information
Create a class named Book with the following instance variables:
bookId
title
author
price
Requirements
Create a default constructor.
Inside the constructor, initialize the following values:
Book ID: 101
Title: "Java Programming"
Author: "James Gosling"
Price: 650
Create a display() method to print all book details.
Create one object and display the information.
*/
public class Book {

    int bookid;
    String title;
    String author;
    double price;

    public Book() {
        this.bookid = 101;
        this.title = "java pro";
        this.author = "bahrath";
        this.price = 650;
    }

    public void display() {
        System.out.println(bookid + "\n" + title + "\n" + author + "\n" + price);
    }

    public static void main(String[] args) {
        Book b1 = new Book();
        b1.display();
    }
}
