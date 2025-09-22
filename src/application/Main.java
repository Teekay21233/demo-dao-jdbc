package application;

import model.dao.DaoFactory;
import model.dao.SellerDao;

import model.entities.Department;
import model.entities.Seller;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        SellerDao sellerDao = DaoFactory.createSellerDao();

        System.out.println("===== TEST 1: seller findById =====");
        Seller seller = sellerDao.findById(3);
        System.out.println(seller);

        System.out.println("\n===== TEST 2: seller findByDepartment =====");
        Department dep = new Department(2,null);
        List<Seller> result = sellerDao.findByDepartment(dep);
        result.forEach(System.out::println);

        System.out.println("\n===== TEST 3: seller findAll =====");
        result = sellerDao.findAll();
        result.forEach(System.out::println);

        System.out.println("\n===== TEST 4: seller insert =====");
//        Seller newSeller = new Seller(null,"Greg","greg@gmai.com", LocalDate.now(),3000.0,dep);
//        sellerDao.insert(newSeller);
//        System.out.println("Inserted! New ID: " + newSeller.getId());


        System.out.println("\n===== TEST 5: seller update =====");
//        seller = sellerDao.findById(1);
//        seller.setName("Martha Waine");
//        sellerDao.update(seller);
//        System.out.println("Update completed");

        System.out.println("\n===== TEST 6: seller delete=====");
        System.out.print("Enter id for delete test: ");
        int id = sc.nextInt();
        sc.nextLine();
        sellerDao.deleteById(id);
        System.out.println("Delete completed!");

        sc.close();
    }
}