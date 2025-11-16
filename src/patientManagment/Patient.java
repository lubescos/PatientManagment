package patientManagment;

public class Patient {

    int id;
    String name;
    int age;
    String diagnosis;

    public Patient(int id, String name, int age, String diagnosis) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.diagnosis = diagnosis;
    }

    @Override
    public String toString() {
        return "Paciente{id=" + id +
                ", nombre='" + name + '\'' +
                ", edad=" + age +
                ", diagnostico='" + diagnosis + '\'' +
                '}';
    }
}
