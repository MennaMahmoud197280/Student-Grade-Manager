public class Student {
    private final int id;
    private String name;
    private double mathGrade;
    private double scienceGrade;
    private static int studentCount;


    public Student(int id, String name) {
        this(id,name,0.0,0.0);

    }

    public Student(int id, String name,double mathGrade,  double scienceGrade) {
        this.id = id;
        this.name = name;
        setMathGrade(mathGrade);
        setScienceGrade(scienceGrade);
        studentCount++;
    }

    public void setMathGrade(double mathGrade) {
        if(mathGrade < 0 || mathGrade > 100){
            System.out.println("Invalid Value, Math grade must be between 0 and 100");
        }
        else  {
            this.mathGrade = mathGrade;
        }
    }

    public void setScienceGrade(double scienceGrade) {
        if(scienceGrade < 0 || scienceGrade > 100){
            System.out.println("Invalid Value, Science grade must be between 0 and 100");
        }
        else  {
            this.scienceGrade = scienceGrade;
        }
    }

    public static int getStudentCount(){
        return studentCount;
    }

    public int getId() {
        return id;
    }

    public double getMathGrade() {
        return mathGrade;
    }

    public String getName() {
        return name;
    }

    public double getScienceGrade() {
        return scienceGrade;
    }

    public double getAverage() {
        return (getMathGrade() + getScienceGrade()) / 2;
    }
    public String getStatus(){
        if(getAverage()>=60){
            return "Pass";
        }else {
            return "Fail";
        }
    }
    public void displayInfo(){
        System.out.println("+Student ID: " + getId());
        System.out.println("+Student Name: " + getName());
        System.out.println("+Student Math Grade: " + getMathGrade());
        System.out.println("+Student Science Grade: " + getScienceGrade());
        System.out.println("+Student Average: " + getAverage());
        System.out.println("+Student Status: " + getStatus());
        System.out.println("--------------------------------------------------------");
    }
}
