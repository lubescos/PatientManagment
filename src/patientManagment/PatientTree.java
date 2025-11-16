package patientManagment;

import java.util.*;

public class PatientTree {

	private Node root;

    /**
     * Inserta un paciente en el árbol.
     * Si ya existe un paciente con ese id, se sobreescriben sus datos.
     */
    public void add(Patient p) {
        root = addRecursive(root, p);
    }

    private Node addRecursive(Node current, Patient p) {
        if (current == null) {
            return new Node(p);
        }

        if (p.id < current.patient.id) {
            current.left = addRecursive(current.left, p);
        } else if (p.id > current.patient.id) {
            current.right = addRecursive(current.right, p);
        } else {
            // id ya existente -> actualizamos datos
            current.patient = p;
        }

        return current;
    }

    /**
     * Busca un paciente por id. Devuelve null si no existe.
     */
    public Patient findById(int id) {
        return findByIdRecursive(root, id);
    }

    private Patient findByIdRecursive(Node current, int id) {
        if (current == null) {
            return null;
        }
        if (id == current.patient.id) {
            return current.patient;
        } else if (id < current.patient.id) {
            return findByIdRecursive(current.left, id);
        } else {
            return findByIdRecursive(current.right, id);
        }
    }

    /**
     * Imprime todos los pacientes en orden creciente de id.
     */
    public void printInOrder() {
        System.out.println("Listado de pacientes (ordenados por id):");
        printInOrderRecursive(root);
    }

    private void printInOrderRecursive(Node current) {
        if (current == null) return;
        printInOrderRecursive(current.left);
        System.out.println(current.patient);
        printInOrderRecursive(current.right);
    }

    /**
     * Devuelve una lista con todos los pacientes con edad > minAge.
     */
    public List<Patient> findPatientsOlderThan(int minAge) {
        List<Patient> result = new ArrayList<>();
        findPatientsOlderThanRecursive(root, minAge, result);
        return result;
    }

    private void findPatientsOlderThanRecursive(Node current, int minAge, List<Patient> result) {
        if (current == null) return;

        // Recorremos todo el árbol (in-order)
        findPatientsOlderThanRecursive(current.left, minAge, result);

        if (current.patient.age > minAge) {
            result.add(current.patient);
        }

        findPatientsOlderThanRecursive(current.right, minAge, result);
    }
}
