public class Student {
      String name;
      int age;
      int rollNumber;
      String course;
      String collegeName;

      void introduceYourself(){
           System.out.println("Hii, I am " + name+"." + " I am " + age + " years old.");
      }
      void study(){
           System.out.println("I study " + course+ " at " + collegeName);
      }
      void attendClass(){
           System.out.println("I attend Classes everyday.");
      }
      void giveExam(){
          System.out.println(name + " successfully completed the exams.");
      }
      void celebrateBirthday(){
           age+=1;
           System.out.println("Happy Birthday "+name+"!"+
                   " You are now "+age+" years old.");
      }
}
