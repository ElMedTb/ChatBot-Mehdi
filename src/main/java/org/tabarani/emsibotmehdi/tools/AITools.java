package org.tabarani.emsibotmehdi.tools;

import java.util.List;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
public class AITools {
    @Tool(name = "getEmployee", description = "Get employee details")
    public Employee getEmployee(@ToolParam(description = "Employee name") String name) {
        return new Employee(name, 12300, 4);
    }

    @Tool(name = "getAllEmployees", description = "Get all employees details")
    public List<Employee> getAllEmployees() {
        return List.of(
                new Employee("Mehdi", 12300, 4),
                new Employee("Ikram", 24000, 3),
                new Employee("Nabil", 32500, 2));
    }
}

record Employee(String name, double salary, int seniority) {
}
