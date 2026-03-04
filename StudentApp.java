import java.util.*;
class Student{
    
     private int id;
     private String name;
     private int roll;
     Student(int id,String name,int roll){
       this.id = id;
       this.name = name;
       this.roll = roll;
     }
     public void getStudent(){
      
      System.out.println("Student ID ="+id+" Student name = "+name+" Roll No = "+roll);
     }
}
class StudentApp{
      public static void main(String args[]){
      Scanner sc=new Scanner(System.in);
      
       Student s[] = new Student[3];
       for(int i = 0;i<s.length;i++){
             
              int id = sc.nextInt(); 
              int roll = sc.nextInt();
              sc.nextLine();
              String name = sc.nextLine();
              s[i]=new Student(id,name,roll);
       }
      
       
      
       for(int i=0;i<s.length;i++){
            s[i].getStudent();
      }
     }
}
      
      