import java.util.ArrayList;
import java.util.List;

// Oyuncu bilgilerini ve kartlarını yöneten sınıf
public class Player {
    // Oyuncunun adı
    private String name;
    // Oyuncunun elindeki kartları tutar
    private List<Card> hand;
    // Oyuncunun topladığı kartları tutar
    private List<Card> capturedCards;

    // Constructor: Oyuncu oluşturur ve listeleri başlatır
    public Player(String name) {
        // Oyuncunun adı atanır
        this.name = name;
        // Oyuncunun eli için boş liste oluşturulur
        this.hand = new ArrayList<>();
        // Toplanan kartlar için boş liste oluşturulur
        this.capturedCards = new ArrayList<>();
    }

    // Oyuncunun eline yeni kart ekler
    public void addCardToHand(Card card) {hand.add(card);}
    // Oyuncunun elindeki kartları döndürür
    public List<Card> getHand() {return hand;}
    // Oyuncunun topladığı kartları döndürür
    public List<Card> getCapturedCards() {return capturedCards;}
    // Oyuncunun adını döndürür
    public String getName() {return name;}

    // Oyuncunun seçtiği kartı oynar ve elden çıkarır
    public Card playCard(int index) {
        // Seçilen kart elden silinir ve geri döndürülür
        return hand.remove(index);
    }
}
