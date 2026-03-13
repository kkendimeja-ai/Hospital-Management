public class Main {
public static void main(String[] args){
Patient patient = new Patient("Wivina","101","0700000000","P01","Flu");
Doctor doctor = new Doctor("Dr John","201","0711111111","S01","General",
"Physician",50000);
Appointment appointment = new Appointment("A01");
Billing bill = new Billing("B01",5000);
patient.bookAppointment();
doctor.diagnosePatient();
appointment.scheduleAppointment();
bill.generateReceipt();
System.out.println("Role: " + patient.getRole());
System.out.println("Role: " + doctor.getRole());
}
}