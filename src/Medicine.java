public class Medicine {
    private String medicineId;
    private String name;
    private String dosage;

    public Medicine(String medicineId, String name, String dosage) {
        this.medicineId = medicineId;
        this.name = name;
        this.dosage = dosage;
    }

    // Getter dan Setter
    public String getMedicineId() {
        return medicineId; 
    }

    public String getName() { 
        return name; 
    }

    public String getDosage() {
        return dosage; 
    }

    public void setMedicineId(String medicineId) {
        this.medicineId = medicineId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDosage(String dosage) {
        this.dosage = dosage;
    }
}