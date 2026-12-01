import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
//Codigo para el terminal KRB
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MedicalRecordSystem system = new MedicalRecordSystem();
        Scanner scanner = new Scanner(System.in);
        SampleData.load(system);
        boolean running = true;
        while (running) {
            System.out.println("\n=== Sistema de Consultas Medicas ===");
            System.out.println("1. Secretaria");
            System.out.println("2. Doctor");
            System.out.println("3. Enfermera");
            System.out.println("4. Paciente");
            System.out.println("0. Salir");
            System.out.print("Escoja una opcion: ");

            String option = scanner.nextLine();

            //Todo esto es para el menu de secretaria
            switch (option) {
                 case "1":
                    secretaryMenu(system, scanner);
                    break;
                case "2":
                    doctorMenu(system, scanner);
                    break;
                case "3":
                    nurseMenu(system, scanner);
                    break;
                case "4":
                    patientMenu(system, scanner);
                    break;
                case "0":
                    running = false;
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opcion invalida");
            }
        }
        scanner.close();
    }

public static void secretaryMenu(MedicalRecordSystem system, Scanner scanner) {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Menu de Secretaria ---");
            System.out.println("1. Registrar paciente");
            System.out.println("2. Registrar empleado");
            System.out.println("3. Eliminar empleado");
            System.out.println("4. Hacer una cita");
            System.out.println("5. Cancelar cita");
            System.out.println("6. Anadir paciente a la fila");
            System.out.println("7. Anadir paciente a urgencias");
            System.out.println("8. Ver todos los pacientes");
            System.out.println("9. Ver doctores");
            System.out.println("10. Ver enfermeras");
            System.out.println("11. Ver secretarias");
            System.out.println("12. Ver medicos disponibles");
            System.out.println("13. Ver todas las citas");
            System.out.println("14. Ver citas de hoy");
            System.out.println("15. Ver fila de espera");
            System.out.println("16. Ver urgencias");
            System.out.println("0. Volver");
            System.out.print("Escoja una opcion: ");

            String option = scanner.nextLine();

            switch (option) {
                case "1": {
                    System.out.print("Id del paciente: ");
                    String id = scanner.nextLine();
                    System.out.print("Nombre: ");
                    String name = scanner.nextLine();
                    System.out.print("Es emergencia? (S/N): ");
                    String emergency = scanner.nextLine();
                    Patient.PatientType type = emergency.equalsIgnoreCase("S")
                        ? Patient.PatientType.EMERGENCY
                        : Patient.PatientType.NORMAL;
                    system.registerNewPatient(id, name, type);
                    break;
                }
                case "2": {
                    System.out.print("Id del empleado: ");
                    String id = scanner.nextLine();
                    System.out.print("Nombre: ");
                    String name = scanner.nextLine();

                    System.out.println("Rol: 1. Doctor  2. Enfermera  3. Secretaria");
                    System.out.print("Escoja el rol: ");
                    String roleOption = scanner.nextLine();

                    Employee.Role role;
                    if (roleOption.equals("1")) {
                        role = Employee.Role.DOCTOR;
                    } else if (roleOption.equals("2")) {
                        role = Employee.Role.NURSE;
                    } else if (roleOption.equals("3")) {
                        role = Employee.Role.SECRETARY;
                    } else {
                        System.out.println("Rol invalido");
                        break;
                    }
                    
                    Employee.MedicalSpecialty specialty = Employee.MedicalSpecialty.NONE;
                    if (role == Employee.Role.DOCTOR) {
                        System.out.println("Especialidad: 1. General  2. Pediatrico  3. Neurooftalmologo  4. Retinologo");
                        System.out.print("Escoja la especialidad: ");
                        String specOption = scanner.nextLine();

                        if (specOption.equals("1")) {
                            specialty = Employee.MedicalSpecialty.GENERAL;
                        } else if (specOption.equals("2")) {
                            specialty = Employee.MedicalSpecialty.PEDIATRIC;
                        } else if (specOption.equals("3")) {
                            specialty = Employee.MedicalSpecialty.NEURO_OPHTHALMOLOGIST;
                        } else if (specOption.equals("4")) {
                            specialty = Employee.MedicalSpecialty.RETINOLOGIST;
                        } else {
                            System.out.println("Especialidad invalida");
                            break;
                        }
                    }
                    
                    system.registerNewEmployee(id, name, role, specialty);
                    break;
                }
                case "3": {
                    System.out.print("Id del empleado a eliminar: ");
                    String id = scanner.nextLine();
                    system.removeEmployee(id);
                    break;
                }
                case "4": {
                    System.out.print("Id de la cita: ");
                    String appointmentId = scanner.nextLine();
                    System.out.print("Id del paciente: ");
                    String patientId = scanner.nextLine();

                    // Enseña los doctores para que la secretaria sepa cual escoger
                    system.showEmployeesByRole(Employee.Role.DOCTOR);
                    System.out.print("Id del doctor: ");
                    String doctorId = scanner.nextLine();

                    System.out.print("Fecha (AAAA-MM-DD, ej. 2026-12-01): ");
                    String date = scanner.nextLine();
                    System.out.print("Hora (HH:MM en formato 24h, ej. 14:30): ");
                    String time = scanner.nextLine();

                    try {
                        LocalDateTime dateTime = LocalDateTime.parse(date + "T" + time);
                        system.scheduleAppointment(appointmentId, patientId, doctorId, dateTime);
                    } catch (DateTimeParseException e) {
                        System.out.println("Fecha u hora invalida. Use el formato AAAA-MM-DD y HH:MM.");
                    }
                    break;
                }
                case "5": {
                    system.showAllAppointments();
                    System.out.print("Id de la cita a cancelar: ");
                    String appointmentId = scanner.nextLine();
                    system.cancelAppointment(appointmentId);
                    break;
                }
                case "6": {
                    system.showAllPatients();
                    System.out.print("Id del paciente para la fila: ");
                    String patientId = scanner.nextLine();
                    system.addToWaitingQueue(patientId);
                    break;
                }
                case "7": {
                    system.showAllPatients();
                    System.out.print("Id del paciente de urgencia: ");
                    String patientId = scanner.nextLine();
                    System.out.print("Prioridad (1 = mas urgente, 3 = menos urgente): ");
                    String priorityText = scanner.nextLine();

                    try {
                        int priority = Integer.parseInt(priorityText);
                        system.addEmergencyPatient(patientId, priority);
                    } catch (NumberFormatException e) {
                        System.out.println("La prioridad tiene que ser un numero.");
                    }
                    break;
                }
                case "8":{
                    system.showAllPatients();
                    break;}
                case "9":{
                    system.showEmployeesByRole(Employee.Role.DOCTOR);
                    break;}
                 case "10":
                    system.showEmployeesByRole(Employee.Role.NURSE);
                    break;
                case "11":
                    system.showEmployeesByRole(Employee.Role.SECRETARY);
                    break;
                case "12":
                    system.showAvailableDoctors();
                    break;
                case "13":
                    system.showAllAppointments();
                    break;
                case "14":
                    system.showTodaysAppointments();
                    break;
                case "15":
                    system.showWaitingPatients();
                    break;
                case "16":
                    system.showEmergencyPatients();
                    break;    
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("Opcion invalida");
            }
        }
    }
    //Todo esto es para el menu de doctor KRB
    public static void doctorMenu(MedicalRecordSystem system, Scanner scanner) {
        // Identificar al doctor
        System.out.print("Ingrese su Id de doctor: ");
        String doctorId = scanner.nextLine();
        Employee doctor = system.findEmployeeById(doctorId);

        if (doctor == null || doctor.getRole() != Employee.Role.DOCTOR) {
            System.out.println("Id invalido: no es un doctor registrado.");
            return;
        }

        boolean back = false;
        while (!back) {
            System.out.println("\n--- Menu de Doctor: " + doctor.getName() + " ---");
            System.out.println("Estado: " + (doctor.isAvailable() ? "Disponible" : "En consulta"));
            System.out.println("1. Atender siguiente paciente de la fila");
            System.out.println("2. Registrar visita medica");
            System.out.println("3. Atender siguiente urgencia");
            System.out.println("4. Ver historial de un paciente");
            System.out.println("5. Ver fila de espera");
            System.out.println("6. Ver urgencias");
            System.out.println("7. Ver visitas recientes");
            System.out.println("8. Ver citas de hoy");
            System.out.println("0. Volver");
            System.out.print("Escoja una opcion: ");

            String option = scanner.nextLine();

            switch (option) {
                case "1":
                    system.assignPatientToDoctor(doctorId);
                    break;
                case "2": {
                    System.out.print("Id del paciente atendido: ");
                    String patientId = scanner.nextLine();
                    System.out.print("Diagnostico: ");
                    String diagnosis = scanner.nextLine();
                    System.out.print("Notas: ");
                    String notes = scanner.nextLine();
                    system.registerMedicalVisit(doctorId, patientId, diagnosis, notes);
                    break;
                }
                case "3":
                    system.attendNextEmergencyPatient();
                    break;
                case "4": {
                    System.out.print("Id del paciente: ");
                    String patientId = scanner.nextLine();
                    system.showPatientMedicalHistory(patientId);
                    break;
                }
                case "5":
                    system.showWaitingPatients();
                    break;
                case "6":
                    system.showEmergencyPatients();
                    break;
                case "7":
                    system.showRecentVisits();
                    break;
                case "8":
                    system.showTodaysAppointments();
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("Opcion invalida");
            }
        }
    }
    //Todo esto es para el menu de enfermera KRB
        public static void nurseMenu(MedicalRecordSystem system, Scanner scanner) {
        // Identificar a la enfermera
        System.out.print("Ingrese su Id de enfermera: ");
        String nurseId = scanner.nextLine();
        Employee nurse = system.findEmployeeById(nurseId);

        if (nurse == null || nurse.getRole() != Employee.Role.NURSE) {
            System.out.println("Id invalido: no es una enfermera registrada.");
            return;
        }

        boolean back = false;
        while (!back) {
            System.out.println("\n--- Menu de Enfermera: " + nurse.getName() + " ---");
            System.out.println("1. Ver fila de espera");
            System.out.println("2. Ver urgencias");
            System.out.println("3. Clasificar urgencia (asignar prioridad)");
            System.out.println("4. Ver medicos disponibles");
            System.out.println("5. Ver citas de hoy");
            System.out.println("6. Ver historial de un paciente");
            System.out.println("7. Ver todos los pacientes");
            System.out.println("0. Volver");
            System.out.print("Escoja una opcion: ");

            String option = scanner.nextLine();

            switch (option) {
                case "1":
                    system.showWaitingPatients();
                    break;
                case "2":
                    system.showEmergencyPatients();
                    break;
                case "3": {
                    System.out.print("Id del paciente de urgencia: ");
                    String patientId = scanner.nextLine();
                    System.out.print("Prioridad (1 = mas urgente, 3 = menos urgente): ");
                    String priorityText = scanner.nextLine();
                    try {
                        int priority = Integer.parseInt(priorityText);
                        system.addEmergencyPatient(patientId, priority);
                    } catch (NumberFormatException e) {
                        System.out.println("La prioridad tiene que ser un numero.");
                    }
                    break;
                }
                case "4":
                    system.showAvailableDoctors();
                    break;
                case "5":
                    system.showTodaysAppointments();
                    break;
                case "6": {
                    System.out.print("Id del paciente: ");
                    String patientId = scanner.nextLine();
                    system.showPatientMedicalHistory(patientId);
                    break;
                }
                case "7":
                    system.showAllPatients();
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("Opcion invalida");
            }
        }
    }

     //Todo esto es para el menu de paciente KRB
    public static void patientMenu(MedicalRecordSystem system, Scanner scanner) {
        // Identificar al paciente
        System.out.print("Ingrese su Id de paciente: ");
        String patientId = scanner.nextLine();
        Patient patient = system.findPatientById(patientId);

        if (patient == null) {
            System.out.println("Id invalido: no es un paciente registrado.");
            return;
        }

        boolean back = false;
        while (!back) {
            System.out.println("\n--- Menu de Paciente: " + patient.getName() + " ---");
            System.out.println("1. Ver mi historial medico");
            System.out.println("2. Ver mis citas");
            System.out.println("3. Llegue: ponerme en la fila de espera");
            System.out.println("4. Buscar medico por especialidad");
            System.out.println("5. Ver medicos disponibles");
            System.out.println("0. Volver");
            System.out.print("Escoja una opcion: ");

            String option = scanner.nextLine();

            switch (option) {
                case "1":
                    system.showPatientMedicalHistory(patientId);
                    break;
                case "2":
                    system.showPatientAppointments(patientId);
                    break;
                case "3":
                    system.addToWaitingQueue(patientId);
                    break;
                case "4": {
                    System.out.println("Especialidad: 1. General  2. Pediatrico  3. Neurooftalmologo  4. Retinologo");
                    System.out.print("Escoja la especialidad: ");
                    String specOption = scanner.nextLine();

                    if (specOption.equals("1")) {
                        system.findDoctorsBySpecialty(Employee.MedicalSpecialty.GENERAL);
                    } else if (specOption.equals("2")) {
                        system.findDoctorsBySpecialty(Employee.MedicalSpecialty.PEDIATRIC);
                    } else if (specOption.equals("3")) {
                        system.findDoctorsBySpecialty(Employee.MedicalSpecialty.NEURO_OPHTHALMOLOGIST);
                    } else if (specOption.equals("4")) {
                        system.findDoctorsBySpecialty(Employee.MedicalSpecialty.RETINOLOGIST);
                    } else {
                        System.out.println("Especialidad invalida");
                    }
                    break;
                }
                case "5":
                    system.showAvailableDoctors();
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("Opcion invalida");
            }
        }
    }
    }
