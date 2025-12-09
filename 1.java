import java.util.Scanner;

public class HoaDonSieuthi {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Nhập tên khách hàng: ");
        String tenKhachHang = scanner.nextLine();
        
        System.out.print("Nhập tên sản phẩm: ");
        String tenSanPham = scanner.nextLine();
        
        System.out.print("Nhập giá sản phẩm: ");
        double giaSanPham = scanner.nextDouble();
        
        System.out.print("Nhập số lượng mua: ");
        int soLuong = scanner.nextInt();
        
        System.out.print("Khách có thẻ thành viên? (true/false): ");
        boolean theThanhVien = scanner.nextBoolean();
        
        double thanhTien = giaSanPham * soLuong;
        double giamGia = theThanhVien ? thanhTien * 0.1 : 0;
        double tienVAT = thanhTien * 0.08;
        double tongTien = thanhTien - giamGia + tienVAT;
        
        System.out.println("================== HÓA ĐƠN ==================");
        System.out.println("Khách hàng: " + tenKhachHang);
        System.out.println("Sản phẩm : " + tenSanPham);
        System.out.println("Số lượng : " + soLuong);
        System.out.printf("Đơn giá   : %.2f VND\n", giaSanPham);
        System.out.printf("Thành tiền: %.2f VND\n", thanhTien);
        System.out.printf("Giảm giá thành viên (10%%): %.2f VND\n", giamGia);
        System.out.printf("Tiền VAT (8%%): %.2f VND\n", tienVAT);
        System.out.printf("Tổng tiền thanh toán: %.2f VND\n", tongTien);
        System.out.println("============================================");
        
        scanner.close();
    }
}
