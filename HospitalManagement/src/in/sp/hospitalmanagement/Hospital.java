package in.sp.hospitalmanagement;

import java.util.ArrayList;

public class Hospital {

	private ArrayList<Doctor> doctor = new ArrayList<>();
	
	public void addDoctor(Doctor d) {
		doctor.add(d);
	}
	
	public void displayDoctors() {
		   for(Doctor d : doctor) {
			   d.displayDoctorDetails();
		   }
	}
}
