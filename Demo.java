import java.util.*;
class Demo{
	
	// Batch status
    public static final int ENROLLMENTOPEN = 1;
    public static final int ENROLLMENTCLOSED = 0;

    // Batch data
    public static int[] batchNameArray = { 105, 106, 107, 108, 109, 110 };
    public static int[] batchStatusArray = { 0, 0, 0, 0, 1, 1 };

    // Student data
    public static String[] regNoArray = {
            "PR24105001", "PR24105002", "PR24105003", "PR24105004", "PR24105005",
            "PR24105006", "PR24105007", "PR24105008", "PR24105009", "PR24105010",
            "OR24105011", "OR24105012", "OR24105013", "OR24105014", "OR24105015",
            "PR24105016", "PR24105017", "PR24105018", "OR24105019", "OR24105020",
            "PR24105021", "PR24105022", "OR24105023", "OR24105024", "PR24105025",
            "PR24106001", "PR24106002", "PR24106003", "PR24106004", "PR24106005",
            "PR24106006", "PR24106007", "PR24106008", "PR24106009", "PR24106010",
            "OR24106011", "OR24106012", "OR24106013", "OR24106014", "OR24106015",
            "PR24106016", "PR24106017", "PR24106018", "OR24106019", "OR24106020",
            "PR24106021", "PR24106022", "OR24106023", "OR24106024", "PR24106025",
            "PR24107001", "PR24107002", "PR24107003", "PR24107004", "PR24107005",
            "PR24107006", "PR24107007", "PR24107008", "PR24107009", "PR24107010",
            "OR24107011", "OR24107012", "OR24107013", "OR24107014", "OR24107015",
            "PR24107016", "PR24107017", "PR24107018", "OR24107019", "OR24107020",
            "PR24107021", "PR24107022", "OR24107023", "OR24107024", "PR24107025",
            "PR24108001", "PR24108002", "PR24108003", "PR24108004", "PR24108005",
            "PR24108006", "PR24108007", "PR24108008", "PR24108009", "PR24108010",
            "OR24108011", "OR24108012", "OR24108013", "OR24108014", "OR24108015",
            "PR24108016", "PR24108017", "PR24108018", "OR24108019", "OR24108020",
            "PR24108021", "PR24108022", "OR24108023", "OR24108024", "PR24108025",
            "PR24109001", "PR24109002", "PR24109003", "PR24109004", "PR24109005",
            "PR24109006", "PR24109007", "PR24109008", "PR24109009", "PR24109010",
            "OR24109011", "OR24109012", "OR24109013", "OR24109014", "OR24109015",
            "PR24109016", "PR24109017", "PR24109018", "OR24109019", "OR24109020",
            "PR24109021", "PR24109022", "OR24109023", "OR24109024", "PR24109025",
            "PR24110001", "PR24110002", "PR24110003", "PR24110004", "PR24110005",
            "PR24110006", "PR24110007", "PR24110008", "PR24110009", "PR24110010",
            "OR24110011", "OR24110012", "OR24110013", "OR24110014", "OR24110015",
            "PR24110016", "PR24110017", "PR24110018", "OR24110019", "OR24110020",
            "PR24110021", "PR24110022", "OR24110023", "OR24110024", "PR24110025"

    };

    public static String[] nicArray = {
            "199501012345", "199503153872", "199506202198", "199509102983", "199511258739",
            "199512303498", "199502183764", "199504223198", "199508153210", "199510293417",
            "199601102375", "199604182938", "199606243879", "199608142178", "199610312475",
            "199611173452", "199603293481", "199605083217", "199607232198", "199609192375",
            "199701212483", "199703132487", "199706253478", "199708083298", "199710243651",
            "199712152983", "199702182734", "199704293187", "199705142375", "199709083751",
            "199801032874", "199803232871", "199806193428", "199808013764", "199810242374",
            "199812302984", "199802152348", "199805213471", "199807172398", "199811283472",
            "199901122471", "199903052984", "199906213874", "199908093412", "199910273894",
            "199912153482", "199902202394", "199904163874", "199907293481", "199911083479",
            "200001112374", "200003143478", "200006293874", "200008103471", "200010252984",
            "200012043894", "200002193874", "200004212374", "200005183492", "200007153871",
            "200101232984", "200103083471", "200106273894", "200108123984", "200110043728",
            "200112213874", "200102253471", "200104103874", "200105293784", "200107202983",
            "200201013874", "200203253471", "200206143874", "200208083471", "200210293874",
            "200212183471", "200202103874", "200204123894", "200205283471", "200207153874",
            "200301093874", "200303283471", "200306153874", "200308123471", "200310083874",
            "200312243471", "200302273874", "200304203471", "200305123874", "200307213471",
            "200401153874", "200403123471", "200406293874", "200408083471", "200410213874",
            "200412153471", "200402203874", "200404273471", "200405143874", "200407183471",
            "200501023874", "200503193471", "200506153874", "200508213471", "200510083874",
            "200512293471", "200502123874", "200504153471", "200505283874", "200507173471"
            ,"200203456782", "200305678901", "199601234567", "199511223344", "200412345678",
            "200512345678", "199909876543", "199812346789", "200010203040", "200608789012",
            "200012345678", "199812345679", "199902345678", "199712345670", "200102345671",
            "200203456782", "200305678901", "199601234567", "199511223344", "200412345678",
            "200512345678", "199909876543", "199812346789", "200010203040", "200608789012",
            "200012345678", "199812345679", "199902345678", "199712345670", "200102345671",
            "200203456782", "200305678901", "199601234567", "199511223344", "200412345678",
            "200203456782", "200305678901", "199601234567", "199511223344", "200412345678"
        };
        
    public static String[] nameArray = {
            "Gunawardena Weerasinghe", "Senanayake Silva", "Silva Kumara", "Kumara Herath", "Rathnayake Herath",
            "Wijesinghe Bandara", "Rajapaksha Herath", "Senanayake Karunaratne", "Karunaratne Jayasinghe",
            "Gunawardena Silva",
            "Weerasinghe Rajapaksha", "Silva Rathnayake", "Fernando Perera", "Kumara Abeysekera",
            "Ekanayake Rathnayake",
            "Herath Gunawardena", "Abeysekera Silva", "Weerasinghe Silva", "Jayasinghe Dias", "Bandara Rathnayake",
            "Silva Perera", "De Silva Dias", "Abeysekera Jayasinghe", "Rajapaksha Senanayake", "Kumara Karunaratne",
            "Silva Abeysekera", "Jayasinghe Bandara", "Rathnayake Kumara", "Weerasinghe Rajapaksha",
            "Senanayake Herath",
            "Perera Ekanayake", "Herath Jayasinghe", "Kumara Gunawardena", "Abeysekera Silva", "Dias Fernando",
            "Karunaratne Weerasinghe", "Ekanayake Bandara", "Rajapaksha Kumara", "Silva De Silva",
            "Gunawardena Rathnayake",
            "Bandara Karunaratne", "Fernando Perera", "De Silva Silva", "Rajapaksha Gunawardena", "Herath Weerasinghe",
            "Karunaratne Dias", "Jayasinghe Silva", "Senanayake Abeysekera", "Silva Jayasinghe", "Rathnayake Kumara",
            "Gunawardena Kumara", "Rajapaksha Silva", "Perera Jayasinghe", "Silva Ekanayake", "Dias Senanayake",
            "Herath Abeysekera", "Rathnayake Fernando", "Kumara Herath", "Weerasinghe Silva", "Senanayake Karunaratne",
            "Abeysekera Silva", "Bandara Gunawardena", "Karunaratne Weerasinghe", "Perera Herath", "Fernando Dias",
            "Weerasinghe Gunawardena", "Rathnayake Kumara", "Senanayake Fernando", "Silva Bandara", "Herath Rajapaksha",
            "Kumara Jayasinghe", "Abeysekera Perera", "Rathnayake Jayasinghe", "Kumara Weerasinghe",
            "Rajapaksha Ekanayake",
            "Fernando Rajapaksha", "Silva Gunawardena", "Perera Wijesinghe", "Herath Abeysekera",
            "Rajapaksha Ekanayake",
            "Karunaratne Silva", "Weerasinghe Fernando", "Silva Bandara", "Abeysekera Weerasinghe",
            "Kumara Karunaratne",
            "Dias Rajapaksha", "Herath Perera", "Rathnayake Gunawardena", "Ekanayake Jayasinghe", "Gunawardena Silva",
            "Rajapaksha Perera", "Karunaratne Jayasinghe", "Weerasinghe Abeysekera", "Rathnayake Fernando",
            "Kumara Herath",
            "Silva Weerasinghe", "Herath Karunaratne", "Abeysekera Silva", "Gunawardena Ekanayake",
            "Weerasinghe Kumara",
            "Weerasinghe Kumara", "Rajapaksha Abeysekera", "Gunawardena Perera", "Karunaratne Silva",
            "Herath Wijesinghe",
            "Rathnayake Ekanayake", "Silva Fernando", "Abeysekera Rajapaksha", "Fernando Bandara", "Perera Herath",
            "Weerasinghe Jayasinghe", "Silva Karunaratne", "Rathnayake Gunawardena", "Herath Kumara",
            "Abeysekera Silva",
            "Ekanayake Bandara", "Rajapaksha Fernando", "Gunawardena Weerasinghe", "Kumara Karunaratne", "Silva Dias",
            "Perera Weerasinghe", "Karunaratne Rajapaksha", "Jayasinghe Silva", "Rathnayake Perera", "Silva Ekanayake",
            "Silva Karunaratne", "Herath Fernando", "Kumara Jayasinghe", "Weerasinghe Perera", "Abeysekera Rajapaksha",
            "Rathnayake Karunaratne", "Ekanayake Bandara", "Gunawardena Perera", "Silva Wijesinghe",
            "Rajapaksha Jayasinghe",
            "Rathnayake Fernando", "Karunaratne Kumara", "Perera Silva", "Gunawardena Ekanayake", "Bandara Rajapaksha",
            "Silva Herath", "Rathnayake Weerasinghe", "Perera Gunawardena", "Herath Karunaratne", "Silva Rajapaksha",
            "Ekanayake Kumara", "Bandara Herath", "Weerasinghe Rajapaksha", "Karunaratne Abeysekera", "Perera Dias",

    };

    public static int[] prfArray = {
            85, 39, -1, 72, 44,
            91, 60, 38, 95, 49,
            -1, 67, 23, 58, 88,
            81, 73, 29, 62, -1,
            79, 53, 94, 47, 35,
            93, 15, -1, 82, 45,
            88, 23, 79, 37, -1,
            68, 100, 59, 29, 92,
            12, 77, 38, 66, 9,
            84, 51, 32, -1, 97,
            95, -1, 63, 88, 32,
            76, 97, 54, -1, 23,
            90, 35, 81, 61, 44,
            67, 100, 17, 85, 29,
            70, 42, -1, 60, 86,
            86, 57, 91, 35, -1,
            76, 48, 94, 23, 69,
            -1, 80, 55, 88, 32,
            100, 67, 43, -1, 90,
            60, 77, 25, 71, 84,
            92, 68, 59, 85, 63,
            76, 91, 70, 84, 63,
            72, 89, 45, 81, 77,
            68, 63, 88, 75, 90,
            57, 79, 92, 62, 100,
            -2, -2, -2, -2, -2,
            -2, -2, -2, -2, -2,
            -2, -2, -2, -2, -2,
            -2, -2, -2, -2, -2,
            -2, -2, -2, -2, -2

    };

    public static int[] dbmsArray = {
            66, 45, 93, 58, -1,
            37, 88, 21, 79, 40,
            76, 54, -1, 69, 92,
            25, 84, 33, 60, 71,
            59, -1, 98, 27, 48,
            35, 91, 60, -1, 72,
            49, 26, 80, 14, 89,
            67, -1, 31, 94, 53,
            78, 5, 90, 24, 86,
            39, -1, 61, 73, 100,
            38, 91, -1, 74, 55,
            82, 66, 49, 99, 13,
            80, 70, 93, 36, 59,
            85, 47, 90, -1, 22,
            77, 34, 63, 100, 29,
            79, 62, 87, -1, 54,
            46, 99, 39, 70, -1,
            75, 83, 58, 92, 30,
            91, 40, 63, 95, 68,
            -1, 66, 21, 88, 37,
            67, 91, 85, 73, 70,
            63, 76, 88, 55, 64,
            79, 80, 59, 92, 68,
            100, 77, 83, 45, 62,
            66, 59, 78, 85, 56,
            -2, -2, -2, -2, -2,
            -2, -2, -2, -2, -2,
            -2, -2, -2, -2, -2,
            -2, -2, -2, -2, -2,
            -2, -2, -2, -2, -2
    };
    
    //console clear
    public final static void clearConsole() {
        try {
            final String os = System.getProperty("os.name");
            if (os.contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (final Exception e) {
            e.printStackTrace();
            // Handle any exceptions.
        }
    }
    
    //Exit
    public static void exit() {
        clearConsole();
        System.out.println("\n\t\tYou left the program...\n");
        System.exit(0);
    }
    
    // home page
    public static void homePage() {
        System.out.println("-----------------------------------------------------------------");
        System.out.println("|\t\t\tiCET Student Management System\t\t|");
        System.out.println("-----------------------------------------------------------------\n");
        System.out.println("[1] Student Management");
        System.out.println("\n[2] Batch Management ");
        System.out.println("\n[3] Grade Management");
        System.out.println("\n[4] Report Generator");
        System.out.println("\n[5] Exit");
        
        Scanner input = new Scanner(System.in);
        do {

            System.out.print("\nEnter an option to continue > ");
            int option = input.nextInt();

            switch (option) {
                case 1:
                    clearConsole();
                    studentManagement();
                    break;
                case 2:
                    clearConsole();
                    batchManagement();
                    break;
                case 3:
                    clearConsole();
                    gradeManagement();
                    break;
                case 4:
                    clearConsole();
                    reportGenerator();
                    break;
                case 5:
                    exit();
                    break;
            }
        } while (true);
	}
	
	// Student Management
    public static void studentManagement() {
        System.out.println("-----------------------------------------------------------------");
        System.out.println("|\t\t\tStudent Management\t\t\t|");
        System.out.println("-----------------------------------------------------------------\n");
        System.out.println("[1] Add Student");
        System.out.println("\n[2] Update Student ");
        System.out.println("\n[3] View Student Profile");
        System.out.println("\n[4] Delete Student Profile");
        System.out.println("\n[5] Exit");
        
        Scanner input = new Scanner(System.in);
        
        System.out.print("\nEnter an option to continue > ");
        int option = input.nextInt();
        
        switch (option) {
			case 1:
				clearConsole();
				addStudent();
				break;
			case 2:
				clearConsole();
				updateStudent();
				break;
			case 3:
				clearConsole();
				viewStudentProfile();
				break;
			case 4:
				clearConsole();
				deleteStudentProfile();
				break;
			case 5:
				exit();
				break;
		}
	}
	
	//Add Student
    public static void addStudent(){
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("-----------------------------------------------------------------");
		System.out.println("|\t\t\tAdd Student\t\t\t\t|");
		System.out.println("-----------------------------------------------------------------\n");
		
		System.out.print("Enter Batch Number (Student Should be added): ");
		int batchNo = input.nextInt();
		
		if(checkBatchStatus(batchNo)){
			System.out.print("\nEnter Student NIC: ");
			String nic = input.next();
			if(checkNIC(nic)){
				System.out.print("\nEnter Student Name: ");
				input.nextLine();
				String stName = input.nextLine();
				
				System.out.print("\nEnter Lecturer Mode (1-PHYSICAL 0-ONLINE): ");
				int mode = input.nextInt();
				
				String regNo = generateRegNo(batchNo, mode);
				
				extendArray();
				
				//add new data
				regNoArray[regNoArray.length-1] = regNo;
				nicArray[nicArray.length-1] = nic;
				nameArray[nameArray.length-1] = stName;
				prfArray[prfArray.length-1] = -2;
				dbmsArray[dbmsArray.length-1] = -2;
				
				System.out.println("\n\tStudent Registration No - "+regNo);
				System.out.println("\nStudent was successfully added to the system.");
			}else{
				System.out.println("\n\tThis student is already added to the system.");
			}
		}else{
			System.out.println("\n\n\tStudent cannot be added to this batch because enrollment is closed.");
		}
		System.out.print("\nDo you want to add student to another Batch (Y/N): ");
		char c = input.next().charAt(0);
		if (c == 'Y' || c == 'y') {
			clearConsole();
			addStudent();
		}else if (c == 'N' || c == 'n'){
			clearConsole();
			homePage();
		}
	}
	
	//Check batch Status
	public static boolean checkBatchStatus(int batchNo){
		for(int i = 0; i < batchNameArray.length; i++){
			if(batchNameArray[i] == batchNo){
				if(batchStatusArray[i] == ENROLLMENTOPEN){
					return true;
				}
			}
		}
		return false;
	}
	
	//check nic
	public static boolean checkNIC(String nic){
		for(int i = 0; i < nicArray.length; i++){
			if(nicArray[i].equals(nic)){
				return false;
			}
		}
		return true;
	}
	
	//Genarate Registartion number
	public static String generateRegNo(int batchNo, int mode){
		int count = 0;
		for(int i = 0; i < regNoArray.length; i++){
			if(regNoArray[i].contains(String.valueOf(batchNo))){
				count++;
			}
		}
		
		String prefix = "";
		if(mode == 1){
			prefix = "PR";
		}else if(mode == 0){
			prefix = "OR";
		}
		
		String regNo = prefix + "24" + batchNo + String.format("%03d",count + 1);
		return regNo;
	}
	
	//extend array
	public static void extendArray(){
		String [] tempRegNoArray = new String[regNoArray.length+1];
		String [] tempNicArray = new String[nicArray.length+1];
		String [] tempNameArray = new String[nameArray.length+1];
		int [] tempPrfMarks = new int[prfArray.length+1];
		int [] tempDbmsMarks = new int[dbmsArray.length+1];		
		
		for(int i = 0; i<regNoArray.length; i++){
			tempRegNoArray[i]=regNoArray[i];
			tempNicArray[i]=nicArray[i];
			tempNameArray[i]=nameArray[i];
			tempPrfMarks[i]=prfArray[i];
			tempDbmsMarks[i]=dbmsArray[i];
		}
		
		regNoArray=tempRegNoArray;
		nicArray = tempNicArray;
		nameArray = tempNameArray;
		prfArray = tempPrfMarks;
		dbmsArray = tempDbmsMarks;
	}
	
	//Update Student
    public static void updateStudent(){
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("-----------------------------------------------------------------");
		System.out.println("|\t\t\tUpdate Student\t\t\t\t|");
		System.out.println("-----------------------------------------------------------------\n");
		
		System.out.print("Enter Student Registraton No: ");
		String regNo = input.next();
		
		int index = searchRegNo(regNo);
		
		if(index == -1){
			System.out.println("\tThis student not exist in the system.");
		}else{
			System.out.println("\n\tStudent Name	: "+nameArray[index]);
			System.out.println("\tStudent NIC	: "+nicArray[index]);
			
			System.out.println("\nWhat do you want to update ?");
			System.out.println("\t(01) Student Name");
			System.out.println("\t(02) Student NIC");
			
			System.out.print("\nEnter your option - ");
			int option = input.nextInt();
			
			switch(option){
				case 1:
					System.out.println("\nStudent Name Update");
					System.out.println("=======================");
					
					System.out.println("\nRegistration No	:"+regNo);
					System.out.println("Student nic	:"+nicArray[index]);
					System.out.println("Student Current Name	:"+nameArray[index]);
					
					System.out.print("\nEnter student name to update - ");
					input.nextLine();
					String newName = input.nextLine();
					
					nameArray[index] = newName;
					
					System.out.println("\n\n\tStudet name updated successfully...");
					break;
					
				case 2:
					System.out.println("\nStudent NIC Update");
					System.out.println("=======================");
					
					System.out.println("\nRegistration No		:"+regNo);
					System.out.println("Student Name		:"+nameArray[index]);
					System.out.println("Student Current NIC	:"+nicArray[index]);
					
					System.out.print("\nEnter student NIC to update - ");
					input.nextLine();
					String newNIC = input.nextLine();
					
					if(checkNIC(newNIC)){
						
						nicArray[index] = newNIC;
						
						System.out.println("\n\tStudent NIC updated successfully...");
					}else{
						System.out.println("\n\tThis student is already added to the system...");
					}
			}
		}
		
		System.out.print("\nDo you want to Update another Student details (Y/N): ");
		char c = input.next().charAt(0);
		if (c == 'Y' || c == 'y') {
			clearConsole();
			updateStudent();
		}else if (c == 'N' || c == 'n'){
			clearConsole();
			homePage();
		}
	}
	
	//search student registration No
	public static int searchRegNo(String regNo){
		for(int i = 0; i < regNoArray.length; i++){
			if(regNoArray[i].equals(regNo)){
				return i;
			}
		}
		return -1;
	}
	
	//View Student Profile
    public static void viewStudentProfile(){
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("-----------------------------------------------------------------");
		System.out.println("|\t\t\tView Student's Profile\t\t\t|");
		System.out.println("-----------------------------------------------------------------\n");
		
		System.out.print("Enter Student Registration No: ");
		String regNo = input.next();
		
		int index = searchRegNo(regNo);
		
		if(index == -1){
			System.out.println("\n\tThis student does not exist in the system.");
		}else{
			printStudentFullDeatils(index, regNo);
		}
		
		System.out.print("\nDo you want to search another student details (Y/N): ");
		char c = input.next().charAt(0);
		if(c == 'Y' || c == 'y'){
			clearConsole();
			viewStudentProfile();
		}else if(c == 'N' || c == 'n'){
			clearConsole();
			homePage();	
		}
	}
	
	//Print student profile
	public static void printStudentFullDeatils(int index, String regNo){
		int prfMarks = prfArray[index];
		int dbmsMarks = dbmsArray[index];
		
		String prfDisplay = "";
		String dbmsDisplay = "";
		
		double prfGPA = 0.00;
		double dbmsGPA = 0.00;
		
		if(prfMarks == -1){
			prfDisplay = "Absent";
			prfGPA = 0.00;
		}else if(prfMarks == -2){
			prfDisplay = "Not conducted";
			prfGPA = 0.00;
		}else{
			prfDisplay = String.valueOf(prfMarks);
			prfGPA = getGPA(prfMarks);
		}
		
		if(dbmsMarks == -1){
			dbmsDisplay = "Absent";
			dbmsGPA = 0.00;
		}else if(dbmsMarks == -2){
			dbmsDisplay = "Not conducted";
			dbmsGPA = 0.00;
		}else{
			dbmsDisplay = String.valueOf(dbmsMarks);
			dbmsGPA = getGPA(dbmsMarks);
		}
		
		double studentGPA = (prfGPA + dbmsGPA) / 2;
		
		System.out.println("\nRegistration no		: "+regNo);
		System.out.println("Student name		: "+nameArray[index]);
		System.out.println("Student NIC		: "+nicArray[index]);
		System.out.println("Student PRF Marks	: "+prfDisplay);
		System.out.println("Student DBMS Marks	: "+dbmsDisplay);
		System.out.println("Student GPA		: "+studentGPA);
	}
	
	//get GPA value from marks
	public static double getGPA(int marks){
		if(marks >= 90){
			return 4.25;
		}else if(marks >= 80){
			return 4.00;
		}else if(marks >= 75){
			return 3.70;
		}else if(marks >= 70){
			return 3.30;
		}else if(marks >= 65){
			return 3.00;
		}else if(marks >= 60){
			return 2.70;
		}else if(marks >= 55){
			return 2.30;
		}else if(marks >= 50){
			return 2.00;
		}else if(marks >= 45){
			return 1.70;
		}else if(marks >= 40){
			return 1.30;
		}else if(marks >= 30){
			return 1.00;
		}else if(marks >= 20){
			return 0.70;
		}else{
			return 0.00;
		}
	}
	
	//Delete Student Profile
    public static void deleteStudentProfile(){
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("-----------------------------------------------------------------");
		System.out.println("|\t\t\tDelete Student Profile\t\t\t|");
		System.out.println("-----------------------------------------------------------------\n");
		
		System.out.print("Enter Student Registration No: ");
		String regNo = input.next();
		
		int index = searchRegNo(regNo);
		
		if(index == -1){
			System.out.println("\n\tThis student does not exist in the system.");
		}else{
			printStudentFullDeatils(index, regNo);
			
			System.out.print("\nDo you want do delete this student profile (Y/N): ");
			char c = input.next().charAt(0);
			if(c == 'Y' || c == 'y'){
				
				shrinkArray(index);
				
				System.out.println("\n\tStudent was successfully deleted from the System.");
			}
		}
		
		System.out.print("\nDo you want to delete another student profile (Y/N): ");
		char c = input.next().charAt(0);
		if(c == 'Y' || c == 'y'){
			clearConsole();
			deleteStudentProfile();
		}else if(c == 'N' || c == 'n'){
			clearConsole();
			homePage();	
		}
	}
	
	//shrink array
	public static void shrinkArray(int index) {
		String[] tempRegNoArray = new String[regNoArray.length - 1];
		String[] tempNicArray = new String[nicArray.length - 1];
		String[] tempNameArray = new String[nameArray.length - 1];
		int[] tempPrfArray = new int[prfArray.length - 1];
		int[] tempDbmsArray  = new int[dbmsArray.length - 1];
		
		// Copy everything before the deleted index
		for (int i = 0; i < index; i++) {
			tempRegNoArray[i] = regNoArray[i];
			tempNicArray[i] = nicArray[i];
			tempNameArray[i] = nameArray[i];
			tempPrfArray[i] = prfArray[i];
			tempDbmsArray[i] = dbmsArray[i];
		}
		
		// Copy everything after the deleted index (shift left by 1)
		for (int i = index + 1; i < regNoArray.length; i++) {
			tempRegNoArray[i - 1] = regNoArray[i];
			tempNicArray[i - 1] = nicArray[i];
			tempNameArray[i - 1] = nameArray[i];
			tempPrfArray[i - 1] = prfArray[i];
			tempDbmsArray[i - 1] = dbmsArray[i];
		}
		
		regNoArray = tempRegNoArray;
		nicArray = tempNicArray;
		nameArray = tempNameArray;
		prfArray = tempPrfArray;
		dbmsArray = tempDbmsArray;
	}
	
	// Batch Management
    public static void batchManagement() {
		
		Scanner input = new Scanner(System.in);
		
        System.out.println("-------------------------------------------------------------------------");
        System.out.println("|\t\t\t\tBatch Management\t\t\t|");
        System.out.println("-------------------------------------------------------------------------\n");
        
        System.out.println("[1] Add Batch");
        System.out.println("\n[2] Update Batch");
        System.out.println("\n[3] View Batches");
        System.out.println("\n[4] Exit");
        
        System.out.print("\nEnter an option to continue > ");
        int option = input.nextInt();
        
        switch (option) {
			case 1:
				clearConsole();
				addBatch();
				break;
			case 2:
				clearConsole();
				updateBatch();
				break;
			case 3:
				clearConsole();
				viewBatches();
				break;
			case 4:
				clearConsole();
				exit();
				break;
		}
    }
    
    //add batch
    public static void addBatch(){
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("-------------------------------------------------------------------------");
        System.out.println("|\t\t\t\tAdd Batch\t\t\t\t|");
        System.out.println("-------------------------------------------------------------------------\n");
        
        System.out.print("Enter Batch Number : ");
        int batchNo = input.nextInt();
        
        if(checkBatch(batchNo)){
			System.out.println("\nBatch is already added to the system.\n");
		}else{
			extendBatchArray();
			
			batchNameArray[batchNameArray.length - 1] = batchNo;
			batchStatusArray[batchStatusArray.length - 1] = ENROLLMENTOPEN;
			
			System.out.println("\nBatch was successfully added to the system.\n");
		}
		
		System.out.print("Do you want to add another batch to the system (Y/N): ");
		char c = input.next().charAt(0);
		if(c == 'Y' || c == 'y'){
			clearConsole();
			addBatch();
		}else if(c == 'N' || c == 'n'){
			clearConsole();
			homePage();
		}
	}
	
	//Check batch Status to add Batch
	public static boolean checkBatch(int batchNo){
		for(int i = 0; i < batchNameArray.length; i++){
			if(batchNameArray[i] == batchNo){
				return true;
			}
		}
		return false;
	}
	
	//extend batch array by 1
	public static void extendBatchArray(){
		int[] tempBatchNameArray = new int[batchNameArray.length + 1];
        int[] tempBatchStatusArray = new int[batchStatusArray.length + 1];
        
        for (int i = 0; i < batchNameArray.length; i++) {
			tempBatchNameArray[i] = batchNameArray[i];
            tempBatchStatusArray[i] = batchStatusArray[i];
        }
        
        batchNameArray   = tempBatchNameArray;
        batchStatusArray = tempBatchStatusArray;
    }
    
    //update batch
    public static void updateBatch(){
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("-------------------------------------------------------------------------");
        System.out.println("|\t\t\t\tUpdate Batch\t\t\t\t|");
        System.out.println("-------------------------------------------------------------------------\n");
        
        System.out.print("Enter Batch Number : ");
        int batchNo = input.nextInt();
        
        int index = searchBatch(batchNo);
        
        if(index == -1){
			System.out.println("\nThis batch does not exist in the system");
		}else{
			if(batchStatusArray[index] == ENROLLMENTOPEN){
				System.out.println("Current Status : ENROLLMENTOPEN");
				
				System.out.print("\nDo you want to change the batch status to ENROLLMENT CLOSED (Y/N) ? ");
				char c = input.next().charAt(0);
				if(c == 'Y' || c == 'y'){
					batchStatusArray[index] = 0;
				}
				System.out.println("\n\tBatch Status Updated successfully...");
			}else{
				System.out.println("Current Status : ENROLLMENTCLOSED");
				System.out.print("\nDo you want to change the batch status to ENROLLMENT OPEN (Y/N) ? ");
				char c = input.next().charAt(0);
				if(c == 'Y' || c == 'y'){
					batchStatusArray[index] = 1;
				}
				System.out.println("\n\tBatch Status Updated successfully...");
			}
		}
		System.out.print("\nDo you want to update another batch details (Y/N): ");
		char c = input.next().charAt(0);
		if(c == 'Y' || c == 'y'){
			clearConsole();
			updateBatch();
		}else if(c == 'N' || c == 'n'){
			clearConsole();
			homePage();
		}
	}
	
	//search batch exist
	public static int searchBatch(int batchNo){
		for (int i = 0; i < batchNameArray.length; i++){
            if (batchNameArray[i] == batchNo){
                return i;
            }
        }
        return -1;
	}
	
	//view batches
    public static void viewBatches(){
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("-------------------------------------------------------------------------");
        System.out.println("|\t\t\t\tView Batches\t\t\t\t|");
        System.out.println("-------------------------------------------------------------------------\n\n");
        
        System.out.println("---------------------------------------------------------------------");
        System.out.printf ("%-10s %-15s %-20s %-35s\n","No","Batch No","Student Count","Status");
        System.out.println("---------------------------------------------------------------------");
        
        for(int i = 0; i < batchStatusArray.length; i++){
			String status = "";
			if(batchStatusArray[i] == ENROLLMENTOPEN){
				status = "ENROLLMENT OPEN";
			}else if(batchStatusArray[i] == ENROLLMENTCLOSED){
				status = "ENROLLMENT CLOSED";
			}
			
			int studentCount = getStudentCount(batchNameArray[i]);
			
			System.out.printf("%-10d %-15d %-20s %-35s\n", (i + 1), batchNameArray[i], studentCount, status);
			System.out.println("---------------------------------------------------------------------");
		}
		
		System.out.print("\nDo you want to go to the home page (Y/N): ");
		char c = input.next().charAt(0);
		if(c == 'Y' || c == 'y'){
			clearConsole();
			homePage();
		}
	}
	
	//get student count for batch
	public static int getStudentCount(int batchNo){
		int count = 0;
		for(int i = 0; i < regNoArray.length; i++){
			if(regNoArray[i] == null){
				continue;
			}
			
			if(regNoArray[i].contains(String.valueOf(batchNo))){
				count++;
			}
		}
		return count;
	}
	
	// Grade Management
    public static void gradeManagement() {
		
		Scanner input = new Scanner(System.in);
		
        System.out.println("-------------------------------------------------------------------------");
        System.out.println("|\t\t\t\tGrade Management\t\t\t|");
        System.out.println("-------------------------------------------------------------------------\n");
        System.out.println("[1] PRF Marks Update");
        System.out.println("\n[2] DBMS Marks Update ");
        System.out.println("\n[3] Exit");
        
        System.out.print("\nEnter Option to contine > ");
        int option = input.nextInt();
        
        switch(option){
			case 1:
				clearConsole();
				updatePRFMarks();
				break;
			case 2:
				clearConsole();
				updateDBMSMarks();
				break;
			case 3:
				exit();
				break;
		}
    }
    
    //PRF marks update
    public static void updatePRFMarks(){
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("-------------------------------------------------------------------------");
        System.out.println("|\t\t\t\tPRF Marks Update\t\t\t|");
        System.out.println("-------------------------------------------------------------------------\n");
        
        System.out.print("Enter Student Registration No: ");
        String regNo = input.next();
        
        int index = searchRegNo(regNo);
        
        if(index == -1){
			System.out.println("\n\tThis Student does not exist in the system");	
		}else{
			System.out.println("\n\tRegistration no		: "+regNo);
			System.out.println("\tStudent name		: "+nameArray[index]);
			System.out.println("\tStudent nic		: "+nicArray[index]);
			
			int currentPRF = prfArray[index];
			boolean updatePRF = false;
			
			if(currentPRF >= 0){
				System.out.println("\nThis student has already complete the PRF module");
				System.out.print("\tPRF Marks : "+currentPRF);
				System.out.println();
				System.out.print("\nDo you want to update this student's PRF marks ? ");
				char c = input.next().charAt(0);
				if(c == 'Y' || c == 'y'){
					updatePRF = true;
				}
			}else if(currentPRF == -1){
				System.out.println("\nThis Student was absent from the exam. You can update the marks if they participate in it..");
				updatePRF = true;
			}else if(currentPRF == -2){
				updatePRF = true;
			}
			
			int newPRFMarks = 0;
			if(updatePRF) {
				do {
					System.out.print("\tEnter PRF Marks : ");
					newPRFMarks = input.nextInt();
				} while (newPRFMarks != -1 && (newPRFMarks < 0 || newPRFMarks > 100));
				
				prfArray[index] = newPRFMarks;
				System.out.println("\n\tThis student PRF Marks updated successfully...");
			}
		}
		
		System.out.print("\nDo you want to update another another student PRF marks (Y/N): ");
		char c = input.next().charAt(0);
		if(c == 'Y' || c == 'y'){
			clearConsole();
			updatePRFMarks();
		}else if(c == 'N' || c == 'n'){
			clearConsole();
			homePage();
		}
	}
	
	//DBMS marks update
    public static void updateDBMSMarks(){
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("-------------------------------------------------------------------------");
        System.out.println("|\t\t\t\tDBMS Marks Update\t\t\t|");
        System.out.println("-------------------------------------------------------------------------\n");
        
        System.out.print("Enter Student Registration No: ");
        String regNo = input.next();
        
        int index = searchRegNo(regNo);
        
        if(index == -1){
			System.out.println("\n\tThis Student does not exist in the system");	
		}else{
			System.out.println("\n\tRegistration no		: "+regNo);
			System.out.println("\tStudent name		: "+nameArray[index]);
			System.out.println("\tStudent nic		: "+nicArray[index]);
			
			int currentDBMS = dbmsArray[index];
			boolean updateDBMS = false;
			
			if(currentDBMS >= 0){
				System.out.println("\nThis student has already complete the DBMS module");
				System.out.print("\tDBMS Marks : "+currentDBMS);
				System.out.println();
				System.out.print("\nDo you want to update this student's DBMS marks ? ");
				char c = input.next().charAt(0);
				if(c == 'Y' || c == 'y'){
					updateDBMS = true;
				}
			}else if(currentDBMS == -1){
				System.out.println("\nThis Student was absent from the exam. You can update the marks if they participate in it..");
				updateDBMS = true;
			}else if(currentDBMS == -2){
				updateDBMS = true;
			}
			
			int newDBMSMarks = 0;
			if(updateDBMS) {
				do {
					System.out.print("\tEnter DBMS Marks : ");
					newDBMSMarks = input.nextInt();
				} while (newDBMSMarks != -1 && (newDBMSMarks < 0 || newDBMSMarks > 100));
				
				dbmsArray[index] = newDBMSMarks;
				System.out.println("\n\tThis student DBMS Marks updated successfully...");
			}
		}
		
		System.out.print("\nDo you want to update another another student DBMS marks (Y/N): ");
		char c = input.next().charAt(0);
		if(c == 'Y' || c == 'y'){
			clearConsole();
			updateDBMSMarks();
		}else if(c == 'N' || c == 'n'){
			clearConsole();
			homePage();
		}
	}
	
	//decleared arrays
	public static String[] sortRegNo;
	public static String[] sortNIC;
	public static String[] sortNames;
	public static int[]    sortPRF;
	public static int[]    sortDBMS;
	
	//Sort arrays
	public static void sortByName() {
		int len = regNoArray.length;
		
		sortRegNo = new String[len];
		sortNIC = new String[len];
		sortNames = new String[len];
		sortPRF = new int[len];
		sortDBMS = new int[len];
		
		for (int i = 0; i < len; i++) {
			sortRegNo[i] = regNoArray[i];
			sortNIC[i] = nicArray[i];
			sortNames[i] = nameArray[i];
			sortPRF[i] = prfArray[i];
			sortDBMS[i] = dbmsArray[i];
		}
		
		for (int i = len - 1; i > 0; i--) {
			for (int j = 0; j < i; j++) {
				if (sortNames[j].compareTo(sortNames[j + 1]) > 0) {
					
					String tmp = "";
					
					tmp = sortNames[j]; sortNames[j] = sortNames[j+1]; sortNames[j+1] = tmp;
					tmp = sortRegNo[j]; sortRegNo[j] = sortRegNo[j+1]; sortRegNo[j+1] = tmp;
					tmp = sortNIC[j]; sortNIC[j] = sortNIC[j+1]; sortNIC[j+1] = tmp;
					
					int t = 0;
					
					t = sortPRF[j];  sortPRF[j]  = sortPRF[j+1];  sortPRF[j+1]  = t;
					t = sortDBMS[j]; sortDBMS[j] = sortDBMS[j+1]; sortDBMS[j+1] = t;
				}
			}
		}
	}
	
	//Marks Values
	public static String formatMarks(int marks) {
		if (marks == -1) return "Absent";
		if (marks == -2) return "Not Conducted";
		return String.valueOf(marks);
	}
	
	//Calculate GPA From prf and dbms
	public static double calcStudentGPA(int prfMarks, int dbmsMarks) {
		double prfGPA = (prfMarks >= 0) ? getGPA(prfMarks) : 0.00;
		double dbmsGPA = (dbmsMarks >= 0) ? getGPA(dbmsMarks) : 0.00;
		return (prfGPA + dbmsGPA) / 2.0;
	}
	
	// Report Generator
    public static void reportGenerator() {
		
		Scanner input = new Scanner(System.in);
        
        System.out.println("-------------------------------------------------------------------------");
        System.out.println("|\t\t\t\tReport Generator\t\t\t|");
        System.out.println("-------------------------------------------------------------------------\n");
        
        System.out.println("[1] Student Registration Report\n");
        System.out.println("[2] Batch-wise Student Report\n");
        System.out.println("[3] Industry Training Eligibility Report\n");
        System.out.println("[4] Exit\n\n");
        
        System.out.print("Enter an option to continue > ");
        int option = input.nextInt();
        
        switch(option){
			case 1:
				clearConsole();
				studentRegReport();
				break;
			case 2:
				clearConsole();
				batchWiseReport();
				break;
			case 3:
				clearConsole();
				industryReport();
				break;
			case 4:
				exit();
				break;
		}
    }
    
    //Student Registration Report
    public static void studentRegReport(){
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
		System.out.println("\t\t\t\t\tStudent Registration Report");
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------\n\n");
		
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
		System.out.printf ("%-5s %-20s %-30s %-18s %-15s %-15s %-8s \n", "No", "Registration No", "Student Name", "NIC", "PRF Marks", "DBMS Marks", "GPA");
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
		
		sortByName();
		for(int i = 0; i < regNoArray.length; i++) {
			double gpa = calcStudentGPA(sortPRF[i], sortDBMS[i]);
			System.out.printf ("%-5d %-20s %-30s %-18s %-15d %-15d %-8.2f \n", (i + 1), sortRegNo[i], sortNames[i], sortNIC[i], sortPRF[i], sortDBMS[i], gpa);
		}
		
		System.out.print("\nDo you want to got to homepage (Y/N): ");
		char c = input.next().charAt(0);
		if(c == 'Y' || c == 'y'){
			clearConsole();
			homePage();
		}else{
			exit();
		}
	}
	
	//Batch-wise Student Report
    public static void batchWiseReport(){
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("-------------------------------------------------------------------------");
        System.out.println("|\t\t\t\tBatch-wise Student Report\t\t|");
        System.out.println("-------------------------------------------------------------------------\n");
        
        System.out.println("[1] 105 Batch\n");
        System.out.println("[2] 106 Batch\n");
        System.out.println("[3] 107 Batch\n");
        System.out.println("[4] 108 Batch\n");
        System.out.println("[5] 109 Batch\n");
        System.out.println("[6] 110 Batch\n");
        System.out.println("[7] Exit\n");
        
        System.out.print("Enter an option to continue > ");
        int option = input.nextInt();
        
        switch(option){
			case 1:
				clearConsole();
				batch105();
				break;
			case 2:
				clearConsole();
				batch106();
				break;
			case 3:
				clearConsole();
				batch107();
				break;
			case 4:
				clearConsole();
				batch108();
				break;
			case 5:
				clearConsole();
				batch109();
				break;
			case 6:
				clearConsole();
				batch110();
				break;
			case 7:	
				exit();
				break;
		}
	}
	
	//Batch 105
	public static void batch105() {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
		System.out.println("\t\t\t\t\t 105 Batch Student Report");
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------\n\n");
		
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
		System.out.printf ("%-5s %-20s %-30s %-18s %-15s %-15s %-8s \n", "No", "Registration No", "Student Name", "NIC", "PRF Marks", "DBMS Marks", "GPA");
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
		
		String batch = String.valueOf(105);
		
		sortByName();
		int count = 1;
		for(int i = 0; i < sortRegNo.length; i++) {
			if(sortRegNo[i].contains(batch)) {
				double gpa = calcStudentGPA(sortPRF[i], sortDBMS[i]);
				System.out.printf ("%-5d %-20s %-30s %-18s %-15d %-15d %-8.2f \n", count, sortRegNo[i], sortNames[i], sortNIC[i], sortPRF[i], sortDBMS[i], gpa);
				count++;
			}
		}
		
		System.out.print("\nDo you want to got to homepage (Y/N): ");
		char c = input.next().charAt(0);
		if(c == 'Y' || c == 'y'){
			clearConsole();
			homePage();
		}else{
			exit();
		}
	}
	
	
	//Batch 106
	public static void batch106() {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
		System.out.println("\t\t\t\t\t 106 Batch Student Report");
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------\n\n");
		
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
		System.out.printf ("%-5s %-20s %-30s %-18s %-15s %-15s %-8s \n", "No", "Registration No", "Student Name", "NIC", "PRF Marks", "DBMS Marks", "GPA");
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
		
		String batch = String.valueOf(106);
		
		sortByName();
		int count = 1;
		for(int i = 0; i < sortRegNo.length; i++) {
			if(sortRegNo[i].contains(batch)) {
				double gpa = calcStudentGPA(sortPRF[i], sortDBMS[i]);
				System.out.printf ("%-5d %-20s %-30s %-18s %-15d %-15d %-8.2f \n", count, sortRegNo[i], sortNames[i], sortNIC[i], sortPRF[i], sortDBMS[i], gpa);
				count++;
			}
		}
		
		System.out.print("\nDo you want to got to homepage (Y/N): ");
		char c = input.next().charAt(0);
		if(c == 'Y' || c == 'y'){
			clearConsole();
			homePage();
		}else{
			exit();
		}
	}
	
	
	//Batch 107
	public static void batch107() {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
		System.out.println("\t\t\t\t\t 107 Batch Student Report");
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------\n\n");
		
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
		System.out.printf ("%-5s %-20s %-30s %-18s %-15s %-15s %-8s \n", "No", "Registration No", "Student Name", "NIC", "PRF Marks", "DBMS Marks", "GPA");
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
		
		String batch = String.valueOf(107);
		
		sortByName();
		int count = 1;
		for(int i = 0; i < sortRegNo.length; i++) {
			if(sortRegNo[i].contains(batch)) {
				double gpa = calcStudentGPA(sortPRF[i], sortDBMS[i]);
				System.out.printf ("%-5d %-20s %-30s %-18s %-15d %-15d %-8.2f \n", count, sortRegNo[i], sortNames[i], sortNIC[i], sortPRF[i], sortDBMS[i], gpa);
				count++;
			}
		}
		
		System.out.print("\nDo you want to got to homepage (Y/N): ");
		char c = input.next().charAt(0);
		if(c == 'Y' || c == 'y'){
			clearConsole();
			homePage();
		}else{
			exit();
		}
	}
	
	
	//Batch 108
	public static void batch108() {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
		System.out.println("\t\t\t\t\t 108 Batch Student Report");
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------\n\n");
		
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
		System.out.printf ("%-5s %-20s %-30s %-18s %-15s %-15s %-8s \n", "No", "Registration No", "Student Name", "NIC", "PRF Marks", "DBMS Marks", "GPA");
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
		
		String batch = String.valueOf(108);
		
		sortByName();
		int count = 1;
		for(int i = 0; i < sortRegNo.length; i++) {
			if(sortRegNo[i].contains(batch)) {
				double gpa = calcStudentGPA(sortPRF[i], sortDBMS[i]);
				System.out.printf ("%-5d %-20s %-30s %-18s %-15d %-15d %-8.2f \n", count, sortRegNo[i], sortNames[i], sortNIC[i], sortPRF[i], sortDBMS[i], gpa);
				count++;
			}
		}
		
		System.out.print("\nDo you want to got to homepage (Y/N): ");
		char c = input.next().charAt(0);
		if(c == 'Y' || c == 'y'){
			clearConsole();
			homePage();
		}else{
			exit();
		}
	}
	
	
	//Batch 109
	public static void batch109() {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
		System.out.println("\t\t\t\t\t 109 Batch Student Report");
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------\n\n");
		
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
		System.out.printf ("%-5s %-20s %-30s %-18s %-15s %-15s %-8s \n", "No", "Registration No", "Student Name", "NIC", "PRF Marks", "DBMS Marks", "GPA");
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
		
		String batch = String.valueOf(109);
		
		sortByName();
		int count = 1;
		for(int i = 0; i < sortRegNo.length; i++) {
			if(sortRegNo[i].contains(batch)) {
				double gpa = calcStudentGPA(sortPRF[i], sortDBMS[i]);
				System.out.printf ("%-5d %-20s %-30s %-18s %-15d %-15d %-8.2f \n", count, sortRegNo[i], sortNames[i], sortNIC[i], sortPRF[i], sortDBMS[i], gpa);
				count++;
			}
		}
		
		System.out.print("\nDo you want to got to homepage (Y/N): ");
		char c = input.next().charAt(0);
		if(c == 'Y' || c == 'y'){
			clearConsole();
			homePage();
		}else{
			exit();
		}
	}
	
	
	//Batch 110
	public static void batch110() {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
		System.out.println("\t\t\t\t\t 110 Batch Student Report");
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------\n\n");
		
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
		System.out.printf ("%-5s %-20s %-30s %-18s %-15s %-15s %-8s \n", "No", "Registration No", "Student Name", "NIC", "PRF Marks", "DBMS Marks", "GPA");
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
		
		String batch = String.valueOf(110);
		
		sortByName();
		int count = 1;
		for(int i = 0; i < sortRegNo.length; i++) {
			if(sortRegNo[i].contains(batch)) {
				double gpa = calcStudentGPA(sortPRF[i], sortDBMS[i]);
				System.out.printf ("%-5d %-20s %-30s %-18s %-15d %-15d %-8.2f \n", count, sortRegNo[i], sortNames[i], sortNIC[i], sortPRF[i], sortDBMS[i], gpa);
				count++;
			}
		}
		
		System.out.print("\nDo you want to got to homepage (Y/N): ");
		char c = input.next().charAt(0);
		if(c == 'Y' || c == 'y'){
			clearConsole();
			homePage();
		}else{
			exit();
		}
	}
	
	//Industry Training Eligibility Report
    public static void industryReport(){
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
		System.out.println("\t\t\t\t\tIndustry Training Eligibility Student Report");
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------\n\n");
		
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
		System.out.printf ("%-5s %-20s %-30s %-18s %-15s %-15s %-8s \n", "No", "Registration No", "Student Name", "NIC", "PRF Marks", "DBMS Marks", "GPA");
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
		
		sortByName();
		
		int count = 1;
		for(int i = 0; i < regNoArray.length; i++) {
			double gpa = calcStudentGPA(sortPRF[i], sortDBMS[i]);
			if(sortPRF[i] > 50 && sortDBMS[i] > 50 && gpa > 3.25) {
				System.out.printf ("%-5d %-20s %-30s %-18s %-15d %-15d %-8.2f \n", count, sortRegNo[i], sortNames[i], sortNIC[i], sortPRF[i], sortDBMS[i], gpa);
				count++;
			}
		}
		
		System.out.print("\nDo you want to got to homepage (Y/N): ");
		char c = input.next().charAt(0);
		if(c == 'Y' || c == 'y'){
			clearConsole();
			homePage();
		}else{
			exit();
		}
	}
	
	// main method
    public static void main(String args[]) {
        homePage();
    }
}
