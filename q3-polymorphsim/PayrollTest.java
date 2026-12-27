// Name: Agboku Patience
// Student ID: 22481920
// Question 3: Polymorphsim

public class PayrollTest {
    public static void main(String[] args) {

        Employee salaried = new Employee("Afi Agboku ", "ST00A", 4000);

        HourlyEmployee hourly =
                new HourlyEmployee("Wellington Damalie ", "ST00B", 25, 170);

        CommissionEmployee commission =
                new CommissionEmployee("Grace Adukpo", "ST00C", 2400, 21000, 0.05);

        Intern intern = new Intern("Redeemer Agboku", "ST00D");

        Employee[] staff = {salaried, hourly, commission, intern};

        System.out.println("EMPLOYEE PAYROLL");

        System.out.println("------------------------------");

        for (Employee employee : staff) {
            System.out.println(employee);
        }
        System.out.println("------------------------------");

        System.out.printf("Total Payroll: GHS %.2f%n",Payroll.totalPayroll(staff));
        System.out.println();

        System.out.printf("Default Bonus (10%%): GHS %.2f%n",Payroll.calculateBonus(commission));

        System.out.printf("Custom Bonus (15%%): GHS %.2f%n",Payroll.calculateBonus(commission, 15));
        System.out.println();

        System.out.println("EMPLOYEE DESCRIPTIONS");

        for (Employee employee : staff){
            System.out.println(Payroll.describe(employee));
        }
    }
}
