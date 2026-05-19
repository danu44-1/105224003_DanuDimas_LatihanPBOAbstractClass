public class Patient extends Person {
    private String patientId;

    public Patient(String name, String address, String phoneNumber, String patientId) {
        super(name, address, phoneNumber);
        this.patientId = patientId;
    }

    public Appointment createAppointment(String date, String complaint) {
        String uniqueID = "111111";
        Appointment newAppointment = new Appointment("APT-" + uniqueID, date, complaint);
        System.out.println("Pasien " + this.name + " berhasil membuat janji pemeriksaan (ID: " + newAppointment.getAppointmentId() + ") untuk tanggal " + date);
        return newAppointment;
    }

    public String getPatientId() {
        return patientId; 
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId; 
    }
}