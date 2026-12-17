package in.sp.hospitalmanagement;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Hospital h1 = new Hospital();
		
		Doctor d1 = new Doctor(1, "Amita");
		Doctor d2 = new Doctor(2, "Neha");
		
		
			
		h1.addDoctor(d1);
		h1.addDoctor(d2);
		
	
		h1.displayDoctors();		
		
		Patient p1 = new Patient(101, "Girish");
		Patient p2 = new Patient(102, "Abhjeet");
		Patient p3 = new Patient(103, "Rahul");
		Patient p4 = new Patient(104, "Imran");
		
		d1.addPatient(p1);
		d1.addPatient(p2);
				
		h1.addPatient(p1);
		h1.addPatient(p2);
		h1.addPatient(p3);
		h1.addPatient(p4);
		
		p1.assignDoctor(d1);
		p2.assignDoctor(d1);
		
		
		d1.displayPatient();
		System.out.println("----------------------");
		p1.displayAssignedDoctor();
		h1.searchPatientById(104);
		System.out.println("==============");
		h1.searchPatientById(222);
      }
}


