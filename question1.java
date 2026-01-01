import java.util.Scanner;
class Patient
{
    Scanner sc = new Scanner(System.in);
    //o	Patient: id, name, age, disease
    private int pId;
    private String pName;
    private int pAge;
    private String pDisease;

    void addNewEntry()
    {
        System.out.print("Enter Patient Id : ");
        pId = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Patient Name : ");
        pName = sc.nextLine();
        System.out.print("Enter Patient Age : ");
        pAge = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Patient Disease : ");
        pDisease = sc.nextLine();
    }
    void displayAllEntry()
    {
        System.out.printf("%-6d %-15s %-4d %-15s\n",pId,pName,pAge,pDisease);
    }
    void searchById(Patient obj[])
    {
        System.out.print("Enter Patient Id : ");
        int srch = sc.nextInt();
        int temp=-1;
        System.out.println();
        for(int i=0 ; i<obj.length ; i++)
        {
            if(srch==obj[i].pId)
            {
                temp = i;
            }
        }
        if(temp>=0)
            obj[temp].displayAllEntry();
        else
        {
            System.out.println("Patient not found");
        }
    }
}
class Doctor
{
    Scanner sc = new Scanner(System.in);
    //o	Doctor: id, name, specialization
    private int dId;
    private String dName;
    private String dSpecialz;

    void addNewEntry()
    {
        System.out.print("Enter the Doctor Id : ");
        dId = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter the Doctor Name : ");
        dName = sc.nextLine();
        System.out.print("Enter Specialization : ");
        dSpecialz = sc.nextLine();
    }
    void displayAllEntry()
    {
        System.out.printf("%-8d Dr.%-15s %-15s\n",dId,dName,dSpecialz);
    }
    void searchById(Doctor obj[])
    {
        System.out.print("Enter Doctor Id : ");
        int srch = sc.nextInt();
        System.out.println();
        int temp=-1;
        for(int i=0 ; i<obj.length ; i++)
        {
            if(srch==obj[i].dId)
                temp = i;
        }
        if(temp>=0)
            obj[temp].displayAllEntry();
        else
        {
            System.out.println("Doctor not found");
            temp = 0;
        }
    }
    
}
class Medicine
{
    Scanner sc = new Scanner(System.in);
    //o	Medicine: id, name, price
    private int mId;
    private String mName;
    private float mPrice;

    void addNewEntry()
    {
        System.out.print("Enter Medicine Id : ");
        mId = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Madicine Name : ");
        mName = sc.nextLine();
        System.out.print("Enter Medicine Price : ");
        mPrice = sc.nextFloat();
    }
    void displayAllEntry()
    {
        System.out.printf("%-10d %-15s %-15.2f\n",mId,mName,mPrice);
    }
    void searchById(Medicine obj[])
    {
        System.out.print("Enter Madicine Id : ");
        int srch = sc.nextInt();
        System.out.println();
        int temp=-1;
        for(int i=0 ; i<obj.length ; i++)
        {
            if(srch==obj[i].mId)
                temp = i;
        }
       if(temp>=0)
            obj[temp].displayAllEntry();
        else
        {
            System.out.println("Medicine not found");
            temp = 0;
        }
    }
}
class HospitalManagement
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Streangth of Patient in Hospital");
        int p = sc.nextInt();
        System.out.println("Enter the Strength No of Doctor in Hospital");
        int d = sc.nextInt();
        System.out.println("Enter the No of Medicine in Hospiatl Pharmacy");
        int medi = sc.nextInt();
        
        Patient patient[] = new Patient[p];
        Doctor doctor[] = new Doctor[d];
        Medicine medicine[] = new Medicine[medi];


        System.out.println("\n\nDo want to add Entry..(Y/N)");
        char ifEntry = sc.next().toUpperCase().charAt(0);
        int x=0;
        int y=0;
        int z=0;

        int m=-1;
        int n=-1;
        int l=-1;

        if(ifEntry=='Y')
        {  
            char aEntry;
            do{
                aEntry = 'N';
                System.out.println("Add Patient  : Press P\nAdd Doctor   : Press D\nAdd Medicine : Press M");
                char sEntry = sc.next().toUpperCase().charAt(0);
                char aEntry1;
                do{
                    aEntry1='N';
                    switch(sEntry)
                    {
                        case 'P' : if(x<patient.length)
                                    {
                                        m++;
                                        System.out.println("\nEnter "+(x+1)+" Patient Detail");
                                        patient[x] = new Patient();
                                        patient[x].addNewEntry();
                                        x++;
                                        System.out.println("\nPatient Added Successfully!\n");
                                        if(x<patient.length-1)
                                        {
                                            System.out.println("Do want to Add Entry agin in Same Module..(Y/N)");
                                            aEntry1 = sc.next().toUpperCase().charAt(0);
                                        }
                                    }
                                    else
                                        System.out.println("Sorry, Patient Bed is full..\n");
                                    break;
                        case 'D' : if(y<doctor.length)
                                    {
                                        n++;
                                        System.out.println("\nEnter "+(y+1)+" Doctor Detail");
                                        doctor[y] = new Doctor();
                                        doctor[y].addNewEntry();
                                        y++;
                                        System.out.println("\nDoctor Added Successfully!\n");
                                        if(y<doctor.length-1)
                                        {
                                            System.out.println("Do want to Add Entry agin in Same Module..(Y/N)");
                                            aEntry1 = sc.next().toUpperCase().charAt(0);
                                        }
                                    }
                                    else
                                        System.out.println("Sorry, No space for More Doctor..");
                                    break;
                        case 'M' : if(z<medicine.length)
                                    {
                                        l++;
                                        System.out.println("\nEnter "+(y+1)+" Medicine Detail");
                                        medicine[z] = new Medicine();
                                        medicine[z].addNewEntry();
                                        z++;
                                        System.out.println("\nMedicine Added Successfully!\n");
                                        if(z<medicine.length-1)
                                        {
                                            System.out.println("Do want to Add Entry agin in Same Module..(Y/N)");
                                            aEntry1 = sc.next().toUpperCase().charAt(0);
                                        }
                                    }
                                    else
                                        System.out.println("Sorry, No space for More Medicine..");
                                    break;
                        
                        default : System.out.println("Invalid Input..\nPlease try again..");
                                    break;
                    }
                }while(aEntry1=='Y');
                if(x<patient.length||y<doctor.length||z<medicine.length)
                {
                    System.out.println("Do you want to add Entry in Any Other Module..(Y/N)");
                    aEntry = sc.next().toUpperCase().charAt(0);
                }
            }while(aEntry=='Y');
        }
        
        

        
        System.out.println();
        System.out.println("\n\nDo you want to Display any ledger..(Y/N)");
        char ifEntry1 = sc.next().toUpperCase().charAt(0);

        if(ifEntry1=='Y')
        {  
            char aEntry = 'N';
            do{
                System.out.println("Display Patient's  : Press P\nDisplay Doctor's   : Press D\nDisplay Medicine's : Press M");
                char sEntry = sc.next().toUpperCase().charAt(0);
                switch(sEntry)
                {
                    case 'P' :  if(m>=0)
                                {
                                    System.out.println("            --Patient Details--            ");
                                    System.out.println("-------------------------------------------");
                                    System.out.printf("%-6s %-15s %-4s %-15s\n","Id","Name","Age","Disease");
                                    System.out.println("-------------------------------------------");
                                    
                                    for(int i=0 ; i<patient.length ; i++)
                                    {
                                        patient[i].displayAllEntry();
                                    }
                                    System.out.println();
                                }
                                else
                                    System.out.println("There is no Entries");
                                break;
                    case 'D' :  if(n>=0)
                                {
                                    System.out.println("            --Doctor Details--             ");
                                    System.out.println("-------------------------------------------");
                                    System.out.printf("%-10s %-15s %-15s\n","Id","Name","specialisation");
                                    System.out.println("-------------------------------------------");
                                    for(int i=0 ; i<doctor.length ; i++)
                                    {
                                        doctor[i].displayAllEntry();
                                    }
                                    System.out.println();
                                }
                                else
                                    System.out.println("There is no Entries");
                                break;
                    case 'M' :  if(l>=0)
                                {
                                    System.out.println("            --Medicene Details--           ");
                                    System.out.println("-------------------------------------------");
                                    System.out.printf("%-10s %-15s %-15s\n","Id","Name","Price");
                                    System.out.println("-------------------------------------------");
                                    for(int i=0 ; i<medicine.length ; i++)
                                    {
                                        medicine[i].displayAllEntry();
                                    }
                                    System.out.println("\n");
                                }
                                else
                                    System.out.println("There is no Entries");
                                break;
                    default : System.out.println("Invalid Input..\nPlease try again..");
                                break;
                }
                System.out.println("Do you want to Display Any Other Module..(Y/N)");
                aEntry = sc.next().toUpperCase().charAt(0);
            }while(aEntry=='Y');
        }
        


       
        System.out.println("\n");
        System.out.println("Do you want to Search any Patient, Doctor or Medicine..(Y/N)");
        char entry = sc.next().toUpperCase().charAt(0);
        System.out.println();
        if(entry=='Y')
        {
            System.out.println("Enter your choice...\nPatient   :   P\nDoctor   :   D\nMedicine    :    M");
            char choice = sc.next().toUpperCase().charAt(0);
            switch(choice)
            {
                case 'P': new Patient().searchById(patient);
                            break;
                case 'D': new Doctor().searchById(doctor);
                            break;
                case 'M': new Medicine().searchById(medicine);
                            break;
                default : System.out.println("Invalid Input..");
            }
        }
        else if(entry=='N')
            System.out.println("\tThank You..\n\tVisti Again!");
        else
            System.out.println("Invalid Command..");
            

    }
}






//Getting data for Patient
        // for(int i=0 ; i<patient.length ; i++)
        // {
        //     System.out.println("\nEnter "+(i+1)+" Patient Detail");
        //     patient[i] = new Patient();
        //     patient[i].addNewEntry();
        // }
        //System.out.println();
        //Getting data for doctor
        // for(int i=0 ; i<doctor.length ; i++)
        // {
        //     System.out.println("\nEnter "+(i+1)+" Doctor Detail");
        //     doctor[i] = new Doctor();
        //     doctor[i].addNewEntry();
        // }
        // System.out.println();

        // //Getting data for Medicine
        // for(int i=0 ; i<medicine.length ; i++)
        // {
        //     System.out.println("\nEnter "+(i+1)+" Medicine Detail");
        //     medicine[i] = new Medicine();
        //     medicine[i].addNewEntry();
        // }







         //Display Patient
        // System.out.println("\t--Patient Details--");
        // System.out.println("------------------------------------");
        // System.out.printf("%-10s %-10s %-5s %-10s\n","Id","Name","Age","Disease");
        // System.out.println("------------------------------------");
        // for(int i=0 ; i<patient.length ; i++)
        // {
        //     patient[i].displayAllEntry();
        // }
        // System.out.println();
        
        // //Display Doctor
        // System.out.println("\t--Doctor Details--");
        // System.out.println("--------------------------------------");
        // System.out.printf("%-10s %-10s %-15s\n","Id","Name","specialisation");
        // System.out.println("--------------------------------------");
        // for(int i=0 ; i<doctor.length ; i++)
        // {
        //     doctor[i].displayAllEntry();
        // }
        // System.out.println();

        // //Display Medicine
        // System.out.println("    --Medicene Details--");
        // System.out.println("-----------------------------");
        // System.out.printf("%-10s %-10s %-5s\n","Id","Name","Price");
        // System.out.println("-----------------------------");
        // for(int i=0 ; i<medicine.length ; i++)
        // {
        //     medicine[i].displayAllEntry();
        // }