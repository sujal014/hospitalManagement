import java.util.*

data class Patient(val id: Int, val name: String, val age: Int)
data class Doctor(val id: Int, val name: String, val specialization: String)
data class Appointment(val patient: Patient, val doctor: Doctor)

val patients = mutableListOf<Patient>()
val doctors = mutableListOf<Doctor>()
val appointments = mutableListOf<Appointment>()

fun addPatient(scanner: Scanner) {
    print("Enter Patient ID: ")
    val id = scanner.nextInt()
    scanner.nextLine()

    print("Enter Patient Name: ")
    val name = scanner.nextLine()

    print("Enter Age: ")
    val age = scanner.nextInt()

    patients.add(Patient(id, name, age))
    println("Patient added successfully!")
}

fun viewPatients() {
    println("\n--- Patient List ---")
    patients.forEach { println(it) }
}

fun addDoctor(scanner: Scanner) {
    print("Enter Doctor ID: ")
    val id = scanner.nextInt()
    scanner.nextLine()

    print("Enter Doctor Name: ")
    val name = scanner.nextLine()

    print("Enter Specialization: ")
    val spec = scanner.nextLine()

    doctors.add(Doctor(id, name, spec))
    println("Doctor added successfully!")
}

fun viewDoctors() {
    println("\n--- Doctor List ---")
    doctors.forEach { println(it) }
}

fun bookAppointment(scanner: Scanner) {
    print("Enter Patient ID: ")
    val pid = scanner.nextInt()

    print("Enter Doctor ID: ")
    val did = scanner.nextInt()

    val patient = patients.find { it.id == pid }
    val doctor = doctors.find { it.id == did }

    if (patient != null && doctor != null) {
        appointments.add(Appointment(patient, doctor))
        println("Appointment booked successfully!")
    } else {
        println("Invalid Patient or Doctor ID!")
    }
}

fun viewAppointments() {
    println("\n--- Appointments ---")
    appointments.forEach {
        println("Patient: ${it.patient.name} -> Doctor: ${it.doctor.name}")
    }
}

fun main() {
    val scanner = Scanner(System.`in`)

    while (true) {
        println("\n--- Hospital Management System ---")
        println("1. Add Patient")
        println("2. View Patients")
        println("3. Add Doctor")
        println("4. View Doctors")
        println("5. Book Appointment")
        println("6. View Appointments")
        println("7. Exit")

        print("Enter choice: ")
        when (scanner.nextInt()) {
            1 -> addPatient(scanner)
            2 -> viewPatients()
            3 -> addDoctor(scanner)
            4 -> viewDoctors()
            5 -> bookAppointment(scanner)
            6 -> viewAppointments()
            7 -> {
                println("Exiting...")
                break
            }
            else -> println("Invalid choice!")
        }
    }
}