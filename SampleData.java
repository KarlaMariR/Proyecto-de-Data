//no borrar esto son data extra para probar el menu KRB
import java.time.LocalDateTime;

// Datos de ejemplo para probar el menu KRB
public class SampleData {

    public static void load(MedicalRecordSystem system) {
        // Doctores
        system.registerNewEmployee("D1", "Dr. Carlos", Employee.Role.DOCTOR, Employee.MedicalSpecialty.GENERAL);
        system.registerNewEmployee("D2", "Dra. Ana", Employee.Role.DOCTOR, Employee.MedicalSpecialty.PEDIATRIC);
        system.registerNewEmployee("D3", "Dr. Luis", Employee.Role.DOCTOR, Employee.MedicalSpecialty.RETINOLOGIST);
        system.registerNewEmployee("D4", "Dra. Elena", Employee.Role.DOCTOR, Employee.MedicalSpecialty.NEURO_OPHTHALMOLOGIST);

        // Enfermeras
        system.registerNewEmployee("N1", "Rosa", Employee.Role.NURSE, Employee.MedicalSpecialty.NONE);
        system.registerNewEmployee("N2", "Marta", Employee.Role.NURSE, Employee.MedicalSpecialty.NONE);

        // Secretarias
        system.registerNewEmployee("S1", "Luisa", Employee.Role.SECRETARY, Employee.MedicalSpecialty.NONE);

        // Pacientes normales
        system.registerNewPatient("P1", "Maria", Patient.PatientType.NORMAL);
        system.registerNewPatient("P2", "Pedro", Patient.PatientType.NORMAL);
        system.registerNewPatient("P3", "Carmen", Patient.PatientType.NORMAL);

        // Pacientes de emergencia
        system.registerNewPatient("P4", "Sofia", Patient.PatientType.EMERGENCY);
        system.registerNewPatient("P5", "Jose", Patient.PatientType.EMERGENCY);

        // Fila de espera (FIFO)
        system.addToWaitingQueue("P1");
        system.addToWaitingQueue("P2");

        // Urgencias (1 = mas urgente)
        system.addEmergencyPatient("P4", 2);
        system.addEmergencyPatient("P5", 1);

        // Citas: dos hoy 
        LocalDateTime today = LocalDateTime.now().withSecond(0).withNano(0);
        system.scheduleAppointment("C1", "P1", "D1", today.withHour(10).withMinute(0));
        system.scheduleAppointment("C2", "P3", "D3", today.withHour(15).withMinute(30));
        system.scheduleAppointment("C3", "P2", "D2", today.plusDays(1).withHour(9).withMinute(0));

        System.out.println("\n===== Datos de ejemplo cargados =====");
    }
}
