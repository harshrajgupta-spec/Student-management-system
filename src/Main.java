public class Main {
    public static void main(String[] args) {
           Student s1=new Student();
           Student s2=new Student();
           Student s3=new Student();
           Student s4=new Student();


           s1.name="Rahul";
           s1.age=19;
           s1.rollNumber=35;
           s1.course="Computer Science";
           s1.collegeName="OIST";

           s2.name="Aman";
           s2.age=20;
           s2.rollNumber=38;
           s2.course="Information Technology";
           s2.collegeName="OIST";

           s3.name="Priya";
           s3.age=18;
           s3.rollNumber=20;
           s3.course="Cyber Security";
           s3.collegeName="OIST";

           s4.name="Paritosh";
           s4.age=25;
           s4.rollNumber=20;
           s4.course="Data Science";
           s4.collegeName="OIST";


           s1.introduceYourself();
           s1.study();
           s1.attendClass();
           s1.giveExam();
           System.out.println("**Birthday Bang**");
           s1.celebrateBirthday();

           System.out.println();

           s2.introduceYourself();
           s2.study();
           s2.attendClass();
           s2.giveExam();
           System.out.println("**Birthday Bang**");
           s2.celebrateBirthday();

           System.out.println();

           s3.introduceYourself();
           s3.study();
           s3.attendClass();
           s3.giveExam();
           System.out.println("**Birthday Bang**");
           s3.celebrateBirthday();

           System.out.println();

           s4.introduceYourself();
           s4.study();
           s4.attendClass();
           s4.giveExam();
           System.out.println("**Birthday Bang**");
           s4.celebrateBirthday();


    }
}