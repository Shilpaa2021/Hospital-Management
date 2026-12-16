package in.sp.hospitalmanagement;

import java.util.ArrayList;

public class Doctor 
{
	     int doctorId;
	     String doctorName;
	     int age;
	     String degree;
	     String city;
	     String mobileNumber;
	     
	     
	     public Doctor(int doctorId, String doctorName, int age, String degree, String city, String mobileNumber)
	     {
	    	 this.doctorId = doctorId;
	    	 this.doctorName = doctorName;
	    	 this.age = age;
	    	 this.degree = degree;
	    	 this.city = city;
	    	 this.mobileNumber = mobileNumber;
	     }
	     
	     private ArrayList<Patient>  patient = new ArrayList<>();
	     
	     public void addPatient(Patient p) 
	     {
	    	 patient.add(p);
	     }
	     
	     public void displayPatient() 
	     {
	    	 for(Patient p : patient)
	    	 {
	    		 p.displayPatientDetails();
	    	 }
	     }
	     
	     public void displayDoctorDetails() 
	     {
	    	 System.out.println("Doctor ID: " + doctorId);
	    	 System.out.println("Doctor Name: " + doctorName);
	    	 System.out.println("Doctor Age: " + age);
	    	 System.out.println("Doctor Degree: " + degree);
	    	 System.out.println("Doctor City: " + city);
	    	 System.out.println("Doctor Mobile Number: " + mobileNumber);	    	 
	    	 for(Patient p : patient) 
	    	 {
	    		 p.displayPatientDetails();
	    	 }
	     }	
	     
	     public void displayBasicDoctorDetails(){
	    	 System.out.println("Doctor ID: " + doctorId);
	    	 System.out.println("Doctor Name: " + doctorName);
	     }
}
