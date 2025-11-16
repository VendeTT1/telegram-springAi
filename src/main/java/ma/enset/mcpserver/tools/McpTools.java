package ma.enset.mcpserver.tools;

import org.springaicommunity.mcp.annotation.McpArg;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class McpTools {
    @McpTool(name = "getEmployee",
            description = "Get information about a given employee")
    public Employee getEmployee(@McpArg(description = "The employee name") String name){
        return new Employee(name, 12300,4);
    }

    @McpTool(description = "Get All Employees")
    public List<Employee> getAllEmployees(){
        return List.of(
                new Employee("Yacine", 12300,4),
                new Employee("Hakim", 20000,5),
                new Employee("Mehdi", 18500,33)
        );
    }
}
record Employee(String name, double salary, int seniority){}
