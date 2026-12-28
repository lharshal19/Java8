import java.util.Arrays;
import java.util.List;

class Employee {
        private final int id;
        private final String name;
        private final int salary;

        Employee(int id, String name, int salary) {
            this.id = id;
            this.name = name;
            this.salary = salary;
        }

        int getId() {
            return id;
        }
        String getName() {
        	return name;
        }
        int getSalary() {
        	return salary;
        }

        @Override
        public String toString() {
            return id + " - " + name + " - " + salary;
        }
    }

