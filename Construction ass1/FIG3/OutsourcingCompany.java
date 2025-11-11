package FIG3;

import java.util.*;

public class OutsourcingCompany extends Company {
    public List<Employee> getEmployees() {
        List<Employee> list = new ArrayList<>();
        list.add(new Programmer());
        list.add(new Tester());
        return list;
    }
}
