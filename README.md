<!-- Họ và tên: Trương Văn Hải | MSSV: K235480106021 | Lớp: K59KTP.K01 -->
# ThẻNhớSV — Thẻ ghi nhớ Flashcard, Trắc nghiệm & Pomodoro cho Sinh viên

Ứng dụng Android **100% offline** được xây dựng bằng **Kotlin + Jetpack Compose + Material 3**, hỗ trợ sinh viên đại học ngành CNTT ôn thi hiệu quả với 3 phương pháp học tích cực: **lật thẻ ghi nhớ (Active Recall)**, **luyện trắc nghiệm (Quiz)** và **đồng hồ tập trung Pomodoro**.

Dự án được thực hiện trong khuôn khổ **Bài tập số 2: Vibe coding ứng dụng Android với AI Studio**.

---

## Thông tin tác giả

| Mục | Thông tin |
|---|---|
| **Họ và tên** | Trương Văn Hải |
| **MSSV** | `K235480106021` |
| **Lớp** | `K59KTP.K01` |
| **Học phần** | Phát triển ứng dụng trên thiết bị di động (Android) — Mã `TEE0419` |
| **Package / App ID** | `com.hai.flashsv` |

---

## Ý tưởng & Tính năng nổi bật

- **100% Offline, không cần Internet:** Toàn bộ dữ liệu được lưu cục bộ bằng `SharedPreferences` + `org.json`. Không sử dụng Room, KSP, KAPT, Hilt, Retrofit, Firebase hay quyền `android.permission.INTERNET`.
- **Chủ đề Material 3 hiện đại:** Tông màu **Indigo / Royal Blue / Amber**, hỗ trợ **Light Mode** và **Dark Mode** chuyển đổi trực tiếp ngay trong ứng dụng.
- **4 tab chức năng rõ ràng trên thanh điều hướng dưới (`NavigationBar`):**
  1. **Bộ thẻ (`Decks`):** Nạp sẵn **4 bộ thẻ CNTT** bằng tiếng Việt (tổng **24 thẻ**): *Lập trình Android*, *Cấu trúc dữ liệu*, *Tiếng Anh CNTT*, *Cơ sở dữ liệu*. Hiển thị thanh tiến độ `% đã thuộc`, hỗ trợ thêm bộ thẻ/thẻ mới qua `ModalBottomSheet`, xem danh sách thẻ và xóa có hộp thoại xác nhận `AlertDialog`.
  2. **Học tập (`Flashcard & Quiz`):**
     - **Flashcard:** Hiệu ứng lật thẻ 3D mượt bằng `animateFloatAsState` + `graphicsLayer`, đánh dấu *Chưa thuộc* / *Đã thuộc*, tự động lưu tiến độ.
     - **Trắc nghiệm (Quiz):** Tự động tạo 4 lựa chọn A/B/C/D với đáp án nhiễu ngẫu nhiên, đổi màu xanh/đỏ ngay khi chọn, theo dõi điểm số và chuỗi đúng liên tiếp (*Streak*), lưu thống kê số bài làm và điểm cao nhất.
  3. **Pomodoro:** Đồng hồ đếm ngược vẽ bằng **Jetpack Compose `Canvas`**, 3 chế độ (**Tập trung 25p**, **Nghỉ ngắn 5p**, **Nghỉ dài 15p**), nút **Bắt đầu / Tạm dừng / Đặt lại**, lưu số phiên tập trung hoàn thành và có nút `+1 phiên demo` để thuận tiện kiểm thử.
  4. **Tiến độ & Cài đặt (`Stats & Settings`):** Lưới chỉ số 2x2 (*Thẻ đã thuộc*, *Bài Quiz đã làm*, *Điểm Quiz cao nhất*, *Phiên Pomodoro*), **biểu đồ cột Canvas** theo từng bộ thẻ, công tắc **Dark Mode**, khôi phục dữ liệu mẫu, xóa tiến độ học và thẻ thông tin tác giả.

---

## Xem trước giao diện (ảnh thật từ máy ảo `Pixel_6_API_35`)

| Bộ thẻ (Trang chủ) | Lật thẻ Flashcard 3D | Trắc nghiệm (Quiz) |
| :---: | :---: | :---: |
| <img src="images/06-android-app-trang-chu.png" width="220" alt="Màn hình Bộ thẻ"> | <img src="images/07-android-flashcard-lat-the.png" width="220" alt="Màn hình Flashcard lật thẻ"> | <img src="images/08-android-trac-nghiem.png" width="220" alt="Màn hình Trắc nghiệm Quiz"> |

| Đồng hồ Pomodoro (Canvas) | Thống kê & Biểu đồ cột | Cài đặt & Tác giả | Chế độ tối (Dark Mode) |
| :---: | :---: | :---: | :---: |
| <img src="images/09-android-pomodoro-timer.png" width="170" alt="Màn hình Pomodoro"> | <img src="images/10-android-thong-ke-hoc-tap.png" width="170" alt="Màn hình Thống kê học tập"> | <img src="images/11-android-cai-dat-tac-gia.png" width="170" alt="Màn hình Cài đặt và Tác giả"> | <img src="images/12-android-dark-mode.png" width="170" alt="Chế độ tối Dark Mode"> |

---

## Công nghệ sử dụng

| Thành phần | Phiên bản / Chi tiết |
|---|---|
| Ngôn ngữ | Kotlin `2.0.21` |
| Giao diện | Jetpack Compose + Material 3 (Compose BOM `2024.12.01`) |
| Icon | `material-icons-extended` + Adaptive Vector Launcher Icon |
| Đồ họa tùy chỉnh | Jetpack Compose `Canvas` (vòng đếm Pomodoro & biểu đồ cột tiến độ) |
| Build system | Android Gradle Plugin `8.7.3`, Gradle Wrapper `8.10.2`, JDK `17` |
| Android SDK | `minSdk = 24`, `compileSdk = 35`, `targetSdk = 35` |
| Lưu trữ dữ liệu | `SharedPreferences` + `org.json` (100% offline) |
| Kiểm thử đơn vị | JUnit `4.13.2` (`6/6 PASS`) |
| CI/CD | GitHub Actions (`.github/workflows/android-build.yml`) |

---

## Cấu trúc thư mục dự án

```text
bai-tap-2-truong-van-hai/
├── .github/workflows/
│   └── android-build.yml                  # CI tự động chạy test & build APK trên GitHub Actions
├── app/
│   ├── build.gradle.kts
│   ├── proguard-rules.pro
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml        # Không khai báo quyền INTERNET
│       │   ├── java/com/hai/flashsv/
│       │   │   ├── MainActivity.kt
│       │   │   ├── model/Models.kt
│       │   │   ├── data/FlashRepository.kt
│       │   │   └── ui/
│       │   │       ├── theme/Color.kt
│       │   │       ├── theme/Theme.kt
│       │   │       ├── components/CommonComponents.kt
│       │   │       └── screens/
│       │   │           ├── DecksScreen.kt
│       │   │           ├── StudyScreen.kt
│       │   │           ├── PomodoroScreen.kt
│       │   │           └── StatsSettingsScreen.kt
│       │   └── res/
│       │       ├── drawable/              # Adaptive icon foreground & background
│       │       ├── mipmap-anydpi-v26/     # ic_launcher.xml, ic_launcher_round.xml
│       │       └── values/                # strings.xml, themes.xml
│       └── test/java/com/hai/flashsv/
│           └── FlashSvLogicTest.kt        # 6 bài kiểm thử logic (100% PASS)
├── docs/
│   ├── prompt-history.md                  # Ý tưởng, prompt nháp v1, bảng cải tiến & prompt cuối
│   └── aistudio-raw-output.md             # Phản hồi nguyên bản 18 file từ Google AI Studio
├── images/                                # 12 ảnh chụp màn hình thật minh họa quá trình làm bài
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/
│       ├── gradle-wrapper.jar
│       └── gradle-wrapper.properties
├── build.gradle.kts
├── gradle.properties
├── settings.gradle.kts
├── gradlew
├── gradlew.bat
├── .gitignore
├── README.md
└── nhatky.md                              # Nhật ký thực hiện chi tiết từng bước
```

---

## Hướng dẫn mở, build và chạy thử

### 1. Mở bằng Android Studio
1. Mở **Android Studio**, chọn **Open** và trỏ tới thư mục dự án.
2. Đợi Gradle tự đồng bộ (yêu cầu **JDK 17** và Android SDK **API 35**).
3. Nhấn **Run ▶** để chạy trên máy ảo (**Android Emulator**) hoặc điện thoại Android thật.

### 2. Build & chạy Unit Test bằng dòng lệnh (PowerShell / Windows)
Các lệnh sau dùng để kiểm tra test đơn vị và biên dịch file cài đặt APK (không cần chạy nếu chỉ xem mã nguồn trên GitHub):

```powershell
# Chạy kiểm thử đơn vị và biên dịch bản debug APK
.\gradlew.bat testDebugUnitTest assembleDebug --no-daemon
```

Kết quả build đã xác nhận trên máy cục bộ:
- Trạng thái: **`BUILD SUCCESSFUL in 1m 21s`** (`41 actionable tasks: 17 executed, 24 up-to-date`)
- Unit test (`FlashSvLogicTest`): **`6 tests | 6 passed | 0 failed | 0 errors`**
- File APK sinh ra: `app/build/outputs/apk/debug/app-debug.apk` (**`16,533,410 bytes` / `15.77 MB`**)

### 3. Chạy trên giả lập LDPlayer hoặc điện thoại Android thật
- **Điện thoại thật:** Bật *Tùy chọn nhà phát triển* → bật **USB debugging** → cắm cáp USB → chọn thiết bị trong Android Studio rồi nhấn **Run ▶** (hoặc chép file `app-debug.apk` vào máy để cài trực tiếp).
- **LDPlayer / trình giả lập Android khác:** Khởi động giả lập, kéo thả file `app-debug.apk` vào cửa sổ giả lập để cài đặt và mở ứng dụng **ThẻNhớSV**.

### 4. Build tự động bằng GitHub Actions
Sau khi đẩy mã nguồn lên nhánh `main` của GitHub, workflow [`.github/workflows/android-build.yml`](.github/workflows/android-build.yml) (**`ThẻNhớSV Android CI`**) sẽ tự động cài đặt JDK 17, chạy `testDebugUnitTest assembleDebug` và tải lên artifact **`TheNhoSV-debug-apk`** trong tab **Actions**.

---

## Nhật ký thực hiện & Tài liệu liên quan

- **Nhật ký chi tiết từng bước (kèm 12 ảnh thật):** [`nhatky.md`](nhatky.md)
- **Lịch sử xây dựng & tinh chỉnh Prompt:** [`docs/prompt-history.md`](docs/prompt-history.md)
- **Đầu ra gốc từ Google AI Studio (18 file):** [`docs/aistudio-raw-output.md`](docs/aistudio-raw-output.md)
