# Gadoca Mobile — Panduan tldraw (Pertemuan 15) & Git

## 1. Daftar 22 halaman + komponen (untuk capture di tldraw)

| No | Halaman | File | Komponen utama |
|----|---------|------|----------------|
| 1 | Splash | SplashActivity | Image, Text, cek sesi (SharedPreferences) |
| 2 | Onboarding | OnboardingActivity | Card, Image, Text, Button |
| 3 | Welcome | MainActivity | Image, Text, Button |
| 4 | Daftar | RegisterActivity | Form, Input, Button, Toolbar |
| 5 | Verifikasi OTP | OtpVerificationActivity | Input, Dialog, API (POST users) |
| 6 | Masuk | LoginActivity | Form, Input, Card, Button |
| 7 | Web Gadoca | WebActivity | WebView, Toolbar |
| 8 | Beranda | BerandaActivity | GridView, Card, Image, Navigation (bottom bar) |
| 9 | Menu | MenuActivity | Card, Image, Input (cari), Chip filter, Navigation |
| 10 | Cari & Filter | SearchFilterActivity | Input, Switch, Card, Navigation |
| 11 | Scan QR Meja | TableQrScannerActivity | CameraX, Dialog izin, Button |
| 12 | Detail Menu | DetailMenuActivity | Image, Card, Button, **Bottom Sheet** |
| 13 | Checkout | OrderActivity (mode checkout) | RadioGroup, Card, Button |
| 14 | Riwayat Pesanan | OrderActivity (mode riwayat) | Card, CheckBox, Dialog, Notifikasi sistem |
| 15 | Notifikasi | NotifikasiActivity | **ListView** |
| 16 | Promo & Poin | PromoActivity | **Tabbar (TabLayout)**, ListView, Dialog |
| 17 | Profil | DeveloperProfileActivity | Card, Toolbar, Dialog logout |
| 18 | Edit Profil | EditProfilActivity | **Form + validasi**, Input, Switch |
| 19 | Dashboard Admin | AdminDashboardActivity | Card, Navigation |
| 20 | Kelola Menu | MenuCrudActivity | **RecyclerView**, FAB, Dialog, API (CRUD) |
| 21 | Kelola Pesanan | PesananCrudActivity | RecyclerView, Dialog, API (CRUD) |
| 22 | Katalog Online | KatalogApiActivity + KatalogViewModel | **API/Network**, **State Management (ViewModel + StateFlow)**, RecyclerView |

## 2. Matriks komponen wajib

| Komponen | Dipakai di halaman | Pertemuan ke- (isi sendiri) |
|---|---|---|
| Text | semua halaman | |
| Image | Splash, Beranda, Menu, Detail | |
| Button | Welcome, Login, Detail, Checkout | |
| Input | Login, Daftar, OTP, Edit Profil | |
| ListView | Notifikasi, Promo | |
| GridView | Beranda (Favorit) | |
| Card | Beranda, Menu, Profil, Dashboard Admin | |
| Navigation | Bottom bar (Beranda/Menu/Pesanan/Akun), Toolbar back, Intent | |
| Dialog | OTP, Logout, Hapus pesanan, CRUD | |
| Bottom Sheet | Detail Menu (Atur Pesanan) | |
| Tabbar | Promo & Poin | |
| RecyclerView | Kelola Menu, Kelola Pesanan, Katalog | |
| API/Network | OTP (register), CRUD, Katalog (Retrofit → Supabase) | |
| State Management | Katalog (ViewModel + StateFlow), SessionManager | |
| Form | Daftar, Login, Edit Profil | |

## 3. Flow utama (gambar sebagai panah di tldraw)

Splash → (belum pernah) Onboarding → Welcome → Daftar → OTP → Masuk → Beranda
Splash → (sudah login) Beranda
Welcome → Web Gadoca
Beranda → Menu → Detail Menu → [Bottom Sheet] → Checkout → Riwayat Pesanan
Menu → Scan QR Meja (hasil balik ke Menu)
Menu → Cari & Filter
Beranda → Notifikasi → Riwayat Pesanan / Promo
Beranda (kartu promo) → Promo & Poin
Akun → Profil → Edit Profil / Promo / Notifikasi / Dashboard Admin / Web
Dashboard Admin → Kelola Menu / Kelola Pesanan / Katalog Online → Detail Menu

## 4. Saran commit (jangan sekali commit di akhir)

git add app/src/main/java/com/example/project_farhangadoca_mobilee/SplashActivity.kt app/src/main/java/com/example/project_farhangadoca_mobilee/OnboardingActivity.kt app/src/main/java/com/example/project_farhangadoca_mobilee/LoginActivity.kt app/src/main/java/com/example/project_farhangadoca_mobilee/OtpVerificationActivity.kt app/src/main/java/com/example/project_farhangadoca_mobilee/UserPrefs.kt
git commit -m "fix: alur splash-onboarding-welcome dan simpan sesi login"

git add app/src/main/java/com/example/project_farhangadoca_mobilee/DetailMenuActivity.kt app/src/main/res/layout/activity_detail_menu.xml app/src/main/res/layout/bottom_sheet_customize.xml app/src/main/java/com/example/project_farhangadoca_mobilee/MenuActivity.kt app/src/main/java/com/example/project_farhangadoca_mobilee/BerandaActivity.kt
git commit -m "feat: halaman detail menu dengan bottom sheet"

git add app/src/main/java/com/example/project_farhangadoca_mobilee/PromoActivity.kt app/src/main/java/com/example/project_farhangadoca_mobilee/NotifikasiActivity.kt app/src/main/res/layout/activity_promo.xml app/src/main/res/layout/item_list_promo.xml app/src/main/res/layout/activity_notifikasi.xml app/src/main/res/layout/item_notifikasi.xml
git commit -m "feat: promo (tablayout + listview) dan notifikasi (listview)"

git add app/src/main/java/com/example/project_farhangadoca_mobilee/EditProfilActivity.kt app/src/main/res/layout/activity_edit_profil.xml app/src/main/java/com/example/project_farhangadoca_mobilee/DeveloperProfileActivity.kt app/src/main/res/layout/activity_developer_profile.xml app/src/main/java/com/example/project_farhangadoca_mobilee/SearchFilterActivity.kt
git commit -m "feat: edit profil (form) dan menu akun di profil"

git add .
git commit -m "feat: dashboard admin dan katalog online (viewmodel + stateflow)"
git push origin master
