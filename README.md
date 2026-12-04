# Latihan Java & Spring Boot

Repository ini berisi kumpulan latihan **Java 17** dan **Spring Boot (REST API)**, mulai dari logika dasar (ganjil-genap, FizzBuzz, bilangan prima, palindrome), operasi CRUD sederhana menggunakan `ArrayList`, hingga pemisahan arsitektur **Controller – Service – Model** dengan konsep **OOP** (*Abstract Class*, *Inheritance*, dan *Interface*).

---

## Tech Stack & Prasyarat

- **Java**: 17+
- **Framework**: Spring Boot `4.2.0` (`spring-boot-starter-webmvc`)
- **Build Tool**: Maven (sudah tersedia Maven Wrapper: `mvnw` / `mvnw.cmd`)

---

## Struktur Project

```text
src/main/java/com/example/demo/
├── DemoApplication.java          # Entry point aplikasi Spring Boot
├── model/
│   ├── Aktivitas.java            # Abstract class (parent untuk aktivitas berdurasi)
│   ├── Ringkasable.java          # Interface untuk membuat ringkasan teks
│   └── Hobby.java                # Subclass Aktivitas yang mengimplementasi Ringkasable
├── service/
│   └── HobbyService.java         # Logika bisnis & penyimpanan in-memory untuk Hobby
├── controller/
│   └── HobbyController.java      # REST API CRUD lengkap untuk /hobbies (JSON)
├── Song.java                     # Model latihan lagu
├── SongService.java              # Service latihan lagu
├── SongController.java           # Endpoint /songs
├── HalloController.java          # Endpoint dasar (/hallo, /salam, /hitung, /tasks, /hobbie)
├── studikasus2.java              # Studi kasus CRUD Playlist (/playlists)
├── test1.java                    # Latihan Notes (/notes)
└── basiclogic.java               # Latihan logika dasar (FizzBuzz, Prima, Palindrome, dll.)
```

---

## Cara Menjalankan Aplikasi

Pastikan berada di root folder project, lalu jalankan:

**Git Bash / Linux / macOS:**
```bash
./mvnw spring-boot:run
```

**Windows PowerShell / CMD:**
```powershell
.\mvnw.cmd spring-boot:run
```

Secara default aplikasi berjalan di `http://localhost:8080`.

> **Catatan Windows PowerShell:** Di PowerShell, perintah `curl` adalah alias dari `Invoke-WebRequest`. Gunakan **Git Bash** untuk menjalankan perintah `curl` di bawah ini, atau ganti `curl` menjadi `curl.exe` jika menjalankan dari PowerShell/CMD.

---

## Dokumentasi Endpoint & Contoh Perintah Bash (`curl`)

### 1. Hobby API (`/hobbies`) — CRUD JSON

Data awal yang otomatis tersedia saat server menyala: `Lari (3 jam)`, `berenang (4 jam)`, `baca (1 jam)`, `nonton (2 jam)`.

| Method | Endpoint | Keterangan |
| :--- | :--- | :--- |
| `GET` | `/hobbies` | Menampilkan semua hobi |
| `GET` | `/hobbies/routin` | Menampilkan hobi rutin (`waktu >= 2`) |
| `GET` | `/hobbies/totalduration` | Menghitung total durasi semua hobi |
| `GET` | `/hobbies/search?name={nama}` | Mencari hobi berdasarkan nama persis |
| `GET` | `/hobbies/keyword?keyword={kata}` | Mencari hobi yang mengandung kata kunci |
| `POST` | `/hobbies` | Menambahkan hobi baru (JSON) |
| `PUT` | `/hobbies/{name}` | Mengubah data hobi berdasarkan nama (JSON) |
| `DELETE` | `/hobbies/{name}` | Menghapus hobi berdasarkan nama |

#### Contoh Bash (`curl`) — Hobby API

**GET — Lihat semua hobi:**
```bash
curl -X GET http://localhost:8080/hobbies
```

**GET — Lihat hobi rutin & total durasi:**
```bash
curl -X GET http://localhost:8080/hobbies/routin
curl -X GET http://localhost:8080/hobbies/totalduration
```

**GET — Cari berdasarkan nama atau keyword:**
```bash
curl -X GET "http://localhost:8080/hobbies/search?name=Lari"
curl -X GET "http://localhost:8080/hobbies/keyword?keyword=re"
```

**POST — Tambah hobi baru:**
```bash
curl -X POST http://localhost:8080/hobbies \
  -H "Content-Type: application/json" \
  -d '{"hobby": "Ngoding", "waktu": 5}'
```

**PUT — Update hobi berdasarkan nama:**
```bash
curl -X PUT http://localhost:8080/hobbies/Lari \
  -H "Content-Type: application/json" \
  -d '{"hobby": "Lari Pagi", "waktu": 4}'
```

**DELETE — Hapus hobi berdasarkan nama:**
```bash
curl -X DELETE http://localhost:8080/hobbies/baca
```

> Jika nama hobi mengandung spasi saat `PUT` atau `DELETE`, ganti spasi dengan `%20`, contoh: `http://localhost:8080/hobbies/Lari%20Pagi`.

---

### 2. Playlist API (`/playlists`) — CRUD Plain Text

| Method | Endpoint | Keterangan |
| :--- | :--- | :--- |
| `POST` | `/playlists` | Tambah playlist baru |
| `GET` | `/playlists` | Lihat semua playlist |
| `GET` | `/playlists/{i}` | Lihat playlist berdasarkan index |
| `GET` | `/playlists/search?keyword={kata}` | Cari playlist berdasarkan keyword |
| `GET` | `/playlists/count` | Hitung jumlah playlist |
| `PUT` | `/playlists/{i}` | Update playlist di index ke-`i` |
| `DELETE` | `/playlists/{i}` | Hapus playlist di index ke-`i` |

```bash
# POST — Tambah playlist
curl -X POST http://localhost:8080/playlists \
  -H "Content-Type: text/plain" \
  -d "Lofi Coding"

# GET — Lihat semua / index / search / jumlah
curl -X GET http://localhost:8080/playlists
curl -X GET http://localhost:8080/playlists/0
curl -X GET "http://localhost:8080/playlists/search?keyword=lofi"
curl -X GET http://localhost:8080/playlists/count

# PUT — Update playlist index ke-0
curl -X PUT http://localhost:8080/playlists/0 \
  -H "Content-Type: text/plain" \
  -d "Lofi Chill Study"

# DELETE — Hapus playlist index ke-0
curl -X DELETE http://localhost:8080/playlists/0
```

---

### 3. Hallo, Tasks & Hobbie Sederhana (`HalloController`)

```bash
# Sapaan & hitung sederhana
curl -X GET http://localhost:8080/hallo
curl -X GET "http://localhost:8080/salam?nama=Maul"
curl -X GET "http://localhost:8080/hitung?a=5&b=7"

# Tasks (POST & GET)
curl -X POST http://localhost:8080/tasks -H "Content-Type: text/plain" -d "Belajar Spring Boot"
curl -X GET http://localhost:8080/tasks

# Hobbie by index (POST, GET, PUT, DELETE)
curl -X POST http://localhost:8080/hobbie -H "Content-Type: text/plain" -d "Main Gitar"
curl -X GET http://localhost:8080/hobbie
curl -X GET http://localhost:8080/hobbie/0
curl -X PUT http://localhost:8080/hobbie/0 -H "Content-Type: text/plain" -d "Main Piano"
curl -X DELETE http://localhost:8080/hobbie/0
```

---

### 4. Notes API (`/notes`)

```bash
# POST — Tambah catatan
curl -X POST http://localhost:8080/notes -H "Content-Type: text/plain" -d "Jangan lupa push ke GitHub"

# GET — Jumlah & pencarian catatan
curl -X GET http://localhost:8080/notes/count
curl -X GET "http://localhost:8080/notes/search?keyword=github"
```

---

### 5. Song API (`/songs`)

```bash
curl -X GET http://localhost:8080/songs
curl -X GET http://localhost:8080/songs/long
curl -X GET http://localhost:8080/songs/totalduration
```

---

### 6. Basic Logic API (`basiclogic`)

```bash
# Cek ganjil / genap
curl -X GET "http://localhost:8080/check-even?number=10"

# FizzBuzz satuan & rentang 1..n
curl -X GET "http://localhost:8080/fizzbuzz?number=15"
curl -X GET "http://localhost:8080/fizzbuzz/range?n=15"

# Cek bilangan prima, status 1..n, dan daftar bilangan prima
curl -X GET "http://localhost:8080/prima?n=7"
curl -X GET "http://localhost:8080/prima/range?n=10"
curl -X GET "http://localhost:8080/prima/list?n=20"

# Reverse string & cek palindrome
curl -X GET "http://localhost:8080/reverse?text=SpringBoot"
curl -X GET "http://localhost:8080/palidrome?text=katak"

# Hitung jumlah ganjil & genap dari 1..n
curl -X GET "http://localhost:8080/gg?n=10"
```

---

## Cheat Sheet Git (Update Repository)

Untuk menyimpan perubahan selanjutnya ke GitHub:

```bash
# Cek status perubahan file
git status

# Tambahkan semua perubahan
git add .

# Buat commit dengan pesan yang jelas
git commit -m "feat: tambah fitur atau perbaikan"

# Push ke branch main
git push -u origin main
```
