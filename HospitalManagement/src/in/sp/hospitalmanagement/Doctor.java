package in.sp.hospitalmanagement;

import java.util.ArrayList;

public class Doctor {

	     int doctorId;
	     String doctorName;
	     
	     
	     public Doctor(int doctorId, String doctorName) {
	    	 this.doctorId = doctorId;
	    	 this.doctorName = doctorName;
	     }
	     
	     private ArrayList<Patient>  patient = new ArrayList<>();
	     
	     public void addPatient(Patient p) {
	    	 patient.add(p);
	     }
	     
	     public void displayPatient() {
	    	 for(Patient p : patient) {
	    		 p.displayPatientDetails();
	    	 }
	     }
	     
	     public void displayDoctorDetails() {
	    	 System.out.println("Doctor ID: " + doctorId);
	    	 System.out.println("Doctor Name: " + doctorName);
	    	 for(Patient p : patient) {
	    		 p.displayPatientDetails();
	    	 }
	     }
	     
	
}
