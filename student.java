import java.util.scanner;
class student{
    string usn;
    string name;
    int n;
    int []credits;
    int []marks;

void acceptdetails(){
    scanner sc=new scanner(system.in);
    system.out.println("enter the usn");
    usn=sc.next line();
    system.out.println("enter the name");
    name=sc.next line();
    system.out.prinntln("enter the number of subjects");
    n=sc.next line();
    credits=new int [n];
    marks=new int [n];
        system.out.println("enter the credits of subjects"+(i+1));
        for(int i=0;i<n;i++){
        system.out.println("subject"+(i+1)+"credits");
        credits[i]=sc.nextInt();
        system.out.println("subject"+(i+1)+"marks ");
        marks[i]=sc.nextInt();
        }
    }
    void display details(){
        system.out.println("usn:"+usn);
        system.out.println("name:"+name);
        system.out.println("subjectwise credits and marks:");
        for(int i=0;i<n;i++){
            system.out.println("subject:"+(i+1)+"credits:"+credits[i]+"marks:"+marks[i]);
        }
    }
    void calculatesgpa(){
        int totalcredits=0;
        int totalpoints=0;
        for(int i=0;i<n;i++){
    
    
    
        int gradepoint(int marks);
            if (marks>=90) return 10;
            else if(marks>=80) return 9;
            else if(marks>=70) return 8;
            else if(marks>=60) return 7;
            else if(marks>=50) return 6;
            else if(marks>=40) return 5; 
            else return 0;
            totalcredits+=credits[i];
            totalpoints+=gradepoint*credits[i];
        }
        double sgpa=(double)totalpoints/totalcredits;
        system.out.println("sgpa:"+sgpa);
    }
    public static void main(string[] args){
        student s= new student();
        s.accept details();
        s.displaydetails();
        s.calculatesgpa();
    }
}