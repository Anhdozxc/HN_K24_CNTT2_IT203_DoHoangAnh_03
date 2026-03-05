package Thicuoimon;

import java.util.*;

public class Bai2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Moi ban nhap chuoi: ");
        String str = sc.nextLine().toLowerCase();

        Map<Character, Integer> map = new HashMap<>();

        // Dem tan suat ky tu
        for (int i = 0; i < str.length(); i++) {

            char c = str.charAt(i);

            if (c == ' ') {
                continue;
            }

            if (map.containsKey(c)) {
                map.put(c, map.get(c) + 1);
            } else {
                map.put(c, 1);
            }
        }

        // Tim tan suat lon nhat
        int max = 0;
        for (int value : map.values()) {
            if (value > max) {
                max = value;
            }
        }

        // In ky tu xuat hien nhieu nhat
        System.out.print("Ky tu xuat hien nhieu nhat: ");
        for (char key : map.keySet()) {
            if (map.get(key) == max) {
                System.out.print(key + " ");
            }
        }
        System.out.println();

        // Sap xep alphabet
        List<Character> keys = new ArrayList<>(map.keySet());
        Collections.sort(keys);

        System.out.println("Tan suat cac ky tu:");
        for (char c : keys) {
            System.out.println(c + " : " + map.get(c));
        }
    }
}