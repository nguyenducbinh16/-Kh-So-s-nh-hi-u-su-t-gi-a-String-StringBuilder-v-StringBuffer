import java.util.Scanner;

public class kha1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("nhap dia chi email:");
        String email = sc.nextLine();
        email = email.trim();
        String regex = "^[a-zA-Z0-9._]+@[a-zA-Z]+\\.[a-zA-Z]+$";
                if (email.matches(regex)) {
                    System.out.println("email hop le:");
                }else  {
                    System.out.println("email khong hop le:");
                }

    }
}
