import java.util.LinkedList;

class EmergencyRoom {

    private LinkedList<String> patients =new LinkedList<>();

    public void patientCheckIn(String name){
        patients.addLast(name);
        System.out.println(name + " da check in");
    }

    public void emergencyCheckIn(String name){
        patients.addFirst(name);
        System.out.println("Ca nguy kich: " + name);
    }

    public void treatPatient(){

        if(patients.isEmpty()){
            System.out.println("Khong con benh nhan");
            return;
        }
        String patient =patients.removeFirst();
        if(patient.equals("C")){
            System.out.println("Dang cap cuu: " + patient);
        }else{
            System.out.println("Dang kham: " + patient);
        }
    }
}

public class B4{

    public static void main(String[] args) {

        EmergencyRoom er =new EmergencyRoom();

        er.patientCheckIn("A");
        er.patientCheckIn("B");
        er.emergencyCheckIn("C");

        er.treatPatient();
        er.treatPatient();
        er.treatPatient();
    }
}