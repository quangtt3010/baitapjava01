import java.util.Scanner;

public class baitap1 {
//nhap 3 san pham gom ten , so luong , gia
// tinh tong gia san pham

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("nhap ten san pham : ");
        String sp1 = scanner.nextLine();
        System.out.print("nhap ten san pham : ");
        String sp2 = scanner.nextLine();
        System.out.print("nhap ten san pham : ");
        String sp3 = scanner.nextLine();
        System.out.print("nhap so luong : ");
        int so1 = scanner.nextInt();
        System.out.print("nhap so luong : ");
        int so2 = scanner.nextInt();
        System.out.print("nhap so luong : ");
        int so3 = scanner.nextInt();
        System.out.print("nhap gia : ");
        int gia1 = scanner.nextInt();
        System.out.print("nhap gia : ");
        int gia2 = scanner.nextInt();
        System.out.print("nhap gia : ");
        int gia3 = scanner.nextInt();
        int tong = gia1 * so1 + gia2 * so2 + gia3 * so3;
        System.out.println("name : " + sp1 + " - so luong : " + so1 + " - gia : " + gia1);
        System.out.println("name : " + sp2 + " - so luong : " + so2 + " - gia : " + gia2);
        System.out.println("name : " + sp3 + " - so luong : " + so3 + " - gia : " + gia3);
        System.out.println("tong = " + tong);
    }
}


