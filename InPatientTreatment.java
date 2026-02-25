public class InPatientTreatment extends Treatment {

    //private static double e1;
	private int numberOfDays;
    private double roomChargePerDay;
    private double doctorFee;
    private double medicineCharge;

    // Include a public 8 argument constructor
//    public InPatientTreatment(int numberOfDays, double roomChargePerPay, double doctorFee, double medicineCharge, String patientName, String patientId, long contactNumber, double insuranceCoverageRate) {
//    	super();
//    	this.numberOfDays = numberOfDays;
//    	this.patientName = patientName;
//		this.patientId = patientId;
//		this.contactNumber = contactNumber;
//		this.insuranceCoverageRate = insuranceCoverageRate;
//    }
    
    

    public InPatientTreatment(String patientName, String patientId, long contactNumber, double insuranceCoverageRate, int numberOfDays, double doctorFee, double roomChargePerDay, double medicineCharge) {
		super(patientName, patientId, contactNumber, insuranceCoverageRate);
		// TODO Auto-generated constructor stub
		this.numberOfDays = numberOfDays;
		this.roomChargePerDay = roomChargePerDay;
		this.doctorFee = doctorFee;
		this.medicineCharge = medicineCharge;
		this.patientName = patientName;
		this.patientId = patientId;
		this.contactNumber = contactNumber;
		this.insuranceCoverageRate = insuranceCoverageRate;
	}



	public int getNumberOfDays() {
        return numberOfDays;
    }

    public void setNumberOfDays(int numberOfDays) {
        this.numberOfDays = numberOfDays;
    }

    public double getRoomChargePerDay() {
        return roomChargePerDay;
    }

    public void setRoomChargePerDay(double roomChargePerDay) {
        this.roomChargePerDay = roomChargePerDay;
    }

    public double getDoctorFee() {
        return doctorFee;
    }

    public void setDoctorFee(double doctorFee) {
        this.doctorFee = doctorFee;
    }

    public double getMedicineCharge() {
        return medicineCharge;
    }

    public void setMedicineCharge(double medicineCharge) {
        this.medicineCharge = medicineCharge;
    }

    public double calculateTreatmentCost() {
	double cost = 0 ;
	
	cost = (numberOfDays * roomChargePerDay) + doctorFee + medicineCharge;

        // Fill the code here

	return cost;
    }

    public double calculateInsuranceAmount() {
        double insuranceAmount = 0;

	// Fill the code here
		InPatientTreatment e1 = null;
		insuranceAmount = (e1.calculateTreatmentCost() * insuranceCoverageRate) / 100.0;

        return insuranceAmount;
    }
}
