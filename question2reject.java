import java.util.Scanner;
class Marksheet
{
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String BLUE_BG = "\u001B[44m";
    public static final String WHITE_BRIGHT = "\u001B[97m";
    public static final String WHITE_BG = "\u001B[47m";
    public static final String SYN_BG = "\u001B[46m";
    public static final String MEGENTA_BG = "\u001B[45m";
    public static final String RED_BG = "\u001B[41m";

    String subName[] = new String[5];
    int subMarks[] = new int[5];
    int outOf,year,outOfP,sub1PM,sub2PM;
    String name,course,roll,sub1P,sub2P;
    float totals=0,tempt,tempp,pObt;
    double percentage;
    String grade;
    String remark;
    void setData()
    {
        Scanner sc = new Scanner(System.in);
        //Personal
        System.out.print("Enter your Name : ");
        name = sc.nextLine().toUpperCase();
        System.out.print("\nEnter you Stream : ");
        course = sc.nextLine().toUpperCase();
        System.out.print("\nEnter your Year : ");
        year = sc.nextInt();
        sc.nextLine();
        System.out.print("\nEnter your Roll No : ");
        roll = sc.nextLine();
        System.out.println();

        //Subject Detail
        System.out.println("Enter 5 theory Subject Name");
        for(int i=0 ; i<5 ; i++)
        {
            subName[i] = sc.nextLine().toUpperCase();
        }
        System.out.println();
        //Input for Out of Marks
        System.out.print("\nEnter Total Marks for each Subject : ");
        outOf= sc.nextInt();

        //Input for Out of Marks
        System.out.println("Enter Obtained Marks : --");
        for(int i=0 ; i<5 ; i++)
        {
            do{
                System.out.print("Enter "+subName[i]+" Marks(0-100)  :  ");
                subMarks[i] = sc.nextInt();
            }while(subMarks[i]<0||subMarks[i]>outOf);
        }

        System.out.println();
        //Practical subject name
        System.out.println("Enter 2 Practical Subject Name : --");
        sub1P = sc.nextLine().toUpperCase();
        sc.nextLine();
        sub2P = sc.nextLine().toUpperCase();

        System.out.println();
        //Input for Out of Marks
        System.out.print("Enter total Marks for each Practical :");
        outOfP= sc.nextInt();

        System.out.println();
        //Input for Practical sub
        System.out.println("Enter your Practicle sub marks : --");
        do{
                System.out.print("Enter "+sub1P+" Marks(0-25) : ");
                sub1PM = sc.nextInt();
            }while(sub1PM<0||sub1PM>outOfP);
        do{
                System.out.print("Enter "+sub2P+" Marks(0-"+outOfP+") : ");
                sub2PM = sc.nextInt();
            }while(sub2PM<0||sub2PM>outOfP);
    }
    
    void display()
    {
        System.out.println();
        System.out.println();
        System.out.println(BLUE_BG+WHITE_BRIGHT+"================================================"+RESET);
        System.out.println(BLUE_BG+WHITE_BRIGHT+"    Govt. Holkar Science College Indore(M.P.)   "+RESET);
        System.out.println(BLUE_BG+RED+"                   GRADE_SHEET                  "+RESET);
        System.out.println(BLUE_BG+WHITE_BRIGHT+"                  "+course+","+year+" SEMESTER              "+RESET);
        System.out.println(BLUE_BG+WHITE_BRIGHT+"================================================"+RESET);
        System.out.printf(RED+WHITE_BG+"%-48s"+RESET," ");System.out.println();
        System.out.printf(RED+WHITE_BG+"%-16s %-10s %-20s"+RESET,"NAME",":",name);System.out.println();
        System.out.printf(RED+WHITE_BG+"%-16s %-10s %-20s"+RESET,"COURSE",":",course);System.out.println();
        System.out.printf(RED+WHITE_BG+"%-16s %-10s %-20s"+RESET,"ROLL NO.",":",roll);System.out.println();
        System.out.printf(RED+WHITE_BG+"%-48s"+RESET," ");System.out.println();
        System.out.println(SYN_BG+WHITE_BRIGHT+"------------------------------------------------"+RESET);
        System.out.printf(SYN_BG+WHITE_BRIGHT+"%-15s %-15s %-16s"+RESET,"SUBJECT","TOTAL M.","OBTAINED M.");
        System.out.println();
        System.out.println(SYN_BG+WHITE_BRIGHT+"------------------------------------------------"+RESET);
        for(int i=0 ; i<subMarks.length ; i++)
        {
            System.out.printf(GREEN+WHITE_BG+"%-15s %-15d %-16d"+RESET,subName[i],outOf,subMarks[i]);
            System.out.println();
        }
        System.out.printf(SYN_BG+WHITE_BRIGHT+"------------------------------------------------"+RESET);System.out.println();
        System.out.printf(SYN_BG+WHITE_BRIGHT+"%-15s %-15.2f %-16.2f"+RESET,"THEORY TOTAL",tempt,totals);System.out.println();
        System.out.printf(SYN_BG+WHITE_BRIGHT+"------------------------------------------------"+RESET);System.out.println();
        System.out.printf(GREEN+WHITE_BG+"%-15s %-15d %-16d"+RESET,sub1P,outOfP,sub1PM);System.out.println();
        System.out.printf(GREEN+WHITE_BG+"%-15s %-15d %-16d"+RESET,sub2P,outOfP,sub2PM);System.out.println();
        System.out.printf(SYN_BG+WHITE_BRIGHT+"------------------------------------------------"+RESET);System.out.println();
        System.out.printf(SYN_BG+WHITE_BRIGHT+"%-15s %-15.2f %-16d"+RESET,"PRACTICAL TOTAL",tempp,(sub1PM+sub2PM));System.out.println();
        System.out.println(SYN_BG+WHITE_BRIGHT+"------------------------------------------------"+RESET);
        System.out.printf(RED+WHITE_BG+"%-20s %-5s %-5.2f/%-14.2f"+RESET,"THEORY TOTAL OBT",":",totals,tempt);System.out.println();
        System.out.printf(RED+WHITE_BG+"%-20s %-5s %-5.2f/%-15.2f"+RESET,"PRACTICAL TOTAL OBT",":",pObt,tempp);System.out.println();
        System.out.printf(RED+WHITE_BG+"%-20s %-5s %-5.2f/%-14.2f"+RESET,"GRAND TOTAL",":",(totals+pObt),(tempt+tempp));System.out.println();
        System.out.println(SYN_BG+WHITE_BRIGHT+"------------------------------------------------"+RESET);
        System.out.printf(WHITE_BG+RED+"%-14s%-8s%-26s"+RESET,"REMARK",":",remark);System.out.println();
        System.out.printf(WHITE_BG+RED+"%-14s%-8s%-26.2f"+RESET,"PERCENTAGE",":",percentage);System.out.println();
        System.out.printf(WHITE_BG+RED+"%-14s%-8s%-26s"+RESET,"GRADE",":",grade);System.out.println();
        System.out.println(BLUE_BG+WHITE_BRIGHT+"================================================"+RESET);

    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        Marksheet obj = new Marksheet();
        //obj.setData();  
        /*•	Count how many theory subjects have marks < 33.
            o	If the count is ≥ 3, remark = Year Back
            o	Else if the count is > 0 and < 3, remark = ATKT
            o	Else remark = Pass*/
        int count=0;
        for(int i=0 ; i<5 ; i++)
        {
            if(obj.subMarks[i]<33)
                count++;
        }
        
        if(count>=3)
            obj.remark = "Year Back";
        else if(count>0&&count<3)
            obj.remark = "ATKT";
        else 
            obj.remark = "Pass";
        
        /*•	Compute totals, percentage, and overall grade based on percentage:
        o	A+ (≥90), A (80–89), B+ (70–79), B (60–69), C (50–59), D (40–33), F (<33)
        */
        
        for(int i=0 ; i<obj.subMarks.length ; i++)
        {
            obj.totals += obj.subMarks[i];
        }

        //PERCENT CALCULATION
        obj.tempt = obj.outOf*5;
        obj.tempp = obj.outOfP*2;
        obj.pObt = obj.sub1PM+obj.sub2PM;
        obj.percentage = ((obj.totals+obj.pObt)/(obj.tempt+obj.tempp))*100;

        //Grade
        if(obj.percentage>=90)
            obj.grade = "A+";
        else if(obj.percentage>=80&&obj.percentage<=89)
            obj.grade = "A";
        else if(obj.percentage>=70&&obj.percentage<=79)
            obj.grade = "B+";
        else if(obj.percentage>=60&&obj.percentage<=69)
            obj.grade = "B";
        else if(obj.percentage>=50&&obj.percentage<=59)
            obj.grade = "C";
        else if(obj.percentage>=33&&obj.percentage<=49)
            obj.grade = "D";
        else if(obj.percentage<33)
            obj.grade = "F";
        
        obj.display();
    }
}