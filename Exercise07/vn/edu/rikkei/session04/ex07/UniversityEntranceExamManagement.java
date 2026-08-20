package vn.edu.rikkei.session04.ex07;

import java.util.Locale;
import java.util.Scanner;

public class UniversityEntranceExamManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        final int SUBJECTS_COUNT = 3;
        final double PASSING_SCORE = 15.0;

        System.out.print("Nhập số lượng thí sinh (N > 0): ");
        int candidateCount = scanner.nextInt();
        scanner.nextLine();

        while (candidateCount <= 0) {
            System.out.println("=> Số lượng thí sinh phải lớn hơn 0.");
            System.out.print("Nhập lại số lượng thí sinh: ");
            candidateCount = scanner.nextInt();
            scanner.nextLine();
        }

        int[] idList = new int[candidateCount];
        double[][] scoresMatrix = new double[candidateCount][SUBJECTS_COUNT];
        String[] subjectNames = {"Toán", "Vật lý", "Hóa học"};

        boolean isDataEntered = false;
        boolean isSorted = false;
        int choice;

        do {
            System.out.println("=========================================================");
            System.out.println(
                    "  HỆ THỐNG QUẢN LÝ ĐIỂM THI TUYỂN SINH RIKKEI UNIV");
            System.out.println("=========================================================");
            System.out.println(
                    "1. Nhập dữ liệu    | 2. Sắp xếp SBD | 3. Tra cứu SBD");
            System.out.println(
                    "4. Tìm Thủ khoa    | 5. Thoát");
            System.out.print("Chọn chức năng (1-5): ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    for (int candidate = 0;
                            candidate < candidateCount; candidate++) {
                        boolean isUniqueId;

                        do {
                            System.out.printf("Nhập SBD thí sinh #%d: ", candidate);
                            idList[candidate] = scanner.nextInt();
                            scanner.nextLine();
                            isUniqueId = idList[candidate] > 0;

                            for (int previous = 0;
                                    previous < candidate; previous++) {
                                if (idList[previous] == idList[candidate]) {
                                    isUniqueId = false;
                                }
                            }

                            if (!isUniqueId) {
                                System.out.println(
                                        "=> SBD phải là số dương và không được trùng.");
                            }
                        } while (!isUniqueId);

                        for (int subject = 0;
                                subject < SUBJECTS_COUNT; subject++) {
                            do {
                                System.out.printf("  Điểm %s: ", subjectNames[subject]);
                                scoresMatrix[candidate][subject] =
                                        scanner.nextDouble();
                                scanner.nextLine();

                                if (scoresMatrix[candidate][subject] < 0.0
                                        || scoresMatrix[candidate][subject] > 10.0) {
                                    System.out.println(
                                            "=> Điểm phải nằm trong khoảng [0.0, 10.0].");
                                }
                            } while (scoresMatrix[candidate][subject] < 0.0
                                    || scoresMatrix[candidate][subject] > 10.0);
                        }
                    }

                    isDataEntered = true;
                    isSorted = false;
                    System.out.println("=> Nhập dữ liệu thí sinh thành công.");
                    break;

                case 2:
                    if (!isDataEntered) {
                        System.out.println("=> Chưa có dữ liệu thí sinh để sắp xếp.");
                    } else {
                        // Insertion Sort đồng bộ SBD và toàn bộ dòng điểm.
                        for (int index = 1; index < candidateCount; index++) {
                            int keyId = idList[index];
                            double keyMath = scoresMatrix[index][0];
                            double keyPhysics = scoresMatrix[index][1];
                            double keyChemistry = scoresMatrix[index][2];
                            int position = index - 1;

                            while (position >= 0 && idList[position] > keyId) {
                                idList[position + 1] = idList[position];
                                scoresMatrix[position + 1][0] = scoresMatrix[position][0];
                                scoresMatrix[position + 1][1] = scoresMatrix[position][1];
                                scoresMatrix[position + 1][2] = scoresMatrix[position][2];
                                position--;
                            }

                            idList[position + 1] = keyId;
                            scoresMatrix[position + 1][0] = keyMath;
                            scoresMatrix[position + 1][1] = keyPhysics;
                            scoresMatrix[position + 1][2] = keyChemistry;
                        }

                        isSorted = true;
                        System.out.print("=> Danh sách SBD sau sắp xếp: [");
                        for (int index = 0; index < candidateCount; index++) {
                            if (index > 0) {
                                System.out.print(", ");
                            }
                            System.out.print(idList[index]);
                        }
                        System.out.println("]");
                    }
                    break;

                case 3:
                    if (!isDataEntered) {
                        System.out.println("=> Chưa có dữ liệu thí sinh để tra cứu.");
                    } else {
                        if (!isSorted) {
                            // Tự sắp xếp trước khi Binary Search nếu cần.
                            for (int index = 1; index < candidateCount; index++) {
                                int keyId = idList[index];
                                double keyMath = scoresMatrix[index][0];
                                double keyPhysics = scoresMatrix[index][1];
                                double keyChemistry = scoresMatrix[index][2];
                                int position = index - 1;

                                while (position >= 0 && idList[position] > keyId) {
                                    idList[position + 1] = idList[position];
                                    scoresMatrix[position + 1][0] =
                                            scoresMatrix[position][0];
                                    scoresMatrix[position + 1][1] =
                                            scoresMatrix[position][1];
                                    scoresMatrix[position + 1][2] =
                                            scoresMatrix[position][2];
                                    position--;
                                }

                                idList[position + 1] = keyId;
                                scoresMatrix[position + 1][0] = keyMath;
                                scoresMatrix[position + 1][1] = keyPhysics;
                                scoresMatrix[position + 1][2] = keyChemistry;
                            }

                            isSorted = true;
                            System.out.println(
                                    "=> Hệ thống đã tự sắp xếp SBD trước khi tra cứu.");
                        }

                        System.out.print("Nhập SBD cần tra cứu: ");
                        int targetId = scanner.nextInt();
                        scanner.nextLine();

                        int left = 0;
                        int right = candidateCount - 1;
                        int foundIndex = -1;

                        while (left <= right) {
                            int mid = left + (right - left) / 2;

                            if (idList[mid] == targetId) {
                                foundIndex = mid;
                                break;
                            } else if (idList[mid] < targetId) {
                                left = mid + 1;
                            } else {
                                right = mid - 1;
                            }
                        }

                        if (foundIndex >= 0) {
                            double totalScore = scoresMatrix[foundIndex][0]
                                    + scoresMatrix[foundIndex][1]
                                    + scoresMatrix[foundIndex][2];
                            String resultStatus;

                            if (totalScore >= PASSING_SCORE) {
                                resultStatus = "ĐẠT CHUẨN";
                            } else {
                                resultStatus = "CHƯA ĐẠT";
                            }

                            System.out.println(
                                    "+=======================================================+");
                            System.out.printf(
                                    "| KẾT QUẢ TRA CỨU THÍ SINH SBD #%-22d |%n", targetId);
                            System.out.println(
                                    "+=======================================================+");
                            System.out.printf("| %-22s %-30d |%n",
                                    "Số báo danh:", idList[foundIndex]);
                            System.out.printf(Locale.US, "| %-22s %-30s |%n",
                                    "Điểm Toán:", String.format(Locale.US,
                                            "%.2f điểm", scoresMatrix[foundIndex][0]));
                            System.out.printf(Locale.US, "| %-22s %-30s |%n",
                                    "Điểm Vật lý:", String.format(Locale.US,
                                            "%.2f điểm", scoresMatrix[foundIndex][1]));
                            System.out.printf(Locale.US, "| %-22s %-30s |%n",
                                    "Điểm Hóa học:", String.format(Locale.US,
                                            "%.2f điểm", scoresMatrix[foundIndex][2]));
                            System.out.println(
                                    "|-------------------------------------------------------|");
                            System.out.printf(Locale.US, "| %-22s %-30s |%n",
                                    "TỔNG ĐIỂM XÉT TUYỂN:", String.format(Locale.US,
                                            "%.2f điểm (%s)", totalScore, resultStatus));
                            System.out.println(
                                    "+=======================================================+");
                        } else {
                            System.out.printf(
                                    "=> Không tìm thấy thí sinh có SBD #%d.%n", targetId);
                        }
                    }
                    break;

                case 4:
                    if (!isDataEntered) {
                        System.out.println("=> Chưa có dữ liệu để thống kê Thủ khoa.");
                    } else {
                        int topIndex = 0;
                        double topScore = scoresMatrix[0][0]
                                + scoresMatrix[0][1] + scoresMatrix[0][2];

                        for (int index = 1; index < candidateCount; index++) {
                            double totalScore = scoresMatrix[index][0]
                                    + scoresMatrix[index][1]
                                    + scoresMatrix[index][2];

                            if (totalScore > topScore) {
                                topScore = totalScore;
                                topIndex = index;
                            }
                        }

                        System.out.println(
                                "+=======================================================+");
                        System.out.println(
                                "|                 THÍ SINH THỦ KHOA                     |");
                        System.out.println(
                                "+=======================================================+");
                        System.out.printf("| %-22s %-30d |%n",
                                "Số báo danh:", idList[topIndex]);
                        System.out.printf(Locale.US, "| %-22s %-30s |%n",
                                "Tổng điểm:", String.format(Locale.US,
                                        "%.2f điểm", topScore));
                        System.out.println(
                                "+=======================================================+");
                    }
                    break;

                case 5:
                    System.out.println("=> Đã thoát hệ thống quản lý tuyển sinh.");
                    break;

                default:
                    System.out.println(
                            "=> Lựa chọn không hợp lệ. Vui lòng chọn từ 1 đến 5.");
                    break;
            }

            System.out.println();
        } while (choice != 5);

        scanner.close();
    }
}
