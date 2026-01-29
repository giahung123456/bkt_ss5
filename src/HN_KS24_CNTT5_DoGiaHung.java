import java.util.Scanner;
import java.util.regex.Pattern;

public class HN_KS24_CNTT5_DoGiaHung {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;
        String[] mssvList = new String[100];
        int count = 0;
        do {
            showMenu();
            System.out.print("Chon chuc nang: ");
            choice = sc.nextInt();
            sc.nextLine();



            switch (choice) {
                case 1:
                    displayList(mssvList, count);
                    break;
                case 2:
                    count = addMSSV(sc, mssvList, count);
                    break;
                case 3:
                    updateMSSV(sc, mssvList, count);
                    break;
                case 4:

                    break;
                case 5:
                    searchMSSV(sc, mssvList, count);
                    break;
                case 6:
                    System.out.println("Da thoat chuong trinh!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le!");
            }

        } while (choice != 6);

    }
    public static void showMenu() {
        System.out.println("\n====== QUAN LY MSSV ======");
        System.out.println("1. Hien thi danh sach MSSV");
        System.out.println("2. Them MSSV moi");
        System.out.println("3. Cap nhat MSSV theo index");
        System.out.println("4. Xoa MSSV");
        System.out.println("5. Tim kiem MSSV");
        System.out.println("6. Thoat");
    }
   public static void displayList(String[] arr, int count) {
        if (count == 0) {
            System.out.println("Danh sach rong!");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + arr[i]);
        }
    }
    public static int addMSSV(Scanner sc, String[] arr, int count) {
        if (count >= arr.length) {
            System.out.println("Mang da day!");
            return count;
        }

        String newMSSV;
        while (true) {
            System.out.print("Nhap MSSV moi: ");
            newMSSV = sc.nextLine();
            if (Pattern.matches("^B\\d{7}$", newMSSV)){
                break;
            }
            System.out.println("Sai dinh dang! MSSV phai Bxxxxxxx");
        }

        arr[count] = newMSSV;
        System.out.println("Them thanh cong!");
        return count + 1;
    }
   public static void updateMSSV( Scanner sc,String[] arr, int count) {
        if (count == 0) {
            System.out.println("Danh sach rong!");
            return;
        }

        System.out.print("Nhap index can sua (1-" + count + "): ");
        int index = sc.nextInt();
        sc.nextLine();

        if (index < 1 || index > count) {
            System.out.println("Index khong hop le!");
            return;
        }

        String newMSSV;
       do {
           System.out.print("Nhap MSSV moi: ");
           newMSSV = sc.nextLine();
           if (!Pattern.matches("^B\\d{7}$", newMSSV)) {
               System.out.println("Sai dinh dang! MSSV phai Bxxxxxxx");
           }
       } while (!Pattern.matches("^B\\d{7}$", newMSSV));

        arr[index - 1] = newMSSV;
        System.out.println("Cap nhat thanh cong!");
    }

    static void searchMSSV(Scanner sc, String[] arr, int count) {
        if (count == 0) {
            System.out.println("Danh sach rong!");
            return;
        }

        System.out.print("Nhap chuoi can tim: ");
        String keyword = sc.nextLine().toLowerCase();

        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (arr[i].toLowerCase().contains(keyword)) {
                System.out.println((i + 1) + ". " + arr[i]);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Khong co ket qua!");
        }
    }


}