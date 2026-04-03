package com.herogame;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PlayerDAO pDAO = new PlayerDAO();
        NationalDAO nDAO = new NationalDAO();

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Thêm Player");
            System.out.println("2. Xóa Player");
            System.out.println("3. Hiển thị tất cả");
            System.out.println("4. Tìm theo tên");
            System.out.println("5. Top 10");
            System.out.println("6. Thêm quốc gia");
            System.out.println("7. Xóa quốc gia");
            System.out.println("0. Thoát");

            System.out.print("Chọn: ");
            int choice = Integer.parseInt(sc.nextLine());

            try {
                switch (choice) {

                    case 1:
                        System.out.print("NationalId: ");
                        int nid = Integer.parseInt(sc.nextLine());

                        System.out.print("Name: ");
                        String name = sc.nextLine();

                        System.out.print("Score: ");
                        int score = Integer.parseInt(sc.nextLine());

                        System.out.print("Level: ");
                        int level = Integer.parseInt(sc.nextLine());

                        pDAO.insertPlayer(new Player(nid, name, score, level));
                        break;

                    case 2:
                        System.out.print("PlayerId: ");
                        pDAO.deletePlayer(Integer.parseInt(sc.nextLine()));
                        break;

                    case 3:
                        pDAO.displayAll();
                        break;

                    case 4:
                        System.out.print("Nhập tên: ");
                        pDAO.findByName(sc.nextLine());
                        break;

                    case 5:
                        pDAO.top10();
                        break;

                    case 6:
                        System.out.print("Tên quốc gia: ");
                        nDAO.insertNational(new National(sc.nextLine()));
                        break;

                    case 7:
                        System.out.print("NationalId: ");
                        nDAO.deleteNational(Integer.parseInt(sc.nextLine()));
                        break;

                    case 0:
                        System.out.println("Thoát!");
                        return;

                    default:
                        System.out.println("Sai lựa chọn!");
                }

            } catch (Exception e) {
                System.out.println("Lỗi thao tác!");
            }
        }
    }
}