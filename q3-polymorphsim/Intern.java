// Name: Agboku Patience
// Student ID: 22481920
// Question 3: Polymorphsim

public class Intern extends Employee{

    public Intern(String name, String staffId){
        super(name,staffId,1200.0);
    }

    @Override
    public String getRole(){
        return "Intern";
    }
}
