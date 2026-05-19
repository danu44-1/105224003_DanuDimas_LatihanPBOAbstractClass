public class Doctor extends Person {
    private String specialization;

    public Doctor(String name, String address, String phoneNumber, String specialization) {
        super(name, address, phoneNumber);
        this.specialization = specialization;
    }

    public void diagnose(Patient patient, String complaint) {
        System.out.println("Dokter " + this.name + " mendiagnosis pasien " + patient.getName() + " dengan keluhan: " + complaint);
    }

    public Prescription createPrescription(Appointment appointment) {
        System.out.println("Dokter " + this.name + " membuat resep obat untuk Appointment ID: " + appointment.getAppointmentId());
        Prescription prescription = new Prescription("RX-" + appointment.getAppointmentId(), appointment.getDate());
        appointment.setPrescription(prescription);
        return prescription;
    }

    public String getSpecialization() { 
        return specialization; 
    }

    public void setSpecialization(String specialization) { 
        this.specialization = specialization; 
    }
}