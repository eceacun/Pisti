import java.util.ArrayList;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        // Kart destesini oluşturur
        Deck deck = new Deck();

        // Desteyi karıştırır
        deck.shuffle();

        // Oyuncuları oluşturur
        Player user = new Player("Sen");
        Player cpu = new Player("Bilgisayar");

        // Oyunculara başlangıçta 4'er kart dağıtır
        for (int i = 0; i < 4; i++) {
            user.addCardToHand(deck.drawCard());
            cpu.addCardToHand(deck.drawCard());
        }

        // Grafik arayüzünü (GUI) başlatır
        SwingUtilities.invokeLater(() -> {

            // GameUI sınıfını oluşturur
            // Parametreler:
            // user -> kullanıcı oyuncusu
            // cpu -> bilgisayar oyuncusu
            // new ArrayList<>() -> masa üzerindeki kartlar
            // deck -> oyunda kullanılacak deste
            GameUI gui = new GameUI(user, cpu, new ArrayList<>(), deck);

            // Pencereyi görünür yapar
            gui.setVisible(true);
        });

        // Konsola oyunun başarıyla başladığını yazdırır
        System.out.println("Pişti oyunu başarıyla başlatıldı!");
    }
}
