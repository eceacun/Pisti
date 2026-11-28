import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

// Oyunun grafiksel arayüzünü (GUI) yöneten sınıf
// JFrame'den miras alır ve oyun ekranını oluşturur
public class GameUI extends JFrame {

    // Oyuncu bilgileri ve oyun verileri
    private Player user;
    private Player cpu;
    private List<Card> table;
    private Deck deck;

    // Arayüz bileşenleri (panel ve yazılar)
    private JPanel handPanel;
    private JPanel tablePanel;
    private JLabel infoLabel;

    // Oyuncuların skor bilgileri
    private int userScore = 0;
    private int cpuScore = 0;
    private JLabel scoreLabel;

    // Oyun sırası kontrol değişkenleri
    private boolean userTurn = true;
    private boolean isCpuThinking = false;


    // İki oyuncunun elindeki kartlar bittiyse tur biter
    private boolean isRoundOver() {
        // Her iki oyuncunun eli boş mu kontrol edilir
        return user.getHand().isEmpty() && cpu.getHand().isEmpty();
    }

    // Deste ve oyuncuların kartları bittiyse oyun sona erer
    private boolean isGameOver() {
        // Deste boş ve oyuncuların elinde kart kalmamış mı kontrol edilir
        return deck.isEmpty()
                && user.getHand().isEmpty()
                && cpu.getHand().isEmpty();
    }

    // Oyun sonunda kazananı ekrana yazdırır
    private void showWinner() {
        // Skora göre kazanan belirlenir
        String winnerText;

        if (userScore > cpuScore) {
            winnerText = "OYUN BİTTİ! Kazanan: SEN";
        } else if (cpuScore > userScore) {
            winnerText = "OYUN BİTTİ! Kazanan: CPU";
        } else {
            winnerText = "OYUN BİTTİ! BERABERE!";
        }

        infoLabel.setText(winnerText);
    }

    // Oyun ekranını oluşturan constructor
    // Pencereleri, panelleri ve başlangıç kartlarını ayarlar
    public GameUI(Player user, Player cpu, List<Card> table, Deck deck) {

        // Sınıf değişkenlerine gelen veriler atanır
        this.table = new ArrayList<>();
        this.user = user;
        this.cpu = cpu;
        this.deck = deck;

        // Pencere ayarları yapılır
        setTitle("Java Pişti");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Bilgilendirme ve skor etiketleri oluşturulur
        infoLabel = new JLabel("Hoş geldin! Bir kart seç ve oyna.", SwingConstants.CENTER);
        scoreLabel = new JLabel("Skor - Sen: 0 | CPU: 0", SwingConstants.CENTER);

        // Üst panel oluşturulur ve skor/bilgi yazıları eklenir
        JPanel northPanel = new JPanel(new GridLayout(2, 1));
        northPanel.add(scoreLabel);
        northPanel.add(infoLabel);

        add(northPanel, BorderLayout.NORTH);

        // Masadaki kartların gösterileceği panel
        tablePanel = new JPanel();
        tablePanel.setBackground(new Color(0, 0, 80));
        add(tablePanel, BorderLayout.CENTER);

        // Oyuncunun elindeki kartların gösterileceği panel
        handPanel = new JPanel();
        handPanel.setBackground(Color.DARK_GRAY);
        add(handPanel, BorderLayout.SOUTH);

        setLocationRelativeTo(null);

        // Oyun başında masaya 4 kart açılır
        for (int i = 0; i < 4; i++) {
            Card c = deck.drawCard();
            if (c != null) table.add(c);
        }

        // Arayüz ilk kez güncellenir
        updateUI();
    }

    // Ekrandaki kartları ve panelleri günceller
    public void updateUI() {

        // Önce eski kart görüntüleri temizlenir
        handPanel.removeAll();
        tablePanel.removeAll();

        // Kullanıcının elindeki kartlar ekrana buton olarak eklenir
        for (Card card : user.getHand()) {

            // Kartın görsel dosyası alınır
            java.net.URL imageUrl = getClass().getResource(card.getImagePath());

            if (imageUrl == null) {
                System.out.println("RESİM BULUNAMADI: " + card.getImagePath());
                continue;
            }

            ImageIcon icon = new ImageIcon(imageUrl);

            // Görsel boyutu ayarlanır
            Image img = icon.getImage();
            Image scaled = img.getScaledInstance(90, 130, Image.SCALE_SMOOTH);

            JButton btn = new JButton(new ImageIcon(scaled));
            btn.setPreferredSize(new Dimension(100, 150));

            // Kullanıcı karta tıklayınca oynama işlemi başlar
            btn.addActionListener(e -> playTurn(card));

            handPanel.add(btn);
        }

        // Masadaki kartlar ekrana gösterilir
        for (Card card : table) {

            // Kartın görsel dosyası alınır
            java.net.URL imageUrl = getClass().getResource(card.getImagePath());

            if (imageUrl == null) {
                System.out.println("RESİM BULUNAMADI: " + card.getImagePath());
                continue;
            }

            ImageIcon icon = new ImageIcon(imageUrl);

            // Görsel boyutu ayarlanır
            Image img = icon.getImage();
            Image scaled = img.getScaledInstance(90, 130, Image.SCALE_SMOOTH);

            JLabel lbl = new JLabel(new ImageIcon(scaled));
            lbl.setPreferredSize(new Dimension(110, 160));

            tablePanel.add(lbl);
        }

        // Arayüz yeniden çizilir
        handPanel.revalidate();
        handPanel.repaint();
        tablePanel.revalidate();
        tablePanel.repaint();
    }

    // Oyuncunun kart oynama işlemini yönetir
    private void playTurn(Card playedCard) {

        // Sıra kullanıcıda değilse işlem yapılmaz
        if (!userTurn || isCpuThinking) return;

        if (isGameOver()) {
            showWinner();
            return;
        }

        userTurn = false;

        // Oynanan kart oyuncunun elinden silinir
        user.getHand().remove(playedCard);

        // Hamle işlenir
        processMove(user, playedCard);

        checkAndRedeal();
        updateUI();

        infoLabel.setText("Bilgisayar düşünüyor...");

        // Bilgisayarın düşünüyormuş gibi beklemesi için zamanlayıcı
        Timer timer = new Timer(1000, null);
        timer.addActionListener(e -> {

            timer.stop();

            if (isGameOver()) {
                showWinner();
                return;
            }

            if (cpu.getHand().isEmpty() && deck.isEmpty()) {
                showWinner();
                return;
            }

            isCpuThinking = true;

            // Bilgisayar rastgele kart seçer
            int randomIndex = (int)(Math.random() * cpu.getHand().size());
            Card cpuCard = cpu.getHand().remove(randomIndex);

            processMove(cpu, cpuCard);

            checkAndRedeal();

            updateUI();

            if (isGameOver()) {
                showWinner();
                return;
            }

            isCpuThinking = false;
            userTurn = true;

            infoLabel.setText("Senin sıran!");
        });

        timer.setRepeats(false);
        timer.start();
    }

    // Kart oynama ve yerdeki kartları toplama işlemlerini yönetir
    private void processMove(Player player, Card playedCard) {

        // Oynanan kart masaya eklenir
        table.add(playedCard);

        // Eşleşme kontrolü yapılır
        if (table.size() > 1) {

            Card topCard = table.get(table.size() - 2);

            // Yerde sadece bir kart varsa pişti kontrol edilir
            boolean isPisti = table.size() == 2;

            if (playedCard.getRank().equals(topCard.getRank())
                    || playedCard.getRank().equalsIgnoreCase("Vale")) {

                System.out.println(player.getName() + " yerdekileri topladı!");
                infoLabel.setText(player.getName() + " yerdekileri topladı!");

                // Toplanan kartlar oyuncunun hanesine eklenir
                player.getCapturedCards().addAll(table);

                int gainedPoints = table.size();

                if (player == user) {
                    userScore += gainedPoints;
                    if (isPisti) userScore += 10;
                } else {
                    cpuScore += gainedPoints;
                    if (isPisti) cpuScore += 10;
                }

                table.clear();
            }
        }

        // Skor etiketi güncellenir
        scoreLabel.setText("Skor - Sen: " + userScore + " | CPU: " + cpuScore);
    }

    // Eller bitince yeni kart dağıtır
    private void checkAndRedeal() {

        // İki oyuncunun eli bittiyse kontrol edilir
        if (user.getHand().isEmpty() && cpu.getHand().isEmpty()) {

            if (deck.isEmpty()) {
                showWinner();
                return;
            }

            // Her oyuncuya tekrar 4 kart dağıtılır
            for (int i = 0; i < 4; i++) {
                Card c1 = deck.drawCard();
                Card c2 = deck.drawCard();

                if (c1 != null) user.addCardToHand(c1);
                if (c2 != null) cpu.addCardToHand(c2);
            }

            // Yeni kartlar ekrana yansıtılır
            updateUI();
        }
    }
}