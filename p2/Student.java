


public class Student{
    private String  name;
    private int id;
    private  int year;

    public Student(String name, int id, int year){
        this.name = name;
        this.id = id;
        this.year = year;
    }

    public String getName(){
        return name;
    } 
    public int getId(){
        return id;
    }
    public void inYear(){
        year++;
    }
    public static void main(String[] args) {
        Student s1 = new Student("Elza", 19, 1);
        s1.inYear();
        System.out.println(s1.getName());
        System.out.println(s1.getId());
        System.out.println(s1.year);
    }
      
}

