public class Appointment {
    private String appointmentId;
    private String date;
    private String complaint;
    private String status;
    private Prescription prescription; 

    public Appointment(String appointmentId, String date, String complaint) {
        this.appointmentId = appointmentId;
        this.date = date;
        this.complaint = complaint;
        this.status = "Scheduled"; // Status awal
    }

    public void updateStatus(String status) {
        this.status = status;
        System.out.println("Status Appointment " + this.appointmentId + " diubah menjadi: " + status);
    }

    // Getter dan Setter
    public String getAppointmentId() { 
        return appointmentId; 
    }

    public String getDate() {
        return date; 
    }

    public String getComplaint() { 
        return complaint; 
    }

    public String getStatus() { 
        return status; 
    }

    public Prescription getPrescription() {
        return prescription; 
    }

    public void setPrescription(Prescription p) {
        this.prescription = p; 
    }
}