public abstract class Treatment {

    protected String patientName;
    protected String patientId;
    protected long contactNumber;
    protected double insuranceCoverageRate;

    // Include a public 4 argument constructor
	
    // Include 2 abstract methods as per in the description
    public abstract double calculateInsuranceAmount();
    
    public Treatment(String patientName, String patientId, long contactNumber, double insuranceCoverageRate) {
		super();
		this.patientName = patientName;
		this.patientId = patientId;
		this.contactNumber = contactNumber;
		this.insuranceCoverageRate = insuranceCoverageRate;
	}

	public abstract double calculateTreatmentCost();

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getPatientId() {
        return patientId;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public long getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(long contactNumber) {
        this.contactNumber = contactNumber;
    }

    public double getInsuranceCoverageRate() {
        return insuranceCoverageRate;
    }

    public void setInsuranceCoverageRate(double insuranceCoverageRate) {
        this.insuranceCoverageRate = insuranceCoverageRate;
    }
}
