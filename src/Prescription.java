import java.util.ArrayList;
import java.util.List;

public class Prescription {
    private String prescriptionId;
    private String date;
    private List<Medicine> medicines; // Composition

    public Prescription(String prescriptionId, String date) {
        this.prescriptionId = prescriptionId;
        this.date = date;
        this.medicines = new ArrayList<>();
    }

    public void addMedicine(Medicine medicine) {
        this.medicines.add(medicine);
        System.out.println("Obat " + medicine.getName() + " ditambahkan ke dalam resep " + this.prescriptionId);
    }

    public List<Medicine> getMedicines() {
        return medicines;
    }

    // Ilustrasi efek cascading Composition jika resep dihapus
    public void clearPrescriptionData() {
        this.medicines.clear(); 
        System.out.println("Resep " + this.prescriptionId + " dihapus, seluruh data obat di dalamnya ikut dibersihkan.");
    }

    public String getPrescriptionId() {
        return prescriptionId; 
    }
    
    public String getDate() {
        return date; 
    }
}