import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
  List<Employee> employees=new ArrayList<>();//array og objects
        employees.add(new Employee(1,"Poorna",2000,"CSE"));
        employees.add(new Employee(2,"Sumathi",2500,"CSE"));
        employees.add(new Employee(3,"Poojitha",5000,"ISE"));
        employees.add(new Employee(4,"Karan",6000,"ISE"));
        employees.add(new Employee(5,"Sharukh",2000,"EEE"));
        employees.add(new Employee(6,"Chandra",1000,"EEE"));

        for(Employee e:employees){
            System.out.println(e.getId()+" "+e.getName()+" "+e.getSalary()+" "+e.getDepartment());
        }
        //stream
//        List<String> name=employees.stream()
//                .map((emp)->emp.getName())
//                .collect(Collectors.toList());
        List<String> name=employees.stream()
                .map(Employee::getName)
                .collect(Collectors.toList());

        System.out.println(name);

        List<Double> salary=employees.stream()
                .map(Employee::getSalary)
                .collect(Collectors.toList());
        System.out.println(salary);

//slaray greater thn 200
        List<Employee> greaterSalary = employees.stream()
                .filter(emp -> emp.getSalary() > 2000)  // Only salaries > 2000
                //.map(employee -> employee.getName())
                .collect(Collectors.toList());

        System.out.println(greaterSalary);

        for(Employee e:greaterSalary){
            System.out.println(e.getId()+" "+e.getName()+" "+e.getSalary()+" "+e.getDepartment());
        }
    }
}


////        int a[]=new int[8];//array linear single direction
////        //once the size is set we cannot change it
//
//        //dynamic we can remove wherever we want..thn we can increase or decrese the size and data is not affected
//        //it will take only wrapper classes as datatypes
//        //wrapper classes-Integer Double String Employee
//        List<Integer> l=new ArrayList<>();
//        l.add(9);
//        l.add(10);
//        l.add(20);
//        l.add(18);
//        l.add(7);
//        l.add(24);
//
//        System.out.println(l);
//        System.out.println(l.size());
//        System.out.println(l.get(2));
//        l.remove(1);//index
//        l.sort(Integer::compareTo);
//        System.out.println(l);
//        System.out.println(l.size());
//        System.out.println(l.getFirst());
//        System.out.println(l.getLast());
//        System.out.println(l.contains(24));
//        l.sort(Comparator.reverseOrder());
//        System.out.println(l);
//
//        List<String> s=new ArrayList<>();
//        s.add("hello");
//        s.add("hii");
//        s.add("abcd");
//        s.add("cat");
//        s.add("dog");
//        s.add("donkey");
//        Collections.sort(s);
//        System.out.println(s);
//        s.sort(String::compareTo);
//        System.out.println(s);
//        s.sort(Comparator.reverseOrder());
//        System.out.println(s);
//
//        for(int i=0;i<s.size();i++){
//            System.out.println(s.get(i));
//        }
//        //first it collect thn loops
//        for(Integer num:l){
//            System.out.println(num);
//        }