import java.util.*;

class Medicine {

    private String drugId;
    private String drugName;
    private double unitPrice;
    private int quantity;

    public Medicine(String drugId, String drugName, double unitPrice, int quantity) {
        this.drugId =drugId;
        this.drugName =drugName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public String getDrugId() {return drugId; }
    public String getDrugName() { return drugName; }
    public double getUnitPrice() { return unitPrice; }
    public int getQuantity() {return quantity; }

    public void addQuantity(int q){
        this.quantity +=q;
    }

    public void setQuantity(int quantity){
        this.quantity =quantity;
    }

    public double getTotal(){
        return unitPrice * quantity;
    }

    @Override
    public String toString() {
        return String.format("| %-6s | %-20s | %-10.2f | %-8d | %-12.2f |", drugId, drugName, unitPrice, quantity, getTotal());
    }
}

public class B6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Medicine> list = new ArrayList<>();

        while (true){
            System.out.println("\n========== MENU ==========");
            System.out.println("1. Them thuoc vao don");
            System.out.println("2. Dieu chinh so luong");
            System.out.println("3. Xoa thuoc");
            System.out.println("4. In hoa don");
            System.out.println("5. Tim thuoc gia re");
            System.out.println("6. Thoat");
            System.out.print("Moi lua chon: ");
            int choice =Integer.parseInt(sc.nextLine());
            switch (choice){
                case 1:
                    System.out.print("Nhap ma thuoc: ");
                    String id = sc.nextLine();
                    Medicine found = null;

                    for(Medicine m : list){
                        if(m.getDrugId().equalsIgnoreCase(id)){
                            found = m;
                            break;
                        }
                    }
                    if(found != null){
                        System.out.print("Nhap so luong them: ");
                        int addQ = Integer.parseInt(sc.nextLine());
                        found.addQuantity(addQ);
                        System.out.println("Cong don so luong thanh cong.");
                    }else{
                        System.out.print("Nhap ten thuoc: ");
                        String name =sc.nextLine();
                        System.out.print("Nhap gia thuoc: ");
                        double price =Double.parseDouble(sc.nextLine());
                        System.out.print("Nhap so luong: ");
                        int quantity = Integer.parseInt(sc.nextLine());
                        list.add(new Medicine(id, name, price, quantity));
                        System.out.println("Them thuoc thanh cong.");
                    }
                    break;
                case 2:
                    System.out.print("Nhap ma thuoc: ");
                    String updateId = sc.nextLine();
                    Medicine update = null;
                    for(Medicine m : list){
                        if(m.getDrugId().equalsIgnoreCase(updateId)){
                            update = m;
                            break;
                        }
                    }
                    if(update == null){
                        System.out.println("Thuoc khong ton tai trong don.");
                    }else{
                        System.out.print("Nhap so luong moi: ");
                        int newQ = Integer.parseInt(sc.nextLine());
                        if(newQ == 0){
                            list.remove(update);
                            System.out.println("Da xoa thuoc vi so luong = 0.");
                        }else{
                            update.setQuantity(newQ);
                            System.out.println("Cap nhat thanh cong.");
                        }
                    }
                    break;
                case 3:
                    System.out.print("Nhap ma thuoc can xoa: ");
                    String removeId = sc.nextLine();
                    boolean removed = list.removeIf(m -> m.getDrugId().equalsIgnoreCase(removeId));
                    if(removed){
                        System.out.println("Xoa thuoc thanh cong.");
                    }else{
                        System.out.println("ID thuoc khong ton tai.");
                    }
                    break;
                case 4:
                    if(list.isEmpty()){
                        System.out.println("Don thuoc rong.");
                        break;
                    }
                    double total = 0;

                    System.out.println("\n================ HOA DON ================");
                    System.out.printf("| %-6s | %-20s | %-10s | %-8s | %-12s |\n", "ID", "Ten thuoc", "Don gia", "So luong", "Thanh tien");
                    for(Medicine m : list){
                        System.out.println(m);
                        total += m.getTotal();
                    }
                    System.out.println("Tong tien: "+ total +" VND");
                    list.clear();
                    System.out.println("Da lam moi don thuoc.");
                    break;
                case 5:
                    boolean foundCheap = false;
                    System.out.println("Thuoc gia < 50000:");
                    for(Medicine m : list){
                        if(m.getUnitPrice() < 50000){
                            System.out.println(m.getDrugId() +" - " + m.getDrugName() + " - " +m.getUnitPrice());
                            foundCheap = true;
                        }
                    }
                    if(!foundCheap){
                        System.out.println("Khong co thuoc gia re.");
                    }
                    break;
                case 6:
                    System.out.println("Thoat.");
                    sc.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("Lua chon sai.");
            }
        }
    }
}