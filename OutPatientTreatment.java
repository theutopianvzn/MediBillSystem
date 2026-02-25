public class OutPatientTreatment extends Treatment {

    private double consultationFee;
    private double testCharges;

    // Include a public 6 argument constructor
    

    public double getConsultationFee() {
        return consultationFee;
    }

    public OutPatientTreatment(String patientName, String patientId, long contactNumber, double insuranceCoverageRate, double consultationFee, double testCharges) {
		super(patientName, patientId, contactNumber, insuranceCoverageRate);
		// TODO Auto-generated constructor stub
		this.consultationFee = consultationFee;
		this.testCharges = testCharges;
		this.patientName = patientName;
		this.patientId = patientId;
		this.contactNumber = contactNumber;
		this.insuranceCoverageRate = insuranceCoverageRate;
	}

	public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
    }

    public double getTestCharges() {
        return testCharges;
    }

    public void setTestCharges(double testCharges) {
        this.testCharges = testCharges;
    }

    public double calculateTreatmentCost() {
	double cost = 0 ;

        // Fill the code here
	cost = consultationFee + testCharges;

	return cost;
    }

    public double calculateInsuranceAmount() {
        double insuranceAmount = 0;

	// Fill the code here

        return insuranceAmount;
    }
}
