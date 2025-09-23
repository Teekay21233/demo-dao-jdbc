package application;

import model.dao.DaoFactory;
import model.dao.DepartmentDao;
import model.entities.Department;

import java.util.List;
import java.util.Scanner;

public class Program1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        DepartmentDao departmentDao = DaoFactory.createDepartmentDao();

        System.out.println("===== TEST 1: department findById =====");
        Department department = departmentDao.findById(3);
        System.out.println(department);

        System.out.println("\n===== TEST 3: department findAll =====");
        Department dep = new Department(2,null);
       List<Department> result = departmentDao.findAll();
        result.forEach(System.out::println);

        System.out.println("\n===== TEST 4: department insert =====");
        Department newDepartment = new Department(null,"Food");
        departmentDao.insert(newDepartment);
        System.out.println("Inserted! New ID: " + newDepartment.getId());


        System.out.println("\n===== TEST 5: department update =====");
        department = departmentDao.findById(6);
        department.setName("Music");
        departmentDao.update(department);
        System.out.println("Update completed");

        System.out.println("\n===== TEST 6: department delete=====");
        System.out.print("Enter id for delete test: ");
        int id = sc.nextInt();
        sc.nextLine();
        departmentDao.deleteById(id);
        System.out.println("Delete completed!");

        sc.close();
    }
}