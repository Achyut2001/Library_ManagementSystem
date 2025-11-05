package ar1999;

import java.util.ArrayList;
import java.util.Comparator;

public class MaxAgeEmp {
    public static void main(String[] args) {
        Emp e1 = new Emp(10,"naan");
        Emp e2 = new Emp(11,"nana123");
        ArrayList<Emp> emp = new ArrayList<>();
        emp.add(e1);
        emp.add(e2);
        System.out.println("emp-list: "+emp);
    }
}
