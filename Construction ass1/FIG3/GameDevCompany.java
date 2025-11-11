package FIG3;

import java.util.*;

public class GameDevCompany extends Company {
    public List<Employee> getEmployees() {
        List<Employee> list = new ArrayList<>();
        list.add(new Designer());
        list.add(new Artist());
        return list;
    }
}
