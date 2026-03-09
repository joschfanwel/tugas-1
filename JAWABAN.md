# Tugas 1 Web 2 - Jawaban Praktikum

## Latihan 1

### Eksperimen 1

**Soal:**  
Buka `/test/view` (apa yang muncul?)  
Buka `/test/text` (apa yang muncul?)

**Jawaban:**

Buka `/test/view`  
= Muncul halaman HTML dengan teks besar **"Ini dari @Controller"**

Buka `/test/text`  
= Muncul teks langsung di browser **"Ini dari @Controller + @ResponseBody"**

**Kesimpulan:**

- `@Controller` tanpa `@ResponseBody` → return dianggap sebagai **nama template/view**
- `@Controller` dengan `@ResponseBody` → return dianggap sebagai **data langsung**

---

### Eksperimen 2

**Soal:**  
Apakah berhasil?

**Jawaban:**

Tidak.

HTTP Status Code: **500**

Error Message:

```
This application has no explicit mapping for /error, so you are seeing this as a fallback.
There was an unexpected error (type=Internal Server Error, status=500).
```

**Kesimpulan:**

Jika Controller mengembalikan nama view yang tidak ada, Spring akan mengembalikan **Error 500 (Internal Server Error)** karena template yang direturn tidak ditemukan oleh template engine.

---

### Eksperimen 3

**Soal:**  
Coba beberapa URL berikut.

**Jawaban:**

`/greet`  
= Halo Mahasiswa (dan tombol Home)

`/greet?name=Budi`  
= Halo Budi (dan tombol Home)

`/greet/Ani`  
= Halo Ani (dan tombol Home)

---

### Pertanyaan

**1. URL mana yang pakai `@RequestParam`?**

**Jawaban:**

```
/greet
/greet?name=Budi
```

Karena nilai **name diambil dari parameter URL**.

---

**2. URL mana yang pakai `@PathVariable`?**

**Jawaban:**

```
/greet/Ani
```

Karena nilai **name diambil dari bagian path URL**.

---

**3. URL mana yang pakai keduanya?**

**Jawaban:**

Pada project ini **tidak ada endpoint yang menggunakan `@RequestParam` dan `@PathVariable` secara bersamaan**.

---

### Pertanyaan Refleksi

**1. Apa perbedaan antara `@Controller` dan `@RestController`?**

**Jawaban:**

`@Controller`  
Return dianggap sebagai **nama view (HTML/template)** dan digunakan untuk aplikasi web MVC.

`@RestController`  
Return dianggap sebagai **data langsung (JSON/text)** dan biasanya digunakan untuk membuat REST API.

---

**2. Apa keuntungan membuat template reusable seperti `product/list.html`?**

**Jawaban:**

- Mengurangi duplikasi kode
- Memudahkan maintenance
- Struktur kode lebih rapi
- Lebih efisien dan scalable

---

**3. Kenapa Controller inject `ProductService`?**

**Jawaban:**

Controller menggunakan Service agar:

- Controller hanya menangani request dan response
- Logic bisnis dipisahkan di Service
- Kode lebih terstruktur
- Mudah dikembangkan

Jika Controller langsung mengelola data, maka kode akan menjadi tidak rapi dan sulit di-maintain.

---

**4. Apa perbedaan `model.addAttribute()` dengan return data langsung?**

**Jawaban:**

`model.addAttribute()` digunakan untuk mengirim data ke **View (HTML)** melalui template engine seperti Thymeleaf.

Return data langsung digunakan pada **REST API** untuk mengirim data dalam bentuk **JSON**.

---

**5. Jika membuka `http://localhost:8080/products/abc` apa yang terjadi?**

**Jawaban:**

Akan muncul **Error 400 (Bad Request)**.

Karena Controller menggunakan:

```
@PathVariable Long id
```

Spring mengharapkan angka, tetapi `"abc"` adalah String sehingga konversi gagal.

---

**6. Apa keuntungan menggunakan `@RequestMapping("/products")` di level class?**

**Jawaban:**

- Mengurangi duplikasi penulisan URL
- Struktur endpoint lebih rapi
- Lebih mudah maintenance
- Mengurangi risiko kesalahan penulisan path

Contoh endpoint:

```
/products
/products/{id}
/products/category/{name}
/products/search
```

---

**7. Sebutkan dua arti kata "Model" dalam MVC.**

**Jawaban:**

**Model sebagai parameter Controller**

Digunakan untuk mengirim data dari Controller ke View.

Contoh:

```
public String list(Model model)
```

**Model sebagai class data**

Model juga bisa berupa class yang merepresentasikan struktur data aplikasi seperti:

```
Product
User
Order
```

---

## Latihan 2

### Eksperimen 1

**Soal:**  
Apakah error?

**Jawaban:**

Ya.

Error message:

```
This application has no explicit mapping for /error, so you are seeing this as a fallback.
There was an unexpected error (type=Internal Server Error, status=500).
```

**Kesimpulan:**

Jika nama fragment salah, Thymeleaf akan melempar error karena fragment tidak ditemukan.

---

### Eksperimen 2

**Soal:**  
Menghapus `th=` pada CSS.

**Jawaban:**

CSS tidak bekerja.

Yang terjadi:

- Halaman tetap tampil
- CSS tidak diterapkan

**Kesimpulan:**

Penggunaan `th:href="@{/css/style.css}"` lebih baik karena Thymeleaf otomatis menyesuaikan **context path aplikasi**.

Jika file CSS tidak ditemukan, halaman tetap tampil tetapi **tanpa styling CSS**.