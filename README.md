# 🐦 Flappy Bird Java (Swing)

## 📌 Giới thiệu

Đây là project xây dựng game **Flappy Bird** bằng **Java Swing**.
Game mô phỏng lại gameplay cơ bản của Flappy Bird với cơ chế vật lý đơn giản, chướng ngại vật và tính điểm.

---

## 🎮 Tính năng

* 🐦 Điều khiển chim bay bằng phím **SPACE**
* 🌆 Background, bird, pipe sử dụng **image assets**
* 🚧 Ống (pipe) sinh ngẫu nhiên
* ⚡ Cơ chế trọng lực (gravity)
* 💥 Va chạm → Game Over
* 🔁 Restart game sau khi thua
* 🧮 Hiển thị điểm số

---

## 🧱 Công nghệ sử dụng

* Java (JDK 8+)
* Java Swing (GUI)
* AWT (Graphics)

---

## 📁 Cấu trúc project

```
FlappyBirdGame/
│
├── Main.java
├── GamePanel.java
├── Bird.java
├── Pipe.java
│
├── flappybird.png
├── flappybirdbg.png
├── toppipe.png
├── bottompipe.png
```

---

## ▶️ Cách chạy project

### 🔹 Cách 1: Terminal

1. Mở terminal tại thư mục project
2. Compile:

```
javac *.java
```

3. Run:

```
java main
```

---

### 🔹 Cách 2: IDE (IntelliJ / Eclipse)

* Import project
* Run file `main.java`

---

## 🎯 Điều khiển

| Phím             | Chức năng    |
| ---------------- | ------------ |
| SPACE            | Chim bay lên |
| SPACE (khi thua) | Chơi lại     |

---

## ⚙️ Gameplay mechanics

* Gravity làm chim rơi xuống liên tục
* Nhấn SPACE để tạo lực bay lên
* Pipe di chuyển từ phải sang trái
* Đi qua pipe → +2 điểm

---

## ❗ Lưu ý

* Đảm bảo các file ảnh nằm cùng thư mục với file `.java`
* Nếu ảnh không hiển thị, kiểm tra lại đường dẫn hoặc tên file

---

## 🚀 Hướng phát triển

* 🔊 Thêm âm thanh (wing, hit, score)
* 🎞️ Animation cho bird
* 🧠 Tăng độ khó theo thời gian
* 🎨 Chuyển sang JavaFX để UI đẹp hơn

---

## 👨‍💻 Tác giả

* Nguyễn Gia Lâm - 22520740

---
