package abc;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class SimpleDemo {
    private int uid;
    private String name;
    private int age;
    private double salary;
    private String desig;
}
