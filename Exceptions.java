public class Exceptions {
  
    static String [] names =new String[100] ;
    static int [] grades = new int[100];
    static int studentcount =0;
    static String newstudents="";
    public static void Addstudents(String name , int grade){
        names[studentcount] =name;
        grades[studentcount]= grade;
        
        studentcount++;
    }
    public static void displaystudents (){
        System.out.println("new students :");
         for(int i=0;i<studentcount;i++){
            System.out.println(names[i]+grades[i]);
         }

    

    }
     public static void calculateAverages(){
        int sum =0;
        for (int i =0; i<studentcount;i++){
            sum+=grades[i];
        }
        try{
            int average = sum/studentcount;
            System.out.println("The averge is :"+average);
        }catch (ArithmeticException e){
            System.out.println("Error: No students to calculate average (Divide by Zero). ");
        }
    }     


    public static void main(String[] args) {
     System.out.println("THE SYSTEM STARTS ");
       calculateAverages();

        Addstudents("Faris ", 100);
        Addstudents("abdul ",  50);
 
        System.out.println("display");
        displaystudents();

        System.out.println("average");
        calculateAverages();
    }
}
