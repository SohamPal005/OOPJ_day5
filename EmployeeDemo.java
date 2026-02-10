package LAB_5;

import java.util.Scanner;

interface Employee {
    void getDetails();
}

interface Manage extends Employee {
    void getDeptDetails();
}

class Head implements Manage {
    String empname, deptname, empid, deptid;

    public void getDetails(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter employee ID: ");
        empid = sc.nextLine();
        System.out.print("Enter employee name");
        empname = sc.nextLine();
    }

    public void getDeptDetails(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter department ID: ");
        deptid = sc.nextLine();
        System.out.println("Enter department name: ");
        deptname = sc.nextLine();
    }

    void printDetails(){
        System.out.println("Employee ID: " + empid);
        System.out.println("Employee name: " + empname);
        System.out.println("Department ID: " + deptid);
        System.out.println("Department name: " + deptname);
    }
}

public class EmployeeDemo {
    public static void main(String[] args){
        Head h = new Head();
        h.getDetails();
        h.getDeptDetails();
        h.printDetails();
    }
}
