import java.util.Scanner;

public class bai3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String str = "lap trinh java";

        System.out.print("Nhập ký tự cần đếm: ");
        char c = scanner.next().charAt(0);
        int count = 0;

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == c) {
                count++;
            }
        }
        System.out.println("Ký tự '" + c + "' xuất hiện " + count + " lần trong chuỗi \"" + str + "\".");
    }
}
