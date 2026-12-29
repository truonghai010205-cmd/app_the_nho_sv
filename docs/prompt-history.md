# Lịch sử thiết kế Prompt — Ứng dụng FlashSV

> **Thông tin sinh viên thực hiện**
> - **Họ và tên:** Trương Văn Hải
> - **MSSV:** K235480106021
> - **Lớp:** K59KTP.K01
> - **Học phần:** Phát triển ứng dụng trên thiết bị di động (Android) - Mã TEE0419
> - **Công cụ AI:** Google AI Studio (mô hình Gemini)

---

## 1. Ý tưởng ban đầu

Thay vì xây dựng ứng dụng ghi chép thu chi thông thường, tôi chọn ý tưởng **FlashSV** (`com.hai.flashsv`) — ứng dụng **Thẻ ghi nhớ (Flashcard), Luyện trắc nghiệm (Quiz) & Đồng hồ tập trung Pomodoro** dành riêng cho sinh viên đại học ngành CNTT ôn thi hoàn toàn **ngoại tuyến (100% offline)**.

Mục tiêu sản phẩm:
- Giúp sinh viên học nhanh các môn chuyên ngành ngay trên điện thoại không cần mạng.
- Kết hợp 3 phương pháp học hiệu quả: **Active Recall** (lật thẻ ghi nhớ), **Kiểm tra nhanh** (trắc nghiệm tự sinh đáp án nhiễu) và **Pomodoro** (quản lý thời gian tập trung).
- Giao diện hiện đại, rõ ràng, dễ nhìn khi ôn bài cả ban ngày lẫn ban đêm.

---

## 2. Yêu cầu UI/UX & Kỹ thuật

### 2.1. Định hướng giao diện (UI/UX)
- **Hệ thống thiết kế:** Material 3 + Jetpack Compose, hỗ trợ đầy đủ **Light Mode & Dark Mode**.
- **Bảng màu chủ đạo:** Indigo (`#3949AB` / `#4F46E5`) + Royal Blue (`#1E40AF` / `#2563EB`) + điểm nhấn Amber (`#F59E0B` / `#D97706`).
- **Cấu trúc điều hướng:** 4 tab trên thanh điều hướng dưới (`NavigationBar`):
  1. **Bộ thẻ (Decks):** 4 bộ thẻ CNTT nạp sẵn bằng tiếng Việt (tổng 24 thẻ), thanh tiến độ `% đã thuộc`, thêm bộ thẻ / thêm thẻ mới bằng `ModalBottomSheet`, xóa bộ thẻ / thẻ có hộp thoại xác nhận.
  2. **Học tập (Flashcard & Quiz):** Chuyển đổi giữa **Flashcard** (hiệu ứng lật thẻ 3D bằng `animateFloatAsState` + `graphicsLayer`, đánh dấu *Chưa thuộc* / *Đã thuộc*) và **Quiz** (tự chọn đáp án nhiễu, theo dõi điểm & chuỗi đúng *Streak*, màn hình tổng kết cuối bài).
  3. **Pomodoro:** Vòng tròn đếm ngược vẽ bằng **Jetpack Compose `Canvas`**, 3 chế độ (Tập trung 25p / Nghỉ ngắn 5p / Nghỉ dài 15p), nút Bắt đầu / Tạm dừng / Đặt lại, lưu số phiên hoàn thành.
  4. **Tiến độ & Cài đặt (Stats & Settings):** Các thẻ thống kê học tập, biểu đồ cột `% đã thuộc` theo bộ thẻ vẽ bằng **Compose `Canvas`**, công tắc Dark Mode, nút khôi phục dữ liệu mẫu, nút xóa tiến độ học, và thẻ thông tin tác giả.

### 2.2. Ràng buộc kỹ thuật bắt buộc
- **Chạy 100% Offline:** Chỉ dùng `SharedPreferences` + `org.json` (`JSONObject`, `JSONArray`).
- **Tuyệt đối không dùng:** Room, KSP, KAPT, Hilt, Retrofit, Firebase, Google Fonts trực tuyến, quyền `INTERNET`, hoặc API key.
- **Bộ công cụ build cố định (chốt phiên bản để tránh lỗi Gradle):**
  - Kotlin: `2.0.21` (Compose Compiler plugin `org.jetbrains.kotlin.plugin.compose`)
  - Android Gradle Plugin (AGP): `8.7.3`
  - Gradle Wrapper: `8.10.2`
  - Jetpack Compose BOM: `2024.12.01`
  - `compileSdk = 35`, `targetSdk = 35`, `minSdk = 24`
  - Java / JVM target: `17`
- **Lưu ý cú pháp Gradle & Compose cần chốt rõ trong prompt:**
  - Plugin Kotlin Android phải viết đúng `id = "org.jetbrains.kotlin.android"`.
  - Dependency Activity Compose phải dùng alias dấu chấm `libs.androidx.activity.compose`.
  - Import đầy đủ `androidx.compose.ui.text.input.KeyboardType` (nếu có trường nhập liệu sử dụng `KeyboardType`).

---

## 3. Prompt nháp v1 (phiên bản ban đầu)

```text
Hãy viết cho tôi một ứng dụng Android bằng Kotlin và Jetpack Compose tên là FlashSV.
Ứng dụng gồm 4 màn hình:
- Bộ thẻ flashcard có sẵn các môn CNTT, cho phép thêm xóa thẻ.
- Học tập có lật thẻ và làm trắc nghiệm.
- Đồng hồ Pomodoro 25 phút.
- Cài đặt và thống kê có biểu đồ, dark mode và thông tin sinh viên Trương Văn Hải.
Lưu dữ liệu offline trên máy, không dùng internet.
```

---

## 4. Bảng cải tiến từ Prompt v1 sang Prompt cuối cùng

| Hạng mục | Prompt nháp v1 | Vấn đề thường gặp khi AI sinh code | Cải tiến trong Prompt cuối cùng |
|---|---|---|---|
| **Cấu hình Gradle & phiên bản** | Không ghi phiên bản | AI tự chọn phiên bản mới/cũ lệch nhau gây lỗi build | Chốt cứng Kotlin `2.0.21`, AGP `8.7.3`, Gradle `8.10.2`, Compose BOM `2024.12.01`, SDK `35`/`24`, Java `17` |
| **Cú pháp `libs.versions.toml` & plugin** | Không chỉ định | Hay sinh sai plugin id hoặc dấu gạch ngang thay vì dấu chấm | Ghi rõ bắt buộc `id = "org.jetbrains.kotlin.android"` và `libs.androidx.activity.compose` (dấu chấm) |
| **Import Compose** | Không nhắc | Thiếu `KeyboardType`, icon không tồn tại | Nhắc import đủ `KeyboardType` và khai báo rõ `material-icons-extended` từ Compose BOM |
| **Lưu trữ offline** | Chỉ nói "lưu offline" | AI dễ thêm Room + KSP hoặc Gson/Moshi làm nặng project | Chốt duy nhất `SharedPreferences` + `org.json`, cấm Room/KSP/KAPT/Hilt/Retrofit/INTERNET |
| **Thiết kế UI/UX** | Mô tả chung chung | Màu sắc đơn điệu, bố cục thiếu đồng nhất | Chốt rõ bảng màu Indigo / Royal Blue / Amber, Material 3, Light/Dark Mode |
| **Chi tiết 4 tab chức năng** | Gạch đầu dòng ngắn | Thiếu dữ liệu mẫu, thiếu animation lật thẻ, thiếu xác nhận xóa | Mô tả chi tiết 4 bộ thẻ CNTT (24 thẻ), animation lật thẻ 3D, logic Quiz tự chọn đáp án nhiễu + Streak, vòng đếm & biểu đồ cột vẽ bằng `Canvas` |
| **Thông tin tác giả** | Chỉ ghi tên | Thiếu MSSV, lớp, học phần | Ghi đầy đủ: `Trương Văn Hải`, `K235480106021`, `K59KTP.K01`, `Mã TEE0419` |

---

## 5. Prompt cuối cùng hoàn chỉnh (dùng dán vào Google AI Studio)

```text
Bạn là Senior Android Engineer chuyên Kotlin + Jetpack Compose + Material 3.
Hãy tạo TOÀN BỘ mã nguồn hoàn chỉnh, biên dịch được ngay cho ứng dụng Android 100% offline có tên **FlashSV** (package: `com.hai.flashsv`) — ứng dụng Thẻ ghi nhớ Flashcard, Luyện trắc nghiệm (Quiz) & Đồng hồ tập trung Pomodoro dành cho sinh viên đại học ngành CNTT ôn thi.

### 1. Thông tin tác giả (hiển thị trong màn hình Cài đặt & Tiến độ)
- Họ và tên: Trương Văn Hải
- MSSV: K235480106021
- Lớp: K59KTP.K01
- Học phần: Phát triển ứng dụng trên thiết bị di động (Android) - Mã TEE0419

### 2. Ràng buộc kỹ thuật BẮT BUỘC (chốt phiên bản để build không lỗi)
- Kotlin: `2.0.21`
- Android Gradle Plugin (AGP): `8.7.3`
- Gradle Wrapper: `8.10.2`
- Compose BOM: `2024.12.01`
- `compileSdk = 35`, `targetSdk = 35`, `minSdk = 24`
- Java / JVM target: `17`
- Compose Compiler plugin: `org.jetbrains.kotlin.plugin.compose` phiên bản `2.0.21`
- Lưu ý cú pháp Gradle Kotlin DSL & Version Catalog:
  - Trong `gradle/libs.versions.toml`, khai báo plugin Kotlin Android đúng `id = "org.jetbrains.kotlin.android"` (KHÔNG viết sai id).
  - Trong `app/build.gradle.kts`, gọi đúng alias có dấu chấm: `implementation(libs.androidx.activity.compose)`.
  - Dùng `androidx.compose.material:material-icons-extended` (lấy phiên bản qua Compose BOM) để đầy đủ icon.
  - Nếu bất kỳ `OutlinedTextField` nào dùng `KeyboardType`, bắt buộc import đầy đủ `androidx.compose.ui.text.input.KeyboardType` và `androidx.compose.foundation.text.KeyboardOptions`.
- Lưu trữ dữ liệu **100% OFFLINE**:
  - Chỉ dùng `SharedPreferences` + `org.json` (`JSONObject`, `JSONArray`).
  - TUYỆT ĐỐI KHÔNG dùng: Room, KSP, KAPT, Hilt, Dagger, Retrofit, OkHttp, Gson, Moshi, Firebase, Google Fonts online, API key.
  - `AndroidManifest.xml` TUYỆT ĐỐI KHÔNG khai báo quyền `android.permission.INTERNET`.

### 3. Phong cách UI/UX (Material 3)
- Bảng màu chủ đạo (hiện đại, rõ ràng, khác biệt):
  - Primary: **Indigo** (`#3949AB` / `#4F46E5`)
  - Secondary: **Royal Blue** (`#1E40AF` / `#2563EB`)
  - Tertiary / Accent: **Amber** (`#F59E0B` / `#D97706`)
- Hỗ trợ đầy đủ **Light Mode** và **Dark Mode** (chuyển đổi trực tiếp trong app và lưu trạng thái vào `SharedPreferences`).
- Toàn bộ giao diện bằng **tiếng Việt tự nhiên**, bo góc mềm mại, card có độ nổi rõ, khoảng cách thoáng, chữ dễ đọc.

### 4. Cấu trúc 4 tab thanh điều hướng dưới (`NavigationBar`)
1. **Bộ thẻ (Decks)**
   - Nạp sẵn 4 bộ thẻ CNTT bằng tiếng Việt (tổng 24 thẻ):
     1. *Lập trình Android* (6 thẻ: Activity, Compose, State, Intent, SharedPreferences, Lifecycle)
     2. *Cấu trúc dữ liệu* (6 thẻ: Stack, Queue, HashMap, Binary Search, Big-O, LinkedList)
     3. *Tiếng Anh CNTT* (6 thẻ: Repository, Deployment, Refactoring, Debugging, Latency, Scalability)
     4. *Cơ sở dữ liệu* (6 thẻ: Primary Key, Foreign Key, Index, Transaction, Normalization, JOIN)
   - Mỗi bộ thẻ hiển thị: tên, mô tả ngắn, biểu tượng/màu điểm nhấn, số thẻ đã thuộc / tổng số thẻ, thanh tiến độ `LinearProgressIndicator` (`% đã thuộc`).
   - Nút thêm (`FloatingActionButton` hoặc nút trong thanh trên) mở **`ModalBottomSheet`** cho phép:
     - Tạo **Bộ thẻ mới** (tên, mô tả).
     - Thêm **Thẻ mới** vào bộ thẻ bất kỳ (chọn bộ thẻ, nhập câu hỏi, đáp án).
   - Cho phép xem danh sách thẻ trong bộ thẻ, xóa từng thẻ hoặc xóa bộ thẻ (có `AlertDialog` xác nhận).
   - Chạm vào một bộ thẻ sẽ chọn bộ đó và chuyển sang tab **Học tập**.

2. **Học tập (Flashcard & Quiz)**
   - Bộ chọn bộ thẻ nhanh ở đầu màn hình (dropdown / chips cuộn ngang).
   - Bộ chuyển chế độ: **Flashcard** và **Trắc nghiệm (Quiz)**.
   - **Chế độ Flashcard:**
     - Hiệu ứng lật thẻ 3D mượt bằng `animateFloatAsState` + `graphicsLayer { rotationY = ...; cameraDistance = 12f * density }`.
     - Chạm vào thẻ để lật Câu hỏi ↔ Đáp án.
     - Hiển thị chỉ số thẻ hiện tại (ví dụ: `2 / 6`), trạng thái *Đã thuộc* / *Chưa thuộc*.
     - Các nút: **Trước**, **Chưa thuộc**, **Đã thuộc**, **Sau**. Đánh dấu xong tự động lưu vào `SharedPreferences` và cập nhật `%`.
   - **Chế độ Trắc nghiệm (Quiz):**
     - Tự động chọn 3 đáp án nhiễu ngẫu nhiên từ các thẻ khác trong cùng bộ (hoặc lấy thêm từ các bộ khác nếu bộ hiện tại ít hơn 4 thẻ) để tạo 4 lựa chọn A/B/C/D.
     - Hiển thị thanh tiến độ câu hỏi, điểm số hiện tại, chuỗi trả lời đúng liên tiếp (**Streak**).
     - Chọn đáp án xong đổi màu ngay (xanh lá khi đúng, đỏ khi sai + chỉ rõ đáp án đúng) và hiện nút **Câu tiếp theo**.
     - Khi hết câu hỏi, hiển thị màn hình **Tổng kết** (điểm số, tỷ lệ %, chuỗi đúng cao nhất, nút **Làm lại** và **Quay lại Flashcard**), đồng thời lưu `quizzesTaken` và `bestScore` vào `SharedPreferences`.

3. **Pomodoro**
   - Đồng hồ đếm ngược trực quan với **vòng tròn tiến độ vẽ bằng Jetpack Compose `Canvas`** (`drawArc` nền + `drawArc` tiến độ bo đầu `StrokeCap.Round`), hiển thị thời gian `MM:SS` lớn ở giữa vòng.
   - 3 chế độ preset: **Tập trung (25p)**, **Nghỉ ngắn (5p)**, **Nghỉ dài (15p)**.
   - Điều khiển: **Bắt đầu / Tạm dừng**, **Đặt lại**.
   - Đếm và lưu cục bộ số phiên Tập trung đã hoàn thành (`completedPomodoros`).
   - Có thêm nút nhỏ "+1 phiên demo" hoặc nút bỏ qua khi kiểm thử để giảng viên dễ demo tính năng lưu thống kê mà không phải chờ hết 25 phút.

4. **Tiến độ & Cài đặt (Stats & Settings)**
   - Khối thống kê tổng quan dạng lưới thẻ:
     - **Thẻ đã thuộc** (`mastered / total`)
     - **Bài Quiz đã làm** (`quizzesTaken`)
     - **Điểm Quiz cao nhất** (`bestScore%`)
     - **Phiên Pomodoro** (`completedPomodoros`)
   - **Biểu đồ cột (Bar Chart)** vẽ bằng **Jetpack Compose `Canvas`** hiển thị `% đã thuộc` của từng bộ thẻ kèm nhãn tên ngắn gọn và giá trị `%`.
   - Cài đặt:
     - Công tắc **Chế độ tối (Dark Mode)**.
     - Nút **Khôi phục dữ liệu mẫu** (nạp lại 4 bộ thẻ mặc định, có `AlertDialog` xác nhận).
     - Nút **Xóa tiến độ học** (đặt lại trạng thái chưa thuộc, số bài quiz, điểm cao nhất, số phiên Pomodoro; có `AlertDialog` xác nhận).
   - **Thẻ thông tin tác giả** rõ ràng, nổi bật:
     - Trương Văn Hải
     - MSSV: K235480106021
     - Lớp: K59KTP.K01
     - Phát triển ứng dụng trên thiết bị di động (Android) - Mã TEE0419

### 5. Yêu cầu định dạng đầu ra
Hãy xuất ĐẦY ĐỦ nội dung từng file, không viết `// ...` hay bỏ sót bất kỳ file nào, theo cấu trúc rõ ràng:
1. `settings.gradle.kts`
2. `build.gradle.kts` (root)
3. `gradle/libs.versions.toml`
4. `gradle/wrapper/gradle-wrapper.properties`
5. `app/build.gradle.kts`
6. `app/src/main/AndroidManifest.xml`
7. `app/src/main/res/values/strings.xml`
8. `app/src/main/res/values/themes.xml`
9. Mã nguồn Kotlin trong `app/src/main/java/com/hai/flashsv/`:
   - `model/Models.kt`
   - `data/FlashRepository.kt` (chứa dữ liệu mẫu 4 bộ 24 thẻ + lưu/đọc `SharedPreferences` bằng `org.json`)
   - `ui/theme/Color.kt`, `ui/theme/Theme.kt`
   - `ui/components/CommonComponents.kt` (vòng Pomodoro Canvas, biểu đồ cột Canvas, modal bottom sheet thêm bộ thẻ / thêm thẻ)
   - `ui/screens/DecksScreen.kt`
   - `ui/screens/StudyScreen.kt`
   - `ui/screens/PomodoroScreen.kt`
   - `ui/screens/StatsSettingsScreen.kt`
   - `MainActivity.kt`
```

---

## 6. Tổng kết kết quả sinh mã từ Google AI Studio

| Thông số | Kết quả thực tế |
|---|---|
| **Mô hình AI** | Gemini Hydrogen (`Thinking High`, `Grounding OFF`) |
| **Tổng số token đầu vào (prompt)** | `2,340 tokens` |
| **Tổng số token sinh mã** | `33,685 tokens` |
| **Thời gian phản hồi** | `2m 01s` |
| **Số file mã nguồn & cấu hình xuất ra** | **18 / 18 file đầy đủ** (0 placeholder `// ...`, 0 lỗi chính tả Gradle/alias) |
| **File lưu phản hồi thô** | [`aistudio-raw-output.md`](./aistudio-raw-output.md) |

### Ảnh chụp màn hình quá trình dùng Google AI Studio
- `images/01-aistudio-trang-chu.png` — Giao diện trang chủ Google AI Studio.
- `images/02-aistudio-nhap-prompt.png` — Nhập prompt hoàn chỉnh cho FlashSV (`2,340 tokens`, Grounding OFF).
- `images/03-aistudio-sinh-code.png` — AI Studio đang sinh mã nguồn Kotlin/Jetpack Compose.
- `images/04-aistudio-code-main.png` — Kết quả mã nguồn sinh ra từ Google AI Studio.

> Tiếp theo: `hai-android` tích hợp toàn bộ 18 file vào dự án Android Studio, bổ sung icon launcher, Gradle Wrapper, unit test và chạy kiểm thử build + chụp ảnh máy ảo `Pixel_6_API_35`.
