package in.sp.hospitalmanagement;

public class Patient {

	             int patientId;
	             String patientName;
	            private  Doctor doctor;	        
	             
	             public Patient(int patientId, String patientName) {
	            	 this.patientId = patientId;
	            	 this.patientName = patientName;
	             }
	             
	             public void assignDoctor(Doctor doctor) {
	            	                      this.doctor = doctor;
	             }
	             
	             public void displayAssignedDoctor() 
	             {
	            	 if(doctor != null) 
	            	 {
	            		 doctor.displayBasicDoctorDetails();
	            	 } else {
	            		 System.out.println("No doctors assigned yet..");
	            	 }
	             }
	             
	             public void displayPatientDetails() {
	            	 System.out.println("Patient ID: " + patientId);
	            	 System.out.println("Patient Name: " + patientName);
	             }
}
