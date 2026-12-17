public class Employee {
    String name;
    int age;
    boolean isExperienced;

    public Employee(){

    }
    public Employee(String name, int age, boolean isExperienced){
        this.name = name;
        this.age = age;
        this.isExperienced = isExperienced;
    }

    public Employee(String name, int age){
        this.name = name;
        this.age = age;
        this.isExperienced = false;
    }

    public void toWork(){
        if(this.isExperienced){
            System.out.println(this.name + " is working quite good!");
        }else System.out.println(this.name + " is working... ok..?");

    }

}
