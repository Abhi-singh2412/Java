public class Employee {

    private String name;
    private int age;
    private int salary;

    public void setEmployeeName(String name) {
        this.name = name;
    }

    public void setage(int age) {
        this.age = age;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public int getage() {
        return age;
    }

    public int getsalary() {
        return salary;
    }

    public static void main(String[] args) {
        Employee e1 = new Employee();
        e1.setEmployeeName("ABHI");
        e1.setage(22);
        e1.setSalary(100000);

        System.out.println(e1.getName());
        System.out.println(e1.getage());
        System.out.println(e1.getsalary());
    }

}
