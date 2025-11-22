package question;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Enter Patient name:");
            String pname = sc.nextLine();

            System.out.println("Enter Hospital Name:");
            String hname = sc.nextLine();

            System.out.println("Enter Nurse Name:");
            String nname = sc.nextLine();

            System.out.print("Enter Room Charges: ");
            double room = sc.nextDouble();

            System.out.print("Enter Treatment Cost: ");
            double treat = sc.nextDouble();

            System.out.print("Enter Doctor Fee: ");
            double doc = sc.nextDouble();

            System.out.print("Enter Medicine Cost: ");
            double med = sc.nextDouble();

            HospitalRecord hr = new HospitalRecord(
                    1, "2025-01-01", "2025-01-02",
                    hname, "Kigali", "0780000000", "hospital@gmail.com",
                    "General", "GEN123",
                    "Dr John", "Surgeon", "doc@mail.com", "0781111111",
                    nname, "Day", 5,
                    pname, 30, "Male", "0782222222",
                    "2025-01-05", "A12", room,
                    "Flu", "Medication", treat,
                    doc, med
            );

            String patientName = hr.getPatientName();
            System.out.println("Patient Name: " + patientName);

            String hospitalName = hr.getHospitalName();
            System.out.println("Hospital Name: " + hospitalName);

            String nurseName = hr.getNurseName();
            System.out.println("Nurse Name: " + nurseName);

            double total = hr.generateBill();
            System.out.println("Total Bill = " + total + " — ID: 27281"); 

        } catch (DataException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}


