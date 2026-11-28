import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Kart destesini oluşturan ve yöneten sınıf
public class Deck {
    // Destedeki tüm kartları tutan liste
    private final List<Card> cards;

    // Constructor: 52 kartlık desteyi oluşturur
    public Deck() {
        // Kartları saklamak için boş liste oluşturulur
        cards = new ArrayList<>();
        // Kart türleri (suit) tanımlanır
        String[] suits = {"Kupa", "Maça", "Karo", "Sinek"};
        // Kart değerleri (rank) tanımlanır
        String[] ranks = {"As", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Vale", "Kız", "Papaz"};

        // Her tür ve her değer birleştirilerek 52 kart oluşturulur
        for (String suit: suits) {
            for (String rank : ranks) {
                // Yeni kart oluşturulup desteye eklenir
                cards.add(new Card(suit, rank));
            }
        }
    }
    // Desteyi rastgele karıştırır
    public void shuffle() {
        // Kartların sırası karıştırılır
        Collections.shuffle(cards);
    }

    // Desteden bir kart çeker
    public Card drawCard() {
        // Deste boşsa null döndürülür
        if (cards.isEmpty()) {
            return null;
        }
        // Destedeki ilk kart çekilip silinir
        return cards.remove(0);
    }
    // Destenin boş olup olmadığını kontrol eder
    public boolean isEmpty() {
        // Kart kalmadıysa true döner
        return cards.isEmpty();
    }
}
