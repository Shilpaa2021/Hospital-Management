package in.sp.hospitalmanagement;

import java.util.ArrayList;

public class Hospital {

	private ArrayList<Doctor> doctor = new ArrayList<>();
	   private ArrayList<Patient>  patient = new ArrayList<>();
	     
	     public void addPatient(Patient p) {
	    	 patient.add(p);
	     }
	
	public void addDoctor(Doctor d) {
		doctor.add(d);
	}
	
	public void displayDoctors() {
		   for(Doctor d : doctor) {
			   d.displayDoctorDetails();
		   }
	}
	
	public void searchPatientById(int patientId) {
		    boolean found = false;
	       for (Patient p : patient) 
	       {
		     if (patientId == p.patientId)
		     {
		    	 found = true;
		    	 System.out.println("===================");
		    	 System.out.println("Patient ID: " + patientId );
		    	 System.out.println("===================");
		    	 System.out.println("Searching patient..........");
		    	 System.out.println("Patient Name : " + p.patientName);
		     } 
	     }
	       if (found == false)
		     {
		    	 System.out.println("Patient not registered.");
		     }
      }
}

