package Thicuoimon;
import java.util.*;
public class Bai3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap chuoi ngoac: ");
        String str = sc.nextLine();

        // Kiem tra chuoi rong
        if (str.length() == 0) {
            System.out.println("Lỗi chuỗi rỗng");
            return;
        }

        Stack<Character> stack = new Stack<>();

        boolean valid = true;

        for (int i = 0; i < str.length(); i++) {

            char c = str.charAt(i);

            // Neu la ngoac mo thi day vao stack
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            }
            // Neu la ngoac dong
            else if (c == ')' || c == '}' || c == ']') {

                if (stack.isEmpty()) {
                    valid = false;
                    break;
                }

                char top = stack.pop();

                if (c == ')' && top != '(') {
                    valid = false;
                    break;
                }

                if (c == '}' && top != '{') {
                    valid = false;
                    break;
                }

                if (c == ']' && top != '[') {
                    valid = false;
                    break;
                }
            }
        }

        // Neu stack van con phan tu thi sai
        if (!stack.isEmpty()) {
            valid = false;
        }

        System.out.println(valid);
    }
}