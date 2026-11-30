public class TestConsultas {
    public static void main(String[] args) {
        MedicalRecordSystem system = new MedicalRecordSystem();
        SampleData.load(system);

        system.findDoctorsBySpecialty(Employee.MedicalSpecialty.RETINOLOGIST);
        system.showAvailableDoctors();
        system.showTodaysAppointments();
        system.showEmergencyPatients();
    }
}