<!-- Họ và tên: Trương Văn Hải | MSSV: K235480106021 | Lớp: K59KTP.K01 -->
# Nhật ký thực hiện — Bài tập số 2: Vibe coding ứng dụng Android với AI Studio

> **Thông tin sinh viên**
> - **Họ và tên:** Trương Văn Hải
> - **MSSV:** `K235480106021`
> - **Lớp:** `K59KTP.K01`
> - **Học phần:** Phát triển ứng dụng trên thiết bị di động (Android) — Mã `TEE0419`
> - **Tên sản phẩm:** **ThẻNhớSV** (`com.hai.flashsv`) — Ứng dụng Thẻ ghi nhớ Flashcard, Luyện trắc nghiệm (Quiz) & Đồng hồ tập trung Pomodoro (100% offline)

---

## Mục lục
1. [Bước 1. Xây dựng ý tưởng và tinh chỉnh prompt](#bước-1-xây-dựng-ý-tưởng-và-tinh-chỉnh-prompt)
2. [Bước 2. Sinh mã nguồn bằng Google AI Studio & chuẩn bị đẩy lên GitHub](#bước-2-sinh-mã-nguồn-bằng-google-ai-studio--chuẩn-bị-đẩy-lên-github)
3. [Bước 3. Tích hợp dự án, kiểm thử đơn vị và biên dịch APK](#bước-3-tích-hợp-dự-án-kiểm-thử-đơn-vị-và-biên-dịch-apk)
4. [Bước 4. Chạy thử ứng dụng trên máy ảo Android (`Pixel_6_API_35`)](#bước-4-chạy-thử-ứng-dụng-trên-máy-ảo-android-pixel_6_api_35)
5. [Tổng kết & Checklist trước khi nộp bài](#tổng-kết--checklist-trước-khi-nộp-bài)

---

## Bước 1. Xây dựng ý tưởng và tinh chỉnh prompt

### 1.1. Ý tưởng ban đầu
Tôi muốn làm một ứng dụng thực tế giúp sinh viên CNTT ôn thi ngay trên điện thoại **không cần mạng Internet**. Ý tưởng **ThẻNhớSV** kết hợp 3 công cụ học tập trong một ứng dụng duy nhất:
- **Bộ thẻ Flashcard** có sẵn 4 môn học CNTT (24 thẻ tiếng Việt), hỗ trợ thêm/xóa thẻ tùy chỉnh.
- **Chế độ học tập** gồm lật thẻ 3D (*Active Recall*) và làm trắc nghiệm (*Quiz*) tự sinh đáp án nhiễu.
- **Đồng hồ tập trung Pomodoro** kèm thống kê tiến độ và biểu đồ cột trực quan.

### 1.2. Quá trình tinh chỉnh từ Prompt nháp v1 sang Prompt cuối cùng
So với bản nháp v1 mô tả ngắn gọn, prompt cuối cùng đã được bổ sung chặt chẽ để Google AI Studio sinh mã biên dịch ngay từ lần đầu:
- Chốt cứng phiên bản: **Kotlin `2.0.21`**, **AGP `8.7.3`**, **Gradle `8.10.2`**, **Compose BOM `2024.12.01`**, `compileSdk`/`targetSdk = 35`, `minSdk = 24`, Java `17`.
- Chỉ định rõ cú pháp Gradle Version Catalog (`id = "org.jetbrains.kotlin.android"`, `libs.androidx.activity.compose`) và yêu cầu import đầy đủ `KeyboardType`, `material-icons-extended`.
- Khóa kiến trúc **100% offline** bằng `SharedPreferences` + `org.json`, cấm Room/KSP/KAPT/Hilt/Retrofit/Firebase và cấm quyền `INTERNET`.
- Mô tả rõ bảng màu **Indigo / Royal Blue / Amber**, hiệu ứng lật thẻ 3D, logic Quiz + Streak, vòng Pomodoro & biểu đồ cột vẽ bằng **Jetpack Compose `Canvas`**, cùng thẻ thông tin tác giả.

Toàn bộ prompt nháp v1, bảng cải tiến và prompt cuối cùng được lưu tại [`docs/prompt-history.md`](docs/prompt-history.md).

Mở giao diện **Google AI Studio** để chuẩn bị nhập prompt:

<img src="images/01-aistudio-trang-chu.png" width="700" alt="Giao diện trang chủ Google AI Studio">

---

## Bước 2. Sinh mã nguồn bằng Google AI Studio & chuẩn bị đẩy lên GitHub

### 2.1. Dán prompt hoàn chỉnh vào Google AI Studio
Cấu hình sử dụng:
- **Mô hình:** `Gemini Hydrogen` (`Thinking High`, `Grounding OFF`)
- **Độ dài đầu vào (prompt):** `2,340 tokens`

<img src="images/02-aistudio-nhap-prompt.png" width="700" alt="Nhập prompt hoàn chỉnh FlashSV vào Google AI Studio">

### 2.2. Theo dõi quá trình sinh mã nguồn
AI Studio sinh trọn vẹn mã nguồn Kotlin/Jetpack Compose cùng file cấu hình Gradle trong **`2m 01s`** với **`33,685 tokens`** đầu ra:

<img src="images/03-aistudio-sinh-code.png" width="700" alt="Google AI Studio đang sinh mã nguồn Kotlin Jetpack Compose">

### 2.3. Kiểm tra kết quả mã nguồn sinh ra
Kết quả gồm đầy đủ **18 / 18 file** (không có placeholder `// ...`, không lỗi cú pháp Gradle). Toàn bộ đầu ra thô được lưu nguyên bản tại [`docs/aistudio-raw-output.md`](docs/aistudio-raw-output.md).

<img src="images/04-aistudio-code-main.png" width="700" alt="Kết quả mã nguồn chính sinh ra từ Google AI Studio">

### 2.4. Chuẩn bị kho mã nguồn Git cục bộ để đẩy lên GitHub của sinh viên
> **Ghi chú trung thực:** Repo cục bộ đã được khởi tạo bằng `git init -b main` kèm `.gitignore` đầy đủ (loại bỏ `local.properties`, `*.apk`, `*.jks`, `.gradle/`, `build/`, dữ liệu nhạy cảm) để **không tự động đẩy nhầm** sang tài khoản GitHub khác. Sinh viên **Trương Văn Hải** sẽ tự tạo repo **Public** trên tài khoản GitHub cá nhân của mình và thực hiện lệnh `git add`, `git commit`, `git remote add origin ...`, `git push -u origin main`.

---

## Bước 3. Tích hợp dự án, kiểm thử đơn vị và biên dịch APK

### 3.1. Các bổ sung kỹ thuật & Việt hóa tên ứng dụng khi tích hợp
Toàn bộ 18 file do Google AI Studio sinh ra **biên dịch thành công ngay lần đầu (0 lỗi compile)**. Khi hoàn thiện dự án, tôi bổ sung thêm các cấu hình build/CI và **Việt hóa tên hiển thị ứng dụng thành `ThẻNhớSV`** (giữ nguyên package `com.hai.flashsv` và giữ nguyên bản gốc `docs/aistudio-raw-output.md`):
- File cấu hình Gradle & Wrapper: `gradle.properties`, `app/proguard-rules.pro`, `gradlew`, `gradlew.bat`, `gradle/wrapper/gradle-wrapper.jar`.
- Việt hóa tên hiển thị: `strings.xml` (`ThẻNhớSV`), tiêu đề `TopAppBar` trong `MainActivity.kt` (`ThẻNhớSV • Bộ thẻ`, `ThẻNhớSV • Học tập`, `ThẻNhớSV • Pomodoro`, `ThẻNhớSV • Tiến độ & Cài đặt`), `rootProject.name = "TheNhoSV"` trong `settings.gradle.kts`.
- Bộ icon launcher vector thích ứng (`ic_launcher.xml`, `ic_launcher_round.xml`, `ic_launcher_background.xml`, `ic_launcher_foreground.xml`) với tông màu Indigo / Amber.
- Chú thích thông tin tác giả ở đầu **11/11 file Kotlin** (`// Họ và tên: Trương Văn Hải | MSSV: K235480106021 | Lớp: K59KTP.K01`).
- Bộ kiểm thử đơn vị `app/src/test/java/com/hai/flashsv/FlashSvLogicTest.kt` (thêm `junit:4.13.2`).
- Workflow CI tự động `.github/workflows/android-build.yml` (`ThẻNhớSV Android CI`, artifact `TheNhoSV-debug-apk`).

### 3.2. Kết quả chạy kiểm thử và biên dịch APK
Lệnh thực thi trên môi trường **JDK 17 (`Temurin 17`)**, **Gradle `8.10.2`**, **AGP `8.7.3`**:
```powershell
.\gradlew.bat testDebugUnitTest assembleDebug --no-daemon
```
Kết quả thực tế:
- **Gradle build:** `BUILD SUCCESSFUL in 1m 21s` (`41 actionable tasks: 17 executed, 24 up-to-date`)
- **Unit test (`FlashSvLogicTest`):** **`6 tests | 6 passed | 0 failed | 0 errors | 0 skipped`**
- **APK debug:** `app/build/outputs/apk/debug/app-debug.apk` — **`16,533,410 bytes` (`15.77 MB`)**

<img src="images/05-gradle-build-thanh-cong.png" width="760" alt="Kết quả Gradle BUILD SUCCESSFUL, 6/6 unit test PASS và kích thước APK">

---

## Bước 4. Chạy thử ứng dụng trên máy ảo Android (`Pixel_6_API_35`)

Ứng dụng **ThẻNhớSV** được cài đặt và kiểm thử trực tiếp trên máy ảo Android **`Pixel_6_API_35`** (độ phân giải `1080×2400`).

### 4.1. Màn hình Bộ thẻ (Trang chủ)
Hiển thị đầy đủ 4 bộ thẻ CNTT nạp sẵn (24 thẻ), thanh tiến độ phần trăm đã thuộc, nút thêm bộ thẻ / thẻ mới và thanh điều hướng 4 tab phía dưới.

<img src="images/06-android-app-trang-chu.png" width="320" alt="Màn hình Bộ thẻ trang chủ trên Pixel 6 API 35">

### 4.2. Chế độ Flashcard (hiệu ứng lật thẻ 3D)
Chạm vào thẻ để lật mặt sau xem phần **`ĐÁP ÁN / GIẢI THÍCH`**, sau đó chọn *Chưa thuộc* hoặc *Đã thuộc* để cập nhật tiến độ ngay lập tức.

<img src="images/07-android-flashcard-lat-the.png" width="320" alt="Màn hình Flashcard sau khi lật thẻ">

### 4.3. Chế độ Trắc nghiệm (Quiz)
Hệ thống tự động sinh câu hỏi trắc nghiệm 4 lựa chọn A/B/C/D từ bộ thẻ. Khi chọn sai, đáp án chọn đổi màu đỏ và đáp án đúng đổi màu xanh để người học ghi nhớ ngay.

<img src="images/08-android-trac-nghiem.png" width="320" alt="Màn hình Trắc nghiệm Quiz có đánh dấu đúng sai">

### 4.4. Đồng hồ tập trung Pomodoro (vẽ bằng Canvas)
Đồng hồ đếm ngược trực quan (`24:58` đang chạy) vẽ vòng tiến độ bằng Jetpack Compose `Canvas`, kèm 3 preset thời gian và thống kê số phiên hoàn thành (`1 phiên`).

<img src="images/09-android-pomodoro-timer.png" width="320" alt="Màn hình Pomodoro đang đếm ngược">

### 4.5. Thống kê học tập & Biểu đồ cột Canvas
Lưới chỉ số 2x2 hiển thị số liệu thật sau khi học thử (`7/24` thẻ đã thuộc, `1` phiên Pomodoro) cùng biểu đồ cột `% đã thuộc` của từng bộ thẻ (`Android 66%`, `CT dữ liệu 50%`).

<img src="images/10-android-thong-ke-hoc-tap.png" width="320" alt="Màn hình Thống kê học tập và biểu đồ cột Canvas">

### 4.6. Cài đặt & Thẻ thông tin tác giả
Kéo xuống hiển thị công tắc chuyển đổi Dark Mode, nút khôi phục dữ liệu mẫu / xóa tiến độ học và thẻ tác giả đầy đủ: **`Trương Văn Hải` | `K235480106021` | `K59KTP.K01` | `Mã TEE0419`**.

<img src="images/11-android-cai-dat-tac-gia.png" width="320" alt="Màn hình Cài đặt và thẻ thông tin tác giả Trương Văn Hải">

### 4.7. Chế độ tối (Dark Mode)
Khi bật công tắc Dark Mode, toàn bộ giao diện chuyển sang tông Indigo tối dịu mắt, phù hợp ôn bài ban đêm.

<img src="images/12-android-dark-mode.png" width="320" alt="Giao diện ThẻNhớSV khi bật chế độ tối Dark Mode">

---

## Tổng kết & Checklist trước khi nộp bài

### Kết quả kiểm tra chất lượng (QA)
- [x] Toàn bộ **7/7 file XML** hợp lệ, **không** khai báo quyền `android.permission.INTERNET`.
- [x] Toàn bộ **11/11 file Kotlin** khớp package với cấu trúc thư mục và có header tác giả `Trương Văn Hải | MSSV: K235480106021 | Lớp: K59KTP.K01`.
- [x] Kiểm tra bảo mật & quyền riêng tư: **0** API key, **0** số điện thoại, **0** dữ liệu nhạy cảm.
- [x] Biên dịch Gradle **`BUILD SUCCESSFUL`**, **6/6** unit test PASS, xuất `app-debug.apk` (`15.77 MB`).
- [x] Đầy đủ **12/12 ảnh chụp màn hình thật** định dạng PNG trong thư mục `images/` và được chèn đúng đường dẫn tương đối trong `nhatky.md`.

### Việc cần làm để hoàn tất nộp bài
- [ ] Tạo repo **Public** trên tài khoản GitHub cá nhân của **Trương Văn Hải** (ví dụ: `flashsv-android`).
- [ ] Đẩy toàn bộ mã nguồn từ máy cục bộ lên nhánh `main` của repo vừa tạo và kiểm tra ảnh trong `nhatky.md` hiển thị tốt trên GitHub.
- [ ] Điền **Google Form nộp bài** trước **23h59 ngày 31/12/2026** (đăng nhập tài khoản Google do trường cấp):
  - **MSSV:** `K235480106021`
  - **Họ và tên:** `Trương Văn Hải`
  - **Ngày sinh:** `2005-02-01`
  - **Tên sản phẩm:** `ThẻNhớSV - Ứng dụng Flashcard, Trắc nghiệm & Pomodoro`
  - **Link repo GitHub:** *(dán link repo Public sau khi push)*
