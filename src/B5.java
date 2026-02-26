import java.util.*;

class Patient {
    private String id;
    private String fullName;
    private int age;
    private String diagnosis;

    public Patient(String id, String fullName, int age, String diagnosis) {
        this.id = id;
        this.fullName =fullName;
        this.age =age;
        this.diagnosis = diagnosis;
    }

    // Getters
    public String getId() { return id; }
    public String getFullName() { return fullName; }
    public int getAge() { return age; }
    public String getDiagnosis() { return diagnosis; }

    // Setters
    public void setDiagnosis(String diagnosis) {this.diagnosis = diagnosis; }

    @Override
    public String toString() {
        return String.format("| ID : %-5s | Ten : %-15s | Tuoi : %-3d | Chan doan : %-15s |",id,fullName, age, diagnosis);
    }
}

public class B5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Patient> list = new ArrayList<>();

        while (true) {
            System.out.println("\n==============MENU==============");
            System.out.println("1. Tiep nhan benh nhan");
            System.out.println("2. Cap nhat chan doan");
            System.out.println("3. Xuat vien");
            System.out.println("4. Sap xep danh sach benh nhan");
            System.out.println("5. Hien thi danh sach benh nhan");
            System.out.println("6. Thoat");
            System.out.print("Moi lua chon: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("ID: ");
                    String id = sc.nextLine();

                    boolean exists = false;
                    for (Patient p : list) {
                        if (p.getId().equalsIgnoreCase(id)) {
                            exists = true;
                            break;
                        }
                    }
                    if (exists) {
                            System.out.println("ID da ton tai. Nhap ID khac: ");
                            break;
                        }

                        System.out.print("Ten: ");
                        String name = sc.nextLine();
                        System.out.print("Tuoi: ");
                        int age = Integer.parseInt(sc.nextLine());
                        System.out.print("Chan doan: ");
                        String diagnosis = sc.nextLine();

                        list.add(new Patient(id, name, age, diagnosis));
                        System.out.println("Da them.");
                        break;

                    case 2:
                        System.out.print("Nhap ID: ");
                        String updateId = sc.nextLine();
                        Patient foundUpdate = null;
                        for (Patient p : list) {
                            if (p.getId().equalsIgnoreCase(updateId)) {
                                foundUpdate = p;
                                break;
                            }
                        }
                        if (foundUpdate != null) {
                            System.out.print("Chan doan moi: ");
                            foundUpdate.setDiagnosis(sc.nextLine());
                            System.out.println("Da cap nhat.");
                        } else {
                            System.out.println("Khong tim thay benh nhan.");
                        }
                        break;

                    case 3:
                        System.out.print("Nhap ID: ");
                        String removeId = sc.nextLine();
                        boolean removed = list.removeIf(p -> p.getId().equalsIgnoreCase(removeId));
                        if (removed) {
                            System.out.println("Benh nhan xuat vien thanh cong.");
                        } else {
                            System.out.println("Khong tim thay benh nhan.");
                        }
                        break;

                    case 4:
                        list.sort((p1, p2) -> {
                            if (p2.getAge() != p1.getAge()) {
                                return Integer.compare(p2.getAge(), p1.getAge());
                            }
                            return p1.getFullName().compareToIgnoreCase(p2.getFullName());
                        });
                        System.out.println("Da sap xep.");
                        break;

                    case 5:
                        if (list.isEmpty()) {
                            System.out.println("Khong co benh nhan.");
                        } else {
                            System.out.println("====================Danh sach benh nhan====================");
                            for (Patient p : list) {
                                System.out.println(p);
                            }
                        }
                        break;

                    case 6:
                        System.out.println("Thoat.");
                        sc.close();
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Lua chon sai moi nhap lai");
            }
        }
    }
}