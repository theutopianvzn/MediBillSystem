public class Utility {

    public boolean validatePatientId(String patientId) {
       //Fill the code here
    	if (!patientId.matches("HOSP([1-9]\\d{6})")) {
    		return false;
    	}

        return true;
    
    }

    public Treatment parseTreatmentDetails(String treatmentDetails) {
        //Fill the code here 

        return null;
    }
}
