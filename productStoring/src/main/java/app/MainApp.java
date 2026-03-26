package app;



import service.*;
import entity.*;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ProductService ps = new ProductService();
        CategoryService cs = new CategoryService();

        while (true) {

            System.out.println("\n1.Add Category\n2.View Category\n3.Add Product\n4.View Product\n5.Exit");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Category Name: ");
                    sc.nextLine();
                    String cname = sc.nextLine();
                    cs.add(new Category(cname));
                    break;

                case 2:
                    cs.view();
                    break;

                case 3:
                    System.out.print("Enter Product Name: ");
                    sc.nextLine();
                    String pname = sc.nextLine();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Category ID: ");
                    int cid = sc.nextInt();

                    ps.add(new Product(pname, price, cid));
                    break;

                case 4:
                    ps.view();
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}