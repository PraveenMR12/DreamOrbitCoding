import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.function.Function;

public class Main {
    public static void main(String[] args) {


        Employee e1 = new Employee();
        e1.setEmpId(101);
        e1.setEmpName("A");
        e1.setEmpDept("AA");
        e1.setEmpSalary(233334);

        Employee e2 = new Employee();
        e2.setEmpId(102);
        e2.setEmpName("B");
        e2.setEmpDept("BB");
        e2.setEmpSalary(799777);

        Employee e3 = new Employee();
        e3.setEmpId(103);
        e3.setEmpName("C");
        e3.setEmpDept("CC");
        e3.setEmpSalary(348788);

        Employee e4 = new Employee();
        e4.setEmpId(104);
        e4.setEmpName("D");
        e4.setEmpDept("DD");
        e4.setEmpSalary(887386);

        Employee e5 = new Employee();
        e5.setEmpId(105);
        e5.setEmpName("E");
        e5.setEmpDept("EE");
        e5.setEmpSalary(648789);

        Employee e6 = new Employee();
        e6.setEmpId(106);
        e6.setEmpName("F");
        e6.setEmpDept("FF");
        e6.setEmpSalary(578787);

        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(e1);
        employees.add(e5);
        employees.add(e3);
        employees.add(e6);
        employees.add(e4);
        employees.add(e2);

        Function<String, String> uCase = String::toUpperCase;

        Function<String, String> s= str-> str.concat(" Malavalli");
        Function<String, String> con = uCase.compose(s);
        System.out.println(con.apply("Praveen"));

        String[] l = new String[10];
        System.out.println(Arrays.toString(l));

        Arrays.fill(l,"a");
        System.out.println(Arrays.toString(l));

        Arrays.setAll(l,e->e+" "+l[e]);
        System.out.println(Arrays.toString(l));


        employees.stream()
                .sorted(Comparator.comparing(Employee::getEmpSalary))
                .forEach(System.out::println);

//        System.out.println();
//        for (Employee employee : employees) {
//            System.out.println(employee);
//        }
//
//        employees.sort(null);
//        System.out.println();
//        System.out.println();
//        for (Employee employee : employees) {
//            System.out.println(employee);
//        }
    }
}