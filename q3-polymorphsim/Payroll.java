// Name: Agboku Patience
// Student ID: 22481920
// Question 3: Polymorphsim

public class Payroll {

     public static double totalPayroll(Employee[] staff){
         double total = 0;

         for (Employee employee : staff){
             total += employee.calculatePay();
         }
         return total;
     }

    public static double calculateBonus(Employee employee){
         return calculateBonus(employee, 10);
    }

    public static double calculateBonus(Employee employee, double percent){
         return employee.calculatePay() * percent / 100;
    }
    public static String describe(Employee employee){
         if (employee instanceof HourlyEmployee hourly){
             return hourly.getName() + "worked" + hourly.getHoursWorked() + "hours.";

         }else if(employee instanceof CommissionEmployee commission){
             return commission.getName() + "made sales of GHS" + String.format("%.2f", commission.getSalesTotal()) + ".";

         }else  if(employee instanceof Intern){
             return employee.getName() + " is on a fixed stipend of GHS 1200.00.";

         }else {
             return employee.getName() + "is a salaried employee.";
         }
      }
   }
