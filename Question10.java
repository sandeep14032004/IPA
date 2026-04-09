
import java.util.*;

class Hospital {

    private int hospitalId;
    private String hospitalName;

    public Hospital(int hospitalId, String hospitalName) {
        this.hospitalId = hospitalId;
        this.hospitalName = hospitalName;
    }

    public int getHospitalId() {
        return hospitalId;
    }

    public String getHospitalName() {
        return hospitalName;
    }

}

class Patient {

    private int patientId;
    private String name;
    private String disease;
    private double billAmount;
    private Hospital hospital;

    public Patient(double billAmount, String disease, Hospital hospital, String name, int patientId) {
        this.billAmount = billAmount;
        this.disease = disease;
        this.hospital = hospital;
        this.name = name;
        this.patientId = patientId;
    }

    public int getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public String getDisease() {
        return disease;
    }

    public double getBillAmount() {
        return billAmount;
    }

    public Hospital getHospital() {
        return hospital;
    }

}

public class Question10 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Patient> list = new ArrayList<>();

        for (int i = 0; i < 4; i++) {
            int hospitalId = sc.nextInt();
            sc.nextLine();
            String hospitalName = sc.nextLine();

            int patientId = sc.nextInt();
            sc.nextLine();
            String name = sc.nextLine();

            String disease = sc.nextLine();
            double billAmount = sc.nextDouble();
            sc.nextLine();

            Hospital h = new Hospital(hospitalId, hospitalName);
            Patient p = new Patient(billAmount, disease, h, name, patientId);

            list.add(p);
        }

        String searchDisease = sc.nextLine();

        int count = countPatientsByDisease(list, searchDisease);
        if (count > 0) {
            System.out.println(count);
        } else {
            System.out.println("No patients found");
        }

        Patient result = findSecondHighestBillPatient(list);
        if (result != null) {
            System.out.println(result.getPatientId());
            System.out.println(result.getName());
        } else {
            System.out.println("Not enough patients");
        }
    }

    public static int countPatientsByDisease(List<Patient> patients, String disease) {
        int count = 0;
        for (Patient p : patients) {
            if (p.getDisease().equals(disease)) {
                count++;
            }
        }
        return count;
    }

    public static Patient findSecondHighestBillPatient(List<Patient> patients) {
        Patient largest = null;
        Patient sLargest = null;
        for (Patient p : patients) {
            if (p.getBillAmount() > 0) {
                if (largest == null || p.getBillAmount() > largest.getBillAmount()) {
                    sLargest = largest;
                    largest = p;
                } else if ((sLargest == null || p.getBillAmount() > sLargest.getBillAmount())
                        && p.getBillAmount() != largest.getBillAmount()) {
                    sLargest = p;
                }
            }
        }
        return sLargest;
    }
}
