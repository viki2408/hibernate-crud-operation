package org.example;


import org.example.entity.Employee;
import org.example.util.SessionProvider;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;
import java.util.Scanner;

//public class Main {
//    public static void main(String[] args) {
//        SessionFactory sf=SessionProvider.sessionConnect();
//        Session session=sf.openSession();
//        Transaction tx= session.beginTransaction();
//        Employee e=new Employee("vignesh","v","vigneshvenketes24@gmail.com",20000);
//        session.save(e);
//        tx.commit();
//        session.close();
//        sf.close();
//    }
//}
public class Main {
    public static void main(String[] args) {
        SessionFactory sf=null;
        Session s=null;
        Transaction tx=null;
        String name, lname, email;
        double sal;
        String choice="y";
        Scanner sc=new Scanner(System.in);
        System.out.println("*********************");

        while (choice.equalsIgnoreCase("y")){

            System.out.println("*********************");
            System.out.println("********** hibernate tech***********");
            System.out.println("1. create employee");
            System.out.println("2. get employee");
            System.out.println("3. get all employee");
            System.out.println("4. update employee");
            System.out.println("5. delete employee");
            System.out.println("6. select your option");
try {
    int option = sc.nextInt();
    switch (option) {
//        case 1:
//            System.out.println("create operation");
//            sf = SessionProvider.sessionConnect();
//            s = sf.openSession();
//            tx = s.beginTransaction();
//            System.out.println("enter employee details");
//
//                System.out.println("employee name");
//
//                String name = sc.next();
//                System.out.println("employee last name");
//                String lname = sc.next();
//                System.out.println("employee email");
//                String email = sc.next();
//                System.out.println("employee salary");
//                double sal = sc.nextDouble();
//
//                Employee e = new Employee(name, lname, email, sal);
//                s.save(e);
//                tx.commit();
//                s.close();
//                sf.close();
        case 1:
            sf = SessionProvider.sessionConnect();
            s = sf.openSession();
            tx = s.beginTransaction();

            try {
//                String name, lname, email;
//                double sal;

                // name
                //inputeh while kulla vechu vangra method
                System.out.println("Employee name:");
                while (!(name = sc.next()).matches("[a-zA-Z]+")) {
                    System.out.println("Invalid name! Enter letters only:");
                }

                // lastname
                System.out.println("Employee last name:");
                while (!(lname = sc.next()).matches("[a-zA-Z]+")) {
                    System.out.println("Invalid last name! Enter letters only:");
                }

                // email
                System.out.println("Employee email:");
                while (!(email = sc.next()).contains("@")) {
                    System.out.println("Invalid email! Try again:");
                }

                // salary
                System.out.println("Employee salary:");
                while (!sc.hasNextDouble()) {
                    System.out.println("Invalid salary! Enter numbers only:");
                    sc.next();
                }
                sal = sc.nextDouble();

                Employee e = new Employee(name, lname, email, sal);
                s.save(e);
                tx.commit();
                System.out.println("Employee created successfully!");

            } catch (Exception ex) {
                if (tx != null) tx.rollback();
                System.out.println("Error creating employee!");
            } finally {
                s.close();
                sf.close();
            }

            break;




//        case 2:
//            sf = SessionProvider.sessionConnect();
//            s = sf.openSession();
//            //  tx=s.beginTransaction(); we dont require as we dont do any transactions insert or delete just view
//
//            System.out.println("enter empid to search");
//            int empid = sc.nextInt();
//            Employee e1 = s.get(Employee.class, empid);
//            System.out.println(e1);
//            if (e1 == null) {
//                System.out.println("emp not found");
//            } else {
//                System.out.println(e1.getFirstname() + e1.getLastname() + e1.getEmail() + e1.getSalary());
//            }
//            s.close();
//
//            break;
        case 2:
            sf = SessionProvider.sessionConnect();
            s = sf.openSession();

            System.out.println("enter empid to search");

            // validate empid
            while (!sc.hasNextInt()) {
                System.out.println("Invalid input! Employee ID must be a number:");
                sc.next();//wrong input ah clear pannirum
            }
            int empid = sc.nextInt();

            Employee e1 = s.get(Employee.class, empid);

            if (e1 == null) {
                System.out.println("Employee not found!");
            } else {
                System.out.println("Employee Details:");
                System.out.println("Name: " + e1.getFirstname());
                System.out.println("Last Name: " + e1.getLastname());
                System.out.println("Email: " + e1.getEmail());
                System.out.println("Salary: " + e1.getSalary());
            }

            s.close();
            break;

        case 3:
            //instead of select * from employee use from Employee
            sf = SessionProvider.sessionConnect();
            s = sf.openSession();
            List<Employee> e3 = s.createQuery("from Employee", Employee.class).list();//Employee class name not db
            for (Employee e2 : e3) {
                System.out.println(e2.getFirstname() + e2.getLastname() + e2.getEmail() + e2.getSalary());
            }
            s.close();
            sf.close();

            break;
//        case 4:
//            sf = SessionProvider.sessionConnect();
//            s = sf.openSession();
//            tx = s.beginTransaction();
//            System.out.println("enter empid to change or update");
//            empid = sc.nextInt();
//            Employee e4 = s.get(Employee.class, empid);
//            if (e4 == null) {
//                System.out.println("emp not found");
//            } else {
//
//                System.out.println("list of details");
//                System.out.println("1.name\n2.Email\n3.dep\n4.salary");
//                option = sc.nextInt();
//                switch (option) {
//                    case 1:
//                        System.out.println("enter emp name to change");
//                       while(!(name = sc.next()).matches("[a-zA-z]+")){
//                           System.out.println("Invalid name! Enter letters only:");
//                       }
//                        e4.setFirstname(name);
//
//                        break;
//                    case 2:
//                        System.out.println("enter email name to change");
//                        email = sc.next();
//                        e4.setEmail(email);
//
//                        break;
//                    case 3:
//                        System.out.println("enter emp salary to change");
//                        sal = sc.nextDouble();
//                        e4.setSalary(sal);
//
//                        break;
//                    case 4:
//                        System.out.println("enter lastname name to change");
//                        lname = sc.next();
//                        e4.setLastname(lname);
//
//                        break;
//                    default:
//                }
//                s.update(e4);
//                tx.commit();
//                System.out.println("updated");
//                s.close();
//                sf.close();
//            }
//            break;
        case 4:
            sf = SessionProvider.sessionConnect();
            s = sf.openSession();
            tx = s.beginTransaction();

            // 🔹 Validate employee ID input
            System.out.println("Enter empid to change or update:");
            while (!sc.hasNextInt()) {
                System.out.println("Invalid input! Employee ID must be a number:");
                sc.next();
            }
            empid = sc.nextInt();

            Employee e4 = s.get(Employee.class, empid);

            if (e4 == null) {
                System.out.println("Employee not found!");
            } else {

                // 🔹 Update Options
                System.out.println("Select detail to update:");
                System.out.println("1. First Name");
                System.out.println("2. Email");
                System.out.println("3. Salary");
                System.out.println("4. Last Name");
                System.out.println("Enter your option (1-4):");

                // 🔹 Validate menu option
                while (!sc.hasNextInt()) {
                    System.out.println("Invalid option! Enter a number 1–4:");
                    sc.next();
                }
                option = sc.nextInt();

                // 🔹 Validate range
                while (option < 1 || option > 4) {
                    System.out.println("Please select between 1–4 only:");
                    while (!sc.hasNextInt()) {
                        System.out.println("Invalid input! Enter 1–4:");
                        sc.next();
                    }
                    option = sc.nextInt();
                }

                switch (option) {

                    case 1: // FIRST NAME
                        System.out.println("Enter new first name:");
                        name = sc.next();
                        //input vangitu atha validate panra method
                        while (!name.matches("[a-zA-Z]+")) {
                            System.out.println("Invalid name! Enter letters only:");
                            name = sc.next();//wrong inputah clear pannirum
                        }
                        e4.setFirstname(name);
                        break;

                    case 2: // EMAIL
                        System.out.println("Enter new email:");
                        email = sc.next();
                        while (!(email.contains("@") && email.contains("."))) {
                            System.out.println("Invalid email! Enter valid email:");
                            email = sc.next();
                        }
                        e4.setEmail(email);
                        break;

                    case 3: // SALARY
                        System.out.println("Enter new salary:");
                        while (!sc.hasNextDouble()) {
                            System.out.println("Invalid salary! Enter numbers only:");
                            sc.next();
                        }
                        sal = sc.nextDouble();
                        e4.setSalary(sal);
                        break;

                    case 4: // LAST NAME
                        System.out.println("Enter new last name:");
                        lname = sc.next();
                        while (!lname.matches("[a-zA-Z]+")) {
                            System.out.println("Invalid last name! Enter letters only:");
                            lname = sc.next();
                        }
                        e4.setLastname(lname);
                        break;
                }

                tx.commit();
                System.out.println("Employee updated successfully!");
            }

            s.close();
            sf.close();
            break;

//        case 5:
//            sf = SessionProvider.sessionConnect();
//            s = sf.openSession();
//            tx = s.beginTransaction();
//            System.out.println("enter empid to delete");
//            empid = sc.nextInt();
//            Employee e5 = s.get(Employee.class, empid);
//            if (e5 == null) {
//
//            } else {
//                s.delete(e5);
//                tx.commit();
//                System.out.println("deleted");
//                s.close();
//                sf.close();
//            }
//
//            break;
        case 5:
            sf = SessionProvider.sessionConnect();
            s = sf.openSession();
            tx = s.beginTransaction();

            System.out.println("enter empid to delete");

            // validate empid input
            while (!sc.hasNextInt()) {
                System.out.println("Invalid input! Employee ID must contain numbers only:");
                sc.next();  // clear wrong input
            }
            empid = sc.nextInt();

            Employee e5 = s.get(Employee.class, empid);

            if (e5 == null) {
                System.out.println("Employee not found!");
            } else {
                s.delete(e5);
                tx.commit();
                System.out.println("Employee deleted successfully!");
            }

            s.close();
            sf.close();
            break;


        default:
            System.out.println("sorry invalid option");
    }
}
catch (Exception e){
    System.out.println("please enter options 1-6");
}
            System.out.println();
            System.out.println("do you want to continue or exit");
            System.out.println("press y or enter any key to exit");
            choice= sc.next();
        }
        System.out.println("end operation");
    }
}
