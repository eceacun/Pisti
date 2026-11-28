// Oyundaki tek bir kartı temsil eden sınıf
public class Card {
    // Kartın türünü tutar (Kupa, Maça, Karo, Sinek)
    private final String suit;
    // Kartın değerini tutar (As, 2, 3, Vale, Papaz vb.)
    private final String rank;

    // Kartın görsel dosya yolunu oluşturur
    public String getImagePath() {

        // Türkçe kart isimlerini İngilizce dosya isimlerine çevirmek için değişkenler
        String englishRank = "";
        String englishSuit = "";

        // Kart değerini İngilizceye çevirir
        switch (rank.toLowerCase()) {
            case "as":
                englishRank = "ace";
                break;
            case "vale":
                englishRank = "jack";
                break;
            case "kız":
            case "kiz":
                englishRank = "queen";
                break;
            case "papaz":
                englishRank = "king";
                break;
            default:
                englishRank = rank;
        }

        // Kart türünü İngilizceye çevirir
        switch (suit.toLowerCase()) {
            case "kupa":
                englishSuit = "hearts";
                break;
            case "karo":
                englishSuit = "diamonds";
                break;
            case "maça":
            case "maca":
                englishSuit = "spades";
                break;
            case "sinek":
                englishSuit = "clubs";
                break;
        }

        // Resim dosyasının tam yolunu oluşturur
        return "/images/" +
                englishRank +
                "_of_" +
                englishSuit +
                ".png";
    }

    // Constructor: Yeni kart oluşturur
    public Card(String suit, String rank) {
        // Kartın türü ve değeri atanır
        this.suit = suit;
        this.rank = rank;
    }
    // Kartın değerini döndürür
    public String getRank() {
        return rank;
    }
    // Kartı yazı formatında döndürür
    // Örnek: "Papaz Karo"
    @Override
    public String toString() {
        return rank + " " + suit;
    }
}
