public class Employee {
    //fields
    private String name;
    private int age;
    private final boolean isExperienced;
    private static int count = 0;
    //constructors
    public Employee(){
        isExperienced = true;
        count++;
    }
    public Employee(String name, int age, boolean isExperienced){
        this.name = name;
        this.age = age;
        this.isExperienced = isExperienced;
        count++;
    }

    public Employee(String name, int age){
        this.name = name;
        this.age = age;
        this.isExperienced = true;
        count++;
    }
    //methods
    public void toWork(){
        if(this.isExperienced){
            System.out.println(this.name + " is working quite good!");
        }else System.out.println(this.name + " is working... ok..?");
    }
    //setters and getters
    public void setName(String name){ //setter
        this.name = name;
    }
    public String getName(){ //getter
        return this.name;
    }

    public void setAge(int age){ //setter
        this.age = age;
    }
    public int getAge(){ //getter
        return this.age;
    }
    public boolean getIsExperienced(){ //getter
        return this.isExperienced;
    }
    public static void setCount(int count){ //setter
        Employee.count = count;
    }
    public static int getCount(){ //getter
        return Employee.count;
    }
}
