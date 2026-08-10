# 🖥️ Lab 03 - Phát Triển Ứng Dụng Desktop Trong Java SE (Java Swing)

> **Học phần:** Công nghệ Java (IT3242)  
> **Trường:** Đại học Công nghệ Đông Á (EAUT)  
> **Sinh viên thực hiện:** Lê Minh Quân (MSSV: 20233202)  

---

## 📌 Giới Thiệu Dự Án

Dự án **`lab03-java-swing`** được xây dựng theo chương trình học Chương 2 của học phần **Công nghệ Java**. Mục tiêu trọng tâm là nắm vững kỹ thuật lập trình giao diện đồ họa Desktop (GUI) bằng thư viện **Java Swing**, quản lý dự án với **Apache Maven**, thiết kế bố cục linh hoạt, xử lý sự kiện người dùng (Event Handling), và đảm bảo an toàn đa luồng trên **Event Dispatch Thread (EDT)**.

---

## 🚀 Công Nghệ Sử Dụng

* **Ngôn ngữ:** Java SE 21 / 17
* **Thư viện GUI:** Java Swing (`JFrame`, `JPanel`, `JTable`, `JScrollPane`, `JComboBox`, `JPasswordField`, `JOptionPane`,...)
* **Quản lý dự án:** Apache Maven 3.x
* **Plugins:** `exec-maven-plugin` (thực thi bài tập qua dòng lệnh), `maven-jar-plugin` (đóng gói JAR)
* **IDE / Editor:** Antigravity / Visual Studio Code / IntelliJ IDEA

---

## 📂 Cấu Trúc Dự Án

Dưới đây là sơ đồ cấu trúc thư mục của dự án:

```text
lab03-java-swing/
├── pom.xml
├── .gitignore
├── README.md
└── src/
    └── main/
        └── java/
            └── vn/
                └── edu/
                    └── eaut/
                        └── lab3/
                            ├── Bai01HelloSwing.java
                            ├── Bai02TongHaiSo.java
                            ├── Bai03PhuongTrinhBacNhat.java
                            ├── Bai04TamGiacSwing.java
                            ├── Bai05FibonacciSwing.java
                            ├── Bai06LoginForm.java
                            ├── Bai07MayTinhMini.java
                            ├── Student.java
                            └── Bai08QuanLySinhVien.java
```

* **Cấu hình Maven:** [pom.xml](file:///e:/JAVA/lab03-java-swing/pom.xml)
* **Tài liệu dự án:** [README.md](file:///e:/JAVA/lab03-java-swing/README.md)
* **Các file nguồn Java:**
  * [Bai01HelloSwing.java](file:///e:/JAVA/lab03-java-swing/src/main/java/vn/edu/eaut/lab3/Bai01HelloSwing.java)
  * [Bai02TongHaiSo.java](file:///e:/JAVA/lab03-java-swing/src/main/java/vn/edu/eaut/lab3/Bai02TongHaiSo.java)
  * [Bai03PhuongTrinhBacNhat.java](file:///e:/JAVA/lab03-java-swing/src/main/java/vn/edu/eaut/lab3/Bai03PhuongTrinhBacNhat.java)
  * [Bai04TamGiacSwing.java](file:///e:/JAVA/lab03-java-swing/src/main/java/vn/edu/eaut/lab3/Bai04TamGiacSwing.java)
  * [Bai05FibonacciSwing.java](file:///e:/JAVA/lab03-java-swing/src/main/java/vn/edu/eaut/lab3/Bai05FibonacciSwing.java)
  * [Bai06LoginForm.java](file:///e:/JAVA/lab03-java-swing/src/main/java/vn/edu/eaut/lab3/Bai06LoginForm.java)
  * [Bai07MayTinhMini.java](file:///e:/JAVA/lab03-java-swing/src/main/java/vn/edu/eaut/lab3/Bai07MayTinhMini.java)
  * [Student.java](file:///e:/JAVA/lab03-java-swing/src/main/java/vn/edu/eaut/lab3/Student.java)
  * [Bai08QuanLySinhVien.java](file:///e:/JAVA/lab03-java-swing/src/main/java/vn/edu/eaut/lab3/Bai08QuanLySinhVien.java)

---

## 📋 Danh Sách 8 Bài Tập Thực Hành

| Bài | Tên Bài Tập | Các Component & Kỹ Thuật Trọng Tâm |
| :--- | :--- | :--- |
| **Bài 1** | Chào người dùng | `JTextField`, `JButton`, `JOptionPane`, `FlowLayout` |
| **Bài 2** | Tính tổng hai số | `GridLayout`, bẫy ngoại lệ `NumberFormatException`, nút Làm mới form |
| **Bài 3** | Giải phương trình $ax + b = 0$ | `BorderLayout`, `GridLayout`, xử lý 3 trường hợp nghiệm, so sánh hằng số `EPS` |
| **Bài 4** | Kiểm tra & Phân loại tam giác | Phân loại tam giác (đều, cân, vuông, vuông cân, thường), kiểm tra bất đẳng thức tam giác |
| **Bài 5** | Dãy Fibonacci | `JTextArea`, `JScrollPane`, giới hạn $n \le 92$ chống tràn số `long` |
| **Bài 6** | Form Đăng nhập cơ bản | `JPasswordField`, `JComboBox`, `JCheckBox` (công tắc ẩn/hiện mật khẩu) |
| **Bài 7** | Máy tính Mini | Phép toán $+,-,*,/$, bẫy lỗi chia cho 0, lưu lịch sử phép tính trong `JTextArea` |
| **Bài 8** | Quản lý Sinh viên | Mô hình MVC đơn giản sử dụng class [Student](file:///e:/JAVA/lab03-java-swing/src/main/java/vn/edu/eaut/lab3/Student.java), `JTable`, `DefaultTableModel`, tự động phân loại học lực |

---

## 🛠️ Cài Đặt & Hướng Dẫn Chạy

### 1. Yêu cầu môi trường
Đảm bảo máy tính đã được cài đặt và cấu hình JDK ($\ge 17$) cùng Apache Maven:
```bash
java -version
javac -version
mvn -version
```

### 2. Clone Repository
```bash
git clone https://github.com/quanquan05/lab03-java-swing.git
cd lab03-java-swing
```

### 3. Biên dịch dự án
```bash
mvn clean compile
```

### 4. Chạy từng bài tập bằng Maven Exec Plugin
Bạn có thể khởi chạy bất kỳ bài tập nào trực tiếp từ Terminal thông qua câu lệnh `mvn exec:java`:

```bash
# Bài 1: Chào người dùng
mvn exec:java -Dexec.mainClass="vn.edu.eaut.lab3.Bai01HelloSwing"

# Bài 2: Tính tổng hai số
mvn exec:java -Dexec.mainClass="vn.edu.eaut.lab3.Bai02TongHaiSo"

# Bài 3: Giải phương trình ax + b = 0
mvn exec:java -Dexec.mainClass="vn.edu.eaut.lab3.Bai03PhuongTrinhBacNhat"

# Bài 4: Kiểm tra tam giác
mvn exec:java -Dexec.mainClass="vn.edu.eaut.lab3.Bai04TamGiacSwing"

# Bài 5: Dãy Fibonacci
mvn exec:java -Dexec.mainClass="vn.edu.eaut.lab3.Bai05FibonacciSwing"

# Bài 6: Form Đăng nhập
mvn exec:java -Dexec.mainClass="vn.edu.eaut.lab3.Bai06LoginForm"

# Bài 7: Máy tính Mini
mvn exec:java -Dexec.mainClass="vn.edu.eaut.lab3.Bai07MayTinhMini"

# Bài 8: Quản lý Sinh viên (JTable)
mvn exec:java -Dexec.mainClass="vn.edu.eaut.lab3.Bai08QuanLySinhVien"
```

### 5. Đóng gói và chạy file Executable JAR
```bash
# Đóng gói dự án
mvn clean package

# Chạy file JAR đã đóng gói
java -jar target/lab03-java-swing-1.0-SNAPSHOT.jar
```

---

## 💡 Các Nguyên Lý Lập Trình Nổi Bật

* **An toàn đa luồng giao diện (EDT):** Tất cả các cửa sổ Swing đều khởi chạy thông qua `SwingUtilities.invokeLater(...)` để đảm bảo không bị xung đột luồng giao diện.
* **Layout Manager linh hoạt:** Kết hợp `BorderLayout`, `GridLayout`, `FlowLayout` giúp giao diện tự động co dãn chuẩn mực trên nhiều độ phân giải màn hình khác nhau, tuyệt đối không dùng null layout.
* **Quản lý dữ liệu JTable với Model:** Thao tác dữ liệu bảng (Thêm/Sửa/Xóa) được quản lý tách biệt thông qua `DefaultTableModel` trong [Bai08QuanLySinhVien.java](file:///e:/JAVA/lab03-java-swing/src/main/java/vn/edu/eaut/lab3/Bai08QuanLySinhVien.java).
* **Bắt lỗi & Bảo vệ ứng dụng:** Sử dụng khối `try-catch` bắt ngoại lệ `NumberFormatException` và hiển thị thông báo qua `JOptionPane` giúp ứng dụng vận hành mượt mà, không bị dừng đột ngột khi người dùng nhập sai dữ liệu.

---

## 👨‍💻 Tác Giả

* **Họ và tên:** Lê Minh Quân  
* **Mã sinh viên:** 20233202  
* **Lớp / Học phần:** Công nghệ Java (IT3242) - Đại học Công nghệ Đông Á (EAUT)  
* **GitHub:** [@quanquan05](https://github.com/quanquan05)  