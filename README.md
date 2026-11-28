# Pisti

# 🃏 Pişti — Java Swing Masaüstü Kart Oyunu

**Pişti**, klasik Türk kart oyunu Pişti'nin nesne yönelimli programlama (OOP) prensipleriyle Java ve Java Swing kullanılarak geliştirilmiş masaüstü sürümüdür. Oyuncu ile yapay zeka (bilgisayar) rakibi arasında gerçek oyun kurallarına, puanlama sistemine ve sıra zamanlamasına dayalı bir oyun deneyimi sunar.

![Pişti Oyun Ekranı](src/images/img.png)

---

## 📥 İndir ve Oyna (Windows & macOS)

Kodu derlemekle uğraşmadan oyunu doğrudan oynamak için **[Releases v1.0.0](https://github.com/eceacun/Pisti/releases/latest)** sayfasından `.zip` paketini indirip klasöre çıkartın:

* **Windows Kullanıcıları:** Klasör içindeki `Oyunu_Baslat.bat` dosyasına çift tıklayın *(bilgisayarınızda Java yüklü olmalıdır)*.
* **macOS Kullanıcıları:** `Pisti.jar` dosyasına çift tıklayarak veya terminalden `java -jar Pisti.jar` komutuyla oyunu başlatabilirsiniz.

---

## ✨ Öne Çıkan Özellikler

* **Nesne Yönelimli Mimari (OOP):** Kart (`Card`), deste (`Deck`), oyuncu (`Player`) ve arayüz (`GameUI`) sorumluluklarının modüler sınıflara ayrıldığı temiz kod yapısı.
* **Otomatik Bilgisayar Rakibi & Zamanlama:** `javax.swing.Timer` altyapısı ile bilgisayarın hamle sırasını gerçekçi bir gecikmeyle oynatan yapay zeka döngüsü.
* **Tam Pişti Kuralları ve Puanlama:** Vale (J) ile yerdeki tüm kartları alma, aynı değerdeki kartla eşleşme, tek kart üzerinde **Pişti** yapma ve el sonu kart dağıtım otomasyonu.
* **Görsel Oyun Masası Arayüzü:** Lacivert oyun masası teması ve 52'lik standart iskambil destesi görselleriyle zenginleştirilmiş Swing grafik arayüzü.

---

## 🛠️ Kullanılan Teknolojiler

* **Dil:** Java (JDK)
* **Arayüz Kütüphanesi:** Java Swing & AWT
* **Geliştirme Ortamı (IDE):** IntelliJ IDEA

---

## 📂 Proje Yapısı

* `src/Main.java` — Uygulamanın başlangıç noktası.
* `src/GameUI.java` — Oyun masası arayüzü, kart çizimleri, kullanıcı tıklama olayları ve `Timer` tabanlı oyun akışı.
* `src/Card.java` — Kartların tür, değer ve puan niteliklerini tutan model sınıfı.
* `src/Deck.java` — 52 kartlık destenin oluşturulması, karıştırılması ve dağıtılması.
* `src/Player.java` — Oyuncu ve bilgisayarın elindeki ile kazandığı kartların yönetimi.
* `src/images/` — İskambil kartlarına ve arayüze ait PNG görsel varlıkları.

---

## 🚀 Kaynak Koddan Çalıştırma

1. Repoyu bilgisayarınıza klonlayın:
   `git clone https://github.com/eceacun/Pisti.git`
2. Projeyi **IntelliJ IDEA** (veya herhangi bir Java IDE'si) ile açın.
3. `src/Main.java` dosyasını çalıştırarak oyunu başlatın.

---

## 👩‍💻 Geliştirici

**Ece Acun**
* GitHub: [@eceacun](https://github.com/eceacun)
* E-posta: eceacun05@gmail.com
