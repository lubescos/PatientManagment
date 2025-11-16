package patientManagment;

import java.util.*;

public class PatientManagment {
	
	public static void main(String [] args) {
		PatientTree tree =new PatientTree();
		
		tree.add(new Patient(10, "Ana", 35, "Hipertension"));
        tree.add(new Patient(4, "Luis", 70, "Insuficiencia cardiaca"));
        tree.add(new Patient(15, "María", 22, "Migraña"));
        tree.add(new Patient(2, "Carlos", 80, "EPOC"));
        tree.add(new Patient(8, "Elena", 50, "Diabetes tipo II"));
        
        tree.printInOrder();
        
        int searchId = 8;
        Patient p = tree.findById(searchId);
        System.out.println("\nBuscando paciente con id = " + searchId + " ...");
        if (p != null) {
            System.out.println("Encontrado: " + p);
        } else {
            System.out.println("No existe paciente con ese id.");
        }
        
        int ageLimit = 60;
        System.out.println("\nPacientes mayores de " + ageLimit + " años:");
        List<Patient> olderPatients = tree.findPatientsOlderThan(ageLimit);
        for (Patient patient : olderPatients) {
            System.out.println(patient);
        }
	}

}
