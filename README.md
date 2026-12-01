# Proyecto-de-Data
 
## Sistema de Manejo de Consultas Médicas
 
### Descripción
Este proyecto es un sistema de gestion para una oficina oftálmica en Mayaguez. Usando Java se pudo resolver problemas de manejo de citas y organización de los datos del personal como pacientes y los empleados. El sistema se puede utilizar para registrar pacientes (normal o emergencia y prioridad o no ) y empleados con sus diferentes trabajos y especialidades. Tambien se puede hacer citas y cancelarlas, asignar pacientes, ver los medicos disponibles, mantener un historial clinico de los procesos y más. 

El sistema permite:

- Registrar pacientes (normales o de emergencia) y empleados (doctores, enfermeras y secretarias), con sus especialidades.
- Hacer y cancelar citas, y ver las citas del día.
- Manejar una fila de espera (FIFO) y una fila de urgencias por prioridad.
- Asignar pacientes a médicos disponibles y registrar la visita médica.
- Consultar el historial clínico de cada paciente y las visitas más recientes.
- Buscar médicos por especialidad y ver qué médicos están disponibles.

---

### Instalación y ejecución
1. Tener instalado el JDK de Java, versión 8 o superior.
2. Descargar el código: clonar el repositorio o descargar los archivos.
3. Abrir la terminal en la carpeta del proyecto y compilar: javac *.java
4. Ejecutar el Menu principal: java Main
5. Puedes hacer clic derecho en el archivo y escoger "Run Java en VS Code.

---

### Uso del menú
Al ejecutar java Main, el sistema carga datos de ejemplo (SampleData.java) y muestra el menú principal:

=== Sistema de Consultas Medicas ===
1. Secretaria
2. Doctor
3. Enfermera
4. Paciente
0. Salir

| Rol | Acceso | Qué puede hacer |
|---|---|---|
| **Secretaria** | Directo | Registrar pacientes y empleados, eliminar empleados, hacer y cancelar citas, añadir pacientes a la fila o a urgencias, y ver pacientes, personal, citas, fila y urgencias. |
| **Doctor** | Con su Id (ej. `D1`) | Atender al siguiente paciente de la fila, registrar la visita médica, atender urgencias, ver historiales, visitas recientes y citas de hoy. |
| **Enfermera** | Con su Id (ej. `N1`) | Ver la fila y las urgencias, clasificar urgencias (asignar prioridad), ver médicos disponibles, citas de hoy e historiales. |
| **Paciente** | Con su Id (ej. `P1`) | Ver su historial y sus citas, ponerse en la fila al llegar, buscar médicos por especialidad y ver médicos disponibles. |

#### Datos de ejemplo
| Tipo | Ids |
|---|---|
| Doctores | `D1` General, `D2` Pediátrico, `D3` Retinólogo, `D4` Neurooftalmólogo |
| Enfermeras | `N1`, `N2` |
| Secretaria | `S1` |
| Pacientes normales | `P1`, `P2`, `P3` |
| Pacientes de emergencia | `P4`, `P5` |
| Citas | `C1` y `C2` (hoy), `C3` (mañana) |
 
#### Flujo típico de atención
1. El paciente llega y se añade a la fila de espera (`addToWaitingQueue`).
2. Un médico disponible atiende al siguiente paciente de la fila (`assignPatientToDoctor`).
3. El médico atiende al paciente y registra la visita con su diagnóstico (`registerMedicalVisit`).
4. La visita queda en el historial del paciente y el médico vuelve a estar disponible.
---
 
### Estructuras de datos utilizadas
| Requisito | Estructura | Uso en el sistema |
|---|---|---|
| Pacientes registrados | `ArrayList` | Lista de todos los pacientes |
| Ids de pacientes únicos | `HashSet` | Evita pacientes con Id repetido |
| Encontrar empleados por Id (búsqueda rápida) | `HashMap` | Búsqueda en O(1) por Id |
| Fila de espera (FIFO) | `Queue` (`LinkedList`) | El primero en llegar es el primero en ser atendido |
| Urgencias por prioridad | `PriorityQueue` | Se atiende primero la prioridad más alta (1 = más urgente) |
| Citas | `ArrayList` | Ver todas las citas, las de hoy y las de cada paciente |
| Historial médico (orden de visitas) | `ArrayList` | Mantiene el orden en que ocurrieron las visitas |
| Citas recientemente completadas | `Deque` (`ArrayDeque`) como stack | La visita más reciente aparece primero (LIFO) |
 
---
 
### Estructura de archivos
| Archivo | Contenido |
|---|---|
| `Main.java` | Menú interactivo en la terminal (secretaria, doctor, enfermera y paciente) |
| `MedicalRecordSystem.java` | Lógica del sistema y todas las estructuras de datos |
| `Patient.java` | Clase del paciente (Id, nombre, tipo y prioridad) |
| `Employee.java` | Clase del empleado (Id, nombre, rol, especialidad y disponibilidad) |
| `Appointment.java` | Clase de la cita |
| `MedicalVisit.java` | Clase de la visita médica (diagnóstico y notas) |
| `SampleData.java` | Datos de ejemplo para probar el menú |
| `Test*.java` | Pruebas de cada parte del sistema |
 
#### Tests
| Test | Qué prueba |
|---|---|
| `TestAppointments` | Hacer, validar y cancelar citas |
| `TestWaitingQueue` | Fila de espera (FIFO) |
| `TestEmergencyQueue` | Urgencias con prioridad |
| `TestAssignments` | Asignar pacientes a médicos |
| `TestMedicalVisits` | Registrar visitas e historial médico |
| `TestDataStructures` | `HashSet`, `HashMap` y eliminar empleados |
| `TestConsultas` | Búsqueda por especialidad, médicos disponibles, citas de hoy y urgencias |
 
---
 
### Configuración
No se necesita ninguna configuración. El sistema no usa archivos externos: los datos se guardan en memoria mientras el programa está corriendo.
 
---

### Autores
- Adrián Antommattei González (adrian.antommattei@upr.edu)
- Karla Rodríguez Beauchamp (karla.rodriguez@upr.edu)
- Faith Martínez (faith.martinez@upr.edu)

### Librerías utilizadas
**java.util:** `Queue`, `LinkedList`, `Scanner`, `List`, `ArrayList`, `ArrayDeque`, `Deque`, `HashSet`, `HashMap`, `Set`, `Map`, `PriorityQueue`
 
**java.time:** `LocalDateTime`, `LocalDate`, `DateTimeParseException`