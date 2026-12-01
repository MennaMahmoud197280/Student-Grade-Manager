import  java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int numberOfStudents;
        do{
            System.out.print("Enter The Number of Students: ");
            numberOfStudents=input.nextInt();
        }while(numberOfStudents<=0);
        Student [] students = new Student[numberOfStudents];
        int id;
        double mathGrade;
        double scienceGrade;
        for(int i=0;i<numberOfStudents;i++){
            do{
                System.out.print("Enter Student ID: ");
                 id=input.nextInt();
                 input.nextLine();
            }while (isIdUsed(students,i,id));
            System.out.print("Enter Student Name: ");
            String name = input.nextLine();

            do{
                System.out.print("Enter Math's Grade: ");
                mathGrade = input.nextDouble();
                input.nextLine();
            }while (checkRangeOfGrade(mathGrade));

            do {
                System.out.print("Enter Science's Grade: ");
                scienceGrade = input.nextDouble();
                input.nextLine();
            }while (checkRangeOfGrade(scienceGrade));

            students[i] = new Student(id, name, mathGrade, scienceGrade);
        }

        int option;
        do{
            option=showMenu(input);
            input.nextLine();
            switch (option){
                case 1:
                    displayAllStudents(students);
                    break;
                case 2:
                    System.out.print("Enter Student ID: ");
                    id=input.nextInt();
                    input.nextLine();
                    searchById(students,id);
                    break;
                case 3:
                    System.out.print("Enter Student ID: ");
                    id=input.nextInt();
                    input.nextLine();
                    boolean isFound=ifStudentIdFound(students,id);
                    if(isFound==true){
                        do{
                            System.out.print("Enter Update Grade For Maths: ");
                            mathGrade=input.nextDouble();
                            input.nextLine();
                        }while (checkRangeOfGrade(mathGrade));

                        do{
                            System.out.print("Enter Update Grade For Science: ");
                            scienceGrade=input.nextDouble();
                            input.nextLine();
                        }while (checkRangeOfGrade(scienceGrade));

                        updateGrades(students,id,mathGrade,scienceGrade);
                    }else{
                        System.out.println("Student ID Not Found");
                    }
                    break;
                case 4:
                    highestAverage(students);
                    break;
                case 5:
                    displayPassedStudents(students);
                    break;
                case 6:
                    passAndFailTotals(students);
                    break;
                case 0:
                    System.out.println("Good Bye!");
                    break;
                default:
                    System.out.println("Invalid Option!");
            }
        }while (option!=0);


    }
    public static boolean isIdUsed(Student[] students, int currentCount, int id) {


        for (int i = 0; i < currentCount; i++) {

            if (students[i].getId() == id) {
                System.out.println("This ID is Already Used, Please Try Again");
                return true;
            }
        }

        return false;
    }

    public static boolean checkRangeOfGrade(double grade ){
        if(grade < 0 || grade > 100){
            System.out.println("Invalid Grade Value, Please Try Again");
            return true;
        }else {
            return false;
        }
    }

    public static int showMenu(Scanner input){
        System.out.println("1· Display all");
        System.out.println("2· Search by ID");
        System.out.println("3· Update grades");
        System.out.println("4· Highest average");
        System.out.println("5· Display passed students");
        System.out.println("6. Pass/fail totals");
        System.out.println("0· Exit");
        System.out.print("Choose your Option: ");
        int option = input.nextInt();
        return option;
    }

    public static void displayAllStudents(Student [] students){
        System.out.println("The Number of All Students: "+Student.getStudentCount());
        for(int i=0;i<students.length;i++){
            students[i].displayInfo();
        }
    }

    public static void searchById(Student [] students,int id){
        boolean found=false;
        int indexOfFoundStudent=0;
        for(int i=0;i<students.length;i++){
            if(students[i].getId()==id){
                found=true;
                indexOfFoundStudent=i;
                break;
            }
        }

        if(found==true){
            students[indexOfFoundStudent].displayInfo();
        }else{
            System.out.println("Student Not Found");
        }
    }

    public static boolean ifStudentIdFound(Student [] students,int id){
        boolean found=false;
        for(int i=0;i<students.length;i++){
            if(students[i].getId()==id){
                found=true;
            }
        }
        return found;
    }

    public static void updateGrades(Student [] students,int id,double updatedGradeForMaths,double updatedGradeScience){
//        searchById(students,id);
//        students[id].setMathGrade(updatedGradeForMaths);
//        students[id].setScienceGrade(updatedGradeScience);
//        System.out.println("The Grades Updated Successfully");
//        System.out.println("The Info Of Student After Updates Grades: ");
//        students[id].displayInfo();
        int indexOfFoundStudent=0;
        boolean found=false;
        for(int i=0;i<students.length;i++){
            if(students[i].getId()==id){
                indexOfFoundStudent=i;
                found=true;
                break;
            }
        }
        if(found==true){
            students[indexOfFoundStudent].setMathGrade(updatedGradeForMaths);
            students[indexOfFoundStudent].setScienceGrade(updatedGradeScience);
            System.out.println("The Grades Updated Successfully");
            System.out.println("The Info Of Student After Updates Grades: ");
            students[indexOfFoundStudent].displayInfo();
        }else {
            System.out.println("Student Not Found");
        }


    }

    public static void  highestAverage(Student [] students){
        Student highestAvarageOfStudent =students[0];
        for(int i=0;i<students.length;i++){
            if(students[i].getAverage()>=highestAvarageOfStudent.getAverage()){
                highestAvarageOfStudent=students[i];
            }
        }
        System.out.println("Student With Highest Average: ");
        highestAvarageOfStudent.displayInfo();

    }

    public static void displayPassedStudents(Student [] students){
        int countOfPassedStudent=0;
        for(int i=0;i<students.length;i++){
            if(students[i].getAverage()>=60){
                students[i].displayInfo();
                countOfPassedStudent++;
            }
        }
        if(countOfPassedStudent==0){
            System.out.println("No Students Passed.");
        }

    }

    public static void  passAndFailTotals(Student [] students){
        int countOfPassedStudent=0;
        int countOfFailStudent=0;
        for(int i=0;i<students.length;i++){
            if(students[i].getStatus().equals("Pass")){
                countOfPassedStudent++;
            }
            else if(students[i].getStatus().equals("Fail")){
                countOfFailStudent++;
            }
        }
        System.out.println("The Number of Students Passed: "+countOfPassedStudent);
        System.out.println("The Number of Students Fail: "+countOfFailStudent);
    }
}