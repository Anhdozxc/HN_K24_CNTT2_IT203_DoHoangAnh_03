package Thicuoimon;

import java.util.*;

public class Bai1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Moi ban nhap so luong phan tu: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Lỗi số lượng phần tử không hợp lệ");
            return;
        }

        List<Integer> list = new ArrayList<>();

        // Nhap danh sach
        for (int i = 0; i < n; i++) {
            System.out.print("Moi ban nhap so thu " + (i + 1) + ": ");
            int x = sc.nextInt();
            list.add(x);
        }

        // Tim so lon nhat
        int max = list.get(0);
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i) > max) {
                max = list.get(i);
            }
        }

        // Sap xep tang dan (tu viet thuat toan)
        for (int i = 0; i < list.size() - 1; i++) {
            for (int j = i + 1; j < list.size(); j++) {
                if (list.get(i) > list.get(j)) {
                    int temp = list.get(i);
                    list.set(i, list.get(j));
                    list.set(j, temp);
                }
            }
        }

        // Tinh trung binh
        int sum = 0;
        for (int x : list) {
            sum += x;
        }
        double avg = (double) sum / list.size();

        // Dem so chan va le
        int even = 0;
        int odd = 0;

        for (int x : list) {
            if (x % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }

        // In ket qua
        System.out.println("So lon nhat: " + max);
        System.out.println("Danh sach tang dan: " + list);
        System.out.println("Gia tri trung binh: " + avg);
        System.out.println("So luong so chan: " + even);
        System.out.println("So luong so le: " + odd);
    }
}